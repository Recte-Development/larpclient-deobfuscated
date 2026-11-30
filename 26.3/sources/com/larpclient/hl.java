package com.larpclient;

import net.minecraft.util.Mth;

public final class hl {
   public static final double j = 0.08;
   public static final double Y = 0.01;

   public static double r(float var0, float var1) {
      return Mth.sin(-var0 * (float) (Math.PI / 180.0)) * Mth.cos(var1 * (float) (Math.PI / 180.0));
   }

   public static double I(float var0) {
      return -Mth.sin(var0 * (float) (Math.PI / 180.0));
   }

   public static double g(float var0, float var1) {
      return Mth.cos(-var0 * (float) (Math.PI / 180.0)) * Mth.cos(var1 * (float) (Math.PI / 180.0));
   }

   public static void p(hl.g var0, double var1) {
      double var25 = 0;
      boolean var3;
      double var4;
      double var6;
      float var8;
      double var9;
      double var11;
      double var15;
      double var17;
      double var19;
      int var24;
      var4 = r(var0.i, var0.s);
      var6 = g(var0.i, var0.s);
      boolean var10000 = hu.g.T;
      var8 = var0.s * (float) (Math.PI / 180.0);
      var9 = Math.sqrt(var4 * var4 + var6 * var6);
      var11 = Math.sqrt(var0.D * var0.D + var0.k * var0.k);
      double var13 = Mth.square(Math.cos(var8));
      var15 = var0.D;
      var17 = var0.N + var1 * (-1.0 + var13 * 0.75);
      var3 = var10000;
      var19 = var0.k;
      double var26;
      var24 = (var26 = var17 - 0.0) == 0.0 ? 0 : (var26 < 0.0 ? -1 : 1);
      label45:
      if (!var3) {
         if (var24 < 0) {
            double var27;
            var24 = (var27 = var9 - 0.0) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1);
            if (var3) {
               break label45;
            }

            if (var24 > 0) {
               double var21 = var17 * -0.1 * var13;
               var15 += var4 * var21 / var9;
               var17 += var21;
               var19 += var6 * var21 / var9;
            }
         }

         float var28;
         var24 = (var28 = var8 - 0.0F) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
      }

      label38: {
         label48: {
            if (!var3) {
               double var10001;
               label49: {
                  if (var24 < 0) {
                     var25 = var9;
                     var10001 = 0.0;
                     if (var3) {
                        break label49;
                     }

                     if (var9 > 0.0) {
                        double var23 = var11 * -Mth.sin(var8) * 0.04;
                        var15 += -var4 * var23 / var9;
                        var17 += var23 * 3.2;
                        var19 += -var6 * var23 / var9;
                     }
                  }

                  var25 = var9;
                  if (var3) {
                     break label48;
                  }

                  var10001 = 0.0;
               }

               double var29;
               var24 = (var29 = var25 - var10001) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
            }

            if (var24 <= 0) {
               break label38;
            }

            var15 += (var4 / var9 * var11 - var15) * 0.1;
            var25 = var19 + (var6 / var9 * var11 - var19) * 0.1;
         }

         var19 = var25;
      }

      var0.D = var15 * 0.99F;
      var0.N = var17 * 0.98F;
      var0.k = var19 * 0.99F;
   }

   public static void C(hl.g var0) {
      double var1 = r(var0.i, var0.s);
      double var3 = I(var0.s);
      double var5 = g(var0.i, var0.s);
      var0.D = var0.D + (var1 * 0.1 + (var1 * 1.5 - var0.D) * 0.5);
      var0.N = var0.N + (var3 * 0.1 + (var3 * 1.5 - var0.N) * 0.5);
      var0.k = var0.k + (var5 * 0.1 + (var5 * 1.5 - var0.k) * 0.5);
   }

   public static void h(hl.g var0) {
      var0.C = var0.C + var0.D;
      var0.I = var0.I + var0.N;
      var0.Q = var0.Q + var0.k;
   }

   public static int u(int var0) {
      return 10 * (1 + Math.max(0, var0)) + 5;
   }

   public static float C(double var0, double var2, double var4, double var6) {
      return (float)Math.toDegrees(Math.atan2(-(var4 - var0), var6 - var2));
   }

   public static float Y(float var0, float var1, float var2) {
      float var3 = Mth.wrapDegrees(var1 - var0);
      float var4 = Math.min(Math.abs(var3), Math.max(0.5F, Math.min(var2, Math.abs(var3) * 0.45F)));
      return var0 + Math.copySign(var4, var3);
   }

   private hl() {
   }

   public static final class g {
      public double C;
      public double I;
      public double Q;
      public double D;
      public double N;
      public double k;
      public float i;
      public float s;

      public hl.g Y(double var1, double var3, double var5, double var7, double var9, double var11, float var13, float var14) {
         this.C = var1;
         this.I = var3;
         this.Q = var5;
         this.D = var7;
         this.N = var9;
         this.k = var11;
         this.i = var13;
         this.s = var14;
         return this;
      }

      public hl.g L(hl.g var1) {
         return this.Y(var1.C, var1.I, var1.Q, var1.D, var1.N, var1.k, var1.i, var1.s);
      }

      public double f() {
         return Math.sqrt(this.D * this.D + this.k * this.k);
      }
   }
}
