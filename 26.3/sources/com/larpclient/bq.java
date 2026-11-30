package com.larpclient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.larpclient.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Pattern;

public record bq(boolean enabled, int keybind, Map<com.larpclient.module.p<?>, Object> settings, JsonObject archive) {
   private static  Gson GSON;
   private static  Pattern PRIVATE_FIELD;
   private static  String[] a;
   private static  String[] b;

   public static bq decode(Module var0, JsonObject var1) {
      JsonObject var3 = readArchive(var1);
      int var10000 = kz.z;
      boolean var4 = var0.isEnabled();
      int var2 = var10000;
      var10000 = (com.larpclient.DecompiledValues.integer(var1.has("enabled")));
      if (var2 == 0) {
         if (var10000 != 0) {
            JsonElement var5 = var1.get("enabled");
            JsonElement var17 = var5;
            if (var2 == 0) {
               if (!var5.isJsonPrimitive()) {
                  throw new IllegalArgumentException("Expected boolean");
               }

               var17 = var5;
            }

            if (var2 == 0) {
               if (!var17.getAsJsonPrimitive().isBoolean()) {
                  throw new IllegalArgumentException("Expected boolean");
               }

               var17 = var5;
            }

            var4 = var17.getAsBoolean();
         }

         var10000 = var0.getKeyBind();
      }

      int var13 = var10000;
      JsonObject var18 = var1;
      if (var2 == 0) {
         if (var1.has("keybind")) {
            JsonElement var6 = var1.get("keybind");
            JsonElement var19 = var6;
            if (var2 == 0) {
               if (!var6.isJsonPrimitive()) {
                  throw new IllegalArgumentException("Invalid module keybind");
               }

               var19 = var6;
            }

            double var7 = var19.getAsDouble();
            double var20 = var7;
            if (var2 == 0) {
               if (!Double.isFinite(var7)) {
                  throw new IllegalArgumentException("Invalid module keybind");
               }

               var20 = var7;
            }

            label116: {
               double var10001 = Math.rint(var7);
               if (var2 == 0) {
                  if (var20 != var10001) {
                     throw new IllegalArgumentException("Invalid module keybind");
                  }

                  var20 = var7;
                  if (var2 != 0) {
                     break label116;
                  }

                  var10001 = -1.0;
               }

               if (var20 < var10001) {
                  throw new IllegalArgumentException("Invalid module keybind");
               }

               var20 = var7;
            }

            if (var2 == 0) {
               if (var20 > 348.0) {
                  throw new IllegalArgumentException("Invalid module keybind");
               }

               var20 = var7;
            }

            var13 = (int)var20;
         }

         var18 = var1;
      }

      if (var2 == 0) {
         var18 = var18.has("settings") ? var1.getAsJsonObject("settings") : new JsonObject();
      }

      JsonObject var14 = var18;
      LinkedHashMap var15 = new LinkedHashMap();

      for (Entry var9 : var14.entrySet()) {
         com.larpclient.module.p var10 = var0.getSettings().stream().filter(var1x -> var1x.P().equals(var9.getKey())).findFirst().orElse(null);
         if (var2 == 0) {
            if (var10 == null) {
               gw.C("Config", "Unknown setting {}.{} ignored; its value is kept for future saves", var0.getName(), var9.getKey());
               if (var2 == 0) {
                  continue;
               }
            }

            try {
               var15.put(var10, a8.f(var10, (JsonElement)var9.getValue(), true));
            } catch (RuntimeException var12) {
               gw.b("Config", "Invalid {}.{}; keeping prior/default value: {}", var0.getName(), var10.P(), var12.toString());
            }
         }

         if (var2 != 0) {
            break;
         }
      }

      return new bq(var4, var13, Collections.unmodifiableMap(var15), var3);
   }

