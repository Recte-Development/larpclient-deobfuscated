package com.larpclient;

public final class q3 {
   private static  String[] a;
   private static  String[] b;

   private q3() {
   }

   public static void z(String var0) {
      int var1 = hh.z;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.isBlank()) {
            return;
         }

         var10000 = "Rig/Swap";
      }

      gw.a(var10000, "{}", var0.replace('\r', ' ').replace('\n', ' '));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
