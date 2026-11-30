package com.larpclient;

public final class hn {
   public static final int Z = 6;
   private static final double[] K = new double[]{0.0, 1.15, 0.0, 0.0, -0.8, 0.0, -0.5, 0.0, 0.0, 0.0, 0.0, -0.32, 0.6, 0.1, 0.0, 0.0, 0.0, 0.4};
   private static final int[][] r = new int[][]{{0, 3, 2}, {0, 4, 3}, {0, 5, 4}, {0, 2, 5}, {1, 2, 3}, {1, 3, 4}, {1, 4, 5}, {1, 5, 2}};

   public static int Z() {
      return r.length;
   }

   public static int a(int var0, int var1) {
      int var2 = gw.v;
      int[] var10000 = r[var0];
      int var10001 = var1;
      if (var2 == 0) {
         var10001 = var1 == 3 ? 2 : var1;
      }

      return var10000[var10001];
   }

   public static double K(double var0, double var2, double var4) {
      double var18 = 0;
      int var10000 = gw.v;
      double var7 = Math.cos(var2);
      double var9 = Math.sin(var2);
      double var11 = Math.cos(var4);
      double var13 = Math.sin(var4);
      int var6 = var10000;
      double var15 = 0.0;
      byte var17 = 0;

      double var10001;
      while (true) {
         if (var17 < K.length) {
            var18 = var15;
            var10001 = K[var17] * var13 + K[var17 + 1] * var11;
            if (var6 != 0) {
               break;
            }

            var15 = Math.min(var15, var10001 * var7 - K[var17 + 2] * var9);
            var17 += 3;
            if (var6 == 0) {
               continue;
            }
         }

         var18 = -var15;
         var10001 = var0;
         break;
      }

      return var18 * var10001;
   }

   public static void b(double[] var0, double var1, double var3, double var5, double var7) {
      double var10 = Math.cos(var3);
      double var12 = Math.sin(var3);
      int var10000 = gw.v;
      double var14 = Math.cos(var5);
      double var16 = Math.sin(var5);
      int var9 = var10000;
      double var18 = Math.cos(var7);
      double var20 = Math.sin(var7);
      byte var22 = 0;

      while (var22 < K.length) {
         double var23 = K[var22] * var18 - K[var22 + 1] * var20;
         double var25 = K[var22] * var20 + K[var22 + 1] * var18;
         double var27 = var25 * var16 + K[var22 + 2] * var14;
         var25 = var25 * var14 - K[var22 + 2] * var16;
         var0[var22] = (var23 * var10 + var27 * var12) * var1;
         var0[var22 + 1] = var25 * var1;
         var0[var22 + 2] = (-var23 * var12 + var27 * var10) * var1;
         var22 += 3;
         if (var9 != 0) {
            break;
         }
      }
   }

   public static int b(double[] var0, int var1, int var2) {
      int var4 = r[var1][0] * 3;
      int var5 = r[var1][1] * 3;
      int var6 = r[var1][2] * 3;
      double var7 = var0[var5] - var0[var4];
      double var9 = var0[var5 + 1] - var0[var4 + 1];
      double var11 = var0[var5 + 2] - var0[var4 + 2];
      double var13 = var0[var6] - var0[var4];
      double var15 = var0[var6 + 1] - var0[var4 + 1];
      double var17 = var0[var6 + 2] - var0[var4 + 2];
      double var19 = var9 * var17 - var11 * var15;
      double var21 = var11 * var13 - var7 * var17;
      double var23 = var7 * var15 - var9 * var13;
      int var3 = gw.v;
      double var25 = 0.68
         + 0.32 * Math.max(0.0, (var19 * 0.3 + var21 * 0.8 + var23 * 0.52) / Math.max(1.0E-12, Math.sqrt(var19 * var19 + var21 * var21 + var23 * var23)));
      int var27 = var2 & 0xFF000000;
      byte var28 = 0;

      int var10000;
      while (true) {
         if (var28 <= 16) {
            var10000 = var27;
            if (var3 != 0) {
               break;
            }

            var27 |= (int)((var2 >>> var28 & 0xFF) * var25) << var28;
            var28 += 8;
            if (var3 == 0) {
               continue;
            }
         }

         var10000 = var27;
         break;
      }

      return var10000;
   }

   private hn() {
   }
}
