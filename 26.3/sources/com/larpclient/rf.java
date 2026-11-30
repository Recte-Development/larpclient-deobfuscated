package com.larpclient;

public final class rf {
   public static final int F = 120;
   private final double[] T = new double[120];
   private int C;
   private int l;
   private double c;
   private double X;
   private double Z;
   private Object G;
   private Object x;
   private boolean y;

   public void E() {
      this.C = this.l = 0;
      this.c = 0.0;
      this.y = false;
      this.G = this.x = null;
   }

   public void t() {
      this.y = false;
   }

   public void A(Object var1, Object var2, double var3, double var5, double var7) {
      rf var16 = null;
      rf var19 = null;
      label96: {
         boolean var9 = mz.Y;
         double var10000 = (double)var1;
         if (!var9) {
            if (var1 == null) {
               break label96;
            }

            var10000 = (double)var2;
         }

         label91:
         if (var10000 != null) {
            var10000 = var3;
            if (!var9) {
               if (!Double.isFinite(var3)) {
                  break label91;
               }

               var10000 = var5;
            }

            label99: {
               if (!var9) {
                  if (!Double.isFinite(var10000)) {
                     break label91;
                  }

                  var10000 = var7;
                  if (var9) {
                     break label99;
                  }
               }

               if (!Double.isFinite(var10000)) {
                  break label91;
               }

               var10000 = var7;
            }

            if (!(var10000 <= 0.0)) {
               label73: {
                  label72: {
                     rf var15 = this;
                     if (!var9) {
                        if (this.G == var1) {
                           var16 = this;
                           if (var9) {
                              break label73;
                           }

                           if (this.x == var2) {
                              break label72;
                           }
                        }

                        this.E();
                        this.G = var1;
                        var15 = this;
                     }

                     var15.x = var2;
                  }

                  var16 = this;
               }

               if (!var9) {
                  if (var16.y) {
                     double var10 = Math.hypot(var3 - this.X, var5 - this.Z);
                     this.X = var3;
                     this.Z = var5;
                     var10000 = var10;
                     if (!var9) {
                        if (var10 > 16.0) {
                           this.C = this.l = 0;
                           this.c = 0.0;
                           return;
                        }

                        var10000 = var10 * var7;
                     }

                     double var12;
                     label57: {
                        label102: {
                           var12 = var10000;
                           int var18 = (Double.isFinite(var12) ? 1 : 0);
                           if (!var9) {
                              if (var18 == 0) {
                                 this.E();
                                 return;
                              }

                              var19 = this;
                              if (var9) {
                                 break label102;
                              }

                              var18 = this.l;
                           }

                           if (var18 == 120) {
                              this.c = this.c - this.T[this.C];
                              this.T[this.C] = var12;
                              this.C = (this.C + 1) % 120;
                              if (!var9) {
                                 break label57;
                              }
                           }

                           var19 = this;
                        }

                        var19.T[(this.C + this.l++) % 120] = var12;
                     }

                     this.c += var12;
                     return;
                  }

                  this.X = var3;
                  this.Z = var5;
                  var16 = this;
               }

               var16.y = true;
               return;
            }
         }
      }

      this.E();
   }

   public int j() {
      return this.l;
   }

   public double n(int var1) {
      boolean var2 = mz.Y;
      int var10000 = var1;
      if (!var2) {
         if (var1 < 0) {
            throw new IndexOutOfBoundsException(var1);
         }

         var10000 = var1;
      }

      if (var10000 < this.l) {
         return this.T[(this.C + var1) % 120];
      } else {
         throw new IndexOutOfBoundsException(var1);
      }
   }

   public double a() {
      boolean var1 = mz.Y;
      rf var10000 = this;
      if (!var1) {
         if (this.l == 0) {
            return 0.0;
         }

         var10000 = this;
      }

      return var10000.n(this.l - 1);
   }

   public double S() {
      return this.l == 0 ? 0.0 : Math.max(0.0, this.c / this.l);
   }
}
