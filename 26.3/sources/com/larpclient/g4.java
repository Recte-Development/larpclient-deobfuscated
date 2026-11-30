package com.larpclient;

public final class g4 {
   private double J;
   private double Z;
   private double L;
   private double N;
   private int n;

   public void c(double var1, double var3) {
      this.J = this.L = var1;
      this.Z = this.N = var3;
      this.n = 0;
   }

   public ry.c t(double var1, double var3, boolean var5, double var6) {
      int var12 = 0;
      boolean var8;
      label72: {
         label75: {
            g4 var11;
            label76: {
               label77: {
                  label78: {
                     var8 = mz.Y;
                     int var10000 = (com.larpclient.DecompiledValues.integer(var5));
                     if (!var8) {
                        if (var5 == false) {
                           break label75;
                        }

                        var11 = this;
                        if (var8) {
                           break label78;
                        }

                        var10000 = this.n;
                     }

                     if (var10000 == 0) {
                        double var14;
                        var12 = (var14 = Math.max(Math.abs(var1 - this.L), Math.abs(var3 - this.N)) - 2.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
                        if (var8) {
                           break label77;
                        }

                        if (var12 > 0) {
                           double var15;
                           int var10001 = (var15 = Math.abs(var1 - this.L) - Math.abs(var3 - this.N)) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
                           if (!var8) {
                              var10001 = var10001 >= 0 ? 1 : 2;
                           }

                           this.n = var10001;
                        }
                     }

                     var11 = this;
                  }

                  if (var8) {
                     break label76;
                  }

                  var12 = var11.n;
               }

               if (var12 == 1) {
                  var3 = this.N;
               }

               var11 = this;
            }

            if (!var8) {
               if (var11.n != 2) {
                  break label72;
               }

               var11 = this;
            }

            var1 = var11.L;
            if (!var8) {
               break label72;
            }
         }

         this.n = 0;
      }

      double var9 = 1.0 - Math.pow(0.85, Math.clamp(var6, 0.0, 0.25) * 60.0);
      this.J = this.J + (var1 - this.J) * var9;
      this.Z = this.Z + (var3 - this.Z) * var9;
      double var13 = var1;
      if (!var8) {
         if (Math.abs(var1 - this.J) < 0.25) {
            this.J = var1;
         }

         var13 = Math.abs(var3 - this.Z);
      }

      if (var13 < 0.25) {
         this.Z = var3;
      }

      return new ry.c((int)Math.round(this.J), (int)Math.round(this.Z), -1, -1);
   }

   public static double S(ry.g var0, double var1, double var3) {
      boolean var10000 = mz.Y;
      double var6 = (var1 - var0.mouseX()) / Math.max(20.0, var0.bounds().width() / var0.initialScale());
      boolean var5 = var10000;
      double var8 = (var3 - var0.mouseY()) / Math.max(20.0, var0.bounds().height() / var0.initialScale());
      double var10 = var0.initialScale();
      double var10001 = var6;
      if (!var5) {
         var10001 = Math.abs(var6) > Math.abs(var8) ? var6 : var8;
      }

      return Math.clamp(Math.round((var10 + var10001) / 0.02) * 0.02, 0.2, 4.0);
   }
}
