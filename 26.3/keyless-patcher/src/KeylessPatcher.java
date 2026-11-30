import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import java.util.zip.*;

public final class KeylessPatcher {

    private static final String AUTH_V = "com/larpclient/auth/v";
    private static final String AUTH_A = "com/larpclient/auth/a";
    private static final String THIN_BOOTSTRAP = "com/larpclient/auth/ThinBootstrap";
    private static final String LOADER_U6_X = "com/larpclient/loader/u6$x";
    private static final String LOADER_U6 = "com/larpclient/loader/u6";
    private static final String LOADER_W = "com/larpclient/loader/w";
    private static final String SJ = "com/larpclient/sj";
    private static final String BRIDGE = "com/larpclient/keyless/KeylessBridge";
    private static final String PG = "com/larpclient/pg";
    private static final String CF = "java/util/concurrent/CompletableFuture";
    private static final String CLASSLOADER = "java/lang/ClassLoader";

    public static void main(String[] args) throws Exception {
        if (args.length != 4) {
            System.err.println("usage: KeylessPatcher <stock-jar> <features-root> <bridge-class-dir> <output-jar>");
            System.exit(2);
        }
        Path stock = Paths.get(args[0]);
        Path features = Paths.get(args[1]);
        Path bridgeDir = Paths.get(args[2]);
        Path output = Paths.get(args[3]);

        int stockClassCount = 0;
        int patchedCount = 0;
        int featureCount = 0;
        Files.createDirectories(output.getParent());

        Set<String> patchedTargets = new LinkedHashSet<>();
        List<String> featureFqns = new ArrayList<>();
        Map<String, byte[]> staged = new LinkedHashMap<>();

        // 1) pass through stock jar, patching selected classes
        try (var zin = new ZipInputStream(new BufferedInputStream(Files.newInputStream(stock)))) {
            ZipEntry e;
            while ((e = zin.getNextEntry()) != null) {
                String name = e.getName();
                if (staged.containsKey(name)) continue;
                byte[] data = zin.readAllBytes();

                if (name.endsWith(".class")) stockClassCount++;

                byte[] out = data;
                if (name.equals(AUTH_V + ".class")) {
                    out = patchAuthV(data);
                    patchedTargets.add(name);
                    patchedCount++;
                } else if (name.equals(AUTH_A + ".class")) {
                    out = patchAuthA(data);
                    patchedTargets.add(name);
                    patchedCount++;
                } else if (name.equals(THIN_BOOTSTRAP + ".class")) {
                    out = patchThinBootstrap(data);
                    patchedTargets.add(name);
                    patchedCount++;
                } else if (name.equals(LOADER_U6_X + ".class")) {
                    out = patchU6X(data);
                    patchedTargets.add(name);
                    patchedCount++;
                } else if (name.equals(LOADER_U6 + ".class")) {
                    out = patchU6(data);
                    patchedTargets.add(name);
                    patchedCount++;
                } else if (name.equals(LOADER_W + ".class")) {
                    out = patchLoaderW(data);
                    patchedTargets.add(name);
                    patchedCount++;
                } else if (name.equals(SJ + ".class")) {
                    out = patchSj(data);
                    patchedTargets.add(name);
                    patchedCount++;
                }

                staged.put(name, out);
            }
        }

        // 2) bundle captured feature classes
        if (Files.isDirectory(features)) {
            try (var walk = Files.walk(features)) {
                for (Path p : (Iterable<Path>) walk::iterator) {
                    if (!Files.isRegularFile(p)) continue;
                    String leaf = p.getFileName().toString();
                    if (!leaf.endsWith(".class")) continue;
                    String rel = features.relativize(p).toString().replace('\\', '/');
                    if (staged.containsKey(rel)) continue;
                    staged.put(rel, Files.readAllBytes(p));
                    featureCount++;
                    if (!leaf.contains("$")) {
                        String fqn = rel.substring(0, rel.length() - ".class".length()).replace('/', '.');
                        featureFqns.add(fqn);
                    }
                }
            }
        } else {
            System.err.println("warning: features root not a directory: " + features);
        }

        // 2b) hand-maintained stubs
        int stagedBeforeHand = staged.size();
        List<String> handTopLevelFqns = StubEmitter.emitStubs(staged);
        int handStubCount = staged.size() - stagedBeforeHand;
        featureFqns.addAll(handTopLevelFqns);

        // 2c) auto-discovery stubs for every remaining feature-package gap
        AutoStubEmitter.Result autoResult = AutoStubEmitter.emit(staged);
        int autoStubCount = autoResult.enumCount + autoResult.regularCount + autoResult.interfaceCount;
        featureFqns.addAll(autoResult.topLevelFqns);

        // 3) bundle every keyless class (main + inner classes)
        Path bridgePkg = bridgeDir.resolve("com/larpclient/keyless");
        if (!Files.isDirectory(bridgePkg)) {
            throw new IOException("Bridge package missing: " + bridgePkg);
        }
        try (var w = Files.walk(bridgePkg)) {
            for (Path p : (Iterable<Path>) w::iterator) {
                if (!Files.isRegularFile(p)) continue;
                if (!p.getFileName().toString().endsWith(".class")) continue;
                String rel = bridgeDir.relativize(p).toString().replace('\\', '/');
                staged.put(rel, Files.readAllBytes(p));
            }
        }

        // 4) emit the feature FQN list the bridge reads at runtime
        Collections.sort(featureFqns);
        StringBuilder sb = new StringBuilder();
        for (String fqn : featureFqns) sb.append(fqn).append('\n');
        staged.put("keyless-features.list",
                sb.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));

