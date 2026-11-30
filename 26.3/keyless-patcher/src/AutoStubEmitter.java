import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

import java.util.*;

// Walks every staged .class, finds references to com/larpclient/loader/features/q[0-9ab]/*
// classes that aren't themselves staged, aggregates the surface each referrer uses
// (ctors, fields, methods), and emits a signature-consistent stub so load+resolve succeeds.
final class AutoStubEmitter {

    private AutoStubEmitter() {}

    // Set by emit(); read by emitSafeInstance when a stub method's return type is
    // some object we may be able to construct from classes already in the jar.
    private static Map<String, byte[]> stagedRef;

    private static final Set<String> KNOWN_NOARG = Set.of(
            "org/joml/Matrix4f", "org/joml/Matrix3f", "org/joml/Matrix3d", "org/joml/Matrix4d",
            "org/joml/Vector2f", "org/joml/Vector3f", "org/joml/Vector4f",
            "org/joml/Vector2d", "org/joml/Vector3d", "org/joml/Vector4d",
            "org/joml/Vector2i", "org/joml/Vector3i", "org/joml/Vector4i",
            "org/joml/Quaternionf", "org/joml/Quaterniond",
            "java/util/ArrayList", "java/util/HashMap", "java/util/HashSet",
            "java/util/LinkedList", "java/util/LinkedHashMap", "java/util/LinkedHashSet",
            "it/unimi/dsi/fastutil/ints/Int2ObjectOpenHashMap",
            "it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap",
            "it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap");

    // Stubs whose canonical record ctor's argument order can't be recovered from
    // bytecode read-site order. For each, list the field names in the order the
    // ctor receives them so arg_N lands in field_N instead of the first-unassigned-
    // matching-descriptor slot (which scrambles consecutive same-typed args).
    private static final Map<String, String[]> POSITIONAL_CTOR_FIELDS = Map.of(
            // _x.java:218 ctor call order:
            //   new _x$x(prop, ground, bodyRotation, carRotation, bodyOrigin,
            //            scale, puff, shadow, puffAlpha, effectsAge, coins, chipGray)
            "com/larpclient/loader/features/q8/_x$x",
            new String[]{"prop", "ground", "bodyRotation", "carRotation", "bodyOrigin",
                         "scale", "puff", "shadow", "puffAlpha", "effectsAge",
                         "coins", "chipGray"}
    );

    static final class Surface {
        final Set<String> ctorDescs = new LinkedHashSet<>();
        final Map<String, String> instanceFields = new LinkedHashMap<>();
        final Map<String, String> staticFields = new LinkedHashMap<>();
        // key = "name|desc"
        final Set<String> methodSigs = new LinkedHashSet<>();
        final Set<String> staticMethodSigs = new LinkedHashSet<>();
        final Set<String> interfaceMethodSigs = new LinkedHashSet<>();
        boolean hasValuesCall;
        boolean hasValueOfCall;
        // Set when a caller uses this class as the SAM target of a LambdaMetafactory
        // invokedynamic. The stub must be emitted as ACC_INTERFACE for the indy to link.
        boolean needsInterface;
    }

    static final class Result {
        final List<String> topLevelFqns = new ArrayList<>();
        int enumCount;
        int regularCount;
        int interfaceCount;
    }

    static Result emit(Map<String, byte[]> staged) {
        stagedRef = staged;
        Set<String> existing = new HashSet<>();
        for (String name : staged.keySet()) {
            if (name.endsWith(".class")) {
                existing.add(name.substring(0, name.length() - ".class".length()));
            }
        }

        Map<String, Surface> surfaces = new LinkedHashMap<>();
        // Snapshot keys first; emitted stubs will be added to `staged` later and we must not scan them.
        List<byte[]> toScan = new ArrayList<>();
        for (Map.Entry<String, byte[]> e : staged.entrySet()) {
            if (e.getKey().endsWith(".class")) toScan.add(e.getValue());
        }
        for (byte[] b : toScan) scan(b, surfaces);

        Result r = new Result();
        for (Map.Entry<String, Surface> e : surfaces.entrySet()) {
            String internal = e.getKey();
            if (existing.contains(internal)) continue;
            String rel = internal + ".class";
            if (staged.containsKey(rel)) continue;
            Surface s = e.getValue();
            byte[] bytes;
            boolean isEnum = false, isInterface = s.needsInterface;
            if (isInterface) {
                bytes = emitInterface(internal, s);
            } else {
                isEnum = detectEnum(internal, s);
                bytes = isEnum ? emitEnum(internal, s) : emitRegular(internal, s);
            }
            staged.put(rel, bytes);
            if (isInterface) r.interfaceCount++;
            else if (isEnum) r.enumCount++;
            else r.regularCount++;
            String leaf = internal.substring(internal.lastIndexOf('/') + 1);
            if (!leaf.contains("$")) {
                r.topLevelFqns.add(internal.replace('/', '.'));
            }
        }
        return r;
    }

    // --- reference extraction ---

    private static boolean isFeatureInternal(String name) {
        if (name == null || name.isEmpty()) return false;
        String prefix = "com/larpclient/loader/features/";
        if (!name.startsWith(prefix)) return false;
        int slash = name.indexOf('/', prefix.length());
        if (slash < 0) return false;
        String pkg = name.substring(prefix.length(), slash);
        if (pkg.length() != 2 || pkg.charAt(0) != 'q') return false;
        char c = pkg.charAt(1);
        return (c >= '0' && c <= '9') || c == 'a' || c == 'b';
    }

