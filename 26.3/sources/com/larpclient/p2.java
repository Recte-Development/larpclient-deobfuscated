package com.larpclient;

public final class p2 {
   public static final int G = 6;
   public static final int J = 96;
   public static final int k = 18;
   public static final int b = 4;
   private static final double[] t = new double[]{0.0, 0.67, 0.9, 0.975, 1.0};
   private static final double[] X = new double[]{0.0, 0.08, 0.5, 1.0, 0.35};
   public static final int r = -16185079;
   private final re O = new re();
   private double L;

   public void d(long var1, boolean var3, double var4) {
      double var7;
      byte var10002;
      label22: {
         label24: {
            int var10000 = p4.J;
            var7 = this.O.P();
            int var6 = var10000;
            var10002 = (byte)(var3 ? 1 : 0);
            if (var6 == 0) {
               if ((var3 ? 1 : 0) == 0) {
                  break label24;
               }

               double var9;
               var10002 = (byte)((var9 = var4 - 0.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1));
            }

            if (var6 != 0) {
               break label22;
            }

            if (var10002 > 0) {
               var10002 = 1;
               break label22;
            }
         }

         var10002 = 0;
      }

      this.O.g(var1, (boolean)(var10002 != 0));
      this.L = this.L + (this.O.P() - var7) * Math.clamp(var4, 0.0, 1.0);
   }

   public double Y() {
      return this.L;
   }

   public static double n(int var0, int var1) {
      return Math.max(0.0, Math.min(var0 * 0.34, (var0 - hb.calculate(var0, var1).menuWidth()) / 2.0 - 18.0));
   }

   public static double Q(double var0, double var2, int var4, boolean var5) {
      double var6 = var5 ? 1.8 : 0.0;
      double var8 = 0.7 + 0.15 * Math.sin(var0 * 4.5 + var2 * 0.075 + var6) + 0.08 * Math.sin(var0 * 8.2 - var2 * 0.045 + var6 * 0.6 + var4 * 0.19);
      return var8 * (1.0 - var4 * 0.133);
   }

   public static int B(double var0, int var2, boolean var3) {
      return X(var0, var2, var3, 1.0);
   }

   public static double c(int var0) {
      return t[var0];
   }

   public static int X(double var0, int var2, boolean var3, double var4) {
      int var6 = p4.J;
      double var10002 = var0;
      double var10003 = 3.8;
      if (var6 == 0) {
         var10002 = var0 * 3.8;
         var10003 = var3 ? 1.5 : -0.6;
      }

      double var7 = 0.5 + 0.5 * Math.cos(var10002 + var10003);
      double var9 = 0.0;
      int var11 = 1;

      double var10000;
      while (true) {
         label34:
         if (var11 < t.length) {
            var10000 = var4;
            if (var6 != 0) {
               break;
            }

            label31: {
               double[] var10001 = t;
               if (var6 == 0) {
                  if (!(var4 <= t[var11])) {
                     break label31;
                  }

                  var10000 = var4 - t[var11 - 1];
                  var10001 = t;
               }

               double var12 = Math.clamp(var10000 / (var10001[var11] - t[var11 - 1]), 0.0, 1.0);
               var9 = X[var11 - 1] + (X[var11] - X[var11 - 1]) * var12;
               if (var6 == 0) {
                  break label34;
               }
            }

            var11++;
            if (var6 == 0) {
               continue;
            }
         }

         var10000 = 8.0 + var2 * 0.65 + var7 * 2.0;
         break;
      }

      double var16 = var10000;
      double var13 = 17.0 + var2 * 2.4 + var7 * (9.0 + var2 * 0.6);
      int var15 = (int)Math.round(var16 + (var13 - var16) * var9);
      return 0xFF000000 | var15 << 16 | var15 << 8 | var15;
   }

   public p2.s p(int var1, int var2, int var3) {
      return w(var1, var2, var3, this.L);
   }

   public static p2.s w(int var0, int var1, int var2, double var3) {
      int var5 = p4.J;
      int var10000 = var0;
      if (var5 == 0) {
         var10000 = var0 % 2 != 0 ? 1 : 0;
      }

      int var6 = var10000;
      double var7 = 0.25 + l(var0, 3) * 0.75;
      double var9 = 8.0 + var7 * 15.0;
      double var11 = n(var1, var2);
      double var13 = var9 * 0.72;
      double var29 = var11;
      double var10001 = var13 * 2.0;
      double var10002 = 6.0;
      if (var5 == 0) {
         if (var11 < var10001 + 6.0) {
            return new p2.s(0.0, 0.0, var9, 0.0, 0.0);
         }

         var29 = (var0 / 2 + l(var0, 7) * 0.45) / 9.0;
         var10001 = var3;
         var10002 = 0.008 + var7 * 0.009;
      }

      double var15;
      double var17;
      double var23;
      label34: {
         var15 = re.z(var29 + var10001 * var10002);
         var17 = -var13 + var15 * (var2 + var13 * 2.0);
         double var19 = 0.12 + l(var0, 11) * 0.68;
         double var21 = Math.sin(var3 * 0.13 + var0 * 1.7) * var11 * 0.035;
         var23 = Math.clamp(var11 * var19 + var21, var13 + 2.0, var11 - var13 - 2.0);
         var10000 = var6;
         if (var5 == 0) {
            if (var6 == 0) {
               break label34;
            }

            var10000 = var1;
         }

         var23 = var10000 - var23;
      }

      double var25 = Math.clamp(var15 * 12.0, 0.0, 1.0) * Math.clamp((1.0 - var15) * 12.0, 0.0, 1.0);
      var10000 = var0;
      if (var5 == 0) {
         var10000 = var0 % 3 == 0 ? -1 : 1;
      }

      double var27 = var10000 * (0.1 + l(var0, 17) * 0.12);
      return new p2.s(var23, var17, var9, l(var0, 19) * Math.PI * 2.0 + var3 * var27, (0.09 + var7 * 0.17) * var25);
   }

   private static double l(int var0, int var1) {
      long var2 = (var0 + 1L) * 1103515245L + var1 * 12345L;
      var2 = (var2 ^ var2 >>> 16) * 73244475L;
      return (var2 & 16777215L) / 1.6777216E7;
   }

   public record s(double x, double y, double size, double rotation, double alpha) {
   }
}
