package com.larpclient;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class q2 {
   private static Map<String, Double> L;
   private static Map<String, Long> u;
   private static Map<String, Long> l;
   public static int B;
   private static  String[] a;
   private static  String[] b;

   public static void i(String var0, long var1) {
      int var3 = gw.v;
      if (var3 == 0 && Boolean.getBoolean(a(25466, 22081))) {
         u.put(var0, var1);
      }
   }

   public static void U(String var0, long var1) {
      int var3 = gw.v;
      if (var3 == 0 && Boolean.getBoolean("larp.debug")) {
         u.merge(var0, var1, Long::sum);
      }
   }

   public static void F() {
      int var0 = gw.v;
      Map var10000 = l;
      if (var0 == 0) {
         l.clear();
         if (Boolean.getBoolean("larp.debug")) {
            l.putAll(u);
         }

         var10000 = u;
      }

      var10000.clear();
   }

   public static Map<String, Long> K() {
      int var0 = gw.v;
      Map var10000 = l;
      if (var0 == 0) {
         var10000 = l.isEmpty() ? u : l;
      }

      return Collections.unmodifiableMap(var10000);
   }

   public static long W() {
      return Boolean.getBoolean("larp.debug") ? System.nanoTime() : 0L;
   }

   public static void h(String var0, long var1) {
      if (var1 != 0L) {
         L.merge(var0, (System.nanoTime() - var1) / 1000000.0, (var0x, var1x) -> var0x * 0.9 + var1x * 0.1);
      }
   }

   public static Map<String, Double> k() {
      return Collections.unmodifiableMap(L);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
