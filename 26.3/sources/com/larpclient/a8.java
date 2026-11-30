package com.larpclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.larpclient.module.vp;

public final class a8 {
   private static  String[] a;
   private static  String[] b;

   public static Object f(com.larpclient.module.p<?> var0, JsonElement var1, boolean var2) {
      JsonPrimitive var13 = null;
      double var18 = 0;
      int var3 = kz.z;
      JsonElement var10000 = var1;
      if (var3 == 0) {
         if (var1 == null) {
            throw new IllegalArgumentException("Expected setting primitive");
         }

         var10000 = var1;
      }

      if (var3 == 0) {
         if (!var10000.isJsonPrimitive()) {
            throw new IllegalArgumentException("Expected setting primitive");
         }

         var10000 = var1;
      }

      JsonPrimitive var4 = var10000.getAsJsonPrimitive();
      com.larpclient.module.p var11 = var0;
      if (var3 == 0) {
         if (var0 instanceof com.larpclient.module.q) {
            JsonPrimitive var20 = var4;
            if (var3 == 0) {
               if (!var4.isBoolean()) {
                  throw new IllegalArgumentException("Expected boolean");
               }

               var20 = var4;
            }

            return var20.getAsBoolean();
         }

         var11 = var0;
      }

      if (var3 == 0) {
         if (var11 instanceof vp) {
            vp var9 = (vp)var0;
            if (!var4.isString()) {
               throw new IllegalArgumentException("Expected text");
            }

            return var9.n(var4.getAsString());
         }

         var11 = var0;
      }

      byte var12 = (byte)(com.larpclient.DecompiledValues.byteValue(var11 instanceof com.larpclient.module.i));
      if (var3 == 0) {
         if (var12 != 0) {
            com.larpclient.module.i var8 = (com.larpclient.module.i)var0;
            boolean var19 = var4.isString();
            if (var3 == 0) {
               if (!var19) {
                  throw new IllegalArgumentException("Unsupported mode");
               }

               var19 = var8.acceptsValue(var4.getAsString());
            }

            if (var19) {
               return var4.getAsString();
            }

            throw new IllegalArgumentException("Unsupported mode");
         }

         var12 = (byte)(com.larpclient.DecompiledValues.byteValue(var2));
      }

      label176: {
         label175: {
            if (var3 == 0) {
               if (var12 == 0) {
                  break label175;
               }

               var13 = var4;
               if (var3 != 0) {
                  break label176;
               }

               var12 = (byte)(com.larpclient.DecompiledValues.byteValue(var4.isNumber()));
            }

            if (var12 == 0) {
               throw new IllegalArgumentException("Expected number");
            }
         }

         var13 = var4;
      }

      double var5 = var13.getAsDouble();
      int var14 = (com.larpclient.DecompiledValues.integer(Double.isFinite(var5)));
      if (var3 == 0) {
         if (var14 == 0) {
            throw new IllegalArgumentException("Nonfinite setting");
         }

         var14 = (com.larpclient.DecompiledValues.integer(var0 instanceof com.larpclient.module.z));
      }

      if (var3 == 0) {
         if (var14 != 0) {
            com.larpclient.module.z var10;
            label194: {
               var10 = (com.larpclient.module.z)var0;
               byte var17 = (byte)(com.larpclient.DecompiledValues.byteValue(var2));
               if (var3 == 0) {
                  if (var2 == false) {
                     return var5;
                  }

                  var18 = var5;
                  if (var3 != 0) {
                     break label194;
                  }

                  double var21;
                  var17 = (byte)((var21 = var5 - var10.n()) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1));
               }

               if (var17 < 0) {
                  throw new IllegalArgumentException("Setting outside range");
               }

               var18 = var5;
            }

            if (var3 != 0) {
               return var18;
            }

            if (var18 > var10.x()) {
               throw new IllegalArgumentException("Setting outside range");
            }

            return var5;
         }

         var14 = (com.larpclient.DecompiledValues.integer(var2));
      }

      label163:
      if (var3 == 0) {
         if (var14 != 0) {
            double var15 = var5;
            double var10001 = Math.rint(var5);
            if (var3 == 0) {
               if (var5 != var10001) {
                  throw new IllegalArgumentException("Expected integer");
               }

               var15 = var5;
               var10001 = -2.1474836E9F;
            }

            if (var3 == 0) {
               if (var15 < var10001) {
                  throw new IllegalArgumentException("Expected integer");
               }

               var15 = var5;
               var10001 = 2.147483647E9;
            }

            double var22;
            var14 = (var22 = var15 - var10001) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
            if (var3 != 0) {
               break label163;
            }

            if (var14 > 0) {
               throw new IllegalArgumentException("Expected integer");
            }
         }

         var14 = var4.getAsInt();
      }

      int var7 = var14;
      int var16 = (com.larpclient.DecompiledValues.integer(var0 instanceof com.larpclient.module.h));
      if (var3 == 0) {
         if (var16 != 0) {
            int var23 = var7;
            if (var3 == 0) {
               if (var7 < -1) {
                  throw new IllegalArgumentException("Invalid keybind");
               }

               var23 = var7;
            }

            if (var3 != 0) {
               return var23;
            }

            if (var23 > 348) {
               throw new IllegalArgumentException("Invalid keybind");
            }
         }

         var16 = var7;
      }

      return var16;
   }

   public static void p(com.larpclient.module.p var0, JsonElement var1) {
      var0.setValue(f(var0, var1, false));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
