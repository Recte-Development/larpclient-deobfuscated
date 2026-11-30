package com.larpclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Set;

public final class qj {
   private static  JsonObject E;
   private static  String[] a;
   private static  String[] b;

   private qj() {
   }

   public static void R(JsonObject var0) {
      E.entrySet().forEach(var1 -> var0.add((String)var1.getKey(), ((JsonElement)var1.getValue()).deepCopy()));
   }

   public static void j(String var0, JsonElement var1) {
      int var2;
      int var10000;
      String var3 = var0;
      byte var4 = -1;
      var2 = kz.z;
      var10000 = var3.hashCode();
      label79:
      if (var2 == 0) {
         switch (var10000) {
            case 93832707:
               var10000 = (var3.equals("bloom") ? 1 : 0);
               if (var2 != 0) {
                  break label79;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 0;
               if (var2 == 0) {
                  break;
               }
            case 3027047:
               var10000 = (var3.equals("blur") ? 1 : 0);
               if (var2 != 0) {
                  break label79;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 1;
               if (var2 == 0) {
                  break;
               }
            case -1814526608:
               var10000 = (var3.equals("bloomIntensity") ? 1 : 0);
               if (var2 != 0) {
                  break label79;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 2;
               if (var2 == 0) {
                  break;
               }
            case 2052149365:
               var10000 = (var3.equals("bloomRadius") ? 1 : 0);
               if (var2 != 0) {
                  break label79;
               }

               if (var10000 != 0) {
                  var4 = 3;
               }
         }

         var10000 = var4;
      }

      label54: {
         if (var2 == 0) {
            switch (var10000) {
               case 0:
               case 1:
                  var10000 = (Set.of("Off", "Low", "Medium", "High", "Ultra").contains(var1.getAsString()) ? 1 : 0);
                  break;
               case 2:
               case 3:
                  float var5 = var1.getAsFloat();
                  boolean var8 = Float.isFinite(var5);
                  if (var2 == 0) {
                     if (!var8) {
                        throw new IllegalArgumentException("Nonfinite post setting");
                     }

                     var8 = var0.equals("bloomRadius");
                  }

                  float var6 = var8 ? 0.5F : 0.0F;
                  float var7 = var0.equals("bloomRadius") ? 3.0F : 2.0F;
                  var1 = new JsonPrimitive(Math.clamp(var5, var6, var7));
                  if (var2 == 0) {
                     break label54;
                  }

                  throw new IllegalArgumentException("Unknown post-processing setting");
               default:
                  throw new IllegalArgumentException("Unknown post-processing setting");
            }
         }

         if (var10000 == 0) {
            throw new IllegalArgumentException("Invalid quality");
         }
      }

      E.add(var0, var1.deepCopy());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