    private static Surface surface(Map<String, Surface> m, String internal) {
        return m.computeIfAbsent(internal, k -> new Surface());
    }

    private static void trackInternal(String name, Map<String, Surface> m) {
        if (name == null) return;
        String s = name;
        while (s.startsWith("[")) s = s.substring(1);
        if (s.length() > 2 && s.charAt(0) == 'L' && s.endsWith(";")) {
            s = s.substring(1, s.length() - 1);
        }
        if (isFeatureInternal(s)) surface(m, s);
    }

    private static void collectDescTypes(String desc, Map<String, Surface> m) {
        if (desc == null) return;
        int i = 0;
        while (i < desc.length()) {
            char c = desc.charAt(i);
            if (c == 'L') {
                int e = desc.indexOf(';', i);
                if (e < 0) return;
                String n = desc.substring(i + 1, e);
                if (isFeatureInternal(n)) surface(m, n);
                i = e + 1;
            } else {
                i++;
            }
        }
    }

    private static void scan(byte[] cls, Map<String, Surface> m) {
        ClassNode cn = new ClassNode();
        new ClassReader(cls).accept(cn, ClassReader.SKIP_FRAMES | ClassReader.SKIP_DEBUG);

        if (cn.superName != null && isFeatureInternal(cn.superName)) surface(m, cn.superName);
        if (cn.interfaces != null) for (String s : cn.interfaces) if (isFeatureInternal(s)) surface(m, s);
        if (cn.innerClasses != null) for (InnerClassNode ic : cn.innerClasses) {
            if (ic.name != null && isFeatureInternal(ic.name)) surface(m, ic.name);
        }
        if (cn.fields != null) for (FieldNode f : cn.fields) collectDescTypes(f.desc, m);
        if (cn.methods == null) return;

        for (MethodNode mn : cn.methods) {
            collectDescTypes(mn.desc, m);
            if (mn.instructions == null) continue;
            for (AbstractInsnNode ins = mn.instructions.getFirst(); ins != null; ins = ins.getNext()) {
                if (ins instanceof TypeInsnNode t) {
                    trackInternal(t.desc, m);
                } else if (ins instanceof FieldInsnNode f) {
                    if (isFeatureInternal(f.owner)) surface(m, f.owner);
                    collectDescTypes(f.desc, m);
                    if (isFeatureInternal(f.owner)) {
                        Surface s = surface(m, f.owner);
                        boolean st = f.getOpcode() == Opcodes.GETSTATIC || f.getOpcode() == Opcodes.PUTSTATIC;
                        if (st) s.staticFields.putIfAbsent(f.name, f.desc);
                        else s.instanceFields.putIfAbsent(f.name, f.desc);
                    }
                } else if (ins instanceof MethodInsnNode mi) {
                    if (isFeatureInternal(mi.owner)) surface(m, mi.owner);
                    collectDescTypes(mi.desc, m);
                    if (isFeatureInternal(mi.owner)) {
                        Surface s = surface(m, mi.owner);
                        if (mi.name.equals("<init>")) {
                            s.ctorDescs.add(mi.desc);
                        } else {
                            String key = mi.name + "|" + mi.desc;
                            int op = mi.getOpcode();
                            if (op == Opcodes.INVOKESTATIC) {
                                s.staticMethodSigs.add(key);
                                if (mi.name.equals("values") && mi.desc.equals("()[L" + mi.owner + ";")) s.hasValuesCall = true;
                                if (mi.name.equals("valueOf") && mi.desc.equals("(Ljava/lang/String;)L" + mi.owner + ";")) s.hasValueOfCall = true;
                            } else if (op == Opcodes.INVOKEINTERFACE) {
                                s.interfaceMethodSigs.add(key);
                            } else {
                                // INVOKEVIRTUAL or INVOKESPECIAL (non-<init>) → virtual stub
                                s.methodSigs.add(key);
                            }
                        }
                    }
                } else if (ins instanceof InvokeDynamicInsnNode idi) {
                    collectDescTypes(idi.desc, m);
                    // If this is a LambdaMetafactory bootstrap, the indy's return type is the
                    // SAM (functional interface) type. Mark it so we emit an interface stub.
                    if (idi.bsm != null
                            && "java/lang/invoke/LambdaMetafactory".equals(idi.bsm.getOwner())
                            && ("metafactory".equals(idi.bsm.getName()) || "altMetafactory".equals(idi.bsm.getName()))) {
                        Type samType = Type.getReturnType(idi.desc);
                        if (samType.getSort() == Type.OBJECT && isFeatureInternal(samType.getInternalName())) {
                            surface(m, samType.getInternalName()).needsInterface = true;
                        }
                        // bsmArgs[0] = samMethodType (abstract SAM signature), bsmArgs[1] = implMethod,
                        // bsmArgs[2] = instantiatedMethodType. Record the SAM method so the interface
                        // has an abstract method declaration matching what callers lambda-adapt.
                        if (idi.bsmArgs != null && idi.bsmArgs.length > 0
                                && idi.bsmArgs[0] instanceof Type samMt
                                && samMt.getSort() == Type.METHOD
                                && samType.getSort() == Type.OBJECT
                                && isFeatureInternal(samType.getInternalName())) {
                            Surface s = surface(m, samType.getInternalName());
                            s.interfaceMethodSigs.add(idi.name + "|" + samMt.getDescriptor());
                        }
                    }
                    if (idi.bsmArgs != null) for (Object a : idi.bsmArgs) {
                        if (a instanceof Type t) {
                            if (t.getSort() == Type.OBJECT) trackInternal(t.getInternalName(), m);
                            else if (t.getSort() == Type.METHOD) collectDescTypes(t.getDescriptor(), m);
                            else if (t.getSort() == Type.ARRAY) trackInternal(t.getDescriptor(), m);
                        } else if (a instanceof Handle h) {
                            if (isFeatureInternal(h.getOwner())) surface(m, h.getOwner());
                            collectDescTypes(h.getDesc(), m);
                        }
                    }
                } else if (ins instanceof LdcInsnNode l) {
                    if (l.cst instanceof Type t) {
                        if (t.getSort() == Type.OBJECT) trackInternal(t.getInternalName(), m);
                        else if (t.getSort() == Type.ARRAY) trackInternal(t.getDescriptor(), m);
                    }
                } else if (ins instanceof MultiANewArrayInsnNode ma) {
                    collectDescTypes(ma.desc, m);
                }
            }
            if (mn.tryCatchBlocks != null) for (TryCatchBlockNode tb : mn.tryCatchBlocks) {
                if (tb.type != null && isFeatureInternal(tb.type)) surface(m, tb.type);
            }
        }
    }

