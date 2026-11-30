package com.larpclient.loader.features.q2;

import java.util.Random;

public final class bn {
   private final int[] P = new int[512];

   public bn() {
      this(System.currentTimeMillis());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public bn(long var1) {
      int[] var9 = null;
      int var10000 = f.p;
      Random var4 = new Random(var1);
      int[] var5 = new int[256];
      int var3 = var10000;
      int var6 = 0;

      while (true) {
         if (var6 < 256) {
            var9 = var5;
            if (var3 != 0) {
               break;
            }

            var5[var6] = var6++;
            if (var3 == 0) {
               continue;
            }
         }

         var6 = 0;

         label30: {
            while (var6 < 256) {
               int var7 = var4.nextInt(256 - var6) + var6;
               int var8 = var5[var6];
               if (var3 != 0) {
                  break label30;
               }

               var5[var6] = var5[var7];
               var5[var7] = var8;
               var6++;
               if (var3 != 0) {
                  break;
               }
            }

            var6 = 0;
         }

         if (var6 >= 256) {
            return;
         }

         var9 = this.P;
         break;
      }

      while (true) {
         var9[var6] = this.P[var6 + 256] = var5[var6];
         if (var3 != 0 || ++var6 >= 256) {
            return;
         }

         var9 = this.P;
      }
   }

   public double A(double var1, double var3, double var5) {
      int var9 = (int)Math.floor(var1) & 0xFF;
      int var10 = (int)Math.floor(var3) & 0xFF;
      int var11 = (int)Math.floor(var5) & 0xFF;
      var1 -= Math.floor(var1);
      var3 -= Math.floor(var3);
      int var10000 = f.p;
      var5 -= Math.floor(var5);
      double var12 = K(var1);
      int var7 = var10000;
      double var14 = K(var3);
      double var16 = K(var5);
      int var18 = this.P[var9] + var10;
      int var19 = this.P[var18] + var11;
      int var20 = this.P[var18 + 1] + var11;
      int var21 = this.P[var9 + 1] + var10;
      int var22 = this.P[var21] + var11;
      int var23 = this.P[var21 + 1] + var11;
      double var28 = m(
         var16,
         m(
            var14,
            m(var12, f(this.P[var19], var1, var3, var5), f(this.P[var22], var1 - 1.0, var3, var5)),
            m(var12, f(this.P[var20], var1, var3 - 1.0, var5), f(this.P[var23], var1 - 1.0, var3 - 1.0, var5))
         ),
         m(
            var14,
            m(var12, f(this.P[var19 + 1], var1, var3, var5 - 1.0), f(this.P[var22 + 1], var1 - 1.0, var3, var5 - 1.0)),
            m(var12, f(this.P[var20 + 1], var1, var3 - 1.0, var5 - 1.0), f(this.P[var23 + 1], var1 - 1.0, var3 - 1.0, var5 - 1.0))
         )
      );
      if (var7 != 0) {
         int var8 = bw.W;
         bw.W = ++var8;
      }

      return var28;
   }

   private static double K(double var0) {
      return var0 * var0 * var0 * (var0 * (var0 * 6.0 - 15.0) + 10.0);
   }

   private static double m(double var0, double var2, double var4) {
      return var2 + var0 * (var4 - var2);
   }

   private static double f(int var0, double var1, double var3, double var5) {
      int var8;
      double var9;
      double var13;
      label45: {
         var8 = var0 & 15;
         int var7 = f.p;
         var9 = var8 < 8 ? var1 : var3;
         int var10000 = var8;
         if (var7 == 0) {
            if (var8 < 4) {
               var13 = var3;
               break label45;
            }

            var10000 = var8;
         }

         label35: {
            if (var7 == 0) {
               if (var10000 == 12) {
                  break label35;
               }

               var10000 = var8;
            }

            if (var10000 != 14) {
               var13 = var5;
               break label45;
            }
         }

         var13 = var1;
      }

      double var11 = var13;
      return ((var8 & 1) == 0 ? var9 : -var9) + ((var8 & 2) == 0 ? var11 : -var11);
   }
}
