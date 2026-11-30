package com.larpclient;

import com.larpclient.module.Module;

public final class k8 {
   public static bk.z E = bk.z.l;
   private static bk.z h;
   private static bk.z X;
   public static int Q;

   public static int h(int var0) {
      int var1 = Q;
      if (var1 == 0 && var0 <= 0) {
         return 0;
      }

      double var2 = switch (E) {
         case s, v -> 0.7;
         case l -> 0.45;
         case N -> 0.9;
         case d -> 1.0;
      };
      return Math.max(1, (int)Math.ceil(var0 * var2));
   }

   public static boolean Q() {
      int var0 = Q;
      int var10000 = E.ordinal();
      if (var0 == 0) {
         var10000 = var10000 >= bk.z.l.ordinal() ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public static void X(bk.z var0) {
      int var1;
      bk.z var10000;
      var1 = Q;
      var10000 = h;
      label55:
      if (var1 == 0) {
         if (h != null) {
            var10000 = E;
            if (var1 != 0) {
               break label55;
            }

            if (E != X) {
               h = E;
            }
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == null) {
            var10000 = h;
            if (var1 == 0) {
               if (h == null) {
                  return;
               }

               var10000 = h;
            }

            E = var10000;
            X = null;
            h = null;
            return;
         }

         var10000 = h;
      }

      if (var1 == 0) {
         if (var10000 == null) {
            h = E;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         var10000 = var10000.ordinal() < h.ordinal() ? var0 : h;
      }

      E = var10000;
      X = E;
      if (Module.Z) {
         Q = ++var1;
      }
   }

   public static bk.z E() {
      int var0 = Q;
      bk.z var10000 = h;
      if (var0 == 0) {
         if (h == null) {
            return E;
         }

         var10000 = E;
      }

      if (var0 != 0) {
         return var10000;
      } else {
         return var10000 == X ? h : E;
      }
   }

   private k8() {
   }
}
