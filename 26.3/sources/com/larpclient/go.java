package com.larpclient;

import com.google.gson.JsonObject;
import com.larpclient.module.Module;

public record go(String skin, String cape, boolean slim, boolean hideCape, String name, JsonObject cosmetics) {
   public static  go EMPTY;
   private static  String[] a;
   private static  String[] b;

   public JsonObject json() {
      boolean var10000 = h2.B;
      JsonObject var2 = new JsonObject();
      var2.addProperty("version", 1);
      var2.addProperty("skin", this.skin);
      var2.addProperty("cape", this.cape);
      var2.addProperty("slim", this.slim);
      var2.addProperty("hideCape", this.hideCape);
      var2.addProperty("name", this.name);
      var2.add("cosmetics", this.cosmetics.deepCopy());
      boolean var1 = var10000;
      if (Module.Z) {
         h2.B = !var1;
      }

      return var2;
   }

   public static go parse(JsonObject var0) {
      String var6 = null;
      JsonObject var9 = null;
      boolean var1 = h2.B;
      Object var10000 = var0;
      if (!var1) {
         if (var0.get("version").getAsInt() != 1) {
            throw new IllegalArgumentException("Unsupported appearance version");
         }

         var10000 = var0.get("name");
      }

      String var2;
      var2 = var10000.getAsString();
      var6 = var2;
      label90:
      if (!var1) {
         if (!var2.isEmpty()) {
            var6 = var2;
            if (var1) {
               break label90;
            }

            if (!var2.matches("[A-Za-z0-9_]{1,16}")) {
               throw new IllegalArgumentException("Invalid cosmetic name");
            }
         }

         var6 = var0.get("skin").getAsString();
      }

      String var3 = var6;
      String var4 = var0.get("cape").getAsString();
      String var7 = var3;
      if (!var1) {
         if (var3.length() > 175000) {
            throw new IllegalArgumentException("Image too large");
         }

         var7 = var4;
      }

      label95: {
         String var10001;
         label96: {
            int var8 = var7.length();
            if (!var1) {
               if (var8 > 175000) {
                  throw new IllegalArgumentException("Image too large");
               }

               var9 = var0;
               var10001 = "slim";
               if (var1) {
                  break label96;
               }

               var8 = (com.larpclient.DecompiledValues.integer(var0.getAsJsonPrimitive(var10001).isBoolean()));
            }

            if (var8 == 0) {
               throw new IllegalArgumentException("Invalid skin model");
            }

            var9 = var0;
            if (var1) {
               break label95;
            }

            var10001 = "hideCape";
         }

         if (var9.has(var10001)) {
            var9 = var0;
            if (var1) {
               break label95;
            }

            if (!var0.getAsJsonPrimitive("hideCape").isBoolean()) {
               throw new IllegalArgumentException("Invalid cape mode");
            }
         }

         var9 = kj.I(var0.getAsJsonObject("cosmetics"));
      }

      JsonObject var5 = var9;
      if (var5.toString().length() > 4096) {
         throw new IllegalArgumentException("Cosmetics too large");
      }

      go var10 = new go(
         var3, var4, var0.get("slim").getAsBoolean(), var0.has("hideCape") && var0.get("hideCape").getAsBoolean(), var2, var5.deepCopy()
      );
      if (var1) {
         Module.Z = !Module.Z;
      }

      return var10;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
