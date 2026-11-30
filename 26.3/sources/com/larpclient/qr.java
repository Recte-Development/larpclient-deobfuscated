package com.larpclient;

public final class qr {
   private double B = Double.NaN;
   private double A;
   private double a;

   public double o(double var1, double var3) {
      int var5 = gw.v;
      qr var10000 = this;
      if (var5 == 0) {
         if (Double.isFinite(this.B)) {
            this.a = this.a + Math.max(0.0, var1 - this.B) * this.A * Math.PI * 2.0;
         }

         this.B = var1;
         this.A = var3;
         var10000 = this;
      }

      return var10000.a;
   }

   public void W() {
      this.B = Double.NaN;
      this.a = 0.0;
      this.A = 0.0;
   }
}
