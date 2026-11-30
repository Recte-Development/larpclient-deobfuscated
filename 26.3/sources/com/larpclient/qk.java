package com.larpclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public record qk(List<JsonObject> items, int total, int offset, int limit) {
   private static  String[] a;
   private static  String[] b;

   public static qk validate(JsonObject var0) {
      com.google.gson.JsonObject var14 = null;
      int var1 = rd.E;

      try {
         int var2 = var0.get("total").getAsInt();
         int var3 = var0.get("offset").getAsInt();
         int var4 = var0.get("limit").getAsInt();
         int var10000 = var2;
         if (var1 == 0) {
            if (var2 < 0) {
               throw h9.m();
            }

            var10000 = var3;
         }

         if (var1 == 0) {
            if (var10000 < 0) {
               throw h9.m();
            }

            var10000 = var4;
         }

         if (var1 == 0) {
            if (var10000 < 1) {
               throw h9.m();
            }

            var10000 = var4;
         }

         if (var10000 <= 100) {
            JsonArray var5 = var0.getAsJsonArray("items");
            if (var5.size() > var4) {
               throw h9.m();
            }

            ArrayList var6 = new ArrayList();

            for (JsonElement var8 : var5) {
               JsonObject var9 = h7.L(var8).deepCopy();
               Iterator var10 = List.of(a(13336, -21530), "author", "minecraftVersion", "larpVersion").iterator();

               while (true) {
                  if (var10.hasNext()) {
                     String var13 = (String)var10.next();
                     if (var1 != 0) {
                        break;
                     }

                     label55: {
                        String var11;
                        var11 = var13;
                        var14 = var9;
                        label54:
                        if (var1 == 0) {
                           if (var9.has(var11)) {
                              var14 = var9;
                              if (var1 != 0) {
                                 break label54;
                              }

                              if (!var9.get(var11).isJsonNull()) {
                                 break label55;
                              }
                           }

                           var14 = var9;
                        }

                        var14.addProperty(var11, "");
                     }

                     if (var1 == 0) {
                        continue;
                     }
                  }

                  kd.W(var9, "id");
                  h7.r(h7.w(var9, "name", 32));
                  kd.O(var9);
                  h7.w(var9, "description", 4000);
                  h7.w(var9, "author", 160);
                  h7.w(var9, "minecraftVersion", 40);
                  h7.w(var9, "larpVersion", 40);
                  break;
               }

               var6.add(var9.deepCopy());
               if (var1 != 0) {
                  break;
               }
            }

            return new qk(List.copyOf(var6), var2, var3, var4);
         } else {
            throw h9.m();
         }
      } catch (RuntimeException var12) {
         throw h9.m();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
