package com.larpclient.loader.features.q0;

import java.util.HashSet;
import java.util.Set;

public final class z$o {
   private static final long P = Long.MIN_VALUE;
   private final Set<Long> F = new HashSet<>();
   private long v = Long.MIN_VALUE;

   public void Z(int var1, int var2, int var3) {
      this.v = w.y(var1, var2, var3);
   }

   public void z() {
      this.F.clear();
      this.v = Long.MIN_VALUE;
   }

   public boolean S() {
      boolean var1 = a.bP;
      z$o var10000 = this;
      if (!var1) {
         if (this.v == Long.MIN_VALUE) {
            return false;
         }

         this.F.add(this.v);
         var10000 = this;
      }

      var10000.v = Long.MIN_VALUE;
      return true;
   }

   public void N(int var1, int var2, int var3) {
      this.F.add(w.y(var1, var2, var3));
   }

   public Set<Long> J() {
      return this.F;
   }

   public void V() {
      this.F.clear();
      this.v = Long.MIN_VALUE;
   }
}
