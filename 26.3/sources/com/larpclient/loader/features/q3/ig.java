package com.larpclient.loader.features.q3;

public final class ig<T> {
   private Object Q;
   private long g;
   private int M;
   private T O;
   private boolean K;

   public void L(Object var1, long var2, int var4, T var5) {
      boolean var6 = iq.Mk;
      ig var10000 = this;
      if (!var6) {
         if (this.O(var1, var2, var4)) {
            return;
         }

         this.Q = var1;
         this.g = var2;
         this.M = var4;
         this.O = (T)var5;
         var10000 = this;
      }

      var10000.K = false;
   }

   public boolean O(Object var1, long var2, int var4) {
      boolean var5;
      ig var6;
      label42: {
         var5 = iq.Mk;
         var6 = this;
         if (!var5) {
            if (this.O == null) {
               return false;
            }

            var6 = this;
            if (var5) {
               break label42;
            }

            var6 = (ig)this.Q;
         }

         if (var6 != var1) {
            return false;
         }

         var6 = this;
      }

      if (!var5) {
         if (var6.g != var2) {
            return false;
         }

         var6 = this;
      }

      return (boolean)(var5 ? (var6.M != 0) : var6.M == var4);
   }

   public void o(Object var1, long var2, int var4, boolean var5) {
      ig var7;
      label22: {
         label21: {
            boolean var6 = iq.Mk;
            boolean var10000 = var5;
            if (!var6) {
               if (!var5) {
                  break label21;
               }

               var7 = this;
               if (var6) {
                  break label22;
               }

               var10000 = this.O(var1, var2, var4);
            }

            if (var10000) {
               return;
            }
         }

         var7 = this;
      }

      var7.u();
   }

   public T z() {
      boolean var1 = iq.Mk;
      ig var10000 = this;
      if (!var1) {
         if (this.K) {
            return null;
         }

         var10000 = this;
      }

      return var10000.O;
   }

   public boolean Q() {
      return this.K;
   }

   public void x(T var1) {
      boolean var2 = iq.Mk;
      Object var10000 = this;
      if (!var2) {
         if (this.O == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 == this.O) {
         this.K = true;
      }
   }

   public void u() {
      this.Q = null;
      this.O = null;
      this.K = false;
   }
}
