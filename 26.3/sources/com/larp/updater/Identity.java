package com.larp.updater;

import com.larpclient.module.Module;
import java.io.IOException;
import java.util.Set;

public record Identity(String product, String edition, String minecraft, String loader, String channel, String flavor, String version, String buildId) {
   private static  String[] a;
   private static  String[] b;

   public Identity(String product, String edition, String minecraft, String loader, String channel, String flavor, String version, String buildId) {
      String var14 = null;
      boolean var10000 = StrictJson.x;
      
      boolean var9 = var10000;
      String[] var10 = new String[]{product, edition, minecraft, loader, channel, flavor, buildId};
      int var11 = var10.length;
      int var12 = 0;

      while (true) {
         if (var12 < var11) {
            var14 = var10[var12];
            if (var9) {
               break;
            }

            String var13 = var14;
            if (var13 == null || !StrictJson.IDENTIFIER.matcher(var13).matches()) {
               throw new IllegalArgumentException("Invalid build identity");
            }

            var12++;
            if (!var9) {
               continue;
            }
         }

         var14 = product;
         break;
      }

      label113: {
         String var10001 = "larpclient";
         if (!var9) {
            if (!var14.equals(var10001)) {
               throw new IllegalArgumentException("Unsupported build identity");
            }

            var14 = "full";
            if (var9) {
               break label113;
            }

            var10001 = "legit";
         }

         if (!Set.of(var14, var10001).contains(edition)) {
            throw new IllegalArgumentException("Unsupported build identity");
         }

         var14 = loader;
      }

      if (!var9) {
         if (!var14.equals("fabric")) {
            throw new IllegalArgumentException("Unsupported build identity");
         }

         var14 = "stable";
      }

      label115: {
         String var15 = "beta";
         if (!var9) {
            if (!Set.of(var14, var15, "experimental").contains(channel)) {
               throw new IllegalArgumentException("Unsupported build identity");
            }

            var14 = "plain";
            if (var9) {
               break label115;
            }

            var15 = "protected";
         }

         if (!Set.of(var14, var15).contains(flavor)) {
            throw new IllegalArgumentException("Unsupported build identity");
         }

         var14 = version;
      }

      if (!var9) {
         if (var14 == null) {
            throw new IllegalArgumentException("Invalid build version");
         }

         var14 = version;
      }

      if (!var9) {
         if (var14.isBlank()) {
            throw new IllegalArgumentException("Invalid build version");
         }

         var14 = version;
      }

      if (!var9) {
         if (var14.length() > 128) {
            throw new IllegalArgumentException("Invalid build version");
         }

         var14 = version;
      }

      if (!var14.chars().anyMatch(var0 -> {
         boolean var1x = StrictJson.x;
         int var10000x = var0;
         if (!var1x) {
            if (var0 >= 33) {
               if (var1x) {
                  return (var0 != 0);
               }

               if (var0 <= 126) {
                  return false;
               }
            }

            var10000x = 1;
         }

         return com.larpclient.DecompiledValues.bool(var10000x);
      })) {
         this.product = product;
         this.edition = edition;
         this.minecraft = minecraft;
         this.loader = loader;
         this.channel = channel;
         this.flavor = flavor;
         this.version = version;
         this.buildId = buildId;
         if (Module.Z) {
            StrictJson.x = !var9;
         }
      } else {
         throw new IllegalArgumentException("Invalid build version");
      }
   }

   public boolean sameStream(Identity var1) {
      java.lang.String var3 = null;
      boolean var2 = StrictJson.x;
      Identity var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return false;
         }

         var10000 = this;
      }

      Identity var6;
      label67: {
         var3 = var10000.product;
         String var10001 = var1.product;
         if (!var2) {
            if (!var10000.product.equals(var1.product)) {
               return false;
            }

            var3 = this.edition;
            var6 = var1;
            if (var2) {
               break label67;
            }

            var10001 = var1.edition;
         }

         if (!var3.equals(var10001)) {
            return false;
         }

         var3 = this.minecraft;
         var6 = var1;
      }

      String var7 = var6.minecraft;
      if (!var2) {
         if (!var3.equals(var6.minecraft)) {
            return false;
         }

         var3 = this.loader;
         var7 = var1.loader;
      }

      label69: {
         if (!var2) {
            if (!var3.equals(var7)) {
               return false;
            }

            var10000 = this;
            if (var2) {
               break label69;
            }

            var3 = this.channel;
            var7 = var1.channel;
         }

         if (!var3.equals(var7)) {
            return false;
         }

         var10000 = this;
      }

      boolean var5 = var10000.flavor.equals(var1.flavor);
      return var2 ? var5 : var5;
   }

   static Identity checked(String var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7) throws IOException {
      try {
         return new Identity(var0, var1, var2, var3, var4, var5, var6, var7);
      } catch (IllegalArgumentException var9) {
         throw new IOException("Invalid artifact identity", var9);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
