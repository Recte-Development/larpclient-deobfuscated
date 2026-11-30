package com.larpclient;

public final class ks {
   public static final int h = 5;
   public static final int N = 20;
   public static final int l = 18;
   public static final double o = 0.421875;
   private static final int[][] H = new int[18][4];

   private ks() {
   }

   public static int D(int var0, int var1) {
      return H[var0][var1];
   }

   public static boolean k(int var0) {
      int var1 = gw.v;
      int var10000 = var0;
      if (var1 == 0) {
         if (var0 < 16) {
            if (var1 != 0) {
               return (var0 != 0);
            }

            if (var0 % 4 < 2) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public static double b(int var0, int var1) {
      int var2 = gw.v;
      int var10000 = var0;
      if (var2 == 0) {
         if (k(var0)) {
            return 0.0014204545454545455;
         }

         var10000 = D(var0, var1) / 4;
      }

      int var3 = var10000;
      return var0 % 4 == 0 ? (8.5 + var3 * 511.0 / 4.0) / 1056.0 : (536.5 + (4 - var3) * 511.0 / 4.0) / 1056.0;
   }

   public static double z(int var0, int var1) {
      int var2 = gw.v;
      int var10000 = var0;
      if (var2 == 0) {
         if (k(var0)) {
            return 0.005859375;
         }

         var10000 = D(var0, var1) % 2;
      }

      return (var10000 == 1 ? 20.5 : 235.5) / 256.0;
   }

   public static int C(double[] var0, int var1, int var2) {
      int var3 = D(var1, 0) * 3;
      int var4 = D(var1, 1) * 3;
      int var5 = D(var1, 2) * 3;
      double var6 = var0[var4] - var0[var3];
      double var8 = var0[var4 + 1] - var0[var3 + 1];
      double var10 = var0[var4 + 2] - var0[var3 + 2];
      double var12 = var0[var5] - var0[var3];
      double var14 = var0[var5 + 1] - var0[var3 + 1];
      double var16 = var0[var5 + 2] - var0[var3 + 2];
      double var18 = var8 * var16 - var10 * var14;
      double var20 = var10 * var12 - var6 * var16;
      double var22 = var6 * var14 - var8 * var12;
      double var24 = Math.sqrt(var18 * var18 + var20 * var20 + var22 * var22);
      double var26 = Math.max(0.0, (-var18 * 0.3 + var20 * 0.8 + var22 * 0.5) / (var24 * Math.sqrt(0.98)));
      int var28 = gb.o(var2, var2 & 0xFF000000, 1.0 - (k(var1) ? 0.6 + 0.2 * var26 : 0.72 + 0.28 * var26));
      return var2 & 0xFF000000 | var28 & 16777215;
   }

   public static void H(double[] var0, double var1, double[] var3) {
      int var5 = 0;
      int var4 = gw.v;

      label45:
      while (true) {
         int var10000 = var5;

         label43:
         while (var10000 < 5) {
            double var6 = (var5 * 0.5 - 1.0) * var1;
            int var8 = 0;

            while (var8 < 4) {
               var10000 = var5 * 4 + var8;
               if (var4 != 0) {
                  continue label43;
               }

               int var9 = var10000 * 3;
               var0[var9] = var6;
               int var10001 = var9;
               int var10002 = 1;
               if (var4 == 0) {
                  var10001 = var9 + 1;
                  var10002 = var8 % 2 == 0 ? -1 : 1;
               }

               var0[var10001] = var10002 * var1 * 0.421875;
               var10001 = var9 + 2;
               double var11 = var3[var5];
               int var10003 = var8;
               if (var4 == 0) {
                  var10003 = var8 < 2 ? 1 : -1;
               }

               var0[var10001] = var11 + var10003 * var1 * 0.004;
               var8++;
               if (var4 != 0) {
                  break;
               }
            }

            var5++;
            if (var4 != 0) {
               return;
            }
            continue label45;
         }

         return;
      }
   }

   public static void v(double[] var0, double var1, double var3, double var5, double var7, double var9) {
      double var12 = Math.cos(var3);
      int var10000 = gw.v;
      double var14 = Math.sin(var3);
      double var16 = Math.cos(var5);
      double var18 = Math.sin(var5);
      int var11 = var10000;
      double var20 = Math.cos(var7);
      double var22 = Math.sin(var7);
      int var24 = 0;

      while (var24 < 5) {
         double var25 = (var24 * 0.5 - 1.0) * var1;
         double var27 = Math.sin(var24 * Math.PI / 4.0 + var9) * var1 * 0.1;
         int var29 = 0;

         while (true) {
            if (var29 < 4) {
               if (var11 != 0) {
                  break;
               }

               var10000 = var29;
               if (var11 == 0) {
                  var10000 = var29 % 2 == 0 ? -1 : 1;
               }

               double var30 = var10000 * var1 * 0.421875;
               int var10001 = var29;
               if (var11 == 0) {
                  var10001 = var29 < 2 ? 1 : -1;
               }

               double var32 = var27 + var10001 * var1 * 0.004;
               double var34 = var20 * var25 - var22 * var30;
               double var36 = var22 * var25 + var20 * var30;
               double var38 = var16 * var36 - var18 * var32;
               double var40 = var18 * var36 + var16 * var32;
               int var42 = (var24 * 4 + var29) * 3;
               var0[var42] = var12 * var34 + var14 * var40;
               var0[var42 + 1] = var38;
               var0[var42 + 2] = -var14 * var34 + var12 * var40;
               var29++;
               if (var11 == 0) {
                  continue;
               }
            }

            var24++;
            break;
         }

         if (var11 != 0) {
            break;
         }
      }
   }

   static {
      for (int var0 = 0; var0 < 4; var0++) {
         int var1 = var0 * 4;
         int var2 = var1 + 4;
         H[var0 * 4] = new int[]{var1, var2, var2 + 1, var1 + 1};
         H[var0 * 4 + 1] = new int[]{var1 + 3, var2 + 3, var2 + 2, var1 + 2};
         H[var0 * 4 + 2] = new int[]{var1 + 1, var2 + 1, var2 + 3, var1 + 3};
         H[var0 * 4 + 3] = new int[]{var1 + 2, var2 + 2, var2, var1};
      }

      H[16] = new int[]{0, 1, 3, 2};
      H[17] = new int[]{18, 19, 17, 16};
   }
}
