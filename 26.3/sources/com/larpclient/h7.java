package com.larpclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.larpclient.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Pattern;

public final class h7 {
   private static  Pattern K;
   private static  Pattern A;
   private static  String[] a;
   private static  String[] b;

   public static String r(String var0) {
      int var1 = rd.E;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            throw new IllegalArgumentException("Profile name must be 1\u201332 letters, digits, spaces, _ or -");
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (!var10000.matches("[A-Za-z0-9 _-]{1,32}")) {
            throw new IllegalArgumentException("Profile name must be 1\u201332 letters, digits, spaces, _ or -");
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.isBlank()) {
            throw new IllegalArgumentException("Profile name must be 1\u201332 letters, digits, spaces, _ or -");
         }

         var10000 = var0;
      }

      return var10000;
   }

   public static JsonObject t(String var0, JsonObject var1, List<Module> var2) {
      boolean var11 = false;
      JsonObject var10 = null;
      JsonObject var13 = null;
      int var3;
      JsonObject var4;
      JsonObject var5;
      int var12;
      label86: {
         var1 = d(var1);
         M(var1);
         var4 = new JsonObject();
         var4.addProperty("name", r(var0));
         var12 = rd.E;
         var4.addProperty("description", "");
         var3 = var12;
         var4.add("tags", new JsonArray());
         var4.addProperty("minecraftVersion", rd.V);
         var4.addProperty("larpVersion", rd.p);
         var4.add("schemaVersion", var1.get("schema").deepCopy());
         var5 = var1.deepCopy();
         var10 = var5;
         label81:
         if (var3 == 0) {
            if (var5.has("ui")) {
               JsonObject var6;
               label77: {
                  var6 = var5.getAsJsonObject("ui");
                  var10 = var6;
                  String var10001 = "category";
                  if (var3 == 0) {
                     if (var6.has(var10001)) {
                        var11 = Set.of("MISC", "DONUT_RIGS").contains(var6.get("category").getAsString());
                        if (var3 != 0) {
                           break label77;
                        }

                        if (var11) {
                           var6.addProperty("category", "PLAYER");
                        }
                     }

                     var10 = var6;
                     if (var3 != 0) {
                        break label81;
                     }

                     var10001 = "category";
                  }

                  var11 = var10.has(var10001);
               }

               if (var11) {
                  var12 = (com.larpclient.DecompiledValues.integer(Set.of("BASE_FINDING", "COSMETICS").contains(var6.get("category").getAsString())));
                  if (var3 != 0) {
                     break label86;
                  }

                  if (com.larpclient.DecompiledValues.bool(var12)) {
                     var6.addProperty("category", "RENDER");
                  }
               }
            }

            var10 = var5;
         }

         if (var3 != 0) {
            return var10;
         }

         var12 = (var10.has("ui") ? 1 : 0);
      }

      String var15;
      label59: {
         if (com.larpclient.DecompiledValues.bool(var12)) {
            var13 = var5;
            var15 = "ui";
            if (var3 != 0) {
               break label59;
            }

            if (var5.getAsJsonObject(var15).has("clickGui")) {
               JsonObject var17 = var5.getAsJsonObject("ui").getAsJsonObject("clickGui");
               if (var3 != 0) {
                  return var17;
               }

               JsonObject var9 = var17;
               if (var9.has("page")) {
                  String var7;
                  label52: {
                     var7 = var9.get("page").getAsString();
                     String var14 = "Settings";
                     if (var3 == 0) {
                        if (!Set.of(
                              var14,
                              "Appearance",
                              "Account",
                              "HUD Editor",
                              "Local",
                              "Cloud",
                              "Import",
                              "Marketplace",
                              "Experimental"
                           )
                           .contains(var7)) {
                           break label52;
                        }

                        var14 = m1.N(var7);
                     }

                     var7 = var14;
                  }

                  var15 = "page";
                  String var10002 = var7;
                  if (var3 == 0) {
                     var10002 = var7.equals("Settings") ? "Appearance" : var7;
                  }

                  var9.addProperty(var15, var10002);
               }
            }
         }

         var13 = var4;
         var15 = "config";
      }

      var13.add(var15, var5);
      return var4;
   }

   static void M(JsonObject var0) {
      double var2 = 0.5;
      double var4 = 2.5;
      int var10000 = rd.E;
      JsonElement var8 = var0.get("ui");
      int var1 = var10000;
      JsonElement var18 = var8;
      if (var1 == 0) {
         if (!(var8 instanceof JsonObject)) {
            return;
         }

         var18 = var8;
      }

      JsonObject var6 = (JsonObject)var18;
      JsonObject var19 = var6;
      if (var1 == 0) {
         var8 = var6.get("hudStyles");
         if (!(var8 instanceof JsonObject)) {
            return;
         }

         var19 = (JsonObject)var8;
      }

      JsonObject var7 = var19;
      if (var1 == 0) {
         Iterator var15 = var7.entrySet().iterator();

         Entry var9;
         double var17;
         while (true) {
            if (var15.hasNext()) {
               var9 = (Entry)var15.next();
               var17 = (double)var9.getValue();
               Object var20 = var17;
               if (var1 == 0) {
                  if (!(var17 instanceof JsonObject)) {
                     continue;
                  }

                  var20 = var17;
               }

               JsonObject var10 = (JsonObject)var20;
               JsonElement var16 = var10.get("scale");
               JsonElement var21 = var16;
               if (var1 == 0) {
                  if (!(var16 instanceof JsonPrimitive)) {
                     continue;
                  }

                  var21 = var16;
               }

               JsonPrimitive var11 = (JsonPrimitive)var21;
               JsonPrimitive var22 = var11;
               if (var1 == 0) {
                  if (!var11.isNumber()) {
                     continue;
                  }

                  var22 = var11;
               }

               var17 = var22.getAsDouble();
               double var23 = var17;
               double var10001 = var2;
               if (var1 == 0) {
                  if (var17 < var2) {
                     break;
                  }

                  var23 = var17;
                  var10001 = var4;
               }

               if (var23 > var10001) {
                  break;
               }

               if (var1 == 0) {
                  continue;
               }
            }

            return;
         }

         throw new IllegalArgumentException(
            String.format(Locale.ROOT, "Cloud profiles support HUD widget sizes from %d%% to %d%%. Resize the %s widget (%d%%), then upload again.", Math.round(var2 * 100.0), Math.round(var4 * 100.0), var9.getKey(), Math.round(var17 * 100.0))
         );
      }
   }

   public static h7.s e(JsonObject var0, List<Module> var1) {
      JsonObject var10 = null;
      JsonObject var12 = null;
      int var14 = 0;
      String var3 = r(w(var0, "name", 32));
      int var10000 = rd.E;
      String var4 = w(var0, "larpVersion", 40);
      int var2 = var10000;
      String var5 = w(var0, "minecraftVersion", 40);
      Iterator var6 = List.of(var4, var5).iterator();

      label68: {
         while (true) {
            if (var6.hasNext()) {
               String var7 = (String)var6.next();
               if (var2 != 0) {
                  break;
               }

               if (!var7.matches("[A-Za-z0-9][A-Za-z0-9._+-]{0,39}")) {
                  throw new IllegalArgumentException("Invalid source version label");
               }

               if (var2 == 0) {
                  continue;
               }
            }

            var12 = var0;
            if (var2 != 0) {
               break label68;
            }

            if (var0.has("schemaVersion")) {
               W(var0.get("schemaVersion"), 1.0, 2.147483647E9, true);
            }
            break;
         }

         var12 = d(L(var0.get("config")));
      }

      label55: {
         label54: {
            var10 = var12;
            String var13 = var4;
            if (var2 == 0) {
               if (var4.equals(rd.p)) {
                  var14 = (var5.equals(rd.V) ? 1 : 0);
                  if (var2 != 0) {
                     break label55;
                  }

                  if (var14 != 0) {
                     break label54;
                  }
               }

               var13 = "Config";
            }

            gw.C(var13, "Accepted profile from Larp {} / Minecraft {} for Larp {} / Minecraft {}; unavailable settings stay saved", var4, var5, rd.p, rd.V);
         }

         var14 = 0;
      }

      int var11 = var14;

      for (Entry var9 : var10.getAsJsonObject("modules").entrySet()) {
         label40: {
            JsonElement var15 = (JsonElement)var9.getValue();
            if (var2 == 0) {
               if (!var15.getAsJsonObject().has("enabled")) {
                  break label40;
               }

               var15 = ((JsonElement)var9.getValue()).getAsJsonObject().get("enabled");
            }

            if (var15.getAsBoolean()) {
               var11++;
            }
         }

         if (var2 != 0) {
            break;
         }
      }

      return new h7.s(var3, var4, var5, var10.getAsJsonObject("modules").size(), var11, var10.deepCopy());
   }

   public static void M(JsonObject var0, List<Module> var1) {
      d(var0);
   }

   public static JsonObject d(JsonObject var0) {
      return x(var0, true);
   }

   public static JsonObject q(JsonObject var0) {
      return x(var0, false);
   }

   private static JsonObject x(JsonObject var0, boolean var1) {
      int var2;
      JsonObject var3;
      JsonObject var10;
      label92: {
         String var10001;
         label93: {
            int var10000 = rd.E;
            G(var0, var1);
            var2 = var10000;
            var3 = var0.deepCopy();
            if (var2 == 0) {
               if (!var3.has("modules")) {
                  var10 = var3;
                  var10001 = "schema";
                  if (var2 != 0) {
                     break label93;
                  }

                  if (!var3.has(var10001)) {
                     JsonObject var4 = var3;
                     var3 = new JsonObject();
                     var3.add("modules", var4);
                  }
               }

               H(var3, "schema", "ui", "modules");
            }

            var10 = var3;
            if (var2 != 0) {
               break label92;
            }

            var10001 = "schema";
         }

         if (!var10.has(var10001)) {
            var3.addProperty("schema", 2);
         }

         var10 = var3;
      }

      if (var2 == 0) {
         if (!var10.has("ui")) {
            var3.add("ui", new JsonObject());
         }

         W(var3.get("schema"), 1.0, 2.147483647E9, true);
         var10 = L(var3.get("modules"));
      }

      JsonObject var9 = var10;
      var10 = var9;
      if (var2 == 0) {
         if (var9.size() > 200) {
            throw new IllegalArgumentException("Too many modules");
         }

         var10 = var9;
      }

      Iterator var5 = var10.entrySet().iterator();

      while (true) {
         if (var5.hasNext()) {
            Entry var6 = (Entry)var5.next();
            JsonObject var7 = L((JsonElement)var6.getValue());
            var10 = var7;
            if (var2 == 0) {
               H(var7, "enabled", "keybind", "settings", "legacySettings");
               g2.I$V(var7);
               var10 = var7;
               if (var2 != 0) {
                  break;
               }

               if (var7.has("enabled")) {
                  k(var7.get("enabled"));
               }

               var10 = var7;
            }

            label71: {
               label96: {
                  String var14 = "keybind";
                  if (var2 == 0) {
                     if (var10.has(var14)) {
                        W(var7.get("keybind"), -1.0, 348.0, true);
                     }

                     var10 = var7;
                     if (var2 != 0) {
                        break label96;
                     }

                     var14 = "settings";
                  }

                  if (!var10.has(var14)) {
                     break label71;
                  }

                  var10 = L(var7.get("settings"));
               }

               if (var10.size() > 200) {
                  throw new IllegalArgumentException("Too many settings");
               }
            }

            if (var2 == 0) {
               continue;
            }
         }

         I(L(var3.get("ui")));
         var3 = g2.Q(var3);
         G(var3, var1);
         var10 = var3;
         break;
      }

      return var10;
   }

   public static void W(JsonElement var0) {
      G(var0, true);
   }

   public static void G(JsonElement var0, boolean var1) {
      r(var0, 0, new int[1], var1);
      if (var0.toString().getBytes(StandardCharsets.UTF_8).length > 131072) {
         throw new IllegalArgumentException("Profile exceeds 128 KiB");
      }
   }

   private static void r(JsonElement var0, int var1, int[] var2, boolean var3) {
      java.lang.Object var15 = null;
      JsonElement var18 = null;
      int var4 = rd.E;
      int var10000 = ++var2[0];
      if (var4 == 0) {
         if (var10000 > 20000) {
            throw new IllegalArgumentException("Profile data is too complex");
         }

         var10000 = var1;
      }

      if (var10000 <= 10) {
         JsonElement var11 = var0;
         if (var4 == 0) {
            if (var0 == null) {
               return;
            }

            var11 = var0;
         }

         if (var4 == 0) {
            if (var11.isJsonNull()) {
               return;
            }

            var11 = var0;
         }

         if (var4 == 0) {
            if (var11.isJsonObject()) {
               JsonElement var12 = var0;
               if (var4 == 0) {
                  if (var0.getAsJsonObject().size() > 512) {
                     throw new IllegalArgumentException("Too many profile fields");
                  }

                  var12 = var0;
               }

               for (Entry var6 : var12.getAsJsonObject().entrySet()) {
                  String var7 = (String)var6.getKey();
                  if (var4 != 0) {
                     return;
                  }

                  String var13 = var7;
                  if (var4 == 0) {
                     if (var7.isEmpty()) {
                        throw new IllegalArgumentException("Invalid profile field name");
                     }

                     var13 = var7;
                  }

                  if (var4 == 0) {
                     if (var13.length() > 128) {
                        throw new IllegalArgumentException("Invalid profile field name");
                     }

                     var13 = var7;
                  }

                  if (var4 == 0) {
                     if (var13.chars().anyMatch(Character::isISOControl)) {
                        throw new IllegalArgumentException("Invalid profile field name");
                     }

                     var13 = "__proto__";
                  }

                  label199: {
                     boolean var14 = Set.of(var13, "constructor", "prototype").contains(var7);
                     if (var4 == 0) {
                        if (var14) {
                           throw new IllegalArgumentException("Remove unsafe or authentication fields before sharing");
                        }

                        var15 = K;
                        if (var4 != 0) {
                           break label199;
                        }

                        var14 = K.matcher(var7).matches();
                     }

                     if (var14) {
                        throw new IllegalArgumentException("Remove unsafe or authentication fields before sharing");
                     }

                     var15 = var6.getValue();
                  }

                  r((JsonElement)var15, var1 + 1, var2, var3);
                  if (var4 != 0) {
                     break;
                  }
               }

               if (var4 == 0) {
                  return;
               }
            }

            var11 = var0;
         }

         if (var4 == 0) {
            if (var11.isJsonArray()) {
               JsonElement var16 = var0;
               if (var4 == 0) {
                  if (var0.getAsJsonArray().size() > 512) {
                     throw new IllegalArgumentException("Too many profile entries");
                  }

                  var16 = var0;
               }

               for (JsonElement var10 : var16.getAsJsonArray()) {
                  r(var10, var1 + 1, var2, var3);
                  if (var4 != 0) {
                     return;
                  }

                  if (var4 != 0) {
                     break;
                  }
               }

               if (var4 == 0) {
                  return;
               }
            }

            var11 = var0;
         }

         label203: {
            JsonPrimitive var17 = var11.getAsJsonPrimitive();
            if (var4 == 0) {
               if (var17.isNumber()) {
                  W(var0, -1.0E15, 1.0E15, false);
                  if (var4 == 0) {
                     return;
                  }
               }

               var18 = var0;
               if (var4 != 0) {
                  break label203;
               }

               var17 = var0.getAsJsonPrimitive();
            }

            if (!var17.isString()) {
               return;
            }

            var18 = var0;
         }

         String var9 = var18.getAsString();
         String var19 = var9;
         if (var4 == 0) {
            if (var9.length() > 8192) {
               throw new IllegalArgumentException("Invalid profile text");
            }

            var19 = var9;
         }

         boolean var20 = var19.chars().anyMatch(var0x -> {
            int var1x = rd.E;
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
         });
         if (var4 == 0) {
            if (var20) {
               throw new IllegalArgumentException("Invalid profile text");
            }

            var20 = var3;
         }

         if (var4 == 0) {
            if (!var20) {
               return;
            }

            var20 = A.matcher(var9).find();
         }

         if (var20) {
            throw new IllegalArgumentException("Text that looks like a credential, such as \"Bearer ...\", cannot be shared. Change it, then share again.");
         }
      } else {
         throw new IllegalArgumentException("Profile data is too complex");
      }
   }

   private static void I(JsonObject param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/rd.E I
      // 003: sipush -11056
      // 006: sipush -29416
      // 009: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 00c: sipush -11022
      // 00f: sipush 29054
      // 012: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 015: sipush -11043
      // 018: sipush 996
      // 01b: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 01e: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 021: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 026: astore 2
      // 027: istore 1
      // 028: aload 2
      // 029: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 02e: ifeq 05c
      // 031: aload 2
      // 032: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 037: checkcast java/lang/String
      // 03a: astore 3
      // 03b: iload 1
      // 03c: ifne 066
      // 03f: aload 0
      // 040: aload 3
      // 041: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 044: ifeq 058
      // 047: new java/lang/IllegalArgumentException
      // 04a: dup
      // 04b: sipush -11052
      // 04e: sipush 4844
      // 051: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 054: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 057: athrow
      // 058: iload 1
      // 059: ifeq 028
      // 05c: aload 0
      // 05d: invokevirtual com/google/gson/JsonObject.entrySet ()Ljava/util/Set;
      // 060: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 065: astore 2
      // 066: aload 2
      // 067: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 06c: ifeq 5bd
      // 06f: aload 2
      // 070: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 075: checkcast java/util/Map$Entry
      // 078: astore 3
      // 079: aload 3
      // 07a: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 07f: checkcast com/google/gson/JsonElement
      // 082: astore 4
      // 084: aload 3
      // 085: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 08a: checkcast java/lang/String
      // 08d: astore 5
      // 08f: bipush -1
      // 090: istore 6
      // 092: aload 5
      // 094: invokevirtual java/lang/String.hashCode ()I
      // 097: iload 1
      // 098: ifne 233
      // 09b: lookupswitch 406 11 -1814526608 237 -1423461174 125 -817598092 153 -619262652 294 -203209543 381 103671 352 3027047 209 50511102 97 93832707 181 906430099 323 2052149365 265
      // 0fc: aload 5
      // 0fe: sipush -11104
      // 101: sipush 23976
      // 104: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 107: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 10a: iload 1
      // 10b: ifne 233
      // 10e: ifeq 231
      // 111: bipush 0
      // 112: istore 6
      // 114: iload 1
      // 115: ifeq 231
      // 118: aload 5
      // 11a: sipush -11059
      // 11d: sipush 19118
      // 120: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 123: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 126: iload 1
      // 127: ifne 233
      // 12a: ifeq 231
      // 12d: bipush 1
      // 12e: istore 6
      // 130: iload 1
      // 131: ifeq 231
      // 134: aload 5
      // 136: sipush -11023
      // 139: sipush 2158
      // 13c: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 13f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 142: iload 1
      // 143: ifne 233
      // 146: ifeq 231
      // 149: bipush 2
      // 14a: istore 6
      // 14c: iload 1
      // 14d: ifeq 231
      // 150: aload 5
      // 152: sipush -11033
      // 155: sipush 13380
      // 158: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 15b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 15e: iload 1
      // 15f: ifne 233
      // 162: ifeq 231
      // 165: bipush 3
      // 166: istore 6
      // 168: iload 1
      // 169: ifeq 231
      // 16c: aload 5
      // 16e: sipush -11013
      // 171: sipush 15310
      // 174: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 177: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 17a: iload 1
      // 17b: ifne 233
      // 17e: ifeq 231
      // 181: bipush 4
      // 182: istore 6
      // 184: iload 1
      // 185: ifeq 231
      // 188: aload 5
      // 18a: sipush -11098
      // 18d: sipush 17009
      // 190: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 193: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 196: iload 1
      // 197: ifne 233
      // 19a: ifeq 231
      // 19d: bipush 5
      // 19e: istore 6
      // 1a0: iload 1
      // 1a1: ifeq 231
      // 1a4: aload 5
      // 1a6: sipush -11029
      // 1a9: sipush 9320
      // 1ac: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 1af: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1b2: iload 1
      // 1b3: ifne 233
      // 1b6: ifeq 231
      // 1b9: bipush 6
      // 1bb: istore 6
      // 1bd: iload 1
      // 1be: ifeq 231
      // 1c1: aload 5
      // 1c3: sipush -11072
      // 1c6: sipush -14844
      // 1c9: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 1cc: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1cf: iload 1
      // 1d0: ifne 233
      // 1d3: ifeq 231
      // 1d6: bipush 7
      // 1d8: istore 6
      // 1da: iload 1
      // 1db: ifeq 231
      // 1de: aload 5
      // 1e0: sipush -11044
      // 1e3: sipush -10676
      // 1e6: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 1e9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1ec: iload 1
      // 1ed: ifne 233
      // 1f0: ifeq 231
      // 1f3: bipush 8
      // 1f5: istore 6
      // 1f7: iload 1
      // 1f8: ifeq 231
      // 1fb: aload 5
      // 1fd: sipush -11081
      // 200: sipush 10572
      // 203: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 206: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 209: iload 1
      // 20a: ifne 233
      // 20d: ifeq 231
      // 210: bipush 9
      // 212: istore 6
      // 214: iload 1
      // 215: ifeq 231
      // 218: aload 5
      // 21a: sipush -11040
      // 21d: sipush -16904
      // 220: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 223: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 226: iload 1
      // 227: ifne 233
      // 22a: ifeq 231
      // 22d: bipush 10
      // 22f: istore 6
      // 231: iload 6
      // 233: tableswitch 902 0 10 57 78 78 94 94 115 129 145 321 536 536
      // 26c: aload 0
      // 26d: aload 3
      // 26e: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 273: checkcast java/lang/String
      // 276: sipush 128
      // 279: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 27c: pop
      // 27d: iload 1
      // 27e: ifeq 5b9
      // 281: aload 4
      // 283: ldc2_w -2.147483648E9
      // 286: ldc2_w 2.147483647E9
      // 289: bipush 1
      // 28a: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 28d: iload 1
      // 28e: ifeq 5b9
      // 291: aload 0
      // 292: aload 3
      // 293: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 298: checkcast java/lang/String
      // 29b: sipush 128
      // 29e: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 2a1: pop
      // 2a2: iload 1
      // 2a3: ifeq 5b9
      // 2a6: aload 4
      // 2a8: dconst_0
      // 2a9: ldc2_w 2.0
      // 2ac: bipush 0
      // 2ad: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 2b0: iload 1
      // 2b1: ifeq 5b9
      // 2b4: aload 4
      // 2b6: ldc2_w 0.5
      // 2b9: ldc2_w 3.0
      // 2bc: bipush 0
      // 2bd: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 2c0: iload 1
      // 2c1: ifeq 5b9
      // 2c4: aload 4
      // 2c6: invokestatic com/larpclient/h7.L (Lcom/google/gson/JsonElement;)Lcom/google/gson/JsonObject;
      // 2c9: astore 7
      // 2cb: ldc_w "x"
      // 2ce: ldc_w "y"
      // 2d1: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 2d4: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2d9: astore 8
      // 2db: aload 8
      // 2dd: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2e2: ifeq 314
      // 2e5: aload 8
      // 2e7: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2ec: checkcast java/lang/String
      // 2ef: astore 9
      // 2f1: iload 1
      // 2f2: ifne 339
      // 2f5: aload 7
      // 2f7: iload 1
      // 2f8: ifne 30a
      // 2fb: aload 9
      // 2fd: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 300: ifeq 310
      // 303: aload 7
      // 305: aload 9
      // 307: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 30a: dconst_0
      // 30b: dconst_1
      // 30c: bipush 0
      // 30d: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 310: iload 1
      // 311: ifeq 2db
      // 314: sipush -11055
      // 317: sipush 20504
      // 31a: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 31d: sipush -11016
      // 320: sipush 25370
      // 323: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 326: sipush -11021
      // 329: sipush -31844
      // 32c: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 32f: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 332: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 337: astore 8
      // 339: aload 8
      // 33b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 340: ifeq 370
      // 343: aload 8
      // 345: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 34a: checkcast java/lang/String
      // 34d: astore 9
      // 34f: aload 7
      // 351: iload 1
      // 352: ifne 08a
      // 355: iload 1
      // 356: ifne 368
      // 359: aload 9
      // 35b: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 35e: ifeq 36c
      // 361: aload 7
      // 363: aload 9
      // 365: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 368: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 36b: pop
      // 36c: iload 1
      // 36d: ifeq 339
      // 370: iload 1
      // 371: ifeq 5b9
      // 374: aload 4
      // 376: invokestatic com/larpclient/h7.L (Lcom/google/gson/JsonElement;)Lcom/google/gson/JsonObject;
      // 379: astore 7
      // 37b: aload 7
      // 37d: sipush -11017
      // 380: sipush -10666
      // 383: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 386: iload 1
      // 387: ifne 3b1
      // 38a: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 38d: ifeq 3a2
      // 390: aload 7
      // 392: sipush -11017
      // 395: sipush -10666
      // 398: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 39b: sipush 128
      // 39e: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 3a1: pop
      // 3a2: aload 7
      // 3a4: iload 1
      // 3a5: ifne 3cb
      // 3a8: sipush -11014
      // 3ab: sipush 9301
      // 3ae: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 3b1: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 3b4: ifeq 3c9
      // 3b7: aload 7
      // 3b9: sipush -11110
      // 3bc: sipush -23544
      // 3bf: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 3c2: sipush 128
      // 3c5: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 3c8: pop
      // 3c9: aload 7
      // 3cb: iload 1
      // 3cc: ifne 3e0
      // 3cf: sipush -11090
      // 3d2: sipush 25559
      // 3d5: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 3d8: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 3db: ifeq 3f0
      // 3de: aload 7
      // 3e0: sipush -11063
      // 3e3: sipush 25982
      // 3e6: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 3e9: sipush 256
      // 3ec: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 3ef: pop
      // 3f0: sipush -11114
      // 3f3: sipush -21411
      // 3f6: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 3f9: sipush -11091
      // 3fc: sipush -325
      // 3ff: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 402: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 405: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 40a: astore 8
      // 40c: aload 8
      // 40e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 413: ifeq 447
      // 416: aload 8
      // 418: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 41d: checkcast java/lang/String
      // 420: astore 9
      // 422: aload 7
      // 424: iload 1
      // 425: ifne 43b
      // 428: aload 9
      // 42a: iload 1
      // 42b: ifne 29b
      // 42e: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 431: ifeq 443
      // 434: aload 7
      // 436: aload 9
      // 438: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 43b: dconst_0
      // 43c: ldc2_w 100000.0
      // 43f: bipush 1
      // 440: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 443: iload 1
      // 444: ifeq 40c
      // 447: iload 1
      // 448: ifeq 5b9
      // 44b: aload 4
      // 44d: invokestatic com/larpclient/h7.L (Lcom/google/gson/JsonElement;)Lcom/google/gson/JsonObject;
      // 450: astore 7
      // 452: aload 7
      // 454: iload 1
      // 455: ifne 473
      // 458: invokevirtual com/google/gson/JsonObject.size ()I
      // 45b: bipush 100
      // 45d: if_icmple 471
      // 460: new java/lang/IllegalArgumentException
      // 463: dup
      // 464: sipush -11049
      // 467: sipush 22005
      // 46a: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 46d: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 470: athrow
      // 471: aload 7
      // 473: invokevirtual com/google/gson/JsonObject.entrySet ()Ljava/util/Set;
      // 476: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 47b: astore 8
      // 47d: aload 8
      // 47f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 484: ifeq 5b9
      // 487: aload 8
      // 489: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 48e: checkcast java/util/Map$Entry
      // 491: astore 9
      // 493: iload 1
      // 494: ifne 066
      // 497: aload 3
      // 498: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 49d: iload 1
      // 49e: ifne 533
      // 4a1: checkcast java/lang/String
      // 4a4: sipush -11116
      // 4a7: sipush 19877
      // 4aa: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 4ad: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 4b0: ifeq 52c
      // 4b3: aload 9
      // 4b5: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 4ba: iload 1
      // 4bb: ifne 4d2
      // 4be: checkcast com/google/gson/JsonElement
      // 4c1: invokevirtual com/google/gson/JsonElement.isJsonArray ()Z
      // 4c4: ifeq 4df
      // 4c7: aload 9
      // 4c9: iload 1
      // 4ca: ifne 4f7
      // 4cd: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 4d2: checkcast com/google/gson/JsonElement
      // 4d5: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 4d8: invokevirtual com/google/gson/JsonArray.size ()I
      // 4db: bipush 2
      // 4dc: if_icmpeq 4f0
      // 4df: new java/lang/IllegalArgumentException
      // 4e2: dup
      // 4e3: sipush -11041
      // 4e6: sipush -14083
      // 4e9: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 4ec: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4ef: athrow
      // 4f0: aload 9
      // 4f2: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 4f7: checkcast com/google/gson/JsonElement
      // 4fa: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 4fd: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 500: astore 10
      // 502: aload 10
      // 504: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 509: ifeq 528
      // 50c: aload 10
      // 50e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 513: checkcast com/google/gson/JsonElement
      // 516: astore 11
      // 518: iload 1
      // 519: aload 11
      // 51b: dconst_0
      // 51c: dconst_1
      // 51d: bipush 0
      // 51e: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 521: ifne 5b5
      // 524: iload 1
      // 525: ifeq 502
      // 528: iload 1
      // 529: ifeq 5b5
      // 52c: aload 9
      // 52e: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 533: checkcast com/google/gson/JsonElement
      // 536: invokestatic com/larpclient/h7.L (Lcom/google/gson/JsonElement;)Lcom/google/gson/JsonObject;
      // 539: astore 10
      // 53b: aload 10
      // 53d: sipush -11093
      // 540: sipush -12404
      // 543: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 546: iload 1
      // 547: ifne 577
      // 54a: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 54d: ifeq 568
      // 550: aload 10
      // 552: sipush -11093
      // 555: sipush -12404
      // 558: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 55b: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 55e: ldc2_w 0.2
      // 561: ldc2_w 4.0
      // 564: bipush 0
      // 565: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 568: aload 10
      // 56a: iload 1
      // 56b: ifne 591
      // 56e: sipush -11102
      // 571: sipush 23580
      // 574: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 577: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 57a: ifeq 58f
      // 57d: aload 10
      // 57f: sipush -11060
      // 582: sipush -29349
      // 585: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 588: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 58b: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 58e: pop
      // 58f: aload 10
      // 591: iload 1
      // 592: ifne 5a6
      // 595: sipush -11031
      // 598: sipush -9889
      // 59b: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 59e: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 5a1: ifeq 5b5
      // 5a4: aload 10
      // 5a6: sipush -11027
      // 5a9: sipush 4845
      // 5ac: invokestatic com/larpclient/h7.a (II)Ljava/lang/String;
      // 5af: bipush 64
      // 5b1: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 5b4: pop
      // 5b5: iload 1
      // 5b6: ifeq 47d
      // 5b9: iload 1
      // 5ba: ifeq 066
      // 5bd: return
   }

   public static JsonObject L(JsonElement var0) {
      int var1 = rd.E;
      JsonElement var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            throw new IllegalArgumentException("Expected config object");
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (!var10000.isJsonObject()) {
            throw new IllegalArgumentException("Expected config object");
         }

         var10000 = var0;
      }

      return var10000.getAsJsonObject();
   }

   public static void H(JsonObject var0, String... var1) {
      Set var2 = Set.of(var1);
      if (!var2.containsAll(var0.keySet())) {
         throw new IllegalArgumentException("Unsupported config fields");
      }
   }

   public static String w(JsonObject var0, String var1, int var2) {
      JsonElement var4;
      JsonElement var5;
      label44: {
         int var3;
         label45: {
            label46: {
               int var10000 = rd.E;
               var4 = var0.get(var1);
               var3 = var10000;
               var5 = var4;
               if (var3 == 0) {
                  if (var4 == null) {
                     throw h9.m();
                  }

                  var5 = var4;
                  if (var3 != 0) {
                     break label46;
                  }
               }

               if (!var5.isJsonPrimitive()) {
                  throw h9.m();
               }

               var5 = var4;
               if (var3 != 0) {
                  break label45;
               }
            }

            if (!var5.getAsJsonPrimitive().isString()) {
               throw h9.m();
            }

            var5 = var4;
            if (var3 != 0) {
               break label44;
            }
         }

         if (var5.getAsString().length() > var2) {
            throw h9.m();
         }

         var5 = var4;
         if (var3 != 0) {
            return var4.getAsString().replace('§', ' ');
         }
      }

      if (var5.getAsString().chars().anyMatch(var0x -> {
         int var1x = rd.E;
         int var10000x = var0x;
         if (var1x == 0) {
            if (var0x >= 32) {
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

         if (var1x == 0) {
            if (var10000x == 13) {
               return false;
            }

            var10000x = var0x;
         }

         return (boolean)(var1x != 0 ? (var10000x != 0) : var10000x != 9);
      })) {
         throw h9.m();
      } else {
         return var4.getAsString().replace('§', ' ');
      }
   }

   public static void W(JsonElement var0, double var1, double var3, boolean var5) {
      int var6 = rd.E;
      JsonElement var10000 = var0;
      if (var6 == 0) {
         if (var0 == null) {
            throw new IllegalArgumentException("Expected number");
         }

         var10000 = var0;
      }

      if (var6 == 0) {
         if (!var10000.isJsonPrimitive()) {
            throw new IllegalArgumentException("Expected number");
         }

         var10000 = var0;
      }

      if (var6 == 0) {
         if (!var10000.getAsJsonPrimitive().isNumber()) {
            throw new IllegalArgumentException("Expected number");
         }

         var10000 = var0;
      }

      double var7 = var10000.getAsDouble();
      double var9 = var7;
      if (var6 == 0) {
         if (!Double.isFinite(var7)) {
            throw new IllegalArgumentException("Number outside supported range");
         }

         var9 = var7;
      }

      if (var6 == 0) {
         if (var9 < var1) {
            throw new IllegalArgumentException("Number outside supported range");
         }

         var9 = var7;
      }

      double var11;
      int var10 = (var11 = var9 - var3) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      if (var6 == 0) {
         if (var10 > 0) {
            throw new IllegalArgumentException("Number outside supported range");
         }

         var10 = (com.larpclient.DecompiledValues.integer(var5));
      }

      if (var6 == 0) {
         if (var10 == 0) {
            return;
         }

         double var12;
         var10 = (var12 = var7 - Math.rint(var7)) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
      }

      if (var10 != 0) {
         throw new IllegalArgumentException("Number outside supported range");
      }
   }

   public static boolean k(JsonElement var0) {
      int var1 = rd.E;
      JsonElement var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            throw new IllegalArgumentException("Expected boolean");
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (!var10000.isJsonPrimitive()) {
            throw new IllegalArgumentException("Expected boolean");
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (!var10000.getAsJsonPrimitive().isBoolean()) {
            throw new IllegalArgumentException("Expected boolean");
         }

         var10000 = var0;
      }

      return var10000.getAsBoolean();
   }

   public static String N(JsonElement var0, String... var1) {
      int var2;
      JsonElement var10000;
      label33: {
         var2 = rd.E;
         var10000 = var0;
         if (var2 == 0) {
            if (var0 == null) {
               throw new IllegalArgumentException("Unsupported value");
            }

            var10000 = var0;
            if (var2 != 0) {
               break label33;
            }
         }

         if (!var10000.isJsonPrimitive()) {
            throw new IllegalArgumentException("Unsupported value");
         }

         var10000 = var0;
      }

      boolean var3 = var10000.getAsJsonPrimitive().isString();
      if (var2 == 0) {
         if (!var3) {
            throw new IllegalArgumentException("Unsupported value");
         }

         var3 = List.of(var1).contains(var0.getAsString());
      }

      if (var3) {
         return var0.getAsString();
      } else {
         throw new IllegalArgumentException("Unsupported value");
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record s(String name, String larpVersion, String minecraftVersion, int modules, int enabled, JsonObject config) {
   }
}
