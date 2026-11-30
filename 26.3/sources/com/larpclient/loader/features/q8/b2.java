package com.larpclient.loader.features.q8;

import com.larpclient.g5;
import com.larpclient.gw;
import com.larpclient.hx;
import com.larpclient.loader.features.q8._j.o;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.MipmapStrategy;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.metadata.texture.TextureMetadataSection;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

public final class b2 {
   private static  b2.c B;
   private static  b2.c G;
   private static  String[] a;
   private static  String[] b;

   private b2() {
   }

   private static b2.e W(b2.c var0, bb.d var1) {
      int var2;
      TextureManager var3;
      label56: {
         var2 = __$h.e;
         var3 = Minecraft.getInstance().getTextureManager();
         if (var2 == 0) {
            if (var0.a == var3) {
               break label56;
            }

            var0.s = null;
            var0.X = null;
         }

         var0.a = var3;
      }

      if (var1.equals(var0.X)) {
         return null;
      }

      label60: {
         b2.c var10000 = var0;
         if (var2 == 0) {
            if (var0.s == null) {
               break label60;
            }

            var10000 = var0;
         }

         if (var2 != 0) {
            return var10000.s;
         }

         if (var10000.s.i.equals(var1)) {
            return var0.s;
         }
      }

      b2.e var4 = null;

      try {
         var4 = new b2.e(var0.J, var1);
         var3.registerAndLoad(var0.J, var4);
      } catch (RuntimeException var6) {
         if (var2 == 0) {
            if (var4 != null) {
               var4.close();
            }

            var0.X = var1;
            gw.f("Crosshair", "Mask upload failed; using simple cross until settings change", var6);
         }

         return null;
      }

      var0.s = var4;
      var0.X = null;
      gw.a(a(11977, -31654), "Prepared {} mask at {} pixels per GUI unit", new Object[]{var1.style(), var1.scale()});
      return var0.s;
   }

