package com.larpclient;

import com.mojang.blaze3d.platform.InputConstants.Type;

public final class q_ {
   public static final int V = -1;
   private static final int H = 1;
   private static final int z = 8;
   private static  String[] a;
   private static  String[] b;

   public static boolean J(int var0) {
      boolean var1 = qe.L;
      int var10000 = var0;
      if (!var1) {
         if (var0 < 1) {
            return false;
         }

         var10000 = var0;
      }

      return (boolean)(var1 ? (var10000 != 0) : var10000 < 9);
   }

   public static boolean L(int var0) {
      boolean var1 = qe.L;
      int var10000 = var0;
      if (!var1) {
         if (var0 < 32) {
            return false;
         }

         var10000 = var0;
      }

      return (boolean)(var1 ? (var10000 != 0) : var10000 <= 348);
   }

   public static boolean l(int var0) {
      boolean var1 = qe.L;
      int var10000 = var0;
      if (!var1) {
         if (!J(var0)) {
            if (var1) {
               return (boolean)(var0 != 0);
            }

            if (!L(var0)) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (boolean)(var10000 != 0);
   }

   public static int o(int var0) {
      boolean var1 = qe.L;
      int var10000 = var0;
      if (!var1) {
         if (var0 < 0) {
            return -1;
         }

         var10000 = var0;
      }

      if (var1) {
         return var10000;
      } else {
         return var10000 < 8 ? 1 + var0 : -1;
      }
   }

   public static int W(int var0) {
      boolean var1 = qe.L;
      int var10000 = var0;
      if (!var1) {
         var10000 = J(var0) ? var0 - 1 : -1;
      }

      return var10000;
   }

   public static boolean H(int var0) {
      boolean var1 = qe.L;
      int var10000 = var0;
      if (!var1) {
         if (var0 < 2) {
            return false;
         }

         var10000 = var0;
      }

      return (boolean)(var1 ? (var10000 != 0) : var10000 < 8);
   }

   public static boolean i(long var0, int var2) {
      boolean var3 = qe.L;
      int var10000 = var2;
      if (!var3) {
         if (J(var2)) {
            var10000 = g3.d(var0, W(var2));
            if (!var3) {
               var10000 = var10000 == 1 ? 1 : 0;
            }

            return (boolean)(var10000 != 0);
         }

         if (var3) {
            return (boolean)(var3 ? (var2 != 0) : var2 == 1);
         }

         var10000 = (L(var2) ? 1 : 0);
      }

      if (var10000 == 0) {
         return false;
      }

      var10000 = g3.g(var0, var2);
      return (boolean)(var3 ? (var10000 != 0) : var10000 == 1);
   }

   public static String r(int var0) {
      boolean var1 = qe.L;
      int var10000 = var0;
      if (!var1) {
         switch (W(var0)) {
            case 0:
               return "Left Mouse";
            case 1:
               return "Right Mouse";
            case 2:
               return "Middle Mouse";
            default:
               var10000 = W(var0) + 1;
         }
      }

      return "Mouse " + var10000;
   }

   public static String R(int var0) {
      boolean var1 = qe.L;
      int var10000 = var0;
      if (!var1) {
         if (J(var0)) {
            return r(var0);
         }

         var10000 = (L(var0) ? 1 : 0);
      }

      return var10000 == 0 ? "Unbound" : Type.KEYBOARD.getOrCreate(gk.D(var0)).getDisplayName().getString();
   }

   private q_() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