        // 5) flush staged entries to output jar
        try (var zout = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(output)))) {
            zout.setLevel(Deflater.BEST_COMPRESSION);
            for (Map.Entry<String, byte[]> e : staged.entrySet()) {
                writeEntry(zout, e.getKey(), e.getValue());
            }
        }

        System.out.println("stock_class_count=" + stockClassCount);
        System.out.println("patched_count=" + patchedCount);
        System.out.println("feature_class_count=" + featureCount);
        System.out.println("hand_stub_count=" + handStubCount);
        System.out.println("auto_stub_count=" + autoStubCount
                + " (regular=" + autoResult.regularCount
                + " enum=" + autoResult.enumCount
                + " interface=" + autoResult.interfaceCount + ")");
        System.out.println("stub_count=" + (handStubCount + autoStubCount));
        System.out.println("feature_fqn_count=" + featureFqns.size());
        System.out.println("patched_targets=" + patchedTargets);
        System.out.println("output=" + output.toAbsolutePath());
        System.out.println("output_size=" + Files.size(output));
    }

    private static void writeEntry(ZipOutputStream zout, String name, byte[] data) throws IOException {
        ZipEntry n = new ZipEntry(name);
        n.setTime(0);
        zout.putNextEntry(n);
        zout.write(data);
        zout.closeEntry();
    }

    // ---- patches ----

    private static byte[] patchAuthV(byte[] raw) {
        ClassNode cn = read(raw);
        for (MethodNode m : cn.methods) {
            switch (m.name + m.desc) {
                case "I()Z" -> replace(m, constBool(true));
                case "h()Z" -> replace(m, constBool(false));
                case "M(Ljava/lang/String;)V", "l()V", "x()V", "u()V" -> replace(m, voidReturn());
                case "A(Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;" ->
                        replace(m, completedFutureTrue());
                case "j()Ljava/lang/String;" -> replace(m, stringConst("Keyless"));
                case "Q()Ljava/lang/String;" -> replace(m, nullReturn());
                case "v()Lcom/larpclient/pg;" -> replace(m, newPg());
                case "w()J" -> replace(m, longZero());
                case "S(J)Lcom/google/gson/JsonObject;" -> replace(m, throwIoe());
                case "R()Ljava/lang/String;" -> replace(m, mcUserName());
                default -> { /* leave untouched; private helpers are unreachable once public gates are stubbed */ }
            }
        }
        return write(cn);
    }

    private static byte[] patchThinBootstrap(byte[] raw) {
        ClassNode cn = read(raw);
        for (MethodNode m : cn.methods) {
            if (m.name.equals("F") && m.desc.equals("(Lnet/minecraft/client/Minecraft;)V")) {
                replace(m, voidReturn());
            }
        }
        return write(cn);
    }

    private static byte[] patchAuthA(byte[] raw) {
        ClassNode cn = read(raw);
        for (MethodNode m : cn.methods) {
            if (m.name.equals("H") && m.desc.equals("(Ljava/lang/String;J)Lcom/larpclient/loader/u6;")) {
                InsnList il = new InsnList();
                il.add(new VarInsnNode(Opcodes.ALOAD, 0));
                il.add(new VarInsnNode(Opcodes.LLOAD, 1));
                il.add(new MethodInsnNode(Opcodes.INVOKESTATIC, BRIDGE, "buildU6",
                        "(Ljava/lang/String;J)Ljava/lang/Object;", false));
                il.add(new TypeInsnNode(Opcodes.CHECKCAST, LOADER_U6));
                il.add(new InsnNode(Opcodes.ARETURN));
                replace(m, il);
            }
        }
        return write(cn);
    }

    private static byte[] patchLoaderW(byte[] raw) {
        ClassNode cn = read(raw);
        for (MethodNode m : cn.methods) {
            if (m.name.equals("L") && m.desc.equals("(Ljava/lang/String;Ljava/lang/String;Ljava/security/PublicKey;Ljava/util/Map;)V")) {
                m.tryCatchBlocks = new ArrayList<>();
                replace(m, voidReturn());
            }
        }
        return write(cn);
    }

    // sj.l renders dropped-item pose via an item-physic style sampler that lives
    // behind com.larpclient.loader.us. When that feature's impl is absent, the
    // supplier returns a us whose sample() yields null; sj.l then dereferences it
    // and crashes ItemEntityRenderer for every dropped item in the world. Guard
    // every us.sample() call site by null-checking the result and returning early.
    private static byte[] patchSj(byte[] raw) {
        ClassNode cn = read(raw);
        for (MethodNode m : cn.methods) {
            if (!m.name.equals("l")) continue;
            // walk instructions; after each invokeinterface on com/larpclient/loader/us.sample,
            // insert: dup; ifnonnull +N; pop; return;
            AbstractInsnNode insn = m.instructions.getFirst();
            while (insn != null) {
                AbstractInsnNode next = insn.getNext();
                if (insn instanceof MethodInsnNode mi
                        && mi.getOpcode() == Opcodes.INVOKEINTERFACE
                        && "com/larpclient/loader/us".equals(mi.owner)
                        && "sample".equals(mi.name)) {
                    LabelNode nonNull = new LabelNode();
                    InsnList guard = new InsnList();
                    guard.add(new InsnNode(Opcodes.DUP));
                    guard.add(new JumpInsnNode(Opcodes.IFNONNULL, nonNull));
                    guard.add(new InsnNode(Opcodes.POP));
                    guard.add(new InsnNode(Opcodes.RETURN));
                    guard.add(nonNull);
                    m.instructions.insert(insn, guard);
                }
                insn = next;
            }
        }
        return write(cn);
    }

    private static byte[] patchU6(byte[] raw) {
        ClassNode cn = read(raw);
        for (MethodNode m : cn.methods) {
            if (m.name.equals("z") && m.desc.equals("(Ljava/lang/Class;)Ljava/lang/Object;")) {
                InsnList il = new InsnList();
                il.add(new VarInsnNode(Opcodes.ALOAD, 0));
                il.add(new VarInsnNode(Opcodes.ALOAD, 1));
                il.add(new MethodInsnNode(Opcodes.INVOKESTATIC, BRIDGE, "resolveFeature",
                        "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;", false));
                il.add(new InsnNode(Opcodes.ARETURN));
                m.tryCatchBlocks = new ArrayList<>();
                replace(m, il);
            }
        }
        return write(cn);
    }

    private static byte[] patchU6X(byte[] raw) {
        ClassNode cn = read(raw);
        for (MethodNode m : cn.methods) {
            if (m.name.equals("loadClass") && m.desc.equals("(Ljava/lang/String;Z)Ljava/lang/Class;")) {
                // super.loadClass(name, resolve)
                InsnList il = new InsnList();
                il.add(new VarInsnNode(Opcodes.ALOAD, 0));
                il.add(new VarInsnNode(Opcodes.ALOAD, 1));
                il.add(new VarInsnNode(Opcodes.ILOAD, 2));
                il.add(new MethodInsnNode(Opcodes.INVOKESPECIAL, CLASSLOADER, "loadClass",
                        "(Ljava/lang/String;Z)Ljava/lang/Class;", false));
                il.add(new InsnNode(Opcodes.ARETURN));
                replace(m, il);
            } else if (m.name.equals("findClass") && m.desc.equals("(Ljava/lang/String;)Ljava/lang/Class;")) {
                // return getParent().loadClass(name);
                InsnList il = new InsnList();
                il.add(new VarInsnNode(Opcodes.ALOAD, 0));
                il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, CLASSLOADER, "getParent",
                        "()Ljava/lang/ClassLoader;", false));
                il.add(new VarInsnNode(Opcodes.ALOAD, 1));
                il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, CLASSLOADER, "loadClass",
                        "(Ljava/lang/String;)Ljava/lang/Class;", false));
                il.add(new InsnNode(Opcodes.ARETURN));
                replace(m, il);
            }
        }
        return write(cn);
    }

    // ---- bytecode fragments ----

    private static InsnList constBool(boolean v) {
        InsnList il = new InsnList();
        il.add(new InsnNode(v ? Opcodes.ICONST_1 : Opcodes.ICONST_0));
        il.add(new InsnNode(Opcodes.IRETURN));
        return il;
    }

    private static InsnList voidReturn() {
        InsnList il = new InsnList();
        il.add(new InsnNode(Opcodes.RETURN));
        return il;
    }

    private static InsnList nullReturn() {
        InsnList il = new InsnList();
        il.add(new InsnNode(Opcodes.ACONST_NULL));
        il.add(new InsnNode(Opcodes.ARETURN));
        return il;
    }

    private static InsnList stringConst(String s) {
        InsnList il = new InsnList();
        il.add(new LdcInsnNode(s));
        il.add(new InsnNode(Opcodes.ARETURN));
        return il;
    }

    private static InsnList completedFutureTrue() {
        InsnList il = new InsnList();
        il.add(new FieldInsnNode(Opcodes.GETSTATIC, "java/lang/Boolean", "TRUE", "Ljava/lang/Boolean;"));
        il.add(new MethodInsnNode(Opcodes.INVOKESTATIC, CF, "completedFuture",
                "(Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;", false));
        il.add(new InsnNode(Opcodes.ARETURN));
        return il;
    }

    private static InsnList newPg() {
        // return new pg("keyless", "0", "keyless")
        InsnList il = new InsnList();
        il.add(new TypeInsnNode(Opcodes.NEW, PG));
        il.add(new InsnNode(Opcodes.DUP));
        il.add(new LdcInsnNode("keyless"));
        il.add(new LdcInsnNode("0"));
        il.add(new LdcInsnNode("keyless"));
        il.add(new MethodInsnNode(Opcodes.INVOKESPECIAL, PG, "<init>",
                "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", false));
        il.add(new InsnNode(Opcodes.ARETURN));
        return il;
    }

    private static InsnList longZero() {
        InsnList il = new InsnList();
        il.add(new InsnNode(Opcodes.LCONST_0));
        il.add(new InsnNode(Opcodes.LRETURN));
        return il;
    }

    private static InsnList throwIoe() {
        InsnList il = new InsnList();
        il.add(new TypeInsnNode(Opcodes.NEW, "java/io/IOException"));
        il.add(new InsnNode(Opcodes.DUP));
        il.add(new LdcInsnNode("Keyless build: offline"));
        il.add(new MethodInsnNode(Opcodes.INVOKESPECIAL, "java/io/IOException", "<init>",
                "(Ljava/lang/String;)V", false));
        il.add(new InsnNode(Opcodes.ATHROW));
        return il;
    }

    private static InsnList mcUserName() {
        // Minecraft mc = Minecraft.getInstance();
        // User u = mc == null ? null : mc.getUser();
        // return u == null ? "keyless" : u.getName();
        //
        // Stock R() = I() ? N.user() : ""; I() now always true, N is null in keyless -> NPE.
        // Rendering the account tab reads this, so return the MC player name instead of blank.
        InsnList il = new InsnList();
        LabelNode fallback = new LabelNode();
        LabelNode afterMc = new LabelNode();
        il.add(new MethodInsnNode(Opcodes.INVOKESTATIC, "net/minecraft/client/Minecraft", "getInstance",
                "()Lnet/minecraft/client/Minecraft;", false));
        il.add(new InsnNode(Opcodes.DUP));
        il.add(new JumpInsnNode(Opcodes.IFNULL, fallback));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "net/minecraft/client/Minecraft", "getUser",
                "()Lnet/minecraft/client/User;", false));
        il.add(new InsnNode(Opcodes.DUP));
        il.add(new JumpInsnNode(Opcodes.IFNULL, fallback));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "net/minecraft/client/User", "getName",
                "()Ljava/lang/String;", false));
        il.add(new InsnNode(Opcodes.ARETURN));
        il.add(fallback);
        il.add(new InsnNode(Opcodes.POP));
        il.add(new LdcInsnNode("keyless"));
        il.add(new InsnNode(Opcodes.ARETURN));
        return il;
    }

    // ---- helpers ----

    private static void replace(MethodNode m, InsnList body) {
        m.instructions.clear();
        if (m.tryCatchBlocks != null) m.tryCatchBlocks.clear();
        if (m.localVariables != null) m.localVariables.clear();
        m.visibleLocalVariableAnnotations = null;
        m.invisibleLocalVariableAnnotations = null;
        m.instructions.add(body);
        // frames will be recomputed on write
    }

    private static ClassNode read(byte[] raw) {
        ClassReader cr = new ClassReader(raw);
        ClassNode cn = new ClassNode();
        cr.accept(cn, 0);
        return cn;
    }

    private static byte[] write(ClassNode cn) {
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS) {
            @Override
            protected String getCommonSuperClass(String type1, String type2) {
                // avoid loading classes we don't have on the classpath
                if (type1.equals(type2)) return type1;
                return "java/lang/Object";
            }
        };
        cn.accept(cw);
        return cw.toByteArray();
    }
}
