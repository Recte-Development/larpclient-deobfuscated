package com.larpclient;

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

final class bw {
   static final int E = 8;
   static final int m = 142;
   static final int O = 54;
   static final int I = 4;
   static final double y = 98.0;
   private static final double r = Math.PI / 8;
   static final double w = Math.PI / 4;
   private static final double Z = 3.5;
   private static  int T;
   private static final int D = -143;
   private static  int h;
   private static  int B;
   private static  Identifier u;
   private static bw.q V;
   private static TextureManager W;
   private static int C;
   private static  String[] a;
   private static  String[] b;

   private bw() {
   }

   static double M(double var0, double var2) {
      double var4 = Math.hypot(var0, var2);
      double var6 = Math.cos(Math.PI / 8);
      double var8 = Math.sin(Math.PI / 8);
      double var10 = Math.min(var4 - 54.0, 142.0 - var4);
      double var12 = Math.min(-var0 * var6 - var2 * var8, var0 * var6 - var2 * var8) - 2.0;
      return Math.min(var10, var12);
   }

   private static bw.q p() {
      boolean var0;
      TextureManager var1;
      label56: {
         var0 = mz.Y;
         var1 = Minecraft.getInstance().getTextureManager();
         if (!var0) {
            if (var1 == W) {
               break label56;
            }

            V = null;
            C = 0;
         }

         W = var1;
      }

      int var2 = (int)Math.clamp(Math.ceil(Minecraft.getInstance().getWindow().getGuiScale()), 1.0, 6.0);
      if (var2 == C) {
         return null;
      }

      label60: {
         bw.q var10000 = V;
         if (!var0) {
            if (V == null) {
               break label60;
            }

            var10000 = V;
         }

         if (var0) {
            return var10000;
         }

         if (var10000.T == var2) {
            return V;
         }
      }

      bw.q var3 = null;

      try {
         var3 = new bw.q(var2);
         var1.registerAndLoad(u, var3);
      } catch (RuntimeException var5) {
         if (!var0) {
            if (var3 != null) {
               var3.close();
            }

            C = var2;
            gw.f("Emotes", "Wheel wedge upload failed; drawing plain slot markers", var5);
         }

         return null;
      }

      V = var3;
      gw.a("Emotes", "Prepared wheel wedge at {} pixels per GUI unit", var2);
      return V;
   }

   static void E(GuiGraphicsExtractor param0, double param1, double param3, double param5, int param7, int param8, int param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 00: getstatic com/larpclient/mz.Y Z
      // 03: istore 10
      // 05: iload 10
      // 07: invokestatic com/larpclient/bw.p ()Lcom/larpclient/bw$q;
      // 0a: astore 11
      // 0c: ifne 54
      // 0f: aload 11
      // 11: ifnonnull 43
      // 14: ldc2_w 98.0
      // 17: dload 3
      // 18: dadd
      // 19: dstore 12
      // 1b: aload 0
      // 1c: dload 1
      // 1d: invokestatic java/lang/Math.sin (D)D
      // 20: dload 12
      // 22: dmul
      // 23: invokestatic java/lang/Math.round (D)J
      // 26: l2i
      // 27: dload 1
      // 28: invokestatic java/lang/Math.cos (D)D
      // 2b: dneg
      // 2c: dload 12
      // 2e: dmul
      // 2f: invokestatic java/lang/Math.round (D)J
      // 32: l2i
      // 33: ldc2_w 18.0
      // 36: dload 5
      // 38: dmul
      // 39: invokestatic java/lang/Math.round (D)J
      // 3c: l2i
      // 3d: iload 7
      // 3f: invokestatic com/larpclient/qo.E (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIII)V
      // 42: return
      // 43: aload 0
      // 44: dload 1
      // 45: dload 3
      // 46: dload 5
      // 48: invokestatic com/larpclient/bw.q (Lnet/minecraft/client/gui/GuiGraphicsExtractor;DDD)V
      // 4b: aload 0
      // 4c: aload 11
      // 4e: bipush 0
      // 4f: iload 7
      // 51: invokestatic com/larpclient/bw.B (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lcom/larpclient/bw$q;II)V
      // 54: iload 8
      // 56: bipush 24
      // 58: iload 10
      // 5a: ifne 6e
      // 5d: iushr
      // 5e: ifeq 6a
      // 61: aload 0
      // 62: aload 11
      // 64: bipush 1
      // 65: iload 8
      // 67: invokestatic com/larpclient/bw.B (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lcom/larpclient/bw$q;II)V
      // 6a: iload 9
      // 6c: bipush 24
      // 6e: iushr
      // 6f: ifeq 7b
      // 72: aload 0
      // 73: aload 11
      // 75: bipush 2
      // 76: iload 9
      // 78: invokestatic com/larpclient/bw.B (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lcom/larpclient/bw$q;II)V
      // 7b: aload 0
      // 7c: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 7f: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 82: pop
      // 83: goto 93
      // 86: astore 14
      // 88: aload 0
      // 89: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 8c: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 8f: pop
      // 90: aload 14
      // 92: athrow
      // 93: return
      // try (39 -> 64): 69 null
      // try (69 -> 70): 69 null
   }

