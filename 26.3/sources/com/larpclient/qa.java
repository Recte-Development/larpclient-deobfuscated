package com.larpclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Set;

public final class qa {
   private static  Set<String> A;
   private static  String[] a;
   private static  String[] b;

   public static void U(JsonObject var0) {
      com.google.gson.JsonObject var14 = null;
      com.google.gson.JsonObject var17 = null;
      int var10000 = kz.z;
      JsonElement var4 = var0.get("WorldLyrics");
      int var1 = var10000;
      JsonElement var12 = var4;
      if (var1 == 0) {
         if (!(var4 instanceof JsonObject)) {
            return;
         }

         var12 = var4;
      }

      JsonObject var2 = (JsonObject)var12;
      JsonObject var13 = var2;
      if (var1 == 0) {
         var4 = var2.get("settings");
         if (!(var4 instanceof JsonObject)) {
            return;
         }

         var13 = (JsonObject)var4;
      }

      JsonObject var3 = var13;
      if (var1 == 0) {
         label97: {
            String var10001;
            label98: {
               label99: {
                  l(var3, "Count", "Density");
                  l(var3, "Base Scale", "Size");
                  l(var3, "Primary Color", "Color");
                  var14 = var3;
                  var10001 = "Style";
                  if (var1 == 0) {
                     if (var3.has(var10001)) {
                        break label97;
                     }

                     var14 = var3;
                     var10001 = "Animation";
                     if (var1 != 0) {
                        break label99;
                     }
                  }

                  if (!var14.has(var10001)) {
                     break label97;
                  }

                  var14 = var3;
                  var10001 = "Animation";
                  if (var1 != 0) {
                     break label98;
                  }
               }

               if (!var14.get(var10001).isJsonPrimitive()) {
                  break label97;
               }

               var14 = var3;
               var10001 = "Animation";
            }

            String var10002;
            label65: {
               String var10 = var14.get(var10001).getAsString();
               var10001 = "Style";
               var10002 = var10;
               if (var1 == 0) {
                  if (var10.equals("DREAMY")) {
                     var10002 = "Dreamy";
                     break label65;
                  }

                  var10002 = var10;
               }

               if (var1 == 0) {
                  var10002 = var10002.equals("FLOATING") ? "Floating" : "Calm";
               }
            }

            var3.addProperty(var10001, var10002);
         }

         for (String var5 : A) {
            var10000 = (int)var3;
            if (var1 == 0) {
               if (!var3.has(var5)) {
                  continue;
               }

               var10000 = (int)var2.get("legacySettings");
            }

            label55: {
               Object var8 = var10000;
               Object var16 = var8;
               if (var1 == 0) {
                  if (!(var8 instanceof JsonObject)) {
                     var17 = new JsonObject();
                     break label55;
                  }

                  var16 = var8;
               }

               JsonObject var7 = (JsonObject)var16;
               var17 = var7;
            }

            JsonObject var6 = var17;
            var6.add(var5, var3.remove(var5));
            var2.add("legacySettings", var6);
            if (var1 != 0) {
               break;
            }
         }
      }
   }

   private static void l(JsonObject var0, String var1, String var2) {
      int var3 = kz.z;
      JsonObject var10000 = var0;
      if (var3 == 0) {
         if (var0.has(var2)) {
            return;
         }

         var10000 = var0;
      }

      if (var3 == 0) {
         if (!var10000.has(var1)) {
            return;
         }

         var10000 = var0;
      }

      var10000.add(var2, var0.get(var1).deepCopy());
   }

   private qa() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
