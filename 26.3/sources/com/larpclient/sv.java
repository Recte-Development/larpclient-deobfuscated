package com.larpclient;

public final class sv {
   private final String u;
   private static  String a;

   private sv(String var1) {
      this.u = var1 == null ? a : "Rig/" + var1;
   }

   public static sv R(String var0) {
      return new sv(var0);
   }

   public void Q(String var1, Object... var2) {
      gw.a(this.u, var1, u(var2));
   }

   public void n(String var1, Object... var2) {
      gw.C(this.u, var1, u(var2));
   }

   public void V(String var1, Object... var2) {
      gw.b(this.u, var1, u(var2));
   }

   public void J(String var1, Object... var2) {
      gw.b(this.u, var1, var2);
   }

   private static Object[] u(Object[] var0) {
      int var1 = hh.z;
      Object[] var10000 = var0;
      if (var1 == 0) {
         var10000 = var0 == null ? new Object[0] : var0;
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
