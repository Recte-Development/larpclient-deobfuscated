package com.larpclient.loader.features.q8;

public final class bx {
   static final double N = 0.5;
   static final double U = 0.5;
   private Object i;
   private float r;
   private boolean f;
   private boolean u;
   private boolean h;
   private boolean a;
   private int C;
   private double y;
   private double b;
   private double G;

   public void P() {
      this.i = null;
      this.f = this.u = this.h = this.a = false;
   }

   public float C(Object var1, float var2, boolean var3) {
      int var4 = __$h.e;
      float var10000 = var2;
      if (var4 == 0) {
         var10000 = Float.isFinite(var2) ? Math.clamp(var2, 0.0F, 1.0F) : 0.0F;
      }

      float var5 = var10000;
      if (var3) {
         return var5;
      }

      if (var1 != this.i) {
         this.i = var1;
         this.r = 1.0F;
         this.f = true;
      }

      bx var6 = this;
      if (var4 == 0) {
         if (!this.f) {
            return 0.0F;
         }

         this.r = Math.min(this.r, var5);
         var6 = this;
      }

      if (var4 == 0) {
         if (var6.r <= 0.01F) {
            this.f = false;
         }

         var6 = this;
      }

      if (var4 == 0) {
         if (!var6.f) {
            return 0.0F;
         }

         var6 = this;
      }

      return var6.r;
   }

   public void x(boolean var1, int var2, double var3) {
      int var5;
      int var10000;
      label65: {
         label64: {
            label68: {
               var5 = __$h.e;
               var10000 = (this.u ? 1 : 0);
               if (var5 == 0) {
                  if (!this.u) {
                     break label68;
                  }

                  var10000 = (var1 ? 1 : 0);
               }

               if (var5 == 0) {
                  if (var10000 == 0) {
                     break label68;
                  }

                  var10000 = (this.h ? 1 : 0);
               }

               if (var5 != 0) {
                  break label65;
               }

               if (var10000 == 0) {
                  break label64;
               }

               var10000 = var2;
               if (var5 != 0) {
                  break label65;
               }

               if (var2 < this.C) {
                  break label64;
               }
            }

            var10000 = 0;
            break label65;
         }

         var10000 = 1;
      }

      int var6 = var10000;
      this.u = true;
      this.h = (boolean)var1;
      bx var7 = this;
      if (var5 == 0) {
         this.C = var2;
         if (var6 == 0) {
            return;
         }

         var7 = this;
      }

      label43: {
         if (var5 == 0) {
            if (var7.a) {
               bx var8 = this;
               if (var5 == 0) {
                  if (this.b(var3) < 0.5) {
                     return;
                  }

                  this.y = this.c(var3);
                  var8 = this;
               }

               var8.b += 360.0;
               if (var5 == 0) {
                  break label43;
               }
            }

            this.y = 0.0;
            var7 = this;
         }

         var7.b = 360.0;
      }

      this.G = var3;
      this.a = true;
   }

   public float h(double var1) {
      int var3 = __$h.e;
      bx var10000 = this;
      if (var3 == 0) {
         if (!this.a) {
            return 0.0F;
         }

         var10000 = this;
      }

      double var4 = var10000.b(var1);
      if (var3 == 0) {
         if (var4 >= 1.0) {
            this.a = false;
            return 0.0F;
         }

         var4 = this.c(var1) % 360.0;
      }

      return (float)var4;
   }

   private double b(double var1) {
      return Math.clamp((var1 - this.G) / 0.5, 0.0, 1.0);
   }

   private double c(double var1) {
      double var3 = 1.0 - this.b(var1);
      return this.y + (this.b - this.y) * (1.0 - var3 * var3 * var3);
   }
}
