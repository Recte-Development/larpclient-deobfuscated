package com.larpclient;

public final class g5 implements AutoCloseable {
   private static final ThreadLocal<Double> U = ThreadLocal.withInitial(() -> 1.0);
   private final double g = U.get();
   private boolean S;

   private g5(double var1) {
      U.set(this.g * Math.clamp(var1, 0.0, 1.0));
   }

   public static g5 C(double var0) {
      return new g5(var0);
   }

   public static int q(int var0) {
      return gb.b(var0, U.get());
   }

   public static double F() {
      return U.get();
   }

   @Override
   public void close() {
      int var1 = gw.v;
      g5 var10000 = this;
      if (var1 == 0) {
         if (this.S) {
            return;
         }

         U.set(this.g);
         var10000 = this;
      }

      var10000.S = true;
   }
}
