package com.larpclient.module;

import com.larpclient.loader.nx;
import java.util.Objects;
import java.util.function.Supplier;

public class xv extends Module {
   private static  boolean V;
   private static Supplier<nx> d;
   private static boolean v;
   private static  String[] a;
   private static  String[] b;

   public xv() {
      super(b(-1561, -11601), b(-1563, 29511), Category.RENDER, -1);
   }

   @Override
   public void onEnable() {
      v = true;
   }

   @Override
   public void onDisable() {
      v = false;
   }

   public static boolean b() {
      com.larpclient.loader.nx var3 = null;
      boolean var0 = wm.h;
      boolean var10000 = v;
      if (!var0) {
         if (!v) {
            return false;
         }

         var10000 = V;
      }

      label43:
      if (var10000) {
         Object var2 = d;
         if (!var0) {
            if (d == null) {
               var3 = null;
               break label43;
            }

            var2 = d.get();
         }

         var3 = (nx)var2;
      } else {
         var3 = com.larpclient.loader.features.qb.h.k;
      }

      nx var1 = var3;
      nx var4 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var4 = var1;
      }

      var10000 = var4.hidden();
      return var0 ? var10000 : var10000;
   }

   public static void A(Supplier<nx> var0) {
      if (!V) {
         throw new IllegalStateException(b(-1562, -12606));
      }

      d = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