   public void apply(Module var1) {
      boolean var3 = var1.isEnabled();
      int var10000 = kz.z;
      int var4 = var1.getKeyBind();
      LinkedHashMap var5 = new LinkedHashMap();
      Iterator var6 = var1.getSettings().iterator();
      int var2 = var10000;

      while (true) {
         if (var6.hasNext()) {
            com.larpclient.module.p var7 = (com.larpclient.module.p)var6.next();
            if (var2 != 0) {
               break;
            }

            var5.put(var7, var7.getValue());
            if (var2 == 0) {
               continue;
            }
         }

         try {
            if (var3) {
               var1.disable();
            }

            var1.setKeyBind(this.keybind);
            this.settings.forEach((var0, var1x) -> var0.setValue(var1x));
            var1.setEnabled(this.enabled);
            break;
         } catch (RuntimeException var11) {
            RuntimeException var12 = var11;
            var1.setKeyBind(var4);
            Iterator var13 = var5.entrySet().iterator();

            while (true) {
               if (var13.hasNext()) {
                  Entry var8 = (Entry)var13.next();
                  if (var2 != 0) {
                     break;
                  }

                  try {
                     ((com.larpclient.module.p)var8.getKey()).setValue(var8.getValue());
                  } catch (RuntimeException var10) {
                     var12.addSuppressed(var10);
                  }

                  if (var2 == 0) {
                     continue;
                  }
               }

               var1.setEnabled(var3);
               break;
            }

            throw var12;
         }
      }
   }

   public static JsonObject snapshot(Module var0) {
      JsonObject var6 = null;
      int var10000 = kz.z;
      JsonObject var2 = new JsonObject();
      int var1 = var10000;
      var2.addProperty("enabled", var0.isEnabledPreference());
      var2.addProperty("keybind", var0.getKeyBind());
      JsonObject var3 = new JsonObject();
      Iterator var4 = var0.getSettings().iterator();

      while (true) {
         if (var4.hasNext()) {
            com.larpclient.module.p var5 = (com.larpclient.module.p)var4.next();
            var6 = var3;
            if (var1 != 0) {
               break;
            }

            var3.add(var5.P(), GSON.toJsonTree(var5.getValue()));
            if (var1 == 0) {
               continue;
            }
         }

         var2.add("settings", var3);
         var6 = var2;
         break;
      }

      return var6;
   }

   public static JsonElement preserveUnchanged(JsonElement var0, JsonElement var1, JsonElement var2) {
      int var3;
      JsonElement var10000;
      var3 = kz.z;
      var10000 = var0;
      label55:
      if (var3 == 0) {
         if (var0 instanceof JsonObject) {
            var10000 = (JsonObject)var0;
            if (var3 != 0) {
               break label55;
            }

            Object var4 = var10000;
            if (var1 instanceof JsonObject var5) {
               JsonObject var6 = var4.deepCopy();

               for (Entry var8 : var5.entrySet()) {
                  label33: {
                     var10000 = var2;
                     if (var3 == 0) {
                        if (!(var2 instanceof JsonObject)) {
                           var10000 = null;
                           break label33;
                        }

                        var10000 = var2;
                     }

                     JsonObject var10 = (JsonObject)var10000;
                     var10000 = var10.get((String)var8.getKey());
                  }

                  JsonElement var9 = var10000;
                  var6.add((String)var8.getKey(), preserveUnchanged(var4.get((String)var8.getKey()), (JsonElement)var8.getValue(), var9));
                  if (var3 != 0) {
                     break;
                  }
               }

               return var6;
            }
         }

         var10000 = var0;
      }

      if (var3 == 0) {
         if (var10000 != null) {
            if (var3 != 0) {
               return var1.deepCopy();
            }

            if (var1.equals(var2)) {
               return var0.deepCopy();
            }
         }

         var10000 = var1;
      }

      return var10000.deepCopy();
   }