   public static void s(
      GuiGraphicsExtractor param0,
      int param1,
      int param2,
      String param3,
      int param4,
      int param5,
      hx param6,
      int param7,
      boolean param8,
      double param9,
      boolean param11
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q8/__$h.e I
      // 003: istore 12
      // 005: iload 7
      // 007: iload 12
      // 009: ifne 015
      // 00c: bipush 24
      // 00e: iushr
      // 00f: ifne 013
      // 012: return
      // 013: iload 11
      // 015: ifeq 01e
      // 018: getstatic com/larpclient/loader/features/q8/b2.G Lcom/larpclient/loader/features/q8/b2$c;
      // 01b: goto 021
      // 01e: getstatic com/larpclient/loader/features/q8/b2.B Lcom/larpclient/loader/features/q8/b2$c;
      // 021: astore 13
      // 023: iload 12
      // 025: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 028: invokevirtual net/minecraft/client/Minecraft.getWindow ()Lcom/mojang/blaze3d/platform/Window;
      // 02b: invokevirtual com/mojang/blaze3d/platform/Window.getGuiScale ()I
      // 02e: i2d
      // 02f: dstore 14
      // 031: aload 0
      // 032: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 035: invokevirtual org/joml/Matrix3x2fStack.m00 ()F
      // 038: f2d
      // 039: aload 0
      // 03a: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 03d: invokevirtual org/joml/Matrix3x2fStack.m01 ()F
      // 040: f2d
      // 041: invokestatic java/lang/Math.hypot (DD)D
      // 044: dload 14
      // 046: dmul
      // 047: invokestatic com/larpclient/loader/features/q8/bb.C (D)D
      // 04a: dstore 16
      // 04c: new com/larpclient/loader/features/q8/bb$d
      // 04f: dup
      // 050: aload 3
      // 051: iload 4
      // 053: iload 5
      // 055: iload 8
      // 057: dload 16
      // 059: aload 6
      // 05b: invokespecial com/larpclient/loader/features/q8/bb$d.<init> (Ljava/lang/String;IIZDLcom/larpclient/hx;)V
      // 05e: astore 18
      // 060: aload 13
      // 062: aload 18
      // 064: invokestatic com/larpclient/loader/features/q8/b2.W (Lcom/larpclient/loader/features/q8/b2$c;Lcom/larpclient/loader/features/q8/bb$d;)Lcom/larpclient/loader/features/q8/b2$e;
      // 067: astore 19
      // 069: ifne 0b5
      // 06c: aload 19
      // 06e: ifnonnull 0a1
      // 071: iload 4
      // 073: iload 5
      // 075: bipush 1
      // 076: iadd
      // 077: invokestatic java/lang/Math.min (II)I
      // 07a: istore 20
      // 07c: aload 0
      // 07d: iload 1
      // 07e: iload 20
      // 080: isub
      // 081: iload 2
      // 082: bipush 2
      // 083: iload 20
      // 085: imul
      // 086: bipush 1
      // 087: iadd
      // 088: bipush 1
      // 089: iload 7
      // 08b: invokestatic com/larpclient/qo.M (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
      // 08e: aload 0
      // 08f: iload 1
      // 090: iload 2
      // 091: iload 20
      // 093: isub
      // 094: bipush 1
      // 095: bipush 2
      // 096: iload 20
      // 098: imul
      // 099: bipush 1
      // 09a: iadd
      // 09b: iload 7
      // 09d: invokestatic com/larpclient/qo.M (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
      // 0a0: return
      // 0a1: aload 0
      // 0a2: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 0a5: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 0a8: pop
      // 0a9: aload 0
      // 0aa: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 0ad: iload 1
      // 0ae: i2f
      // 0af: iload 2
      // 0b0: i2f
      // 0b1: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 0b4: pop
      // 0b5: aload 19
      // 0b7: getfield com/larpclient/loader/features/q8/b2$e.c I
      // 0ba: bipush 2
      // 0bb: irem
      // 0bc: ifne 0c3
      // 0bf: dconst_0
      // 0c0: goto 0c6
      // 0c3: ldc2_w 0.5
      // 0c6: dstore 20
      // 0c8: aload 0
      // 0c9: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 0cc: invokevirtual org/joml/Matrix3x2fStack.m20 ()F
      // 0cf: f2d
      // 0d0: dload 14
      // 0d2: dmul
      // 0d3: dstore 22
      // 0d5: aload 0
      // 0d6: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 0d9: invokevirtual org/joml/Matrix3x2fStack.m21 ()F
      // 0dc: f2d
      // 0dd: dload 14
      // 0df: dmul
      // 0e0: dstore 24
      // 0e2: aload 0
      // 0e3: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 0e6: dload 22
      // 0e8: dload 20
      // 0ea: dsub
      // 0eb: iload 12
      // 0ed: ifne 12f
      // 0f0: invokestatic java/lang/Math.round (D)J
      // 0f3: l2d
      // 0f4: dload 20
      // 0f6: dadd
      // 0f7: dload 22
      // 0f9: dsub
      // 0fa: dload 14
      // 0fc: ddiv
      // 0fd: d2f
      // 0fe: dload 24
      // 100: dload 20
      // 102: dsub
      // 103: invokestatic java/lang/Math.round (D)J
      // 106: l2d
      // 107: dload 20
      // 109: dadd
      // 10a: dload 24
      // 10c: dsub
      // 10d: dload 14
      // 10f: ddiv
      // 110: d2f
      // 111: invokevirtual org/joml/Matrix3x2fStack.translateLocal (FF)Lorg/joml/Matrix3x2f;
      // 114: pop
      // 115: dload 9
      // 117: dconst_0
      // 118: dcmpl
      // 119: ifeq 127
      // 11c: aload 0
      // 11d: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 120: dload 9
      // 122: d2f
      // 123: invokevirtual org/joml/Matrix3x2fStack.rotate (F)Lorg/joml/Matrix3x2f;
      // 126: pop
      // 127: aload 0
      // 128: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 12b: dconst_1
      // 12c: dload 16
      // 12e: ddiv
      // 12f: d2f
      // 130: invokevirtual org/joml/Matrix3x2fStack.scale (F)Lorg/joml/Matrix3x2f;
      // 133: pop
      // 134: aload 0
      // 135: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 138: aload 19
      // 13a: getfield com/larpclient/loader/features/q8/b2$e.c I
      // 13d: ineg
      // 13e: i2f
      // 13f: fconst_2
      // 140: fdiv
      // 141: aload 19
      // 143: getfield com/larpclient/loader/features/q8/b2$e.H I
      // 146: ineg
      // 147: i2f
      // 148: fconst_2
      // 149: fdiv
      // 14a: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 14d: pop
      // 14e: aload 0
      // 14f: aload 13
      // 151: getfield com/larpclient/loader/features/q8/b2$c.J Lnet/minecraft/resources/Identifier;
      // 154: aload 19
      // 156: iload 7
      // 158: iload 8
      // 15a: invokestatic com/larpclient/loader/features/q8/b2.T (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/resources/Identifier;Lcom/larpclient/loader/features/q8/b2$e;IZ)V
      // 15d: aload 0
      // 15e: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 161: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 164: pop
      // 165: goto 175
      // 168: astore 26
      // 16a: aload 0
      // 16b: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 16e: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 171: pop
      // 172: aload 26
      // 174: athrow
      // 175: return
      // try (88 -> 190): 195 null
      // try (195 -> 196): 195 null
   }

