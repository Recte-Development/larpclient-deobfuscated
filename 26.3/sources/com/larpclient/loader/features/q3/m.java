package com.larpclient.loader.features.q3;

final class m {
   private int r = -1;
   private int m = -1;
   private int a = 1;
   private boolean o;

   boolean d(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = (((this.o ? 1 : 0) != 0) ? 1 : 0);
      if (!var2) {
         if (this.o) {
            return false;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 < this.a) {
            return false;
         }

         var10000 = this.r;
      }

      if (var2) {
         return (var10000 != 0);
      }

      if (var10000 < 0) {
         return true;
      }

      boolean var3 = this.s();
      return var2 ? var3 : var3;
   }

   void R(int var1, int var2) {
      this.r = var1;
      this.a = var2 + 1;
   }

   void c(int var1) {
      this.m = Math.max(this.m, var1);
   }

   void E() {
      this.o = true;
   }

   boolean n() {
      boolean var1 = iq.Mk;
      int var10000 = this.r;
      if (!var1) {
         var10000 = this.r >= 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   boolean s() {
      boolean var1 = iq.Mk;
      m var10000 = this;
      if (!var1) {
         if (!this.n()) {
            return false;
         }

         var10000 = this;
      }

      if (var1) {
         return var10000.o;
      } else if (var10000.o != false) {
         return true;
      } else {
         return (boolean)(var1 ? (this.m != 0) : this.m >= this.r);
      }
   }

   String Q() {
      return "sequence=" + this.r + " acknowledged=" + this.m;
   }
}
