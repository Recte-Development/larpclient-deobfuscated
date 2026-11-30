package com.larpclient;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import net.minecraft.client.Minecraft;

public final class a2 {
   private static  b9 o;
   private static GpuTexture H;
   private static GpuTexture I;
   private static GpuTextureView q;
   private static GpuTextureView E;
   private static GpuTexture z;
   private static GpuTexture Y;
   private static GpuTexture U;
   private static GpuTextureView g;
   private static boolean W;
   private static boolean R;
   private static boolean k;
   private static boolean h;
   private static boolean j;
   private static boolean M;
   private static int f;
   private static final long L = 3000000000L;
   private static long X;
   private static long T;
   private static  String[] a;
   private static  String[] b;

   public static void j() {
      int var0 = gw.v;
      int var10000 = f;
      if (var0 == 0) {
         if (f != bk.U) {
            f = bk.U;
            M = false;
            h = false;
            k = false;

            try {
               p();
            } catch (RuntimeException var2) {
               M = true;
               h = true;
               k = true;
               gw.F(a(-11831, 17021), "Generation cleanup failed; geometric materials retained until resource reload", var2);
            }
         }

         o.i();
         var10000 = (com.larpclient.DecompiledValues.bool(j = (0 != 0)) ? 1 : 0);
         R = false;
      }

      W = com.larpclient.DecompiledValues.bool(var10000);
   }

   public static void Y() {
      int var0 = gw.v;
      if (!M) {
         try {
            GpuTexture var1 = Minecraft.getInstance().gameRenderer.mainRenderTarget().getDepthTexture();
            GpuTexture var10000 = var1;
            if (var0 == 0) {
               if (var1 == null) {
                  return;
               }

               var10000 = U;
            }

            GpuTexture var10001 = var1;
            if (var0 == 0) {
               if (!J(var10000, var1)) {
                  o();
                  U = K("Larp depth before translucent terrain", var1);
                  g = RenderSystem.getDevice().createTextureView(U);
               }

               var10000 = var1;
               var10001 = U;
            }

            X(var10000, var10001);
            j = true;
            q2.U(a(-11839, 8745), 1L);
         } catch (RuntimeException var4) {
            M = true;

            try {
               o();
            } catch (RuntimeException var3) {
               var4.addSuppressed(var3);
            }

            gw.F("Scene resources", "Depth before translucent terrain failed; local glow stays hidden behind glass until resource reload", var4);
         }
      }
   }

   public static GpuTextureView P() {
      return j ? g : null;
   }

   public static void U() {
      o.G();
   }

   public static void Q() {
      o.m();
   }

   public static GpuTextureView C() {
      int var10000 = gw.v;
      W = true;
      int var0 = var10000;
      if (k) {
         return null;
      }

      try {
         GpuTexture var1 = Minecraft.getInstance().gameRenderer.mainRenderTarget().getColorTexture();
         GpuTexture var5 = var1;
         if (var0 == 0) {
            if (var1 == null) {
               return null;
            }

            var5 = H;
         }

         if (var0 == 0) {
            if (!J(var5, var1)) {
               D();
               H = K("Larp shared scene color", var1);
               q = RenderSystem.getDevice().createTextureView(H);
               o.G();
            }

            var5 = var1;
         }

         label53: {
            if (var0 == 0) {
               if (var5 == z) {
                  break label53;
               }

               var5 = var1;
            }

            z = var5;
            o.G();
         }

         b9 var6 = o;
         if (var0 == 0) {
            if (o.z()) {
               return q;
            }

            X(var1, H);
            var6 = o;
         }

         var6.B();
         q2.U("Scene color copies", 1L);
         return q;
      } catch (RuntimeException var4) {
         k = true;

         try {
            D();
         } catch (RuntimeException var3) {
            var4.addSuppressed(var3);
         }

         gw.F("Scene resources", "Color capture failed; geometric materials retained until resource reload", var4);
         return null;
      }
   }

