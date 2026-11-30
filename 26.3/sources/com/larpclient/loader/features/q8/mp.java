package com.larpclient.loader.features.q8;

import java.util.ArrayList;
import java.util.List;

public final class mp {
   private static  String a;

   public static boolean p(int var0, int var1) {
      int var2 = __$h.e;
      int var10000 = var0;
      if (var2 == 0) {
         if (var0 <= 0) {
            return false;
         }

         var10000 = var0;
      }

      return (boolean)(var2 != 0 ? (var10000 != 0) : var10000 > var1);
   }

   public static int B(int var0, int var1) {
      float var2 = Math.clamp(var0 / 15.0F, 0.0F, 1.0F);
      return Math.clamp(var1, 0, 255) << 24 | Math.round(50.0F + 150.0F * var2) << 16 | Math.round(130.0F * var2) << 8 | Math.round(70.0F + 185.0F * var2);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static List<com.larpclient.loader.features.q8.mp.z> j(byte[] var0, int var1, int var2, int var3) {
      int var4 = __$h.e;
      if (var0.length % 256 != 0) {
         throw new IllegalArgumentException(a);
      }

      ArrayList var5 = new ArrayList();
      int var6 = 0;

      while (var6 < var0.length) {
         int var7 = var0[var6] & 15;
         int var8 = var6;
         if (var4 == 0) {
            if (var7 == 0) {
               var6++;
               if (var4 == 0) {
                  continue;
               }
            }

            var6++;
         }

         label50:
         while (true) {
            label48: {
               if ((var6 & 15) != 0) {
                  if (var4 != 0) {
                     break;
                  }

                  if (var6 < var0.length && var0[var6] == var7) {
                     break label48;
                  }
               }

               byte var10000;
               do {
                  var10000 = var5.add(
                     new com.larpclient.loader.features.q8.mp.z(var1 * 16 + (var8 & 15), var3 + (var8 >> 8), var2 * 16 + (var8 >> 4 & 15), var6 - var8, var7)
                  );
                  if (var4 == 0 || var4 != 0) {
                     break label50;
                  }
               } while (var10000 >= var0.length || var0[var6] != var7);
            }

            var6++;
         }

         if (var4 != 0) {
            break;
         }
      }

      return List.copyOf(var5);
   }

   private mp() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public static class z { public z(Object... args) {} 
    public static int light(Object... args) { return 0; }

    public static int x(Object... args) { return 0; }

    public static int length(Object... args) { return 0; }

    public static int y(Object... args) { return 0; }
}
}
