package com.larpclient;

import com.larpclient.module.Module;

public final class b9 {
   private long h;
   private long z;
   private long H;
   private long G = -1L;
   private long I = -1L;
   private long e = -1L;
   private long V = -1L;

   public void i() {
      int var10000 = k8.Q;
      this.h++;
      int var1 = var10000;
      this.z = this.H = 0L;
      if (var1 != 0) {
         Module.Z = !Module.Z;
      }
   }

   public void G() {
      this.z++;
   }

   public void m() {
      this.H++;
   }

   public boolean z() {
      int var1 = k8.Q;
      long var10000 = this.G;
      b9 var10001 = this;
      if (var1 == 0) {
         if (this.G != this.h) {
            return false;
         }

         var10000 = this.e;
         var10001 = this;
      }

      long var3;
      int var2 = (var3 = var10000 - var10001.z) == 0L ? 0 : (var3 < 0L ? -1 : 1);
      return com.larpclient.DecompiledValues.bool((var1 != 0 ? (var2 != 0) : (var2 == 0)));
   }

   public boolean X() {
      int var1 = k8.Q;
      long var10000 = this.I;
      long var10001 = this.h;
      if (var1 == 0) {
         if (this.I != this.h) {
            return false;
         }

         var10000 = this.V;
         var10001 = this.H;
      }

      long var3;
      int var2 = (var3 = var10000 - var10001) == 0L ? 0 : (var3 < 0L ? -1 : 1);
      return com.larpclient.DecompiledValues.bool((var1 != 0 ? (var2 != 0) : (var2 == 0)));
   }

   public void B() {
      this.G = this.h;
      this.e = this.z;
   }

   public void T() {
      this.I = this.h;
      this.V = this.H;
   }

   public void D() {
      this.G = this.I = -1L;
   }
}
