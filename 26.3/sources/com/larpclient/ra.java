package com.larpclient;

public final class ra {
   public static final int G = 240;
   private long J = -1L;
   private double P;
   private boolean j;
   private boolean D;
   private k0.h l = k0.h.REST;

   public k0.h J() {
      return this.l;
   }

   public double R() {
      return this.P;
   }

   public boolean Q() {
      return this.D;
   }

   public k0.h n(long var1, boolean var3, boolean var4) {
      ra var8 = null;
      int var5 = p4.J;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.D));
      if (var5 == 0) {
         if (this.D) {
            return this.l;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var4));
      }

      if (var5 == 0) {
         if (var10000 == 0) {
            this.f();
            return this.l;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var3));
      }

      label60:
      if (var5 == 0) {
         label58: {
            if (var10000 != 0) {
               var8 = this;
               if (var5 != 0) {
                  break label58;
               }

               if (this.j) {
                  var8 = this;
                  if (var5 != 0) {
                     break label58;
                  }

                  if (this.J >= 0L) {
                     long var9;
                     var10000 = (var9 = var1 - this.J) == 0L ? 0 : (var9 < 0L ? -1 : 1);
                     if (var5 != 0) {
                        break label60;
                     }

                     if (var10000 >= 0) {
                        long var10;
                        var10000 = (var10 = var1 - this.J - 500000000L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
                        if (var5 != 0) {
                           break label60;
                        }

                        if (var10000 <= 0) {
                           this.P = this.P + (var1 - this.J) / 1000000.0;
                        }
                     }
                  }
               }
            }

            this.J = var1;
            this.j = (boolean)var3;
            var8 = this;
         }

         double var11;
         var10000 = (var11 = var8.P - 240.0) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      }

      if (var5 == 0) {
         if (var10000 >= 0) {
            this.f();
            return this.l;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var3));
      }

      if (var10000 != 0) {
         double var6 = sk.y.j.p(this.P / 240.0);
         this.l = new k0.h(0.965 + 0.035 * var6, 7.0 * (1.0 - var6));
      }

      return this.l;
   }

   public void f() {
      this.D = true;
      this.P = 240.0;
      this.l = k0.h.REST;
   }
}
