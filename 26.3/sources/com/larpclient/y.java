package com.larpclient;

public record y(y.i state, gz account) {
   private static volatile y current = new y(y.i.N, null);

   public static y current() {
      return current;
   }

   static void publish(y.i var0, gz var1) {
      current = new y(var0, var0 == y.i.p ? var1 : null);
   }

   public enum i {
      N,
      d,
      p;

      private final String t;
      private final int G;

      i(String var3, int var4) {
         this.t = var3;
         this.G = var4;
      }

      public String l() {
         return this.t;
      }

      public int r() {
         return this.G;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      i() { this("", 0); }
}
}
