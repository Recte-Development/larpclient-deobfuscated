package com.larpclient.keyless;

import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;

// Build-time helpers for emitting synthetic stand-in .class files that satisfy the
// bytecode references the deobfuscated loader makes into the never-shipped feature
// classes. Not invoked at runtime; ships in the jar because it sits in the keyless
// package next to KeylessBridge, but nothing calls it from loaded code.
public final class Stubs {

    private Stubs() {}

    public static void defaultCtor(ClassWriter cw) {
        MethodVisitor mv = cw.visitMethod(Opcodes.ACC_PUBLIC, "<init>", "()V", null, null);
        mv.visitCode();
        mv.visitVarInsn(Opcodes.ALOAD, 0);
        mv.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
        mv.visitInsn(Opcodes.RETURN);
        mv.visitMaxs(0, 0);
        mv.visitEnd();
    }

    // Emit a ctor that calls super() and stashes each param into the first field
    // whose descriptor matches, consuming one field per match in declaration order.
    public static void stashingCtor(ClassWriter cw, String owner, String desc, String[][] fields) {
        Type mt = Type.getMethodType(desc);
        Type[] args = mt.getArgumentTypes();
        MethodVisitor mv = cw.visitMethod(Opcodes.ACC_PUBLIC, "<init>", desc, null, null);
        mv.visitCode();
        mv.visitVarInsn(Opcodes.ALOAD, 0);
        mv.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
        boolean[] used = new boolean[fields.length];
        int lvi = 1;
        for (Type a : args) {
            String ad = a.getDescriptor();
            int fIdx = -1;
            for (int i = 0; i < fields.length; i++) {
                if (!used[i] && fields[i][1].equals(ad)) { fIdx = i; break; }
            }
            if (fIdx >= 0) {
                used[fIdx] = true;
                mv.visitVarInsn(Opcodes.ALOAD, 0);
                mv.visitVarInsn(a.getOpcode(Opcodes.ILOAD), lvi);
                mv.visitFieldInsn(Opcodes.PUTFIELD, owner, fields[fIdx][0], fields[fIdx][1]);
            }
            lvi += a.getSize();
        }
        mv.visitInsn(Opcodes.RETURN);
        mv.visitMaxs(0, 0);
        mv.visitEnd();
    }

    // Shorthand values: "iconst_0","iconst_1","lconst_0","fconst_0","dconst_0",
    // "aconst_null","aload_this","emptyList","emptySet","emptyIntArr","vreturn".
    public static void method(ClassWriter cw, String name, String desc, String stub) {
        MethodVisitor mv = cw.visitMethod(Opcodes.ACC_PUBLIC, name, desc, null, null);
        mv.visitCode();
        switch (stub) {
            case "vreturn":
                mv.visitInsn(Opcodes.RETURN);
                break;
            case "iconst_0":
                mv.visitInsn(Opcodes.ICONST_0);
                mv.visitInsn(Opcodes.IRETURN);
                break;
            case "iconst_1":
                mv.visitInsn(Opcodes.ICONST_1);
                mv.visitInsn(Opcodes.IRETURN);
                break;
            case "lconst_0":
                mv.visitInsn(Opcodes.LCONST_0);
                mv.visitInsn(Opcodes.LRETURN);
                break;
            case "fconst_0":
                mv.visitInsn(Opcodes.FCONST_0);
                mv.visitInsn(Opcodes.FRETURN);
                break;
            case "dconst_0":
                mv.visitInsn(Opcodes.DCONST_0);
                mv.visitInsn(Opcodes.DRETURN);
                break;
            case "aconst_null":
                mv.visitInsn(Opcodes.ACONST_NULL);
                mv.visitInsn(Opcodes.ARETURN);
                break;
            case "aload_this":
                mv.visitVarInsn(Opcodes.ALOAD, 0);
                mv.visitInsn(Opcodes.ARETURN);
                break;
            case "emptyList":
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/util/Collections", "emptyList",
                        "()Ljava/util/List;", false);
                mv.visitInsn(Opcodes.ARETURN);
                break;
            case "emptySet":
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/util/Collections", "emptySet",
                        "()Ljava/util/Set;", false);
                mv.visitInsn(Opcodes.ARETURN);
                break;
            case "emptyIntArr":
                mv.visitInsn(Opcodes.ICONST_0);
                mv.visitIntInsn(Opcodes.NEWARRAY, Opcodes.T_INT);
                mv.visitInsn(Opcodes.ARETURN);
                break;
            default:
                throw new IllegalArgumentException("unknown stub: " + stub);
        }
        mv.visitMaxs(0, 0);
        mv.visitEnd();
    }

    public static void accessor(ClassWriter cw, String owner, String name, String desc,
                                String fieldName, String fieldDesc) {
        MethodVisitor mv = cw.visitMethod(Opcodes.ACC_PUBLIC, name, desc, null, null);
        mv.visitCode();
        mv.visitVarInsn(Opcodes.ALOAD, 0);
        mv.visitFieldInsn(Opcodes.GETFIELD, owner, fieldName, fieldDesc);
        Type rt = Type.getReturnType(desc);
        mv.visitInsn(rt.getOpcode(Opcodes.IRETURN));
        mv.visitMaxs(0, 0);
        mv.visitEnd();
    }

    public static byte[] enumClass(String internal, String outer, String simple, String[] constants) {
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
        enumClassWithFields(cw, internal, outer, simple, constants, new String[0][]);
        return cw.toByteArray();
    }

    public static void enumClassWithFields(ClassWriter cw, String internal, String outer, String simple,
                                           String[] constants, String[][] extraFields) {
        String sig = "Ljava/lang/Enum<L" + internal + ";>;";
        cw.visit(Opcodes.V21,
                Opcodes.ACC_PUBLIC | Opcodes.ACC_FINAL | Opcodes.ACC_SUPER | Opcodes.ACC_ENUM,
                internal, sig, "java/lang/Enum", null);
        if (outer != null) {
            cw.visitInnerClass(internal, outer, simple,
                    Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL | Opcodes.ACC_ENUM);
        }
        String fd = "L" + internal + ";";
        for (String c : constants) {
            cw.visitField(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL | Opcodes.ACC_ENUM,
                    c, fd, null, null).visitEnd();
        }
        cw.visitField(Opcodes.ACC_PRIVATE | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL | Opcodes.ACC_SYNTHETIC,
                "$VALUES", "[" + fd, null, null).visitEnd();
        for (String[] f : extraFields) {
            cw.visitField(Opcodes.ACC_PUBLIC, f[0], f[1], null, null).visitEnd();
        }

        MethodVisitor c = cw.visitMethod(Opcodes.ACC_PRIVATE, "<init>",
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

        MethodVisitor v = cw.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC,
                "values", "()[" + fd, null, null);
        v.visitCode();
        v.visitFieldInsn(Opcodes.GETSTATIC, internal, "$VALUES", "[" + fd);
        v.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "[" + fd, "clone", "()Ljava/lang/Object;", false);
        v.visitTypeInsn(Opcodes.CHECKCAST, "[" + fd);
        v.visitInsn(Opcodes.ARETURN);
        v.visitMaxs(0, 0);
        v.visitEnd();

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

        MethodVisitor s = cw.visitMethod(Opcodes.ACC_STATIC, "<clinit>", "()V", null, null);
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
    }
}
