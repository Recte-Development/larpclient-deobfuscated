package com.larpclient.loader.features.q5;

public final class a {
   public static final int W = 30;
   private a.d d = a.d.w;
   private boolean H;
   private long D;
   private long B;
   private long k = -1L;
   private static  String[] a;
   private static  String[] b;

   public a.d s() {
      return this.d;
   }

   public boolean o() {
      return this.d != a.d.w;
   }

   public boolean U() {
      boolean var1 = e.d;
      a var10000 = this;
      if (!var1) {
         if (this.o()) {
            return false;
         }

         var10000 = this;
      }

      var10000.H = true;
      return true;
   }

   public boolean m() {
      boolean var1 = this.H;
      this.H = false;
      return var1;
   }

   public void U(long var1) {
      boolean var3 = e.d;
      a var10000 = this;
      if (!var3) {
         if (this.k >= 0L) {
            return;
         }

         var10000 = this;
      }

      var10000.k = var1;
   }

   public boolean q() {
      boolean var1 = e.d;
      long var2;
      int var10000 = (var2 = this.k - 0L) == 0L ? 0 : (var2 < 0L ? -1 : 1);
      if (!var1) {
         var10000 = var10000 >= 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public boolean N(long var1) {
      boolean var3 = e.d;
      long var10000 = this.k;
      if (!var3) {
         if (this.k < 0L) {
            return false;
         }

         var10000 = var1 - this.k;
      }

      long var5;
      int var4 = (var5 = var10000 - 30L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
      return (boolean)(var3 ? (var4 != 0) : var4 > 0);
   }

   public void i() {
      this.k = -1L;
   }

   public void c(long var1, int var3) {
      boolean var4 = e.d;
      a var10000 = this;
      if (!var4) {
         if (this.o()) {
            throw new IllegalStateException("Pearl catch already active");
         }

         this.H = false;
         this.k = -1L;
         this.d = a.d.C;
         var10000 = this;
      }

      var10000.D = var1 + var3;
   }

   public void F(long var1, int var3) {
      boolean var4 = e.d;
      a var10000 = this;
      if (!var4) {
         if (this.d != a.d.C) {
            throw new IllegalStateException("No pearl throw pending");
         }

         this.d = a.d.i;
         this.B = var1;
         var10000 = this;
      }

      var10000.D = var1 + var3;
   }

   public void b(long var1, int var3) {
      boolean var4 = e.d;
      a var10000 = this;
      if (!var4) {
         if (this.d != a.d.i) {
            throw new IllegalStateException("No wind charge pending");
         }

         var10000 = this;
      }

      var10000.D = var1 + var3;
   }

   public void v() {
      boolean var1 = e.d;
      a var10000 = this;
      if (!var1) {
         if (this.d != a.d.i) {
            throw new IllegalStateException("No wind charge pending");
         }

         var10000 = this;
      }

      var10000.d = a.d.w;
   }

   public long y(long var1) {
      return this.d == a.d.i ? var1 - this.B : -1L;
   }

   public boolean C(long var1) {
      boolean var3 = e.d;
      byte var10000 = (byte)((byte)(this.o() ? 1 : 0) ? 1 : 0);
      if (!var3) {
         if (var10000 == 0) {
            return false;
         }

         long var4;
         var10000 = (byte)((var4 = var1 - this.D - 0L) == 0L ? 0 : (var4 < 0L ? -1 : 1));
      }

      return (boolean)(var3 ? (var10000 != 0) : var10000 >= 0);
   }

   public void K() {
      this.d = a.d.w;
      this.H = false;
      this.k = -1L;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum d {
      w(),
      C(),
      i();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