   public static GpuTextureView G() {
      int var10000 = gw.v;
      R = true;
      int var0 = var10000;
      if (h) {
         return null;
      }

      try {
         GpuTexture var1 = Minecraft.getInstance().gameRenderer.mainRenderTarget().getDepthTexture();
         GpuTexture var5 = var1;
         if (var0 == 0) {
            if (var1 == null) {
               return null;
            }

            var5 = I;
         }

         if (var0 == 0) {
            if (!J(var5, var1)) {
               O();
               I = K("Larp shared scene depth", var1);
               E = RenderSystem.getDevice().createTextureView(I);
               o.m();
            }

            var5 = var1;
         }

         label53: {
            if (var0 == 0) {
               if (var5 == Y) {
                  break label53;
               }

               var5 = var1;
            }

            Y = var5;
            o.m();
         }

         b9 var6 = o;
         if (var0 == 0) {
            if (o.X()) {
               return E;
            }

            X(var1, I);
            var6 = o;
         }

         var6.T();
         q2.U("Scene depth copies", 1L);
         return E;
      } catch (RuntimeException var4) {
         h = true;

         try {
            O();
         } catch (RuntimeException var3) {
            var4.addSuppressed(var3);
         }

         gw.F("Scene resources", "Depth capture failed; hard-depth geometry retained until resource reload", var4);
         return null;
      }
   }

   private static boolean J(GpuTexture var0, GpuTexture var1) {
      int var2 = gw.v;
      GpuTexture var10000 = var0;
      if (var2 == 0) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      int var3 = var10000.getWidth(0);
      GpuTexture var10001 = var1;
      if (var2 == 0) {
         if (var3 != var1.getWidth(0)) {
            return false;
         }

         if (var2 != 0) {
            return var0.getFormat() == var1.getFormat();
         }

         var3 = var0.getHeight(0);
         var10001 = var1;
      }

      return var3 != var10001.getHeight(0) ? false : var0.getFormat() == var1.getFormat();
   }

   private static GpuTexture K(String var0, GpuTexture var1) {
      int var2 = gw.v;
      GpuDevice var10000 = RenderSystem.getDevice();
      byte var10003 = (byte)(com.larpclient.DecompiledValues.byteValue(var1.getFormat().hasDepthAspect()));
      if (var2 == 0) {
         var10003 = (byte)(var10003 != 0 ? 8 : 0);
      }

      GpuTexture var3 = var10000.createTexture(var0, 5 | var10003, var1.getFormat(), var1.getWidth(0), var1.getHeight(0), 1, 1);
      gw.a("Scene resources", "Allocated {} {}x{}, {} bytes before alignment", var0, var1.getWidth(0), var1.getHeight(0), L(var3));
      return var3;
   }

   private static void X(GpuTexture var0, GpuTexture var1) {
      if (var0 == var1) {
         throw new IllegalStateException("Scene capture aliases output");
      }

      RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(var0, var1, 0, 0, 0, 0, 0, var0.getWidth(0), var0.getHeight(0));
   }

   private static long L(GpuTexture var0) {
      int var1 = gw.v;
      GpuTexture var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return 0L;
         }

