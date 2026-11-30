package com.larpclient;

public final class mj {
   public static final int I = 4;

   private static double V(double var0, double var2) {
      boolean var4 = mz.Y;
      double var10000 = var0;
      if (!var4) {
         if (var0 != 0.0) {
            if (var4) {
               return var2;
            }

            label23:
            if (var2 != 0.0) {
               var10000 = Math.signum(var0);
               double var10001 = var2;
               if (!var4) {
                  if (var10000 != Math.signum(var2)) {
                     break label23;
                  }

                  var10000 = 2.0 * var0 * var2;
                  var10001 = var0 + var2;
               }

               return var10000 / var10001;
            }
         }

         var10000 = 0.0;
      }

      return var10000;
   }

   public static double e(double var0, double var2, double var4, double var6, double var8) {
      var8 = Math.clamp(var8, 0.0, 1.0);
      double var10 = var4 - var2;
      double var12 = V(var2 - var0, var10);
      double var14 = V(var10, var6 - var4);
      double var16 = var8 * var8;
      double var18 = var16 * var8;
      double var20 = (2.0 * var18 - 3.0 * var16 + 1.0) * var2
         + (var18 - 2.0 * var16 + var8) * var12
         + (-2.0 * var18 + 3.0 * var16) * var4
         + (var18 - var16) * var14;
      return Math.clamp(var20, Math.min(var2, var4), Math.max(var2, var4));
   }

   private mj() {
   }
}
