package com.larpclient;

public final class g0 {
   private final hz L;
   private int l;

   public g0(hz var1) {
      this.L = var1;
      this.l = var1.ordinal();
   }

   public hz I() {
      return hz.values()[this.l];
   }

   public hz M() {
      return this.L;
   }

   public void b(int var1) {
      this.l = Math.clamp(var1, 0, hz.values().length - 1);
   }

   public void N(int var1) {
      this.b(this.l + Integer.signum(var1));
   }

   public hz S() {
      return this.L;
   }

   public hz t() {
      return this.I();
   }
}
