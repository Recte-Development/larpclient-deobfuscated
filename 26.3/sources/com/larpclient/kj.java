package com.larpclient;

import com.google.gson.JsonObject;

public final class kj {
   private static  String[] a;
   private static  String[] b;

   public static JsonObject I(JsonObject var0) {
      boolean var1 = h2.B;
      JsonObject var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            throw new IllegalArgumentException("Cosmetics too large");
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.toString().length() > 4096) {
            throw new IllegalArgumentException("Cosmetics too large");
         }

         var10000 = new JsonObject();
      }

      JsonObject var2 = var10000;
      var10000 = var0;
      if (!var1) {
         if (var0.has("china_hat")) {
            JsonObject var3 = var0.getAsJsonObject("china_hat");
            var10000 = var3;
            if (!var1) {
               if (var3.get("version").getAsInt() != 1) {
                  throw new IllegalArgumentException("Hat version");
               }

               var10000 = new JsonObject();
            }

            JsonObject var4 = var10000;
            var4.addProperty("version", 1);
            String[] var5 = new String[]{"enabled", "outline"};
            int var6 = var5.length;
            int var7 = 0;

            while (true) {
               if (var7 < var6) {
                  String var8 = var5[var7];
                  if (var1) {
                     break;
                  }

                  var10000 = var3;
                  if (!var1) {
                     if (!var3.get(var8).isJsonPrimitive()) {
                        throw new IllegalArgumentException("Hat flag");
                     }

                     var10000 = var3;
                  }

                  if (!var1) {
                     if (!var10000.getAsJsonPrimitive(var8).isBoolean()) {
                        throw new IllegalArgumentException("Hat flag");
                     }

                     var10000 = var4;
                  }

                  var10000.add(var8, var3.get(var8));
                  var7++;
                  if (!var1) {
                     continue;
                  }
               }

               var5 = new String[]{"top", "rim"};
               var6 = var5.length;
               break;
            }

            var7 = 0;

            String var10001;
            double var10002;
            while (true) {
               if (var7 < var6) {
                  String var12 = var5[var7];
                  var10000 = var3;
                  var10001 = var12;
                  var10002 = -2.1474836E9F;
                  if (var1) {
                     break;
                  }

                  double var9 = W(var3, var12, -2.1474836E9F, 2.147483647E9);
                  if (!var1) {
                     if (var9 != Math.rint(var9)) {
                        throw new IllegalArgumentException("Hat color");
                     }

                     var4.addProperty(var12, (int)var9);
                     var7++;
                  }

                  if (!var1) {
                     continue;
                  }
               }

               var4.addProperty("radius", W(var3, "radius", 0.25, 1.0));
               var4.addProperty("height", W(var3, "height", 0.1, 0.7));
               var4.addProperty("offset", W(var3, "offset", 0.0, 0.5));
               var10000 = var4;
               var10001 = "opacity";
               var10002 = W(var3, "opacity", 0.1, 1.0);
               break;
            }

            var10000.addProperty(var10001, var10002);
            var2.add("china_hat", var4);
         }

         var10000 = var2;
      }

      return var10000;
   }

   private static double W(JsonObject var0, String var1, double var2, double var4) {
      boolean var6 = h2.B;
      JsonObject var10000 = var0;
      String var10001 = var1;
      if (!var6) {
         if (!var0.get(var1).isJsonPrimitive()) {
            throw new IllegalArgumentException("Hat number");
         }

         var10000 = var0;
         var10001 = var1;
      }

      if (!var6) {
         if (!var10000.getAsJsonPrimitive(var10001).isNumber()) {
            throw new IllegalArgumentException("Hat number");
         }

         var10000 = var0;
         var10001 = var1;
      }

      double var7 = var10000.get(var10001).getAsDouble();
      double var9 = var7;
      if (!var6) {
         if (!Double.isFinite(var7)) {
            throw new IllegalArgumentException("Hat range");
         }

         var9 = var7;
      }

      if (!var6) {
         if (var9 < var2) {
            throw new IllegalArgumentException("Hat range");
         }

         var9 = var7;
      }

      if (!var6) {
         if (var9 > var4) {
            throw new IllegalArgumentException("Hat range");
         }

         var9 = var7;
      }

      return var9;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
