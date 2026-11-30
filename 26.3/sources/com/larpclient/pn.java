package com.larpclient;

import com.larpclient.module.Module;

public final class pn {
   private static volatile boolean E;
   private static volatile boolean p;

   private pn() {
   }

   public static boolean X(Module var0) {
      int var1;
      boolean var10000;
      var1 = md.n.n;
      var10000 = p;
      label36:
      if (var1 == 0) {
         if (p) {
            var10000 = bb.O(var0);
            if (var1 != 0) {
               break label36;
            }

            if (var10000) {
               return true;
            }
         }

         var10000 = E;
      }

      if (var1 == 0) {
         if (!var10000) {
            return false;
         }

         var10000 = bb.B(var0);
      }

      return var1 != 0 ? var10000 : var10000;
   }

   public static boolean z() {
      return p;
   }

   static void g(boolean var0) {
      p = var0;
   }

   static boolean C() {
      return E;
   }

   static void h(boolean var0) {
      E = var0;
   }
}
