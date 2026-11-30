package com.larpclient;

import com.mojang.renderpearl.api.textures.GpuTexture;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.stream.Collectors;

public final class qf {
   private static  Set<GpuTexture> P;
   private static  Set<String> z;
   private static  String[] a;
   private static  String[] b;

   private qf() {
   }

   public static boolean s(GpuTexture var0, String var1, boolean var2) {
      int var3 = gw.v;
      boolean var10000 = z(var1, var2);
      if (var3 == 0) {
         if (!var10000) {
            return false;
         }

         P.add(var0);
         var10000 = true;
      }

      return var10000;
   }

   public static boolean F(GpuTexture var0) {
      return P.contains(var0);
   }

   public static boolean z(String var0, boolean var1) {
      int var2 = gw.v;
      int var10000 = (var1 ? 1 : 0);
      if (var2 == 0) {
         label46:
         if (!var1) {
            String var4 = var0;
            if (var2 == 0) {
               if (var0 == null) {
                  break label46;
               }

               var4 = var0;
            }

            if (var2 == 0) {
               if (!var4.startsWith("larp-client:")) {
                  break label46;
               }

               var4 = var0;
            }

            int var3 = var4.indexOf(47);
            var10000 = var3;
            if (var2 == 0) {
               if (var3 <= 0) {
                  return false;
               }

               var10000 = (z.contains(var0.substring("larp-client:".length(), var3)) ? 1 : 0);
            }

            if (var2 != 0) {
               return (boolean)(var10000 != 0);
            }

            if (var10000 != 0) {
               return true;
            }

            return false;
         }

         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
