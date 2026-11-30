package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.joml.Matrix4f;

public final class mm {
   private static final int P = 64;
   private static final int t = 3;
   public static final List<mm.q> X = I();
   private static final double[] B = new double[65];
   private static final double[] w = new double[65];

   private static mm.f A(double var0, int var2, double var3) {
      double var5 = var2 * Math.PI * 2.0 / 64.0;
      double var7 = Math.cos(var5);
      double var9 = Math.sin(var5);
      double var11 = 0.76 + 0.18 * Math.max(0.0, -0.6 * var7 + 0.8 * var9);
      return new mm.f(var7 * var0, var3, var9 * var0, var0, var11);
   }

   private static List<mm.q> I() {
      ArrayList var0 = new ArrayList();

      for (int var1 = 0; var1 < 3; var1++) {
         double var2 = var1 / 3.0;
         double var4 = (var1 + 1) / 3.0;

         for (int var6 = 0; var6 < 64; var6++) {
            var0.add(new mm.q(A(var2, var6, 1.0 - var2), A(var4, var6, 1.0 - var4), A(var4, var6 + 1, 1.0 - var4), A(var2, var6 + 1, 1.0 - var2), false));
         }
      }

      for (int var7 = 0; var7 < 64; var7++) {
         var0.add(new mm.q(A(0.96, var7, -0.022), A(1.0, var7, 0.0), A(1.0, var7 + 1, 0.0), A(0.96, var7 + 1, -0.022), true));
      }

      return List.copyOf(var0);
   }

   public static int S(int var0, double var1) {
      return var0 & 0xFF000000 | (int)((var0 >>> 16 & 0xFF) * var1) << 16 | (int)((var0 >>> 8 & 0xFF) * var1) << 8 | (int)((var0 & 0xFF) * var1);
   }

   public static void y(com.larpclient.bh var0, Matrix4f var1, double var2, double var4, double var6, int var8, int var9, boolean var10) {
      int var10000 = __$h.e;
      var0.blend(((com.larpclient.h0.q)null).m);
      Iterator var12 = X.iterator();
      int var11 = var10000;

      while (true) {
         if (var12.hasNext()) {
            mm.q var13 = (mm.q)var12.next();
            if (var11 != 0) {
               break;
            }

            S(var0, var1, var13.a, var13.brim, var2, var4, var6, var8, var9);
            S(var0, var1, var13.b, var13.brim, var2, var4, var6, var8, var9);
            S(var0, var1, var13.c, var13.brim, var2, var4, var6, var8, var9);
            S(var0, var1, var13.d, var13.brim, var2, var4, var6, var8, var9);
            if (var11 == 0) {
               continue;
            }
         }

         if (!var10) {
            return;
         }

         var0.blend(((com.larpclient.h0.q)null).q);
         D(var0, var1, var2, var6, 0.014, gb.b(var9, 0.22));
         D(var0, var1, var2, var6, 0.004, gb.o(var9, var9 & 0xFF000000 | 16777215, 0.52));
         var0.blend(((com.larpclient.h0.q)null).m);
         break;
      }
   }

   private static void D(com.larpclient.bh var0, Matrix4f var1, double var2, double var4, double var6, int var8) {
      float var10 = (float)(-0.503 - var4);
      int var9 = __$h.e;
      int var11 = 0;

      while (var11 < 64) {
         var0.modelVertex(var1, (float)(B[var11] * (var2 - var6)), var10, (float)(w[var11] * (var2 - var6)), var8);
         var0.modelVertex(var1, (float)(B[var11] * (var2 + var6)), var10, (float)(w[var11] * (var2 + var6)), var8);
         var0.modelVertex(var1, (float)(B[var11 + 1] * (var2 + var6)), var10, (float)(w[var11 + 1] * (var2 + var6)), var8);
         var0.modelVertex(var1, (float)(B[var11 + 1] * (var2 - var6)), var10, (float)(w[var11 + 1] * (var2 - var6)), var8);
         var11++;
         if (var9 != 0) {
            break;
         }
      }
   }

   private static void S(com.larpclient.bh var0, Matrix4f var1, mm.f var2, boolean var3, double var4, double var6, double var8, int var10, int var11) {
      int var14;
      label14: {
         int var12 = __$h.e;
         var14 = (var3 ? 1 : 0);
         if (var12 == 0) {
            if (var3 != false) {
               var14 = S(var11, 0.58);
               break label14;
            }

            var14 = gb.o(var10, var11, var2.radius);
         }

         var14 = S(var14, var2.light);
      }

      int var13 = var14;
      U(var0, var1, var2, var4, var6, var8, var13);
   }

   private static void U(com.larpclient.bh var0, Matrix4f var1, mm.f var2, double var3, double var5, double var7, int var9) {
      var0.modelVertex(var1, (float)(var2.x * var3), (float)(-0.5 - var7 - var2.rise * var5), (float)(var2.z * var3), var9);
   }

   private mm() {
   }

   static {
      for (int var0 = 0; var0 <= 64; var0++) {
         B[var0] = Math.cos(var0 * Math.PI * 2.0 / 64.0);
         w[var0] = Math.sin(var0 * Math.PI * 2.0 / 64.0);
      }
   }

   public record f(double x, double rise, double z, double radius, double light) {
   }

   public record q(mm.f a, mm.f b, mm.f c, mm.f d, boolean brim) {
   }
}
