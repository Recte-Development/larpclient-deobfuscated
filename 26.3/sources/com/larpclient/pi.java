package com.larpclient;

import java.util.Locale;

public final class pi {
   private static  String[] a;
   private static  String[] b;

   private pi() {
   }

   public static String x(Enum<?> var0) {
      String var1 = var0.name().toLowerCase(Locale.ROOT);
      return Character.toUpperCase(var1.charAt(0)) + var1.substring(1);
   }

   public static String H(double var0) {
      int var2 = p4.J;
      double var10000 = var0;
      double var10001 = 0.25;
      if (var2 == 0) {
         if (var0 < 0.25) {
            return "Morning";
         }

         var10000 = var0;
         var10001 = 0.5;
      }

      if (var2 == 0) {
         if (var10000 < var10001) {
            return "Midday";
         }

         var10000 = var0;
         var10001 = 0.75;
      }

      return var10000 < var10001 ? "Sunset" : "Night";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum p {
      m(160),
      y(100),
      n(48),
      J(0);

      public final int z;

      p(int var3) {
         this.z = var3;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   
      p() { this(0); }
}

   public enum s {
      m(),
      Y(),
      G(),
      H();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