    // --- enum detection ---

    private static boolean detectEnum(String internal, Surface s) {
        if (s.hasValuesCall || s.hasValueOfCall) return true;
        if (s.ctorDescs.isEmpty() && s.instanceFields.isEmpty() && !s.staticFields.isEmpty() && s.methodSigs.isEmpty() && s.staticMethodSigs.isEmpty() && s.interfaceMethodSigs.isEmpty()) {
            String self = "L" + internal + ";";
            for (String d : s.staticFields.values()) if (!d.equals(self)) return false;
            return true;
        }
        return false;
    }

    // --- emission ---

    private static ClassWriter newWriter() {
        // Branches in emitted bytecode (the _x$n H-loop) need stack map frames.
        // COMPUTE_FRAMES defaults to loading reference types to find a common super;
        // many of those references are to other stubs or features-only classes that
        // aren't on this patcher's classpath. Override to short-circuit to Object
        // so unresolvable pairs don't fail the ClassWriter.
        return new ClassWriter(ClassWriter.COMPUTE_FRAMES) {
            @Override
            protected String getCommonSuperClass(String type1, String type2) {
                if (type1.equals(type2)) return type1;
                return "java/lang/Object";
            }
        };
    }

    private static void emitInnerClasses(ClassWriter cw, String internal, boolean enumLeaf) {
        int lastSlash = internal.lastIndexOf('/');
        String pkgPrefix = internal.substring(0, lastSlash + 1);
        String leaf = internal.substring(lastSlash + 1);
        if (leaf.indexOf('$') < 0) return;
        String current = leaf;
        boolean first = true;
        while (true) {
            int idx = current.lastIndexOf('$');
            if (idx < 0) break;
            String innerFull = pkgPrefix + current;
            String outer = pkgPrefix + current.substring(0, idx);
            String simple = current.substring(idx + 1);
            int acc = Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC;
            if (first && enumLeaf) acc |= Opcodes.ACC_FINAL | Opcodes.ACC_ENUM;
            cw.visitInnerClass(innerFull, outer, simple, acc);
            current = current.substring(0, idx);
            first = false;
        }
    }

    private static byte[] emitInterface(String internal, Surface s) {
        ClassWriter cw = newWriter();
        cw.visit(Opcodes.V21, Opcodes.ACC_PUBLIC | Opcodes.ACC_INTERFACE | Opcodes.ACC_ABSTRACT,
                internal, null, "java/lang/Object", null);
        emitInnerClasses(cw, internal, false);
        // Interfaces only allow public static final fields; keep static constants if any.
        String fd = "L" + internal + ";";
        for (Map.Entry<String, String> e : s.staticFields.entrySet()) {
            if (e.getValue().equals(fd)) continue; // skip self-typed enum-like constants
            cw.visitField(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL,
                    e.getKey(), e.getValue(), null, null).visitEnd();
        }
        // Every observed instance-method call becomes an abstract method declaration.
        // LambdaMetafactory needs the SAM method present so it can bind the lambda impl.
        Set<String> emitted = new LinkedHashSet<>();
        for (String sig : s.methodSigs) emitAbstractMethod(cw, sig, emitted);
        for (String sig : s.interfaceMethodSigs) emitAbstractMethod(cw, sig, emitted);
        // Static method calls on an interface are legal (Java 8+); emit them with bodies.
        for (String sig : s.staticMethodSigs) emitMethod(cw, sig, true);
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static void emitAbstractMethod(ClassWriter cw, String sig, Set<String> emitted) {
        if (!emitted.add(sig)) return;
        int bar = sig.indexOf('|');
        String name = sig.substring(0, bar);
        String desc = sig.substring(bar + 1);
        if ("<init>".equals(name) || "<clinit>".equals(name)) return;
        MethodVisitor mv = cw.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_ABSTRACT, name, desc, null, null);
        mv.visitEnd();
    }

