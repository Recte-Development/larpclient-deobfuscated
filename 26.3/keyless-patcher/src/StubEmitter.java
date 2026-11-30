import com.larpclient.keyless.Stubs;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

// Hand-maintained stubs for known gaps whose shape we want to pin.
// Runs before AutoStubEmitter; auto pass skips anything already staged.
final class StubEmitter {

    private StubEmitter() {}

    static List<String> emitStubs(Map<String, byte[]> staged) {
        List<String> topLevelFqns = new ArrayList<>();
        for (Map.Entry<String, Supplier<byte[]>> e : TABLE.entrySet()) {
            String rel = e.getKey() + ".class";
            if (staged.containsKey(rel)) continue;
            staged.put(rel, e.getValue().get());
            String leaf = rel.substring(rel.lastIndexOf('/') + 1);
            if (!leaf.contains("$")) {
                topLevelFqns.add(e.getKey().replace('/', '.'));
            }
        }
        return topLevelFqns;
    }

    private static final Map<String, Supplier<byte[]>> TABLE = new LinkedHashMap<>();
    static {
        TABLE.put("com/larpclient/loader/features/q8/bi$f", StubEmitter::q8_bi_f);
        TABLE.put("com/larpclient/loader/features/q8/bi$k", StubEmitter::q8_bi_k);
        TABLE.put("com/larpclient/loader/features/q8/__", StubEmitter::q8_underscore);
        TABLE.put("com/larpclient/loader/features/q8/__$p", StubEmitter::q8_underscore_p);
        TABLE.put("com/larpclient/loader/features/q8/o", StubEmitter::q8_o);
        TABLE.put("com/larpclient/loader/features/q8/mq", StubEmitter::q8_mq);
        TABLE.put("com/larpclient/loader/features/q8/jo$h", StubEmitter::q8_jo_h);
        TABLE.put("com/larpclient/loader/features/q8/jb$u", StubEmitter::q8_jb_u);
        TABLE.put("com/larpclient/loader/features/q8/ma$v", StubEmitter::q8_ma_v);
        TABLE.put("com/larpclient/loader/features/q8/m9$e", StubEmitter::q8_m9_e);
        TABLE.put("com/larpclient/loader/features/q8/j5$k", StubEmitter::q8_j5_k);
        TABLE.put("com/larpclient/loader/features/q8/_i", StubEmitter::q8_i);
        TABLE.put("com/larpclient/loader/features/q0/y", StubEmitter::q0_y);
        TABLE.put("com/larpclient/loader/features/q0/t", StubEmitter::q0_t);
        TABLE.put("com/larpclient/loader/features/q0/a$c", StubEmitter::q0_a_c);
        TABLE.put("com/larpclient/loader/features/q0/s$i", StubEmitter::q0_s_i);
        TABLE.put("com/larpclient/loader/features/q0/w$s", StubEmitter::q0_w_s);
        TABLE.put("com/larpclient/loader/features/q0/w$j", StubEmitter::q0_w_j);
        TABLE.put("com/larpclient/loader/features/q0/w$v", StubEmitter::q0_w_v);
        TABLE.put("com/larpclient/loader/features/q0/w$q", StubEmitter::q0_w_q);
        TABLE.put("com/larpclient/loader/features/q0/m$b", StubEmitter::q0_m_b);
        TABLE.put("com/larpclient/loader/features/q0/a$b", StubEmitter::q0_a_b);
        TABLE.put("com/larpclient/loader/features/q0/a$v", StubEmitter::q0_a_v);
        TABLE.put("com/larpclient/loader/features/q0/f", StubEmitter::q0_f);
        TABLE.put("com/larpclient/loader/features/q0/z", StubEmitter::q0_z);
        TABLE.put("com/larpclient/loader/features/q0/p$q", StubEmitter::q0_p_q);
        TABLE.put("com/larpclient/loader/features/q0/z4$z", StubEmitter::q0_z4_z);
        TABLE.put("com/larpclient/loader/features/q3/ix$j", StubEmitter::q3_ix_j);
        TABLE.put("com/larpclient/loader/features/q3/i7$o", StubEmitter::q3_i7_o);
        TABLE.put("com/larpclient/loader/features/q3/j", StubEmitter::q3_j);
        TABLE.put("com/larpclient/loader/features/q3/t$j", StubEmitter::q3_t_j);
        TABLE.put("com/larpclient/loader/features/q3/ra$d", StubEmitter::q3_ra_d);
        TABLE.put("com/larpclient/loader/features/q2/bw$h$q", StubEmitter::q2_bw_h_q);
    }

    private static ClassWriter newWriter() {
        return new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
    }

    private static ClassWriter openClass(String internal, String outer, String simple) {
        ClassWriter cw = newWriter();
        cw.visit(Opcodes.V21, Opcodes.ACC_PUBLIC | Opcodes.ACC_SUPER, internal, null,
                "java/lang/Object", null);
        if (outer != null) {
            cw.visitInnerClass(internal, outer, simple,
                    Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC);
        }
        return cw;
    }

    private static void publicFields(ClassWriter cw, String[][] fields) {
        for (String[] f : fields) {
            cw.visitField(Opcodes.ACC_PUBLIC, f[0], f[1], null, null).visitEnd();
        }
    }

    private static void privateFinalFields(ClassWriter cw, String[][] fields) {
        for (String[] f : fields) {
            cw.visitField(Opcodes.ACC_PRIVATE | Opcodes.ACC_FINAL, f[0], f[1], null, null).visitEnd();
        }
    }