   private static JsonObject readArchive(JsonObject var0) {
      java.lang.Object var17 = null;
      String var14 = null;
      JsonPrimitive var19 = null;
      String var21 = null;
      int var1 = kz.z;
      JsonObject var10000 = var0;
      if (var1 == 0) {
         if (!var0.has("legacySettings")) {
            return null;
         }

         var10000 = var0.get("legacySettings");
      }

      Object var2 = var10000;
      var10000 = var2;
      if (var1 == 0) {
         if (!var2.isJsonObject()) {
            throw new IllegalArgumentException("Expected object");
         }

         var10000 = var2;
      }

      JsonObject var3 = var10000.getAsJsonObject();
      var10000 = var3;
      if (var1 == 0) {
         if (var3.size() > 200) {
            throw new IllegalArgumentException("Too many legacy settings");
         }

         var10000 = var3;
      }

      Iterator var4 = var10000.entrySet().iterator();

      while (true) {
         if (var4.hasNext()) {
            Entry var5 = (Entry)var4.next();
            var14 = (String)var5.getKey();
            if (var1 != 0) {
               break;
            }

            String var6 = var14;
            String var15 = var6;
            if (var1 == 0) {
               if (var6.isEmpty()) {
                  throw new IllegalArgumentException("Invalid profile field name");
               }

               var15 = var6;
            }

            if (var1 == 0) {
               if (var15.length() > 128) {
                  throw new IllegalArgumentException("Invalid profile field name");
               }

               var15 = var6;
            }

            if (var1 == 0) {
               if (var15.chars().anyMatch(Character::isISOControl)) {
                  throw new IllegalArgumentException("Invalid profile field name");
               }

               var15 = "__proto__";
            }

            label180: {
               boolean var16 = Set.of(var15, "constructor", "prototype").contains(var6);
               if (var1 == 0) {
                  if (var16) {
                     throw new IllegalArgumentException("Remove unsafe or authentication fields before sharing");
                  }

                  var17 = PRIVATE_FIELD;
                  if (var1 != 0) {
                     break label180;
                  }

                  var16 = PRIVATE_FIELD.matcher(var6).matches();
               }

               if (var16) {
                  throw new IllegalArgumentException("Remove unsafe or authentication fields before sharing");
               }

               var17 = var5.getValue();
            }

            JsonElement var7 = (JsonElement)var17;
            JsonElement var18 = var7;
            if (var1 == 0) {
               if (!var7.isJsonPrimitive()) {
                  throw new IllegalArgumentException("Invalid legacy value");
               }

               var18 = var7;
            }

            label155: {
               label154: {
                  label182: {
                     JsonPrimitive var8 = var18.getAsJsonPrimitive();
                     var19 = var8;
                     if (var1 == 0) {
                        if (var8.isNumber()) {
                           double var9 = var8.getAsDouble();
                           double var20 = var9;
                           if (var1 == 0) {
                              if (!Double.isFinite(var9)) {
                                 throw new IllegalArgumentException("Number outside supported range");
                              }

                              var20 = var9;
                           }

                           double var10001 = -1.0E15;
                           if (var1 == 0) {
                              if (var20 < -1.0E15) {
                                 throw new IllegalArgumentException("Number outside supported range");
                              }

                              var20 = var9;
                              var10001 = 1.0E15;
                           }

                           if (var20 > var10001) {
                              throw new IllegalArgumentException("Number outside supported range");
                           }

                           if (var1 == 0) {
                              break label182;
                           }
                        }

                        var19 = var8;
                     }

                     if (var1 != 0) {
                        break label154;
                     }

                     if (var19.isString()) {
                        String var11 = var8.getAsString();
                        var21 = var11;
                        if (var1 == 0) {
                           if (var11.length() > 8192) {
                              throw new IllegalArgumentException("Invalid profile text");
                           }

                           var21 = var11;
                        }

                        if (var1 == 0) {
                           if (var21.chars().anyMatch(var0x -> {
                              int var1x = kz.z;
                              int var10000x = var0x;
                              if (var1x == 0) {
                                 if (!Character.isISOControl(var0x)) {
                                    return false;
                                 }

                                 var10000x = var0x;
                              }

                              if (var1x == 0) {
                                 if (var10000x == 9) {
                                    return false;
                                 }

                                 var10000x = var0x;
                              }

                              if (var1x == 0) {
                                 if (var10000x == 10) {
                                    return false;
                                 }

                                 var10000x = var0x;
                              }

                              return (boolean)(var1x != 0 ? (var10000x != 0) : var10000x != 13);
                           })) {
                              throw new IllegalArgumentException("Invalid profile text");
                           }

                           var21 = var6;
                        }

                        if (var1 != 0) {
                           break label155;
                        }

                        if (var21.equals("Text List")) {
                           continue;
                        }
                     }
                  }

                  var19 = var7;
               }

               var21 = var19.toString();
            }

            if (var21.length() > 128) {
               throw new IllegalArgumentException("Invalid legacy value");
            }

            if (var1 == 0) {
               continue;
            }
         }

         if (var1 != 0) {
            return var3;
         }

         var14 = var3.toString();
         break;
      }

      if (var14.getBytes(StandardCharsets.UTF_8).length > 131072) {
         throw new IllegalArgumentException("Profile exceeds 128 KiB");
      } else {
         return var3.deepCopy();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
