package com.larpclient.loader.features.q2;

public final class b8 {
   private long D;

   public boolean h(long var1) {
      int var3 = f.p;
      long var4;
      int var10000 = (var4 = var1 - this.D) == 0L ? 0 : (var4 < 0L ? -1 : 1);
      if (var3 == 0) {
         var10000 = var10000 >= 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public void P() {
      this.D = 0L;
   }

   public void u(long var1, double var3, double var5, double var7) {
      this.D = var1 + e(var3, var5, var7);
   }

   public static long e(double var0, double var2, double var4) {
      double var6 = Math.clamp(var2, 1.0, 20.0);
      double var8 = Math.clamp(var0, 1.0, var6);
      double var10 = var8 + (var6 - var8) * Math.clamp(var4, 0.0, 1.0);
      return (long)Math.ceil(1.0E9 / var10);
   }
}
