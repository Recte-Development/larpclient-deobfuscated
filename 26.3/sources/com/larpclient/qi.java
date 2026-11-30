package com.larpclient;

import com.google.gson.JsonObject;

public final class qi {
   private static  String[] a;
   private static  String[] b;

   private qi() {
   }

   public static String M(String var0) {
      int var10000;
      String var2 = var0;
      byte var3 = -1;
      int var1 = kz.z;
      var10000 = var2.hashCode();
      label93:
      if (var1 == 0) {
         switch (var10000) {
            case -1955878649:
               var10000 = (var2.equals("Normal") ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 == 0) {
                  break;
               }
            case -1085510111:
               var10000 = (var2.equals("Default") ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 == 0) {
                  break;
               }
            case 2433880:
               var10000 = (var2.equals("None") ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 == 0) {
                  break;
               }
            case 80301850:
               var10000 = (var2.equals("Swipe") ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 3;
               if (var1 == 0) {
                  break;
               }
            case -1814666802:
               var10000 = (var2.equals("Smooth") ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 4;
               if (var1 == 0) {
                  break;
               }
            case 79367:
               var10000 = (var2.equals("Old") ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 5;
               if (var1 == 0) {
                  break;
               }
            case -138073504:
               var10000 = (var2.equals("Smooth 2") ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 6;
               if (var1 == 0) {
                  break;
               }
            case 81225479:
               var10000 = (var2.equals("Twist") ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 7;
               if (var1 == 0) {
                  break;
               }
            case 2583650:
               var10000 = (var2.equals("Spin") ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var10000 != 0) {
                  var3 = 8;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0, 1, 2 -> "Mode 1";
         case 3 -> "Mode 2";
         case 4, 5 -> "Module 6";
         case 6 -> "Mode 3";
         case 7 -> "Mode 4";
         case 8 -> "Mode 5";
         default -> var0;
      };
   }

   public static void d(JsonObject var0) {
      int var1;
      JsonObject var10000;
      String var10001;
      label51: {
         var1 = kz.z;
         var10000 = var0;
         if (var1 == 0) {
            if (var0.has("Swing")) {
               var10000 = var0;
               var10001 = "Swing";
               if (var1 != 0) {
                  break label51;
               }

               if (var0.get(var10001).isJsonPrimitive()) {
                  var10000 = var0;
                  var10001 = "Swing";
                  if (var1 != 0) {
                     break label51;
                  }

                  if (var0.getAsJsonPrimitive(var10001).isString()) {
                     var0.addProperty("Swing", M(var0.get("Swing").getAsString()));
                  }
               }
            }

            var10000 = var0;
         }

         var10001 = "Swing Speed";
      }

      if (var1 == 0) {
         if (!var10000.has(var10001)) {
            return;
         }

         var10000 = var0;
         if (var1 != 0) {
            return;
         }

         var10001 = "Duration";
      }

      if (!var10000.has(var10001)) {
         try {
            double var2 = var0.get("Swing Speed").getAsDouble();
            if (Double.isFinite(var2)) {
               var0.addProperty("Duration", Math.clamp(var2 / 6.0, 0.25, 3.0));
            }
         } catch (RuntimeException var4) {
         }
      }

      var0.remove("Swing Speed");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