    private static byte[] emitRegular(String internal, Surface s) {
        ClassWriter cw = newWriter();
        cw.visit(Opcodes.V21, Opcodes.ACC_PUBLIC | Opcodes.ACC_SUPER,
                internal, null, "java/lang/Object", null);
        emitInnerClasses(cw, internal, false);

        for (Map.Entry<String, String> e : s.instanceFields.entrySet()) {
            cw.visitField(Opcodes.ACC_PUBLIC, e.getKey(), e.getValue(), null, null).visitEnd();
        }
        for (Map.Entry<String, String> e : s.staticFields.entrySet()) {
            cw.visitField(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC, e.getKey(), e.getValue(), null, null).visitEnd();
        }

        if (s.ctorDescs.isEmpty()) {
            emitDefaultCtor(cw);
        } else {
            for (String d : s.ctorDescs) emitCtor(cw, internal, s, d);
        }

        for (String sig : s.methodSigs) emitMethod(cw, sig, false);
        for (String sig : s.interfaceMethodSigs) emitMethod(cw, sig, false);
        for (String sig : s.staticMethodSigs) emitMethod(cw, sig, true);

        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] emitEnum(String internal, Surface s) {
        String fd = "L" + internal + ";";
        List<String> constants = new ArrayList<>();
        for (Map.Entry<String, String> e : s.staticFields.entrySet()) {
            if (e.getValue().equals(fd)) constants.add(e.getKey());
        }
        if (constants.isEmpty()) constants.add("DEFAULT");

        ClassWriter cw = newWriter();
        String sig = "Ljava/lang/Enum<" + fd + ">;";
        cw.visit(Opcodes.V21,
                Opcodes.ACC_PUBLIC | Opcodes.ACC_FINAL | Opcodes.ACC_SUPER | Opcodes.ACC_ENUM,
                internal, sig, "java/lang/Enum", null);
        emitInnerClasses(cw, internal, true);

        for (String c : constants) {
            cw.visitField(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL | Opcodes.ACC_ENUM,
                    c, fd, null, null).visitEnd();
        }
        cw.visitField(Opcodes.ACC_PRIVATE | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL | Opcodes.ACC_SYNTHETIC,
                "$VALUES", "[" + fd, null, null).visitEnd();

        for (Map.Entry<String, String> e : s.staticFields.entrySet()) {
            if (!e.getValue().equals(fd)) {
                cw.visitField(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC, e.getKey(), e.getValue(), null, null).visitEnd();
            }
        }
        for (Map.Entry<String, String> e : s.instanceFields.entrySet()) {
            cw.visitField(Opcodes.ACC_PUBLIC, e.getKey(), e.getValue(), null, null).visitEnd();
        }

        MethodVisitor ctor = cw.visitMethod(Opcodes.ACC_PRIVATE, "<init>",
                "(Ljava/lang/String;I)V", "()V", null);
        ctor.visitCode();
        ctor.visitVarInsn(Opcodes.ALOAD, 0);
        ctor.visitVarInsn(Opcodes.ALOAD, 1);
        ctor.visitVarInsn(Opcodes.ILOAD, 2);
        ctor.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/Enum", "<init>",
                "(Ljava/lang/String;I)V", false);
        ctor.visitInsn(Opcodes.RETURN);
        ctor.visitMaxs(0, 0);
        ctor.visitEnd();

