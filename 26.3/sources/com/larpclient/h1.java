package com.larpclient;

import java.util.Locale;

public final class h1 {
   public static final int R = 128;
   private static  String[] a;
   private static  String[] b;

   private h1() {
   }

   public static boolean w(String var0) {
      boolean var10000 = s2.Q;
      String var2 = var0.toLowerCase(Locale.ROOT);
      boolean var1 = var10000;
      var10000 = var2.endsWith(".png");
      if (!var1) {
         if (!var10000) {
            var10000 = var2.endsWith(".jpg");
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var2.endsWith(".jpeg");
               if (var1) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = var2.endsWith(".bmp");
                  if (var1) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = var2.endsWith(".gif");
                     if (var1) {
                        return var10000;
                     }

                     if (!var10000) {
                        var10000 = var2.endsWith(".tga");
                        if (var1) {
                           return var10000;
                        }

                        if (!var10000) {
                           return false;
                        }
                     }
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum a {
      x,
      k,
      O;

      public final String J;

      a(String var3) {
         this.J = var3;
      }

      public static h1.a M(String var0) {
         h1.a[] var2 = values();
         int var3 = var2.length;
         int var4 = 0;
         boolean var1 = s2.Q;

         h1.a var10000;
         while (true) {
            if (var4 < var3) {
               var10000 = var2[var4];
               if (var1) {
                  break;
               }

               h1.a var5 = var10000;
               if (!var1) {
                  if (var5.J.equals(var0)) {
                     return var5;
                  }

                  var4++;
               }

               if (!var1) {
                  continue;
               }
            }

            var10000 = x;
            break;
         }

         return var10000;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      a() { this(""); }
}
}
