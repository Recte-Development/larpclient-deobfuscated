package com.larpclient.module;

import java.util.function.Predicate;

public final class vp extends p<String> {
   public static final int u = 128;
   private String t = "Menu title";
   private Predicate<String> n = var0 -> false;
   private String e = "";
   private static  String[] a;
   private static  String[] c;

   public vp(String var1, String var2, String var3) {
      super(var1, var2, f(var3));
   }

   public vp u(Predicate<String> var1, String var2) {
      this.n = var1;
      this.e = var2;
      return this;
   }

   public String n(String var1) {
      int var2 = p.E;
      String var10000 = var1;
      if (var2 == 0) {
         f(var1);
         if (this.n.test(var1)) {
            throw new IllegalArgumentException(this.e);
         }

         var10000 = var1;
      }

      return var10000;
   }

   public vp z(String var1) {
      this.t = var1;
      return this;
   }

   public String s() {
      return this.t;
   }

   public static String f(String var0) {
      int var1 = p.E;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            throw new IllegalArgumentException("Expected plain text of at most 128 characters");
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.length() > 128) {
            throw new IllegalArgumentException("Expected plain text of at most 128 characters");
         }

         var10000 = var0;
      }

      byte var4 = (byte)(com.larpclient.DecompiledValues.byteValue(var10000.codePoints().anyMatch(Character::isISOControl)));
      if (var1 == 0) {
         if (var4 != 0) {
            throw new IllegalArgumentException("Expected plain text of at most 128 characters");
         }

         var4 = 0;
      }

      int var2 = var4;

      while (true) {
         if (var2 < var0.length()) {
            var10000 = var0;
            if (var1 != 0) {
               break;
            }

            label45: {
               char var3 = var0.charAt(var2);
               char var6 = var3;
               if (var1 == 0) {
                  if (Character.isHighSurrogate(var3)) {
                     int var7 = ++var2;
                     if (var1 == 0) {
                        if (var2 >= var0.length()) {
                           throw new IllegalArgumentException("Incomplete text character");
                        }

                        var7 = (com.larpclient.DecompiledValues.integer(Character.isLowSurrogate(var0.charAt(var2))));
                     }

                     if (var7 == 0) {
                        throw new IllegalArgumentException("Incomplete text character");
                     }
                     break label45;
                  }

                  var6 = Character.isLowSurrogate(var3);
               }

               if (var6 != 0) {
                  throw new IllegalArgumentException("Incomplete text character");
               }
            }

            var2++;
            if (var1 == 0) {
               continue;
            }
         }

         var10000 = var0;
         break;
      }

      return var10000;
   }

   public void I(String var1) {
      super.setValue(this.n(var1));
   }

   @Override
   public String getValueAsString() {
      return this.getValue();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
