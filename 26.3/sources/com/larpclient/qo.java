package com.larpclient;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public final class qo {
   public static void M(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = gw.v;
      int var10000 = var3;
      if (var6 == 0) {
         if (var3 <= 0) {
            return;
         }

         var10000 = var4;
      }

      if (var10000 > 0) {
         var0.fill(var1, var2, var1 + var3, var2 + var4, g5.q(var5));
      }
   }

   public static void x(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, int var5) {
      int var6 = gw.v;
      float var10000 = var3;
      float var10001 = var1;
      if (var6 == 0) {
         if (!(var3 > var1)) {
            return;
         }

         var10000 = var4;
         var10001 = var2;
      }

      float var11;
      int var10 = (var11 = var10000 - var10001) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
      if (var6 == 0) {
         if (var10 <= 0) {
            return;
         }

         var10 = var5 >>> 24;
      }

      if (var10 != 0) {
         var0.pose().pushMatrix();

         try {
            var0.pose().translate(var1, var2);
            var0.pose().scale(var3 - var1, var4 - var2);
            var0.fill(0, 0, 1, 1, g5.q(var5));
         } finally {
            var0.pose().popMatrix();
         }
      }
   }

   public static void V(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      int var7 = gw.v;
      float var10000 = var3;
      if (var7 == 0) {
         if (!(var3 > var1)) {
            return;
         }

         var10000 = var4;
      }

      float var12;
      int var11 = (var12 = var10000 - var2) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
      if (var7 == 0) {
         if (var11 <= 0) {
            return;
         }

         var11 = (var5 | var6) >>> 24;
      }

      if (var11 != 0) {
         var0.pose().pushMatrix();

         try {
            var0.pose().translate(var1, var2);
            var0.pose().scale(var3 - var1, var4 - var2);
            var0.fillGradient(0, 0, 1, 1, g5.q(var5), g5.q(var6));
         } finally {
            var0.pose().popMatrix();
         }
      }
   }

   public static void c(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      float var8;
      float var9;
      float var10;
      int var14;
      label58: {
         var8 = var3 - var1;
         int var7 = gw.v;
         var9 = var4 - var2;
         var10 = (float)Math.hypot(var8, var9);
         float var15;
         var14 = (var15 = var5 - 0.0F) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
         if (var7 == 0) {
            if (var14 <= 0) {
               return;
            }

            var14 = var6;
            if (var7 != 0) {
               break label58;
            }

            var14 = var6 >>> 24;
         }

         if (var14 == 0) {
            return;
         }

         var14 = (Float.isFinite(var10) ? 1 : 0);
      }

      if (var14 != 0) {
         var0.pose().pushMatrix();

         try {
            var0.pose().translate(var1, var2);
            var0.pose().rotate((float)Math.atan2(var9, var8));
            var0.pose().translate(-var5 / 2.0F, -var5 / 2.0F);
            var0.pose().scale(var10 + var5, var5);
            var0.fill(0, 0, 1, 1, g5.q(var6));
         } finally {
            var0.pose().popMatrix();
         }
      }
   }

   public static void n(GuiGraphicsExtractor param0, int param1, int param2, int param3, boolean param4, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/gw.v I
      // 003: istore 6
      // 005: iload 3
      // 006: iload 6
      // 008: ifne 013
      // 00b: ifle 016
      // 00e: iload 5
      // 010: bipush 24
      // 012: iushr
      // 013: ifne 017
      // 016: return
      // 017: aload 0
      // 018: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 01b: astore 7
      // 01d: iload 4
      // 01f: ifeq 02a
      // 022: aload 7
      // 024: invokevirtual org/joml/Matrix3x2fStack.m00 ()F
      // 027: goto 02f
      // 02a: aload 7
      // 02c: invokevirtual org/joml/Matrix3x2fStack.m11 ()F
      // 02f: fstore 8
      // 031: fload 8
      // 033: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 036: invokevirtual net/minecraft/client/Minecraft.getWindow ()Lcom/mojang/blaze3d/platform/Window;
      // 039: invokevirtual com/mojang/blaze3d/platform/Window.getGuiScale ()I
      // 03c: i2f
      // 03d: fmul
      // 03e: fstore 9
      // 040: fload 9
      // 042: iload 6
      // 044: ifne 052
      // 047: ldc 1.001
      // 049: fcmpg
      // 04a: ifle 06b
      // 04d: aload 7
      // 04f: invokevirtual org/joml/Matrix3x2fStack.m01 ()F
      // 052: fconst_0
      // 053: iload 6
      // 055: ifne 062
      // 058: fcmpl
      // 059: ifne 06b
      // 05c: aload 7
      // 05e: invokevirtual org/joml/Matrix3x2fStack.m10 ()F
      // 061: fconst_0
      // 062: fcmpl
      // 063: iload 6
      // 065: ifne 094
      // 068: ifeq 092
      // 06b: aload 0
      // 06c: iload 1
      // 06d: iload 2
      // 06e: iload 4
      // 070: iload 6
      // 072: ifne 079
      // 075: ifeq 07c
      // 078: bipush 1
      // 079: goto 07d
      // 07c: iload 3
      // 07d: iload 4
      // 07f: iload 6
      // 081: ifne 088
      // 084: ifeq 08b
      // 087: iload 3
      // 088: goto 08c
      // 08b: bipush 1
      // 08c: iload 5
      // 08e: invokestatic com/larpclient/qo.M (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
      // 091: return
      // 092: iload 4
      // 094: ifeq 09f
      // 097: aload 7
      // 099: invokevirtual org/joml/Matrix3x2fStack.m20 ()F
      // 09c: goto 0a4
      // 09f: aload 7
      // 0a1: invokevirtual org/joml/Matrix3x2fStack.m21 ()F
      // 0a4: fstore 10
      // 0a6: fload 8
      // 0a8: iload 4
      // 0aa: iload 6
      // 0ac: ifne 0b3
      // 0af: ifeq 0b6
      // 0b2: iload 1
      // 0b3: goto 0b7
      // 0b6: iload 2
      // 0b7: i2f
      // 0b8: fmul
      // 0b9: fload 10
      // 0bb: fadd
      // 0bc: fload 9
      // 0be: fmul
      // 0bf: fload 8
      // 0c1: fdiv
      // 0c2: ldc 0.001
      // 0c4: fadd
      // 0c5: f2d
      // 0c6: invokestatic java/lang/Math.floor (D)D
      // 0c9: d2f
      // 0ca: fstore 11
      // 0cc: fload 11
      // 0ce: fload 8
      // 0d0: fmul
      // 0d1: fload 9
      // 0d3: fdiv
      // 0d4: fload 10
      // 0d6: fsub
      // 0d7: fload 8
      // 0d9: fdiv
      // 0da: fstore 12
      // 0dc: aload 7
      // 0de: iload 6
      // 0e0: ifne 116
      // 0e3: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 0e6: pop
      // 0e7: iload 4
      // 0e9: ifeq 104
      // 0ec: aload 7
      // 0ee: fload 12
      // 0f0: iload 2
      // 0f1: i2f
      // 0f2: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 0f5: fconst_1
      // 0f6: fload 9
      // 0f8: fdiv
      // 0f9: iload 3
      // 0fa: i2f
      // 0fb: invokevirtual org/joml/Matrix3x2f.scale (FF)Lorg/joml/Matrix3x2f;
      // 0fe: pop
      // 0ff: iload 6
      // 101: ifeq 117
      // 104: aload 7
      // 106: iload 1
      // 107: i2f
      // 108: fload 12
      // 10a: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 10d: iload 3
      // 10e: i2f
      // 10f: fconst_1
      // 110: fload 9
      // 112: fdiv
      // 113: invokevirtual org/joml/Matrix3x2f.scale (FF)Lorg/joml/Matrix3x2f;
      // 116: pop
      // 117: aload 0
      // 118: bipush 0
      // 119: bipush 0
      // 11a: bipush 1
      // 11b: bipush 1
      // 11c: iload 5
      // 11e: invokestatic com/larpclient/g5.q (I)I
      // 121: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.fill (IIIII)V
      // 124: aload 7
      // 126: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 129: pop
      // 12a: goto 138
      // 12d: astore 13
      // 12f: aload 7
      // 131: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 134: pop
      // 135: aload 13
      // 137: athrow
      // 138: return
      // try (114 -> 150): 154 null
      // try (154 -> 155): 154 null
   }

   public static void g(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      bo.a(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void q(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5) {
      M(var0, var1, var2, var3, 1, var5);
      M(var0, var1, var2 + var4 - 1, var3, 1, var5);
      M(var0, var1, var2, 1, var4, var5);
      M(var0, var1 + var3 - 1, var2, 1, var4, var5);
   }

   public static void q(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      var0.fillGradient(var1, var2, var1 + var3, var2 + var4, g5.q(var5), g5.q(var6));
   }

   public static void E(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      if (var3 >= 0) {
         bo.a(var0, var1 - var3, var2 - var3, var3 * 2 + 1, var3 * 2 + 1, var3 + 0.5F, var4);
      }
   }

   public static void h(GuiGraphicsExtractor var0, int var1, int var2, int var3, double var4, double var6, int var8) {
      int var10 = Math.max(4, Math.min(96, var3 * 4));
      int var11 = 0;
      int var9 = gw.v;

      while (var11 <= var10) {
         double var12 = var4 + (var6 - var4) * var11 / var10;
         M(var0, var1 + (int)(Math.cos(var12) * var3), var2 + (int)(Math.sin(var12) * var3), 1, 1, var8);
         var11++;
         if (var9 != 0) {
            break;
         }
      }
   }

   public static void I(GuiGraphicsExtractor var0, Identifier var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      var0.blit(RenderPipelines.GUI_TEXTURED, var1, var2, var3, 0.0F, 0.0F, var4, var5, var6, var7, var6, var7);
   }

   public static void p(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      hm.D(var0, var1, var2, var3, var4);
      hm.g(var0, var1, var2, var3, var4, mk.u, mk.xf, 0.8);
   }

   public static boolean T(double var0, double var2, int var4, int var5, int var6, int var7) {
      int var8 = gw.v;
      double var10000 = var0;
      int var10001 = var4;
      if (var8 == 0) {
         if (!(var0 >= var4)) {
            return false;
         }

         var10000 = var0;
         var10001 = var4 + var6;
      }

      if (var8 == 0) {
         if (!(var10000 < var10001)) {
            return false;
         }

         var10000 = var2;
         var10001 = var5;
      }

      double var10 = var10001;
      if (var8 == 0) {
         if (!(var10000 >= var10)) {
            return false;
         }

         var10000 = var2;
         var10 = var5 + var7;
      }

      double var11;
      int var9 = (var11 = var10000 - var10) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      return (boolean)(var8 != 0 ? (var9 != 0) : var9 < 0);
   }
}