   public static void F(GuiGraphicsExtractor var0, int var1, int var2, o var3, int var4, int var5, double var6) {
      int var8 = __$h.e;
      if (var5 >>> 24 != 0) {
         double var9 = 2.0 * var4 / Math.max(var3.width(), var3.height());
         float var11 = (float)(var3.width() * var9);
         float var12 = (float)(var3.height() * var9);
         var0.pose().pushMatrix();

         try {
            var0.pose().translate(var1, var2);
            if (var8 == 0) {
               if (var6 != 0.0) {
                  var0.pose().rotate((float)var6);
               }

               var0.pose().scale(var11 / 64.0F, var12 / 64.0F);
            }

            var0.blit(
               RenderPipelines.GUI_TEXTURED,
               var3.id(),
               -32,
               -32,
               0.0F,
               0.0F,
               64,
               64,
               var3.width(),
               var3.height(),
               var3.width(),
               var3.height(),
               g5.q(var5 | 16777215)
            );
         } finally {
            var0.pose().popMatrix();
         }
      }
   }

   public static int T(o var0, int var1, boolean var2) {
      double var9;
      label14: {
         int var10000 = __$h.e;
         double var4 = 2.0 * var1 / Math.max(var0.width(), var0.height());
         int var3 = var10000;
         int var8 = (var2 ? 1 : 0);
         if (var3 == 0) {
            if (var2 != false) {
               var9 = Math.hypot(var0.width(), var0.height()) * var4 / 2.0;
               break label14;
            }

            var8 = var1;
         }

         var9 = var8;
      }

      double var6 = var9;
      return (int)Math.ceil(var6 + 1.0);
   }

   private static void T(GuiGraphicsExtractor var0, Identifier var1, b2.e var2, int var3, boolean var4) {
      if (var4) {
         var0.blit(RenderPipelines.GUI_TEXTURED, var1, 0, 0, 0.0F, var2.H, var2.c, var2.H, var2.c, var2.H, var2.c, var2.H * 2, g5.q(var3 & 0xFF000000));
      }

      var0.blit(RenderPipelines.GUI_TEXTURED, var1, 0, 0, 0.0F, 0.0F, var2.c, var2.H, var2.c, var2.H, var2.c, var2.H * 2, g5.q(var3));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class c {
      final Identifier J;
      b2.e s;
      TextureManager a;
      bb.d X;
      private static  String b;

      c(String var1) {
         this.J = Identifier.fromNamespaceAndPath(b, "crosshair/" + var1);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   private static final class e extends ReloadableTexture {
      final bb.d i;
      final int c;
      final int H;
      final bb.r v;

      e(Identifier var1, bb.d var2) {
         super(var1);
         this.i = var2;
         this.v = new bb(var2).k();
         this.c = this.v.width();
         this.H = this.v.height();
      }

      public TextureContents loadContents(ResourceManager var1) {
         int var10000 = __$h.e;
         NativeImage var3 = new NativeImage(this.c, this.H * 2, false);
         int var2 = var10000;

         try {
            int var4 = 0;

            while (var4 < this.H * 2) {
               int var5 = 0;

               while (true) {
                  if (var5 < this.c) {
                     var3.setPixel(var5, var4, this.v.pixels()[var4 * this.c + var5]);
                     if (var2 != 0) {
                        break;
                     }

                     var5++;
                     if (var2 == 0) {
                        continue;
                     }
                  }

                  var4++;
                  break;
               }

               if (var2 != 0) {
                  break;
               }
            }

            return new TextureContents(var3, new TextureMetadataSection(true, true, MipmapStrategy.MEAN, 0.0F));
         } catch (RuntimeException var6) {
            var3.close();
            throw var6;
         }
      }
   }
}