   static void C(GuiGraphicsExtractor var0, double var1, double var3, int var5) {
      bw.q var6 = p();
      if (var6 != null && var5 >>> 24 != 0) {
         q(var0, var1, var3, 1.0);

         try {
            B(var0, var6, 2, var5);
         } finally {
            var0.pose().popMatrix();
         }
      }
   }

   private static void q(GuiGraphicsExtractor var0, double var1, double var3, double var5) {
      var0.pose().pushMatrix();
      var0.pose().rotate((float)var1);
      var0.pose().translate(0.0F, (float)(-(var3 + 98.0)));
      var0.pose().scale((float)var5, (float)var5);
      var0.pose().translate(0.0F, 98.0F);
   }

   private static void B(GuiGraphicsExtractor var0, bw.q var1, int var2, int var3) {
      var0.blit(RenderPipelines.GUI_TEXTURED, u, T, -143, 0.0F, var1.c * var2, h, B, var1.I, var1.c, var1.I, var1.c * 3, g5.q(var3));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class q extends ReloadableTexture {
      final int T;
      final int I;
      final int c;

      q(int var1) {
         super(bw.u);
         this.T = var1;
         this.I = bw.h * var1;
         this.c = bw.B * var1;
      }

      public TextureContents loadContents(ResourceManager var1) {
         boolean var10000 = mz.Y;
         NativeImage var3 = new NativeImage(this.I, this.c * 3, false);
         boolean var2 = var10000;

         try {
            int var4 = 0;

            while (var4 < this.c) {
               int var5 = 0;

               while (true) {
                  if (var5 < this.I) {
                     double var6 = bw.T + (var5 + 0.5) / this.T;
                     double var8 = -143.0 + (var4 + 0.5) / this.T;
                     double var10 = bw.M(var6, var8);
                     double var12 = this.T(var10);
                     if (var2) {
                        break;
                     }

                     double var14 = this.T(var10) - this.T(var10 - 1.1);
                     double var16 = Math.min(var12, this.T(Math.hypot(var6, var8) - 138.5));
                     var3.setPixel(var5, var4, (int)Math.round(var12 * 255.0) << 24 | 16777215);
                     var3.setPixel(var5, var4 + this.c, (int)Math.round(Math.max(0.0, var14) * 255.0) << 24 | 16777215);
                     var3.setPixel(var5, var4 + this.c * 2, (int)Math.round(var16 * 255.0) << 24 | 16777215);
                     var5++;
                     if (!var2) {
                        continue;
                     }
                  }

                  var4++;
                  break;
               }

               if (var2) {
                  break;
               }
            }

            return new TextureContents(var3, new TextureMetadataSection(true, true, MipmapStrategy.MEAN, 0.0F));
         } catch (RuntimeException var18) {
            var3.close();
            throw var18;
         }
      }

      private double T(double var1) {
         return Math.clamp(var1 * this.T + 0.5, 0.0, 1.0);
      }
   }
}