         var10000 = var0;
      }

      return (long)var10000.getWidth(0) * var0.getHeight(0) * var0.getFormat().blockSize();
   }

   public static long a() {
      return L(H) + L(I) + L(U);
   }

   public static void u() {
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
      // 00: getstatic com/larpclient/gw.v I
      // 03: istore 0
      // 04: getstatic com/larpclient/a2.H Lcom/mojang/renderpearl/api/textures/GpuTexture;
      // 07: iload 0
      // 08: ifne 11
      // 0b: ifnonnull 14
      // 0e: getstatic com/larpclient/a2.I Lcom/mojang/renderpearl/api/textures/GpuTexture;
      // 11: ifnull 1a
      // 14: invokestatic java/lang/System.nanoTime ()J
      // 17: goto 1b
      // 1a: lconst_0
      // 1b: lstore 1
      // 1c: getstatic com/larpclient/a2.W Z
      // 1f: iload 0
      // 20: ifne 2d
      // 23: ifeq 2a
      // 26: lload 1
      // 27: putstatic com/larpclient/a2.X J
      // 2a: getstatic com/larpclient/a2.R Z
      // 2d: iload 0
      // 2e: ifne 3b
      // 31: ifeq 38
      // 34: lload 1
      // 35: putstatic com/larpclient/a2.T J
      // 38: getstatic com/larpclient/a2.W Z
      // 3b: iload 0
      // 3c: ifne 58
      // 3f: ifne 55
      // 42: lload 1
      // 43: getstatic com/larpclient/a2.X J
      // 46: lsub
      // 47: ldc2_w 3000000000
      // 4a: lcmp
      // 4b: iload 0
      // 4c: ifne 58
      // 4f: ifle 55
      // 52: invokestatic com/larpclient/a2.D ()V
      // 55: getstatic com/larpclient/a2.R Z
      // 58: iload 0
      // 59: ifne 75
      // 5c: ifne 72
      // 5f: lload 1
      // 60: getstatic com/larpclient/a2.T J
      // 63: lsub
      // 64: ldc2_w 3000000000
      // 67: lcmp
      // 68: iload 0
      // 69: ifne 75
      // 6c: ifle 72
      // 6f: invokestatic com/larpclient/a2.O ()V
      // 72: getstatic com/larpclient/a2.j Z
      // 75: ifne 8a
      // 78: invokestatic com/larpclient/a2.o ()V
      // 7b: goto 8a
      // 7e: astore 3
      // 7f: getstatic com/larpclient/a2.j Z
      // 82: ifne 88
      // 85: invokestatic com/larpclient/a2.o ()V
      // 88: aload 3
      // 89: athrow
      // 8a: goto c9
      // 8d: astore 4
      // 8f: getstatic com/larpclient/a2.R Z
      // 92: iload 0
      // 93: ifne af
      // 96: ifne ac
      // 99: lload 1
      // 9a: getstatic com/larpclient/a2.T J
      // 9d: lsub
      // 9e: ldc2_w 3000000000
      // a1: lcmp
      // a2: iload 0
      // a3: ifne af
      // a6: ifle ac
      // a9: invokestatic com/larpclient/a2.O ()V
      // ac: getstatic com/larpclient/a2.j Z
      // af: ifne c6
      // b2: invokestatic com/larpclient/a2.o ()V
      // b5: goto c6
      // b8: astore 5
      // ba: getstatic com/larpclient/a2.j Z
      // bd: ifne c3
      // c0: invokestatic com/larpclient/a2.o ()V
      // c3: aload 5
      // c5: athrow
      // c6: aload 4
      // c8: athrow
      // c9: sipush -11825
      // cc: sipush 19782
      // cf: invokestatic com/larpclient/a2.a (II)Ljava/lang/String;
      // d2: invokestatic com/larpclient/a2.a ()J
      // d5: invokestatic com/larpclient/q2.i (Ljava/lang/String;J)V
      // d8: return
      // try (37 -> 50): 54 null
      // try (24 -> 37): 61 null
      // try (62 -> 75): 79 null
      // try (79 -> 80): 79 null
   }

   private static void D() {
      GpuTextureView var1 = q;
      int var10000 = gw.v;
      GpuTexture var2 = H;
      q = null;
      H = null;
      int var0 = var10000;
      z = null;

      try {
         label55: {
            GpuTextureView var7 = var1;
            if (var0 == 0) {
               if (var1 == null) {
                  break label55;
               }

               var7 = var1;
            }

            var7.close();
         }
      } finally {
         label49: {
            GpuTexture var6 = var2;
            if (var0 == 0) {
               if (var2 == null) {
                  break label49;
               }

               var6 = var2;
            }

            var6.close();
         }
      }

      o.G();
   }

   private static void O() {
      int var10000 = gw.v;
      GpuTextureView var1 = E;
      GpuTexture var2 = I;
      E = null;
      int var0 = var10000;
      I = null;
      Y = null;

      try {
         label55: {
            GpuTextureView var7 = var1;
            if (var0 == 0) {
               if (var1 == null) {
                  break label55;
               }

               var7 = var1;
            }

            var7.close();
         }
      } finally {
         label49: {
            GpuTexture var6 = var2;
            if (var0 == 0) {
               if (var2 == null) {
                  break label49;
               }

               var6 = var2;
            }

            var6.close();
         }
      }

      o.m();
   }

   private static void o() {
      GpuTextureView var1 = g;
      int var10000 = gw.v;
      GpuTexture var2 = U;
      g = null;
      U = null;
      int var0 = var10000;
      j = false;

      try {
         GpuTextureView var7 = var1;
         if (var0 == 0) {
            if (var1 == null) {
               return;
            }

            var7 = var1;
         }

         var7.close();
      } finally {
         label49: {
            GpuTexture var6 = var2;
            if (var0 == 0) {
               if (var2 == null) {
                  break label49;
               }

               var6 = var2;
            }

            var6.close();
         }
      }
   }

   public static void p() {
      try {
         D();
      } finally {
         try {
            O();
         } finally {
            o();
            o.D();
         }
      }
   }

   private a2() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
