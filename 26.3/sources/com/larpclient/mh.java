package com.larpclient;

public final class mh {
   private double q;
   private double Z;
   private long X;

   public void J(double var1, double var3, long var5, boolean var7) {
      long var13 = 0;
      double var14;
      label42: {
         label44: {
            int var8;
            label45: {
               long var10001;
               label46: {
                  var8 = p4.J;
                  int var10000 = (var7 ? 1 : 0);
                  if (var8 == 0) {
                     if (!var7) {
                        this.q = this.Z = 0.0;
                        this.X = var5;
                        return;
                     }

                     var13 = this.X;
                     var10001 = 0L;
                     if (var8 != 0) {
                        break label46;
                     }

                     long var15;
                     var10000 = (var15 = this.X - 0L) == 0L ? 0 : (var15 < 0L ? -1 : 1);
                  }

                  if (!(var10000 != 0)) {
                     break label44;
                  }

                  var13 = var5;
                  if (var8 != 0) {
                     break label45;
                  }

                  var10001 = this.X;
               }

               if (var13 <= var10001) {
                  break label44;
               }

               var13 = var5 - this.X;
            }

            if (var8 == 0) {
               if (var13 > 500000000L) {
                  break label44;
               }

               var13 = var5 - this.X;
            }

            var14 = var13 / 1.0E9;
            break label42;
         }

         var14 = 0.0;
      }

      double var9 = var14;
      this.X = var5;
      double var11 = 1.0 - Math.exp(-Math.min(0.1, var9) / 0.16);
      this.q = this.q + (Q(var1) - this.q) * var11;
      this.Z = this.Z + (Q(var3) - this.Z) * var11;
   }

   private static double Q(double var0) {
      int var2 = p4.J;
      double var10000 = var0;
      if (var2 == 0) {
         var10000 = Double.isFinite(var0) ? Math.clamp(var0, -1.0, 1.0) : 0.0;
      }

      return var10000;
   }

   public double I() {
      return this.q;
   }

   public double h() {
      return this.Z;
   }
}
