package com.larpclient;

import java.util.Iterator;
import java.util.List;

public final class g9 {
   private static  List<g9.f> i;

   public static List<g9.f> T() {
      return i;
   }

   public static String[] o() {
      return i.stream().map(g9.f::name).toArray(String[]::new);
   }

   public static String o(String var0) {
      boolean var10000 = h2.B;
      g9.f var2 = D(var0);
      boolean var1 = var10000;
      g9.f var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return var0;
         }

         var3 = var2;
      }

      return var3.label();
   }

   public static g9.f D(String var0) {
      g9.f var4 = null;
      boolean var10000 = h2.B;
      Iterator var2 = i.iterator();
      boolean var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            g9.f var3 = (g9.f)var2.next();
            var4 = var3;
            if (var1) {
               break;
            }

            if (var3.name().equals(var0)) {
               var4 = var3;
               break;
            }

            if (!var1) {
               continue;
            }
         }

         return null;
      }

      return var4;
   }

   private g9() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public record f(String name, String label, String hash) {
      f(String var1, String var2) {
         this(var1, var1, var2);
      }

      public String url() {
         return "https://textures.minecraft.net/texture/" + this.hash;
      }
   }
}
