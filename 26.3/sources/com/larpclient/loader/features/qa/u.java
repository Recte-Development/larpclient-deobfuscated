package com.larpclient.loader.features.qa;

import com.larpclient.loader.fv;

public final class u implements fv {
   public static final double m = 16.0;
   private boolean f;
   private boolean G;
   private boolean h;
   private boolean b;
   private double i = Double.NaN;
   private double S = 4.0;
   private double j = 1.0;
   private long k;
   public static boolean R;

   public void reset(boolean var1) {
      this.f = var1;
      this.G = var1;
      this.h = this.b = false;
      this.i = Double.NaN;
      this.j = 1.0;
      this.k = 0L;
   }

   public void input(boolean var1, boolean var2, boolean var3, double var4, boolean var6) {
      com.larpclient.loader.features.qa.u var13 = null;
      boolean var7 = p.D;
      if (!var1) {
         this.reset(true);
      } else {
         double var8 = H(var4);
         double var14;
         int var10000 = (var14 = this.i - var8) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
         if (!var7) {
            if (var10000 != 0) {
               this.i = var8;
               this.S = var8;
            }

            var10000 = (var2 ? 1 : 0);
         }

         if (!var7) {
            if (!(var10000 != 0)) {
               this.f = false;
            }

            var10000 = (this.f ? 1 : 0);
         }

         if (!var7) {
            if (var10000 != 0) {
               this.G = (boolean)var2;
               this.b = false;
               return;
            }

            var10000 = (var2 ? 1 : 0);
         }

         label92: {
            label101: {
               if (!var7) {
                  if (!(var10000 != 0)) {
                     break label101;
                  }

                  var10000 = (this.G ? 1 : 0);
               }

               if (var7) {
                  break label92;
               }

               if (!(var10000 != 0)) {
                  var10000 = 1;
                  break label92;
               }
            }

            var10000 = 0;
         }

         int var10 = var10000;
         var10000 = (var3 ? 1 : 0);
         label81:
         if (!var7) {
            if (!var3) {
               var10000 = var10;
               if (var7) {
                  break label81;
               }

               if (var10 != 0) {
                  boolean var10001 = this.h;
                  if (!var7) {
                     var10001 = !this.h;
                  }

                  this.h = var10001;
               }
            }

            var10000 = (var3 ? 1 : 0);
         }

         if (!var7) {
            var10000 = (var10000 ? var2 : (this.h ? (1 != 0) : 0 != 0));
         }

         int var11 = var10000;
         if (!var7) {
            label71: {
               if (!(var11 != 0)) {
                  var13 = this;
                  if (var7) {
                     break label71;
                  }

                  if (this.b && !var6) {
                     this.S = this.i;
                  }
               }

               this.b = (boolean)(var11 != 0);
               var13 = this;
            }

            var13.G = (boolean)var2;
         }
      }
   }

   public boolean scroll(double var1) {
      boolean var3 = p.D;
      int var10000 = (this.b ? 1 : 0);
      if (!var3) {
         if (this.b) {
            var10000 = (Double.isFinite(var1) ? 1 : 0);
            if (var3) {
               return var10000;
            }

            label23:
            if (var10000 != 0) {
               double var5;
               var10000 = (var5 = var1 - 0.0) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
               if (!var3) {
                  if (!(var10000 != 0)) {
                     break label23;
                  }

                  this.S = H(this.S * Math.pow(1.2, Math.clamp(var1, -8.0, 8.0)));
                  var10000 = 1;
               }

               return (boolean)(var10000 != 0);
            }
         }

         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   public double sample(long var1, double var3, boolean var5) {
      label60: {
         boolean var6;
         double var7;
         int var11;
         label66: {
            label58: {
               var6 = p.D;
               var7 = this.b ? 1.0 / this.S : 1.0;
               if (!var6) {
                  label54:
                  if (var5) {
                     double var10000 = var3;
                     if (!var6) {
                        if (var3 <= 0.0) {
                           break label54;
                        }

                        var10000 = var3;
                     }

                     var11 = (Double.isFinite(var10000) ? 1 : 0);
                     if (var6) {
                        break label66;
                     }

                     if (var11 != 0) {
                        break label58;
                     }
                  }

                  this.j = var7;
               }

               if (!var6) {
                  break label60;
               }
            }

            if (var6) {
               return this.j;
            }

            long var15;
            var11 = (var15 = this.k - 0L) == 0L ? 0 : (var15 < 0L ? -1 : 1);
         }

         label41:
         if (var11 != 0) {
            long var13 = var1;
            if (!var6) {
               if (var1 <= this.k) {
                  break label41;
               }

               var13 = var1 - this.k;
            }

            double var14 = var13;
            if (var6) {
               return var14;
            }

            double var9 = Math.min(var14 * 1.0E-9, 0.05);
            this.j = this.j + (var7 - this.j) * -Math.expm1(-4.605170185988092 * var9 / var3);
            if (Math.abs(var7 - this.j) < 1.0E-4) {
               this.j = var7;
            }
         }
      }

      this.k = var1;
      return this.j;
   }

   public boolean active() {
      return this.b;
   }

   public double factor() {
      return this.j;
   }

   public double magnification() {
      return this.S;
   }

   public float fieldOfView(float var1) {
      return d(var1, this.j);
   }

   public static double H(double var0) {
      boolean var2 = p.D;
      double var10000 = var0;
      if (!var2) {
         var10000 = Double.isFinite(var0) ? Math.clamp(var0, 1.0, 16.0) : 4.0;
      }

      return var10000;
   }

   public static float d(float var0, double var1) {
      boolean var3 = p.D;
      float var10000 = var0;
      if (!var3) {
         label36:
         if (Float.isFinite(var0)) {
            var10000 = var0;
            if (!var3) {
               if (var0 <= 0.0F) {
                  break label36;
               }

               var10000 = Math.clamp(var0, 1.0F, 179.0F);
            }

            double var4 = var10000;
            double var9 = var1;
            if (!var3) {
               var9 = Double.isFinite(var1) ? Math.clamp(var1, 0.0625, 1.0) : 1.0;
            }

            double var6 = var9;
            double var10 = var6;
            if (!var3) {
               if (var6 == 1.0) {
                  return var0;
               }

               var10 = Math.max(1.0, Math.toDegrees(2.0 * Math.atan(Math.tan(Math.toRadians(var4) * 0.5) * var6)));
            }

            return (float)var10;
         }

         var10000 = var0;
      }

      return var10000;
   }
}