    private static byte[] q8_bi_f() {
        String in = "com/larpclient/loader/features/q8/bi$f";
        ClassWriter cw = openClass(in, "com/larpclient/loader/features/q8/bi", "f");
        // Order matches ctor arg order so Stubs.stashingCtor's first-unused-matching
        // walk pairs arg_N with the right field. Cone ctor desc is
        // (Z Vec3 ERS D D D I I Z D) = (kippah, base, model, radius, height, offset,
        // top, rim, outline, lit). Longer ctors (ctor 2-4) add accessory/horns/fire/
        // dominus/textured/headband/tails in unique descriptors.
        String[][] fields = {
                {"kippah", "Z"},
                {"outline", "Z"},
                {"dominus", "Z"},
                {"base", "Lnet/minecraft/world/phys/Vec3;"},
                {"model", "Lnet/minecraft/client/renderer/entity/state/EntityRenderState;"},
                {"radius", "D"},
                {"height", "D"},
                {"offset", "D"},
                {"lit", "D"},
                {"top", "I"},
                {"rim", "I"},
                {"accessory", "Lcom/larpclient/loader/u0$w;"},
                {"fire", "Lcom/larpclient/loader/features/q8/jw;"},
                {"headband", "Lcom/larpclient/loader/u0$j;"},
                {"horns", "Lcom/larpclient/module/wm$a;"},
                {"tails", "Lcom/larpclient/loader/features/q8/bu;"},
                {"textured", "Lcom/larpclient/loader/features/q8/f;"}};
        publicFields(cw, fields);
        String[] descs = {
                "(ZLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;DDDIIZD)V",
                "(ZLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;DDDIIZLcom/larpclient/loader/u0$w;Lcom/larpclient/module/wm$a;Lcom/larpclient/loader/features/q8/jw;ZD)V",
                "(ZLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;DDDIIZLcom/larpclient/loader/u0$w;Lcom/larpclient/module/wm$a;Lcom/larpclient/loader/features/q8/jw;ZDLcom/larpclient/loader/features/q8/f;)V",
                "(ZLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;DDDIIZLcom/larpclient/loader/u0$w;Lcom/larpclient/module/wm$a;Lcom/larpclient/loader/features/q8/jw;ZDLcom/larpclient/loader/features/q8/f;Lcom/larpclient/loader/u0$j;Lcom/larpclient/loader/features/q8/bu;)V"};
        for (String d : descs) Stubs.stashingCtor(cw, in, d, fields);
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q8_bi_k() {
        String in = "com/larpclient/loader/features/q8/bi$k";
        ClassWriter cw = openClass(in, "com/larpclient/loader/features/q8/bi", "k");
        String[][] fields = {
                {"head", "Lorg/joml/Matrix4f;"},
                {"opacity", "D"},
                {"scale", "D"}};
        publicFields(cw, fields);
        Stubs.stashingCtor(cw, in, "(Lorg/joml/Matrix4f;DD)V", fields);
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q8_underscore() {
        String in = "com/larpclient/loader/features/q8/__";
        ClassWriter cw = openClass(in, null, null);
        String[][] fields = {
                {"W", "Lcom/larpclient/loader/features/q8/__$p;"},
                {"j", "[[D"},
                {"q", "Lnet/minecraft/world/phys/Vec3;"},
                {"s", "D"},
                {"v", "D"}};
        publicFields(cw, fields);
        Stubs.stashingCtor(cw, in,
                "(Lcom/larpclient/loader/features/q8/__$p;Lnet/minecraft/world/phys/Vec3;DDJZ)V", fields);
        Stubs.method(cw, "F", "(IZ)D", "dconst_0");
        Stubs.method(cw, "I", "(D)D", "dconst_0");
        Stubs.method(cw, "X", "(D)Z", "iconst_0");
        Stubs.method(cw, "l", "()Lcom/larpclient/loader/features/q8/by;", "aconst_null");
        Stubs.method(cw, "u",
                "(IDDLcom/larpclient/loader/features/q8/jg$b;)Lcom/larpclient/loader/features/q8/__$h;",
                "aconst_null");
        Stubs.method(cw, "v", "(DLcom/larpclient/ha$s;)V", "vreturn");
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q8_underscore_p() {
        return Stubs.enumClass("com/larpclient/loader/features/q8/__$p",
                "com/larpclient/loader/features/q8/__", "p",
                new String[]{"E", "H", "R", "W", "c", "i", "j", "l", "n"});
    }

    private static byte[] q8_o() {
        String in = "com/larpclient/loader/features/q8/o";
        ClassWriter cw = openClass(in, null, null);
        Stubs.defaultCtor(cw);
        Stubs.method(cw, "base",
                "(IILcom/larpclient/loader/features/q8/bt;)Lcom/larpclient/loader/features/q8/o;",
                "aload_this");
        Stubs.method(cw, "chatLine",
                "(Ljava/lang/String;IIID)Lnet/minecraft/network/chat/MutableComponent;",
                "aconst_null");
        Stubs.method(cw, "chunk",
                "(Ljava/lang/String;Ljava/lang/String;II)Lcom/larpclient/loader/features/q8/o;",
                "aload_this");
        Stubs.method(cw, "spawners",
                "(IILcom/larpclient/loader/features/q8/mj$g;)Lcom/larpclient/loader/features/q8/o;",
                "aload_this");
        Stubs.method(cw, "summary", "(D)Ljava/lang/String;", "aconst_null");
        Stubs.method(cw, "x", "()I", "iconst_0");
        Stubs.method(cw, "z", "()I", "iconst_0");
        Stubs.method(cw, "zone", "(III)Lcom/larpclient/loader/features/q8/o;", "aload_this");
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q8_mq() {
        String in = "com/larpclient/loader/features/q8/mq";
        ClassWriter cw = openClass(in, null, null);
        String[][] fields = {
                {"B", "Lcom/larpclient/loader/features/q8/mq$s;"},
                {"K", "Z"},
                {"L", "Lcom/larpclient/loader/features/q8/mq$v;"},
                {"Q", "D"}, {"S", "D"}, {"T", "D"}, {"V", "D"}, {"Y", "I"},
                {"f", "Z"}, {"g", "Z"}, {"j", "I"},
                {"m", "Lcom/larpclient/loader/features/q8/mq$p;"},
                {"n", "Lcom/larpclient/loader/features/q8/mq$j;"},
                {"p", "D"}, {"y", "D"}};
        publicFields(cw, fields);
        Stubs.defaultCtor(cw);
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q8_jo_h() {
        return Stubs.enumClass("com/larpclient/loader/features/q8/jo$h",
                "com/larpclient/loader/features/q8/jo", "h",
                new String[]{"L", "P", "R", "d", "x"});
    }

    private static byte[] q8_jb_u() {
        String in = "com/larpclient/loader/features/q8/jb$u";
        ClassWriter cw = openClass(in, "com/larpclient/loader/features/q8/jb", "u");
        String[][] fields = {
                {"members", "Ljava/util/Set;"},
                {"x", "D"},
                {"z", "D"}};
        privateFinalFields(cw, fields);
        Stubs.stashingCtor(cw, in, "(Ljava/util/Set;DD)V", fields);
        Stubs.accessor(cw, in, "members", "()Ljava/util/Set;", "members", "Ljava/util/Set;");
        Stubs.accessor(cw, in, "x", "()D", "x", "D");
        Stubs.accessor(cw, in, "z", "()D", "z", "D");
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q8_ma_v() {
        String in = "com/larpclient/loader/features/q8/ma$v";
        ClassWriter cw = openClass(in, "com/larpclient/loader/features/q8/ma", "v");
        String[][] fields = {
                {"A", "J"}, {"L", "J"}, {"P", "J"},
                {"R", "D"}, {"S", "F"}, {"W", "F"}, {"Y", "F"},
                {"b", "Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;"},
                {"d", "D"}, {"f", "D"}, {"n", "D"},
                {"s", "Z"}, {"v", "Z"}};
        publicFields(cw, fields);
        Stubs.stashingCtor(cw, in,
                "(Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;JZ)V", fields);
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q8_m9_e() {
        ClassWriter cw = newWriter();
        Stubs.enumClassWithFields(cw,
                "com/larpclient/loader/features/q8/m9$e",
                "com/larpclient/loader/features/q8/m9", "e",
                new String[]{"N", "S", "T", "j", "k", "v"},
                new String[][]{{"y", "D"}});
        return cw.toByteArray();
    }

    // _i.U(bool, D, D, D, D, D, D) generates the paper-bill fan vertex data that
    // j5.t hands to j5.n. Auto-stubbed it was an empty float[0], producing zero
    // vertices. Delegate to KeylessCashFan.vertices which synthesizes 7 billboards
    // per hand.
    private static byte[] q8_i() {
        String in = "com/larpclient/loader/features/q8/_i";
        ClassWriter cw = openClass(in, null, null);

        org.objectweb.asm.MethodVisitor ctor = cw.visitMethod(Opcodes.ACC_PUBLIC, "<init>",
                "()V", null, null);
        ctor.visitCode();
        ctor.visitVarInsn(Opcodes.ALOAD, 0);
        ctor.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
        ctor.visitInsn(Opcodes.RETURN);
        ctor.visitMaxs(0, 0);
        ctor.visitEnd();

        // public static float[] U(boolean, double, double, double, double, double, double)
        // delegate: return KeylessCashFan.vertices(arg0, arg1, arg3, arg5, arg7, arg9, arg11)
        // (doubles take 2 slots each; boolean takes 1)
        org.objectweb.asm.MethodVisitor mv = cw.visitMethod(
                Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC, "U", "(ZDDDDDD)[F", null, null);
        mv.visitCode();
        mv.visitVarInsn(Opcodes.ILOAD, 0);   // boolean rightHand
        mv.visitVarInsn(Opcodes.DLOAD, 1);
        mv.visitVarInsn(Opcodes.DLOAD, 3);
        mv.visitVarInsn(Opcodes.DLOAD, 5);
        mv.visitVarInsn(Opcodes.DLOAD, 7);
        mv.visitVarInsn(Opcodes.DLOAD, 9);
        mv.visitVarInsn(Opcodes.DLOAD, 11);
        mv.visitMethodInsn(Opcodes.INVOKESTATIC,
                "com/larpclient/keyless/KeylessCashFan", "vertices",
                "(ZDDDDDD)[F", false);
        mv.visitInsn(Opcodes.ARETURN);
        mv.visitMaxs(0, 0);
        mv.visitEnd();

        cw.visitEnd();
        return cw.toByteArray();
    }

    // Money Spread emote's cash fan RenderType. j5.M() stitches the raw
    // textures/particles/cash.png into a 264x64 dynamic texture and registers it
    // with the TextureManager under identifier j5.J. j5.t does
    //   `getstatic j5$k.v` -> SubmitNodeCollection.submitCustomGeometry
    // and the RenderType v must bind Sampler0 to j5.J (not j5.h, which is the raw
    // source). Without a <clinit> v stayed null and the call NPEd on isOutline().
    // Binding Sampler0 to the raw file path technically fixes the NPE but the UVs
    // the vertex writer emits address the shuffled 264x64 atlas, so bills show
    // nothing. Pull j5.J reflectively at clinit time — j5's own clinit has run by
    // the first access to j5$k.v, so j5.J is populated. If reflection fails (not
    // loaded, field renamed), fall back to the raw path so at least there's
    // SOMETHING bound and the NPE still can't fire.
    private static byte[] q8_j5_k() {
        String in = "com/larpclient/loader/features/q8/j5$k";
        String outer = "com/larpclient/loader/features/q8/j5";
        String renderType = "net/minecraft/client/renderer/rendertype/RenderType";
        String renderSetup = "net/minecraft/client/renderer/rendertype/RenderSetup";
        String builder = "net/minecraft/client/renderer/rendertype/RenderSetup$RenderSetupBuilder";
        String pipeline = "com/mojang/renderpearl/api/pipeline/RenderPipeline";
        String pipelines = "net/minecraft/client/renderer/RenderPipelines";
        String identifier = "net/minecraft/resources/Identifier";

        ClassWriter cw = openClass(in, outer, "k");
        cw.visitField(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC, "v", "L" + renderType + ";",
                null, null).visitEnd();

        org.objectweb.asm.MethodVisitor ctor = cw.visitMethod(Opcodes.ACC_PUBLIC, "<init>",
                "()V", null, null);
        ctor.visitCode();
        ctor.visitVarInsn(Opcodes.ALOAD, 0);
        ctor.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
        ctor.visitInsn(Opcodes.RETURN);
        ctor.visitMaxs(0, 0);
        ctor.visitEnd();

        org.objectweb.asm.MethodVisitor cl = cw.visitMethod(Opcodes.ACC_STATIC, "<clinit>",
                "()V", null, null);
        cl.visitCode();
        org.objectweb.asm.Label outerTryStart = new org.objectweb.asm.Label();
        org.objectweb.asm.Label outerTryEnd = new org.objectweb.asm.Label();
        org.objectweb.asm.Label outerHandler = new org.objectweb.asm.Label();
        org.objectweb.asm.Label done = new org.objectweb.asm.Label();
        org.objectweb.asm.Label reflectionTryStart = new org.objectweb.asm.Label();
        org.objectweb.asm.Label reflectionTryEnd = new org.objectweb.asm.Label();
        org.objectweb.asm.Label reflectionHandler = new org.objectweb.asm.Label();
        org.objectweb.asm.Label haveId = new org.objectweb.asm.Label();
        org.objectweb.asm.Label afterId = new org.objectweb.asm.Label();
        cl.visitTryCatchBlock(outerTryStart, outerTryEnd, outerHandler, "java/lang/Throwable");
        cl.visitTryCatchBlock(reflectionTryStart, reflectionTryEnd, reflectionHandler,
                "java/lang/Throwable");

        cl.visitLabel(outerTryStart);

        // local 0: Identifier id. Try reflective j5.J first; on Throwable, fall back to
        // the raw resource path.
        cl.visitInsn(Opcodes.ACONST_NULL);
        cl.visitVarInsn(Opcodes.ASTORE, 0);

        cl.visitLabel(reflectionTryStart);
        cl.visitLdcInsn("com.larpclient.loader.features.q8.j5");
        cl.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Class", "forName",
                "(Ljava/lang/String;)Ljava/lang/Class;", false);
        cl.visitLdcInsn("J");
        cl.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/Class", "getDeclaredField",
                "(Ljava/lang/String;)Ljava/lang/reflect/Field;", false);
        cl.visitInsn(Opcodes.DUP);
        cl.visitInsn(Opcodes.ICONST_1);
        cl.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/reflect/AccessibleObject",
                "setAccessible", "(Z)V", false);
        cl.visitInsn(Opcodes.ACONST_NULL);
        cl.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/reflect/Field", "get",
                "(Ljava/lang/Object;)Ljava/lang/Object;", false);
        cl.visitTypeInsn(Opcodes.CHECKCAST, identifier);
        cl.visitVarInsn(Opcodes.ASTORE, 0);
        cl.visitLabel(reflectionTryEnd);
        cl.visitJumpInsn(Opcodes.GOTO, afterId);

        cl.visitLabel(reflectionHandler);
        cl.visitInsn(Opcodes.POP);
        cl.visitLabel(afterId);

        // If id is still null, build a fallback.
        cl.visitVarInsn(Opcodes.ALOAD, 0);
        cl.visitJumpInsn(Opcodes.IFNONNULL, haveId);
        cl.visitLdcInsn("larp-client");
        cl.visitLdcInsn("textures/particles/cash.png");
        cl.visitMethodInsn(Opcodes.INVOKESTATIC, identifier, "fromNamespaceAndPath",
                "(Ljava/lang/String;Ljava/lang/String;)L" + identifier + ";", false);
        cl.visitVarInsn(Opcodes.ASTORE, 0);
        cl.visitLabel(haveId);

        // v = RenderType.create("larp_cash_fan",
        //         RenderSetup.builder(ENTITY_TRANSLUCENT_CULL)
        //             .withTexture("Sampler0", id)
        //             .useLightmap().useOverlay().createRenderSetup())
        cl.visitLdcInsn("larp_cash_fan");
        cl.visitFieldInsn(Opcodes.GETSTATIC, pipelines, "ENTITY_TRANSLUCENT_CULL",
                "L" + pipeline + ";");
        cl.visitMethodInsn(Opcodes.INVOKESTATIC, renderSetup, "builder",
                "(L" + pipeline + ";)L" + builder + ";", false);
        cl.visitLdcInsn("Sampler0");
        cl.visitVarInsn(Opcodes.ALOAD, 0);
        cl.visitMethodInsn(Opcodes.INVOKEVIRTUAL, builder, "withTexture",
                "(Ljava/lang/String;L" + identifier + ";)L" + builder + ";", false);
        cl.visitMethodInsn(Opcodes.INVOKEVIRTUAL, builder, "useLightmap",
                "()L" + builder + ";", false);
        cl.visitMethodInsn(Opcodes.INVOKEVIRTUAL, builder, "useOverlay",
                "()L" + builder + ";", false);
        cl.visitMethodInsn(Opcodes.INVOKEVIRTUAL, builder, "createRenderSetup",
                "()L" + renderSetup + ";", false);
        cl.visitMethodInsn(Opcodes.INVOKESTATIC, renderType, "create",
                "(Ljava/lang/String;L" + renderSetup + ";)L" + renderType + ";", false);
        cl.visitFieldInsn(Opcodes.PUTSTATIC, in, "v", "L" + renderType + ";");
        cl.visitLabel(outerTryEnd);
        cl.visitJumpInsn(Opcodes.GOTO, done);

        cl.visitLabel(outerHandler);
        cl.visitInsn(Opcodes.POP);
        cl.visitLabel(done);
        cl.visitInsn(Opcodes.RETURN);
        cl.visitMaxs(0, 0);
        cl.visitEnd();

        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q0_y() {
        String in = "com/larpclient/loader/features/q0/y";
        ClassWriter cw = openClass(in, null, null);
        Stubs.stashingCtor(cw, in, "(Ljava/util/function/ToIntFunction;Z)V", new String[0][]);
        Stubs.method(cw, "D", "()Lnet/minecraft/client/gui/screens/Screen;", "aconst_null");
        Stubs.method(cw, "K", "(Lnet/minecraft/core/BlockPos;)Lcom/larpclient/loader/features/q0/y;",
                "aload_this");
        Stubs.method(cw, "Q", "(Ljava/util/Set;)Lcom/larpclient/loader/features/q0/y;", "aload_this");
        Stubs.method(cw, "S", "(Lnet/minecraft/world/entity/player/Player;I)Z", "iconst_0");
        Stubs.method(cw, "c", "(IIIIII)Lcom/larpclient/loader/features/q0/y;", "aload_this");
        Stubs.method(cw, "floor", "(III)Z", "iconst_0");
        Stubs.method(cw, "l", "(Lnet/minecraft/client/multiplayer/ClientLevel;II)I", "iconst_0");
        Stubs.method(cw, "loaded", "(III)Z", "iconst_0");
        Stubs.method(cw, "open", "(III)Z", "iconst_0");
        Stubs.method(cw, "penalty", "(III)D", "dconst_0");
        Stubs.method(cw, "z", "(DDDD)Lcom/larpclient/loader/features/q0/y;", "aload_this");
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q0_t() {
        String in = "com/larpclient/loader/features/q0/t";
        ClassWriter cw = openClass(in, null, null);
        Stubs.defaultCtor(cw);
        String[][] mm = {
                {"F", "(Ljava/lang/String;)Ljava/lang/String;", "aconst_null"},
                {"I", "(Ljava/lang/String;Lcom/larpclient/loader/features/q0/t$k;)J", "lconst_0"},
                {"K", "(Ljava/lang/String;Ljava/lang/String;)Lcom/larpclient/loader/features/q0/t$a;", "aconst_null"},
                {"M", "(Ljava/lang/String;)Z", "iconst_0"},
                {"T", "(J)Ljava/lang/String;", "aconst_null"},
                {"T$1", "(Ljava/lang/String;)J", "lconst_0"},
                {"T$2", "(Ljava/lang/String;)Z", "iconst_0"},
                {"V", "(Lcom/larpclient/loader/features/q0/t$k;)Ljava/lang/String;", "aconst_null"},
                {"V$1", "(Ljava/lang/String;)J", "lconst_0"},
                {"W", "(Ljava/lang/String;)Ljava/lang/String;", "aconst_null"},
                {"Z", "(Ljava/lang/String;)Z", "iconst_0"},
                {"c", "(Ljava/lang/String;Ljava/lang/String;)Lcom/larpclient/loader/features/q0/t$s;", "aconst_null"},
                {"i", "(Ljava/lang/String;)Lcom/larpclient/loader/features/q0/t$x;", "aconst_null"},
                {"m", "(Ljava/lang/String;)I", "iconst_0"},
                {"p", "(JIJ)Z", "iconst_0"},
                {"r", "(Ljava/util/List;)J", "lconst_0"}};
        for (String[] m : mm) {
            Stubs.method(cw, m[0].replaceFirst("\\$\\d+$", ""), m[1], m[2]);
        }
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q0_a_c() {
        String in = "com/larpclient/loader/features/q0/a$c";
        ClassWriter cw = openClass(in, "com/larpclient/loader/features/q0/a", "c");
        String[][] fields = {
                {"B", "[J"}, {"D", "[Ljava/lang/String;"},
                {"I", "Ljava/util/Map;"}, {"L", "I"},
                {"N", "Lcom/larpclient/pl$f;"}, {"O", "Z"},
                {"Q", "[Lnet/minecraft/world/level/block/state/BlockState;"},
                {"R", "Lcom/larpclient/pl;"},
                {"S", "I"}, {"T", "I"}, {"W", "I"}, {"X", "[I"}, {"Y", "I"},
                {"d", "[I"}, {"e", "Ljava/util/PriorityQueue;"}, {"f", "[I"},
                {"h", "[B"}, {"k", "[I"}, {"m", "[I"}, {"o", "Ljava/lang/Object;"},
                {"q", "I"}, {"v", "[I"}, {"y", "I"}, {"z", "I"}};
        publicFields(cw, fields);
        Stubs.stashingCtor(cw, in, "(Lcom/larpclient/pl;Lcom/larpclient/pl$f;)V", fields);
        Stubs.method(cw, "C", "(III)I", "iconst_0");
        Stubs.method(cw, "N", "(I)Z", "iconst_0");
        Stubs.method(cw, "V", "(I)Lcom/larpclient/loader/features/q0/f$b;", "aconst_null");
        Stubs.method(cw, "V", "(III)Z", "iconst_0");
        Stubs.method(cw, "Z", "(III)I", "iconst_0");
        Stubs.method(cw, "f", "()Lcom/larpclient/loader/features/q0/q$m;", "aconst_null");
        Stubs.method(cw, "q", "(Lcom/larpclient/loader/features/q0/f$b;)I", "iconst_0");
        Stubs.method(cw, "t", "(I)Lnet/minecraft/world/level/block/state/BlockState;", "aconst_null");
        Stubs.method(cw, "u", "(I)Lnet/minecraft/core/BlockPos;", "aconst_null");
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q0_s_i() {
        return Stubs.enumClass("com/larpclient/loader/features/q0/s$i",
                "com/larpclient/loader/features/q0/s", "i",
                new String[]{"A", "i", "k", "v", "x"});
    }

    private static byte[] q0_w_s() {
        String in = "com/larpclient/loader/features/q0/w$s";
        ClassWriter cw = openClass(in, "com/larpclient/loader/features/q0/w", "s");
        Stubs.stashingCtor(cw, in,
                "(IIILcom/larpclient/loader/features/q0/w$q;Ljava/util/List;)V", new String[0][]);
        Stubs.method(cw, "digging", "()Z", "iconst_0");
        Stubs.method(cw, "digs", "()Ljava/util/List;", "emptyList");
        Stubs.method(cw, "move", "()Lcom/larpclient/loader/features/q0/w$q;", "aconst_null");
        Stubs.method(cw, "x", "()I", "iconst_0");
        Stubs.method(cw, "y", "()I", "iconst_0");
        Stubs.method(cw, "z", "()I", "iconst_0");
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q0_w_j() {
        String in = "com/larpclient/loader/features/q0/w$j";
        ClassWriter cw = openClass(in, "com/larpclient/loader/features/q0/w", "j");
        Stubs.stashingCtor(cw, in, "(IZIZD)V", new String[0][]);
        Stubs.method(cw, "digging", "(I)Lcom/larpclient/loader/features/q0/w$j;", "aload_this");
        Stubs.method(cw, "maxNodes", "()I", "iconst_0");
        Stubs.method(cw, "partial", "()Z", "iconst_0");
        Stubs.method(cw, "walking", "(I)Lcom/larpclient/loader/features/q0/w$j;", "aload_this");
        Stubs.method(cw, "withPartial", "(Z)Lcom/larpclient/loader/features/q0/w$j;", "aload_this");
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q0_w_v() {
        String in = "com/larpclient/loader/features/q0/w$v";
        ClassWriter cw = openClass(in, "com/larpclient/loader/features/q0/w", "v");
        Stubs.stashingCtor(cw, in, "(Ljava/util/List;ZID)V", new String[0][]);
        Stubs.method(cw, "complete", "()Z", "iconst_0");
        Stubs.method(cw, "digs", "()I", "iconst_0");
        Stubs.method(cw, "explored", "()I", "iconst_0");
        Stubs.method(cw, "found", "()Z", "iconst_0");
        Stubs.method(cw, "steps", "()Ljava/util/List;", "emptyList");
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q0_w_q() {
        return Stubs.enumClass("com/larpclient/loader/features/q0/w$q",
                "com/larpclient/loader/features/q0/w", "q",
                new String[]{"W", "Z", "l", "p", "u"});
    }

    private static byte[] q0_m_b() {
        return Stubs.enumClass("com/larpclient/loader/features/q0/m$b",
                "com/larpclient/loader/features/q0/m", "b",
                new String[]{"J", "Q", "d", "u", "z"});
    }

    private static byte[] q0_a_b() {
        return Stubs.enumClass("com/larpclient/loader/features/q0/a$b",
                "com/larpclient/loader/features/q0/a", "b",
                new String[]{"E", "H", "M", "Q", "Z", "l", "q"});
    }

    private static byte[] q0_a_v() {
        return Stubs.enumClass("com/larpclient/loader/features/q0/a$v",
                "com/larpclient/loader/features/q0/a", "v",
                new String[]{"R", "U", "f", "m", "q"});
    }

    private static byte[] q0_f() {
        String in = "com/larpclient/loader/features/q0/f";
        ClassWriter cw = openClass(in, null, null);
        Stubs.defaultCtor(cw);
        String[][] mm = {
                {"A", "(Lnet/minecraft/world/level/block/state/BlockState;)Z", "iconst_0"},
                {"B", "(Lnet/minecraft/world/level/block/state/BlockState;)Z", "iconst_0"},
                {"D", "(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/phys/BlockHitResult;FF)Lnet/minecraft/world/level/block/state/BlockState;", "aconst_null"},
                {"F", "(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;)I", "iconst_0"},
                {"H", "(Lnet/minecraft/world/level/block/state/BlockState;)Z", "iconst_0"},
                {"I", "(Lnet/minecraft/world/level/block/state/BlockState;)Z", "iconst_0"},
                {"J", "(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;)Z", "iconst_0"},
                {"K", "(Lnet/minecraft/world/level/block/state/BlockState;)Z", "iconst_0"},
                {"Q", "(Lnet/minecraft/world/level/block/state/BlockState;F)Z", "iconst_0"},
                {"U", "(Lcom/larpclient/module/Module;Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/phys/Vec3;DZ)Lnet/minecraft/world/phys/BlockHitResult;", "aconst_null"},
                {"Y", "(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/core/BlockPos;", "aconst_null"},
                {"a", "(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;)Lcom/larpclient/loader/features/q0/f$b;", "aconst_null"},
                {"d", "(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;)I", "iconst_0"},
                {"e", "(Lnet/minecraft/world/level/block/state/BlockState;)Z", "iconst_0"},
                {"j", "(Lnet/minecraft/core/BlockPos;)Z", "iconst_0"},
                {"n", "(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/phys/BlockHitResult;)Z", "iconst_0"},
                {"n", "(Lnet/minecraft/world/level/block/state/BlockState;)Z", "iconst_0"},
                {"o", "(Lnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/world/item/BlockItem;", "aconst_null"},
                {"p", "(Lcom/larpclient/module/Module;Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/phys/Vec3;D)Ljava/lang/String;", "aconst_null"},
                {"s", "(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;)Z", "iconst_0"},
                {"y", "(Lcom/larpclient/module/Module;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;DLnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/world/phys/BlockHitResult;", "aconst_null"},
                {"z", "(Lcom/larpclient/module/Module;Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/phys/Vec3;DZZ)Lnet/minecraft/world/phys/BlockHitResult;", "aconst_null"}};
        for (String[] m : mm) Stubs.method(cw, m[0], m[1], m[2]);
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q0_z() {
        String in = "com/larpclient/loader/features/q0/z";
        ClassWriter cw = openClass(in, null, null);
        Stubs.defaultCtor(cw);
        String[][] mm = {
                {"C", "(Lcom/larpclient/loader/features/q0/w$y;Ljava/util/List;IIIDILcom/larpclient/loader/features/q0/z$v;Lcom/larpclient/loader/features/q0/z$v;Ljava/util/function/Predicate;Lcom/larpclient/loader/features/q0/z$d;Ljava/util/Set;Ljava/util/Set;I)Lcom/larpclient/loader/features/q0/z$i;", "aconst_null"},
                {"D", "(Lcom/larpclient/loader/features/q0/w$y;Ljava/util/List;Lcom/larpclient/loader/features/q0/z$i;IILcom/larpclient/loader/features/q0/z$v;Lcom/larpclient/loader/features/q0/z$t;)I", "iconst_0"},
                {"H", "(Lcom/larpclient/loader/features/q0/w$y;IIIILcom/larpclient/loader/features/q0/z$v;I)Z", "iconst_0"},
                {"K", "(Lcom/larpclient/loader/features/q0/w$y;Ljava/util/List;IIIIDLcom/larpclient/loader/features/q0/z$v;Lcom/larpclient/loader/features/q0/z$t;Ljava/util/Set;)[I", "emptyIntArr"},
                {"P", "(Lcom/larpclient/loader/features/q0/w$y;Ljava/util/List;Lcom/larpclient/loader/features/q0/z$v;Lcom/larpclient/loader/features/q0/z$v;Ljava/util/function/Predicate;Ljava/util/Set;IIILjava/util/function/Predicate;)Lcom/larpclient/loader/features/q0/z$q;", "aconst_null"},
                {"Q", "(Lcom/larpclient/loader/features/q0/w$y;IIILcom/larpclient/loader/features/q0/q$m;)Z", "iconst_0"},
                {"V", "(Lcom/larpclient/loader/features/q0/z$v;Lcom/larpclient/loader/features/q0/z$v;Ljava/util/List;Lcom/larpclient/loader/features/q0/q$m;D)Ljava/util/List;", "emptyList"},
                {"Z", "(Lcom/larpclient/loader/features/q0/w$y;Lcom/larpclient/loader/features/q0/z$f;ILcom/larpclient/loader/features/q0/z$v;Ljava/util/List;)Lcom/larpclient/loader/features/q0/z$i;", "aconst_null"},
                {"a", "(Lcom/larpclient/loader/features/q0/w$y;Ljava/util/List;IIIDILcom/larpclient/loader/features/q0/z$v;Lcom/larpclient/loader/features/q0/z$t;Ljava/util/Set;I)Lcom/larpclient/loader/features/q0/z$i;", "aconst_null"},
                {"a", "(Lcom/larpclient/loader/features/q0/w$y;Ljava/util/Set;Ljava/util/List;ILcom/larpclient/loader/features/q0/z$v;Ljava/util/Set;)Lcom/larpclient/loader/features/q0/z$i;", "aconst_null"},
                {"b", "(Lcom/larpclient/loader/features/q0/w$y;Lcom/larpclient/loader/features/q0/z$u;DLcom/larpclient/loader/features/q0/q$m;ZLcom/larpclient/loader/features/q0/z$t;Ljava/util/Set;)Ljava/util/Set;", "emptySet"},
                {"c", "(Lcom/larpclient/loader/features/q0/w$y;Ljava/util/List;Ljava/util/List;IIIDILcom/larpclient/loader/features/q0/z$v;Lcom/larpclient/loader/features/q0/z$t;Ljava/util/Set;I)Lcom/larpclient/loader/features/q0/z$i;", "aconst_null"},
                {"e", "(Lcom/larpclient/loader/features/q0/z$q;III)Z", "iconst_0"},
                {"i", "(IIILcom/larpclient/loader/features/q0/z$u;)D", "dconst_0"},
                {"n", "(Lcom/larpclient/loader/features/q0/w$y;Ljava/util/List;Ljava/util/Set;IIIDLcom/larpclient/loader/features/q0/q$m;Ljava/util/function/Predicate;Lcom/larpclient/loader/features/q0/z$t;Lcom/larpclient/loader/features/q0/z$t;IZLjava/util/Set;Lcom/larpclient/loader/features/q0/z$u;Z)Lcom/larpclient/loader/features/q0/z$a;", "aconst_null"}};
        for (String[] m : mm) Stubs.method(cw, m[0], m[1], m[2]);
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q0_p_q() {
        return Stubs.enumClass("com/larpclient/loader/features/q0/p$q",
                "com/larpclient/loader/features/q0/p", "q",
                new String[]{"B", "R", "i", "j", "q", "t"});
    }

    private static byte[] q0_z4_z() {
        String in = "com/larpclient/loader/features/q0/z4$z";
        ClassWriter cw = openClass(in, "com/larpclient/loader/features/q0/z4", "z");
        Stubs.stashingCtor(cw, in, "(FFZDZDDDZ)V", new String[0][]);
        Stubs.method(cw, "cost", "()D", "dconst_0");
        Stubs.method(cw, "endSpeed", "()D", "dconst_0");
        Stubs.method(cw, "endY", "()D", "dconst_0");
        Stubs.method(cw, "hitsGround", "()Z", "iconst_0");
        Stubs.method(cw, "minClearance", "()D", "dconst_0");
        Stubs.method(cw, "pitch", "()F", "fconst_0");
        Stubs.method(cw, "rocket", "()Z", "iconst_0");
        Stubs.method(cw, "wide", "()Z", "iconst_0");
        Stubs.method(cw, "yaw", "()F", "fconst_0");
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q3_ix_j() {
        String in = "com/larpclient/loader/features/q3/ix$j";
        ClassWriter cw = openClass(in, "com/larpclient/loader/features/q3/ix", "j");
        String[][] fields = {
                {"A", "I"}, {"C", "Ljava/lang/String;"}, {"D", "Ljava/util/Map;"},
                {"E", "Lnet/minecraft/world/inventory/AbstractContainerMenu;"},
                {"F", "Lcom/larpclient/loader/features/q3/o;"},
                {"I", "Lnet/minecraft/world/item/ItemStack;"},
                {"K", "Lnet/minecraft/world/item/ItemStack;"},
                {"L", "Z"},
                {"N", "Lcom/larpclient/loader/features/q3/ix$w;"},
                {"O", "Lnet/minecraft/world/item/ItemStack;"},
                {"P", "Lnet/minecraft/world/item/ItemStack;"},
                {"Q", "Ljava/lang/String;"}, {"R", "I"}, {"S", "I"},
                {"T", "Lnet/minecraft/world/item/ItemStack;"},
                {"V", "Ljava/lang/String;"}, {"W", "I"},
                {"X", "Lcom/larpclient/loader/features/q3/m;"}, {"Y", "J"},
                {"Z", "[Lnet/minecraft/world/item/ItemStack;"}, {"a", "I"},
                {"b", "Z"}, {"c", "Z"}, {"d", "Ljava/util/List;"}, {"e", "I"},
                {"g", "Z"}, {"h", "I"},
                {"i", "Lnet/minecraft/world/item/ItemStack;"},
                {"j", "Ljava/lang/String;"}, {"k", "Ljava/util/Map;"},
                {"l", "Z"}, {"m", "I"}, {"n", "Ljava/lang/String;"},
                {"o", "I"}, {"p", "I"}, {"q", "J"}, {"r", "I"},
                {"s", "Lnet/minecraft/core/BlockPos;"},
                {"t", "I"}, {"u", "I"}, {"v", "I"},
                {"x", "Lnet/minecraft/world/item/ItemStack;"}, {"y", "I"}, {"z", "I"}};
        publicFields(cw, fields);
        Stubs.stashingCtor(cw, in,
                "(Ljava/lang/String;Lnet/minecraft/core/BlockPos;Lcom/larpclient/loader/features/q3/ix$w;IIIII[Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;Ljava/util/Map;)V",
                fields);
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q3_i7_o() {
        String in = "com/larpclient/loader/features/q3/i7$o";
        ClassWriter cw = openClass(in, "com/larpclient/loader/features/q3/i7", "o");
        String[][] fields = {
                {"A", "D"}, {"B", "D"}, {"D", "[[D"},
                {"E", "Lnet/minecraft/world/phys/Vec3;"},
                {"J", "I"}, {"L", "D"}, {"M", "I"}, {"N", "[[D"},
                {"P", "Lnet/minecraft/world/phys/Vec3;"},
                {"T", "F"}, {"X", "D"}, {"Y", "D"},
                {"b", "F"},
                {"e", "Lnet/minecraft/world/entity/projectile/arrow/Arrow;"},
                {"h", "Lnet/minecraft/world/phys/Vec3;"},
                {"i", "Lnet/minecraft/world/phys/Vec3;"},
                {"k", "I"}, {"l", "I"}, {"o", "D"}, {"r", "D"}, {"t", "D"}, {"x", "D"}};
        publicFields(cw, fields);
        Stubs.defaultCtor(cw);
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q3_j() {
        String in = "com/larpclient/loader/features/q3/j";
        ClassWriter cw = openClass(in, null, null);
        String[][] fields = {
                {"I", "Ljava/lang/String;"}, {"J", "Z"},
                {"S", "Ljava/util/List;"},
                {"T", "Lnet/minecraft/world/inventory/AbstractContainerMenu;"},
                {"a", "Z"}, {"f", "Z"}, {"n", "Z"}};
        publicFields(cw, fields);
        Stubs.stashingCtor(cw, in,
                "(Lnet/minecraft/world/inventory/AbstractContainerMenu;)V", fields);
        Stubs.method(cw, "O", "()Lcom/larpclient/loader/features/q3/j;", "aload_this");
        Stubs.method(cw, "T", "()Ljava/lang/String;", "aconst_null");
        Stubs.method(cw, "V", "(II)Ljava/lang/String;", "aconst_null");
        Stubs.method(cw, "W",
                "(Lnet/minecraft/client/Minecraft;IIZZ)Lcom/larpclient/loader/features/q3/j$f;",
                "aconst_null");
        Stubs.method(cw, "X", "()Z", "iconst_0");
        Stubs.method(cw, "a", "()Z", "iconst_0");
        Stubs.method(cw, "a", "(Ljava/lang/String;)V", "vreturn");
        Stubs.method(cw, "e", "(Z)Z", "iconst_0");
        Stubs.method(cw, "k", "(ILnet/minecraft/world/item/ItemStack;)V", "vreturn");
        Stubs.method(cw, "r",
                "(Lnet/minecraft/client/Minecraft;II)Lcom/larpclient/loader/features/q3/rs$j;",
                "aconst_null");
        Stubs.method(cw, "s",
                "(Ljava/util/List;Lnet/minecraft/world/item/ItemStack;)V", "vreturn");
        Stubs.method(cw, "w", "(I)Ljava/lang/String;", "aconst_null");
        Stubs.method(cw, "w",
                "(Lnet/minecraft/client/Minecraft;IILjava/lang/String;Z)Z", "iconst_0");
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q3_t_j() {
        return Stubs.enumClass("com/larpclient/loader/features/q3/t$j",
                "com/larpclient/loader/features/q3/t", "j",
                new String[]{"B", "D", "I", "L", "U", "m", "x"});
    }

    private static byte[] q3_ra_d() {
        String in = "com/larpclient/loader/features/q3/ra$d";
        ClassWriter cw = openClass(in, "com/larpclient/loader/features/q3/ra", "d");
        String[][] fields = {
                {"button", "I"},
                {"slot", "I"},
                {"type", "Lnet/minecraft/world/inventory/ContainerInput;"}};
        privateFinalFields(cw, fields);
        Stubs.stashingCtor(cw, in,
                "(IILnet/minecraft/world/inventory/ContainerInput;)V", fields);
        Stubs.accessor(cw, in, "button", "()I", "button", "I");
        Stubs.accessor(cw, in, "slot", "()I", "slot", "I");
        Stubs.accessor(cw, in, "type",
                "()Lnet/minecraft/world/inventory/ContainerInput;",
                "type", "Lnet/minecraft/world/inventory/ContainerInput;");
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] q2_bw_h_q() {
        // Nested-nested enum: emit both inner-class entries so runtime InnerClasses
        // resolution reaches bw$h and bw$h$q.
        String internal = "com/larpclient/loader/features/q2/bw$h$q";
        String directOuter = "com/larpclient/loader/features/q2/bw$h";
        String fd = "L" + internal + ";";
        ClassWriter cw = newWriter();
        cw.visit(Opcodes.V21,
                Opcodes.ACC_PUBLIC | Opcodes.ACC_FINAL | Opcodes.ACC_SUPER | Opcodes.ACC_ENUM,
                internal, "Ljava/lang/Enum<L" + internal + ";>;", "java/lang/Enum", null);
        cw.visitInnerClass(directOuter, "com/larpclient/loader/features/q2/bw", "h",
                Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC);
        cw.visitInnerClass(internal, directOuter, "q",
                Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL | Opcodes.ACC_ENUM);
        String[] constants = {"I", "O", "V", "W", "o", "s"};
        for (String c : constants) {
            cw.visitField(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL | Opcodes.ACC_ENUM,
                    c, fd, null, null).visitEnd();
        }
        cw.visitField(Opcodes.ACC_PRIVATE | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL | Opcodes.ACC_SYNTHETIC,
                "$VALUES", "[" + fd, null, null).visitEnd();

        org.objectweb.asm.MethodVisitor c = cw.visitMethod(Opcodes.ACC_PRIVATE, "<init>",
                "(Ljava/lang/String;I)V", "()V", null);
        c.visitCode();
        c.visitVarInsn(Opcodes.ALOAD, 0);
        c.visitVarInsn(Opcodes.ALOAD, 1);
        c.visitVarInsn(Opcodes.ILOAD, 2);
        c.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/Enum", "<init>",
                "(Ljava/lang/String;I)V", false);
        c.visitInsn(Opcodes.RETURN);
        c.visitMaxs(0, 0);
        c.visitEnd();

        org.objectweb.asm.MethodVisitor v = cw.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC,
                "values", "()[" + fd, null, null);
        v.visitCode();
        v.visitFieldInsn(Opcodes.GETSTATIC, internal, "$VALUES", "[" + fd);
        v.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "[" + fd, "clone", "()Ljava/lang/Object;", false);
        v.visitTypeInsn(Opcodes.CHECKCAST, "[" + fd);
        v.visitInsn(Opcodes.ARETURN);
        v.visitMaxs(0, 0);
        v.visitEnd();

        org.objectweb.asm.MethodVisitor vo = cw.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC,
                "valueOf", "(Ljava/lang/String;)" + fd, null, null);
        vo.visitCode();
        vo.visitLdcInsn(org.objectweb.asm.Type.getType(fd));
        vo.visitVarInsn(Opcodes.ALOAD, 0);
        vo.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Enum", "valueOf",
                "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
        vo.visitTypeInsn(Opcodes.CHECKCAST, internal);
        vo.visitInsn(Opcodes.ARETURN);
        vo.visitMaxs(0, 0);
        vo.visitEnd();

        org.objectweb.asm.MethodVisitor s = cw.visitMethod(Opcodes.ACC_STATIC, "<clinit>", "()V", null, null);
        s.visitCode();
        for (int i = 0; i < constants.length; i++) {
            s.visitTypeInsn(Opcodes.NEW, internal);
            s.visitInsn(Opcodes.DUP);
            s.visitLdcInsn(constants[i]);
            s.visitLdcInsn(i);
            s.visitMethodInsn(Opcodes.INVOKESPECIAL, internal, "<init>",
                    "(Ljava/lang/String;I)V", false);
            s.visitFieldInsn(Opcodes.PUTSTATIC, internal, constants[i], fd);
        }
        s.visitLdcInsn(constants.length);
        s.visitTypeInsn(Opcodes.ANEWARRAY, internal);
        for (int i = 0; i < constants.length; i++) {
            s.visitInsn(Opcodes.DUP);
            s.visitLdcInsn(i);
            s.visitFieldInsn(Opcodes.GETSTATIC, internal, constants[i], fd);
            s.visitInsn(Opcodes.AASTORE);
        }
        s.visitFieldInsn(Opcodes.PUTSTATIC, internal, "$VALUES", "[" + fd);
        s.visitInsn(Opcodes.RETURN);
        s.visitMaxs(0, 0);
        s.visitEnd();

        cw.visitEnd();
        return cw.toByteArray();
    }
}