        MethodVisitor vm = cw.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC,
                "values", "()[" + fd, null, null);
        vm.visitCode();
        vm.visitFieldInsn(Opcodes.GETSTATIC, internal, "$VALUES", "[" + fd);
        vm.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "[" + fd, "clone", "()Ljava/lang/Object;", false);
        vm.visitTypeInsn(Opcodes.CHECKCAST, "[" + fd);
        vm.visitInsn(Opcodes.ARETURN);
        vm.visitMaxs(0, 0);
        vm.visitEnd();

        MethodVisitor vo = cw.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC,
                "valueOf", "(Ljava/lang/String;)" + fd, null, null);
        vo.visitCode();
        vo.visitLdcInsn(Type.getType(fd));
        vo.visitVarInsn(Opcodes.ALOAD, 0);
        vo.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Enum", "valueOf",
                "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
        vo.visitTypeInsn(Opcodes.CHECKCAST, internal);
        vo.visitInsn(Opcodes.ARETURN);
        vo.visitMaxs(0, 0);
        vo.visitEnd();

        MethodVisitor cl = cw.visitMethod(Opcodes.ACC_STATIC, "<clinit>", "()V", null, null);
        cl.visitCode();
        for (int i = 0; i < constants.size(); i++) {
            cl.visitTypeInsn(Opcodes.NEW, internal);
            cl.visitInsn(Opcodes.DUP);
            cl.visitLdcInsn(constants.get(i));
            cl.visitLdcInsn(i);
            cl.visitMethodInsn(Opcodes.INVOKESPECIAL, internal, "<init>",
                    "(Ljava/lang/String;I)V", false);
            cl.visitFieldInsn(Opcodes.PUTSTATIC, internal, constants.get(i), fd);
        }
        cl.visitLdcInsn(constants.size());
        cl.visitTypeInsn(Opcodes.ANEWARRAY, internal);
        for (int i = 0; i < constants.size(); i++) {
            cl.visitInsn(Opcodes.DUP);
            cl.visitLdcInsn(i);
            cl.visitFieldInsn(Opcodes.GETSTATIC, internal, constants.get(i), fd);
            cl.visitInsn(Opcodes.AASTORE);
        }
        cl.visitFieldInsn(Opcodes.PUTSTATIC, internal, "$VALUES", "[" + fd);
        cl.visitInsn(Opcodes.RETURN);
        cl.visitMaxs(0, 0);
        cl.visitEnd();

        // Any extra ctors the referrers call on the enum (rare); emit as private.
        for (String d : s.ctorDescs) {
            if (d.equals("(Ljava/lang/String;I)V")) continue;
            MethodVisitor mv = cw.visitMethod(Opcodes.ACC_PRIVATE, "<init>", d, null, null);
            mv.visitCode();
            mv.visitVarInsn(Opcodes.ALOAD, 0);
            mv.visitLdcInsn("");
            mv.visitInsn(Opcodes.ICONST_0);
            mv.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/Enum", "<init>",
                    "(Ljava/lang/String;I)V", false);
            mv.visitInsn(Opcodes.RETURN);
            mv.visitMaxs(0, 0);
            mv.visitEnd();
        }
        for (String sig2 : s.methodSigs) emitMethod(cw, sig2, false);
        for (String sig2 : s.interfaceMethodSigs) emitMethod(cw, sig2, false);
        for (String sig2 : s.staticMethodSigs) {
            if (sig2.equals("values|()[" + fd)) continue;
            if (sig2.equals("valueOf|(Ljava/lang/String;)" + fd)) continue;
            emitMethod(cw, sig2, true);
        }

        cw.visitEnd();
        return cw.toByteArray();
    }

    private static void emitDefaultCtor(ClassWriter cw) {
        MethodVisitor mv = cw.visitMethod(Opcodes.ACC_PUBLIC, "<init>", "()V", null, null);
        mv.visitCode();
        mv.visitVarInsn(Opcodes.ALOAD, 0);
        mv.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
        mv.visitInsn(Opcodes.RETURN);
        mv.visitMaxs(0, 0);
        mv.visitEnd();
    }

    private static void emitCtor(ClassWriter cw, String internal, Surface s, String desc) {
        MethodVisitor mv = cw.visitMethod(Opcodes.ACC_PUBLIC, "<init>", desc, null, null);
        mv.visitCode();
        mv.visitVarInsn(Opcodes.ALOAD, 0);
        mv.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);

        // Stash each argument into the right instance field. Two paths:
        //   1. POSITIONAL_CTOR_FIELDS: hand-mapped record arg order for stubs where
        //      consecutive same-typed args would otherwise scramble (e.g. 5 floats
        //      in a row would all land in the first 5 float fields the bytecode
        //      scanner saw, which is not the ctor's canonical order).
        //   2. Fallback: first-unassigned-matching-descriptor. Fine for records
        //      whose ctor arg types are all distinct or whose declaration order
        //      the scanner happened to catch in the right sequence.
        Type[] args = Type.getArgumentTypes(desc);
        Set<String> assigned = new LinkedHashSet<>();
        int slot = 1; // local 0 is `this`
        String[] positional = POSITIONAL_CTOR_FIELDS.get(internal);
        boolean usePositional = positional != null && positional.length == args.length;
        for (int i = 0; i < args.length; i++) {
            Type arg = args[i];
            String argDesc = arg.getDescriptor();
            String fieldName = null;
            if (usePositional) {
                String name = positional[i];
                String declared = s.instanceFields.get(name);
                if (declared != null && declared.equals(argDesc) && !assigned.contains(name)) {
                    fieldName = name;
                }
            }
            if (fieldName == null) {
                for (Map.Entry<String, String> f : s.instanceFields.entrySet()) {
                    if (!assigned.contains(f.getKey()) && f.getValue().equals(argDesc)) {
                        fieldName = f.getKey();
                        break;
                    }
                }
            }
            if (fieldName != null) {
                mv.visitVarInsn(Opcodes.ALOAD, 0);
                mv.visitVarInsn(arg.getOpcode(Opcodes.ILOAD), slot);
                mv.visitFieldInsn(Opcodes.PUTFIELD, internal, fieldName, argDesc);
                assigned.add(fieldName);
            }
            slot += arg.getSize();
        }

        // Targeted shape fix: for the emote prop record _x$n, callers index into
        // .H[0] and .H[1] when submitting geometry. An empty int[0][] aborts the
        // mesh submission silently. Compute H from the just-populated mesh field
        // n.parts(): H[i] = new int[((rr$t) parts.get(i)).colors().length]. This
        // makes maybach/crypto_rock/diamond_pickaxe actually appear.
        if (internal.equals("com/larpclient/loader/features/q8/_x$n")
                && "Lcom/larpclient/rr$p;".equals(s.instanceFields.get("n"))
                && "[[I".equals(s.instanceFields.get("H"))
                && assigned.contains("n")) {
            int partsSlot = slot;
            int sizeSlot = slot + 1;
            int hSlot = slot + 2;
            int iSlot = slot + 3;

            // List parts = this.n.parts();
            mv.visitVarInsn(Opcodes.ALOAD, 0);
            mv.visitFieldInsn(Opcodes.GETFIELD, internal, "n", "Lcom/larpclient/rr$p;");
            mv.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "com/larpclient/rr$p", "parts", "()Ljava/util/List;", false);
            mv.visitVarInsn(Opcodes.ASTORE, partsSlot);

            // int size = parts.size();
            mv.visitVarInsn(Opcodes.ALOAD, partsSlot);
            mv.visitMethodInsn(Opcodes.INVOKEINTERFACE, "java/util/List", "size", "()I", true);
            mv.visitVarInsn(Opcodes.ISTORE, sizeSlot);

            // int[][] H = new int[size][];
            mv.visitVarInsn(Opcodes.ILOAD, sizeSlot);
            mv.visitTypeInsn(Opcodes.ANEWARRAY, "[I");
            mv.visitVarInsn(Opcodes.ASTORE, hSlot);

            // for (int i = 0; i < size; i++) H[i] = new int[((rr$t) parts.get(i)).colors().length];
            mv.visitInsn(Opcodes.ICONST_0);
            mv.visitVarInsn(Opcodes.ISTORE, iSlot);
            org.objectweb.asm.Label loopStart = new org.objectweb.asm.Label();
            org.objectweb.asm.Label loopEnd = new org.objectweb.asm.Label();
            mv.visitLabel(loopStart);
            mv.visitVarInsn(Opcodes.ILOAD, iSlot);
            mv.visitVarInsn(Opcodes.ILOAD, sizeSlot);
            mv.visitJumpInsn(Opcodes.IF_ICMPGE, loopEnd);

            mv.visitVarInsn(Opcodes.ALOAD, hSlot);
            mv.visitVarInsn(Opcodes.ILOAD, iSlot);
            mv.visitVarInsn(Opcodes.ALOAD, partsSlot);
            mv.visitVarInsn(Opcodes.ILOAD, iSlot);
            mv.visitMethodInsn(Opcodes.INVOKEINTERFACE, "java/util/List", "get", "(I)Ljava/lang/Object;", true);
            mv.visitTypeInsn(Opcodes.CHECKCAST, "com/larpclient/rr$t");
            mv.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "com/larpclient/rr$t", "colors", "()[I", false);
            mv.visitInsn(Opcodes.ARRAYLENGTH);
            mv.visitIntInsn(Opcodes.NEWARRAY, Opcodes.T_INT);
            mv.visitInsn(Opcodes.AASTORE);

            mv.visitIincInsn(iSlot, 1);
            mv.visitJumpInsn(Opcodes.GOTO, loopStart);
            mv.visitLabel(loopEnd);

            // this.H = H;
            mv.visitVarInsn(Opcodes.ALOAD, 0);
            mv.visitVarInsn(Opcodes.ALOAD, hSlot);
            mv.visitFieldInsn(Opcodes.PUTFIELD, internal, "H", "[[I");

            assigned.add("H");
        }

        // Fill any remaining unassigned field whose type has a safe empty default.
        // Reading .length / .size() on a stub's unpopulated array/collection field
        // would NPE; emit zero-length arrays and empty immutable collections so the
        // callers' downstream loops just do nothing instead of crashing. Leaves
        // reference-typed fields that have no safe empty value as null (same shape
        // the stub had before this pass).
        for (Map.Entry<String, String> f : s.instanceFields.entrySet()) {
            if (assigned.contains(f.getKey())) continue;
            if (!emitSafeDefaultForField(mv, internal, f.getKey(), f.getValue())) continue;
            assigned.add(f.getKey());
        }

        mv.visitInsn(Opcodes.RETURN);
        mv.visitMaxs(0, 0);
        mv.visitEnd();
    }

    private static boolean emitSafeDefaultForField(MethodVisitor mv, String owner, String fieldName, String fieldDesc) {
        // Arrays: zero-length of the given element dimensionality.
        if (fieldDesc.startsWith("[")) {
            mv.visitVarInsn(Opcodes.ALOAD, 0);
            Type at = Type.getType(fieldDesc);
            emitEmptyArray(mv, at);
            mv.visitFieldInsn(Opcodes.PUTFIELD, owner, fieldName, fieldDesc);
            return true;
        }
        // Standard immutable empty collections / Optional.
        switch (fieldDesc) {
            case "Ljava/util/List;", "Ljava/util/Collection;", "Ljava/lang/Iterable;" -> {
                mv.visitVarInsn(Opcodes.ALOAD, 0);
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/util/List", "of", "()Ljava/util/List;", true);
                mv.visitFieldInsn(Opcodes.PUTFIELD, owner, fieldName, fieldDesc);
                return true;
            }
            case "Ljava/util/Map;" -> {
                mv.visitVarInsn(Opcodes.ALOAD, 0);
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/util/Map", "of", "()Ljava/util/Map;", true);
                mv.visitFieldInsn(Opcodes.PUTFIELD, owner, fieldName, fieldDesc);
                return true;
            }
            case "Ljava/util/Set;" -> {
                mv.visitVarInsn(Opcodes.ALOAD, 0);
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/util/Set", "of", "()Ljava/util/Set;", true);
                mv.visitFieldInsn(Opcodes.PUTFIELD, owner, fieldName, fieldDesc);
                return true;
            }
            case "Ljava/util/Optional;" -> {
                mv.visitVarInsn(Opcodes.ALOAD, 0);
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/util/Optional", "empty", "()Ljava/util/Optional;", false);
                mv.visitFieldInsn(Opcodes.PUTFIELD, owner, fieldName, fieldDesc);
                return true;
            }
            case "Ljava/lang/String;" -> {
                mv.visitVarInsn(Opcodes.ALOAD, 0);
                mv.visitLdcInsn("");
                mv.visitFieldInsn(Opcodes.PUTFIELD, owner, fieldName, fieldDesc);
                return true;
            }
        }
        return false;
    }

    private static void emitMethod(ClassWriter cw, String sig, boolean isStatic) {
        int bar = sig.indexOf('|');
        String name = sig.substring(0, bar);
        String desc = sig.substring(bar + 1);
        int acc = Opcodes.ACC_PUBLIC | (isStatic ? Opcodes.ACC_STATIC : 0);
        MethodVisitor mv = cw.visitMethod(acc, name, desc, null, null);
        mv.visitCode();
        Type rt = Type.getReturnType(desc);
        switch (rt.getSort()) {
            case Type.VOID -> mv.visitInsn(Opcodes.RETURN);
            case Type.BOOLEAN, Type.CHAR, Type.BYTE, Type.SHORT, Type.INT -> {
                mv.visitInsn(Opcodes.ICONST_0);
                mv.visitInsn(Opcodes.IRETURN);
            }
            case Type.LONG -> {
                mv.visitInsn(Opcodes.LCONST_0);
                mv.visitInsn(Opcodes.LRETURN);
            }
            case Type.FLOAT -> {
                mv.visitInsn(Opcodes.FCONST_0);
                mv.visitInsn(Opcodes.FRETURN);
            }
            case Type.DOUBLE -> {
                mv.visitInsn(Opcodes.DCONST_0);
                mv.visitInsn(Opcodes.DRETURN);
            }
            case Type.OBJECT, Type.ARRAY -> {
                if (!emitSafeInstance(mv, rt, 0)) {
                    mv.visitInsn(Opcodes.ACONST_NULL);
                }
                mv.visitInsn(Opcodes.ARETURN);
            }
            default -> mv.visitInsn(Opcodes.RETURN);
        }
        mv.visitMaxs(0, 0);
        mv.visitEnd();
    }

    // Returns true after pushing an instance of t (or a safe surrogate) on the stack.
    // Returns false if it could not synthesize one; caller must emit aconst_null.
    private static boolean emitSafeInstance(MethodVisitor mv, Type t, int depth) {
        if (depth > 3) return false;
        if (t.getSort() == Type.ARRAY) {
            emitEmptyArray(mv, t);
            return true;
        }
        String name = t.getInternalName();
        // String, collections, Optional — no-arg or .of() accessors
        switch (name) {
            case "java/lang/String":
                mv.visitLdcInsn("");
                return true;
            case "java/util/List":
            case "java/util/Collection":
            case "java/lang/Iterable":
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/util/List", "of", "()Ljava/util/List;", true);
                return true;
            case "java/util/Map":
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/util/Map", "of", "()Ljava/util/Map;", true);
                return true;
            case "java/util/Set":
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/util/Set", "of", "()Ljava/util/Set;", true);
                return true;
            case "java/util/Optional":
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/util/Optional", "empty", "()Ljava/util/Optional;", false);
                return true;
            case "java/util/OptionalInt":
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/util/OptionalInt", "empty", "()Ljava/util/OptionalInt;", false);
                return true;
        }
        if (KNOWN_NOARG.contains(name)) {
            mv.visitTypeInsn(Opcodes.NEW, name);
            mv.visitInsn(Opcodes.DUP);
            mv.visitMethodInsn(Opcodes.INVOKESPECIAL, name, "<init>", "()V", false);
            return true;
        }
        // net.minecraft.world.phys.Vec3 — (DDD)V
        if (name.equals("net/minecraft/world/phys/Vec3")) {
            mv.visitTypeInsn(Opcodes.NEW, name);
            mv.visitInsn(Opcodes.DUP);
            mv.visitInsn(Opcodes.DCONST_0);
            mv.visitInsn(Opcodes.DCONST_0);
            mv.visitInsn(Opcodes.DCONST_0);
            mv.visitMethodInsn(Opcodes.INVOKESPECIAL, name, "<init>", "(DDD)V", false);
            return true;
        }
        if (name.equals("net/minecraft/core/BlockPos")) {
            mv.visitTypeInsn(Opcodes.NEW, name);
            mv.visitInsn(Opcodes.DUP);
            mv.visitInsn(Opcodes.ICONST_0);
            mv.visitInsn(Opcodes.ICONST_0);
            mv.visitInsn(Opcodes.ICONST_0);
            mv.visitMethodInsn(Opcodes.INVOKESPECIAL, name, "<init>", "(III)V", false);
            return true;
        }
        // Look up in staged classes (both bundled features and auto-stubs)
        if (stagedRef == null) return false;
        byte[] bytes = stagedRef.get(name + ".class");
        if (bytes == null) return false;
        ClassReader cr = new ClassReader(bytes);
        ClassNode cn = new ClassNode();
        cr.accept(cn, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        if ((cn.access & (Opcodes.ACC_INTERFACE | Opcodes.ACC_ABSTRACT | Opcodes.ACC_ENUM)) != 0) return false;
        // Pick the shortest public ctor whose arg types we can all default-construct.
        List<MethodNode> ctors = new ArrayList<>();
        for (MethodNode mn : cn.methods) {
            if (!mn.name.equals("<init>")) continue;
            if ((mn.access & Opcodes.ACC_PUBLIC) == 0) continue;
            ctors.add(mn);
        }
        ctors.sort(Comparator.comparingInt(a -> Type.getArgumentTypes(a.desc).length));
        for (MethodNode ctor : ctors) {
            Type[] args = Type.getArgumentTypes(ctor.desc);
            boolean ok = true;
            for (Type a : args) {
                if (!canConstruct(a, depth + 1)) { ok = false; break; }
            }
            if (!ok) continue;
            mv.visitTypeInsn(Opcodes.NEW, name);
            mv.visitInsn(Opcodes.DUP);
            for (Type a : args) {
                emitDefault(mv, a, depth + 1);
            }
            mv.visitMethodInsn(Opcodes.INVOKESPECIAL, name, "<init>", ctor.desc, false);
            return true;
        }
        return false;
    }

    private static boolean canConstruct(Type t, int depth) {
        if (depth > 3) return false;
        int sort = t.getSort();
        if (sort != Type.OBJECT && sort != Type.ARRAY) return true;
        if (sort == Type.ARRAY) return true;
        String name = t.getInternalName();
        if (name.equals("java/lang/String")
                || name.equals("java/util/List") || name.equals("java/util/Collection")
                || name.equals("java/lang/Iterable") || name.equals("java/util/Map")
                || name.equals("java/util/Set") || name.equals("java/util/Optional")
                || name.equals("java/util/OptionalInt")
                || name.equals("net/minecraft/world/phys/Vec3")
                || name.equals("net/minecraft/core/BlockPos")
                || KNOWN_NOARG.contains(name)) return true;
        if (stagedRef == null) return false;
        byte[] bytes = stagedRef.get(name + ".class");
        if (bytes == null) return false;
        ClassReader cr = new ClassReader(bytes);
        ClassNode cn = new ClassNode();
        cr.accept(cn, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        if ((cn.access & (Opcodes.ACC_INTERFACE | Opcodes.ACC_ABSTRACT | Opcodes.ACC_ENUM)) != 0) return false;
        for (MethodNode mn : cn.methods) {
            if (!mn.name.equals("<init>")) continue;
            if ((mn.access & Opcodes.ACC_PUBLIC) == 0) continue;
            Type[] args = Type.getArgumentTypes(mn.desc);
            boolean ok = true;
            for (Type a : args) {
                if (!canConstruct(a, depth + 1)) { ok = false; break; }
            }
            if (ok) return true;
        }
        return false;
    }

    private static void emitDefault(MethodVisitor mv, Type t, int depth) {
        switch (t.getSort()) {
            case Type.BOOLEAN, Type.CHAR, Type.BYTE, Type.SHORT, Type.INT -> mv.visitInsn(Opcodes.ICONST_0);
            case Type.LONG -> mv.visitInsn(Opcodes.LCONST_0);
            case Type.FLOAT -> mv.visitInsn(Opcodes.FCONST_0);
            case Type.DOUBLE -> mv.visitInsn(Opcodes.DCONST_0);
            case Type.ARRAY -> emitEmptyArray(mv, t);
            case Type.OBJECT -> {
                if (!emitSafeInstance(mv, t, depth)) mv.visitInsn(Opcodes.ACONST_NULL);
            }
            default -> mv.visitInsn(Opcodes.ACONST_NULL);
        }
    }

    private static void emitEmptyArray(MethodVisitor mv, Type t) {
        mv.visitInsn(Opcodes.ICONST_0);
        if (t.getDimensions() == 1) {
            Type el = t.getElementType();
            switch (el.getSort()) {
                case Type.BOOLEAN -> mv.visitIntInsn(Opcodes.NEWARRAY, Opcodes.T_BOOLEAN);
                case Type.CHAR    -> mv.visitIntInsn(Opcodes.NEWARRAY, Opcodes.T_CHAR);
                case Type.BYTE    -> mv.visitIntInsn(Opcodes.NEWARRAY, Opcodes.T_BYTE);
                case Type.SHORT   -> mv.visitIntInsn(Opcodes.NEWARRAY, Opcodes.T_SHORT);
                case Type.INT     -> mv.visitIntInsn(Opcodes.NEWARRAY, Opcodes.T_INT);
                case Type.LONG    -> mv.visitIntInsn(Opcodes.NEWARRAY, Opcodes.T_LONG);
                case Type.FLOAT   -> mv.visitIntInsn(Opcodes.NEWARRAY, Opcodes.T_FLOAT);
                case Type.DOUBLE  -> mv.visitIntInsn(Opcodes.NEWARRAY, Opcodes.T_DOUBLE);
                default           -> mv.visitTypeInsn(Opcodes.ANEWARRAY, el.getInternalName());
            }
        } else {
            mv.visitMultiANewArrayInsn(t.getDescriptor(), 1);
        }
    }
}
