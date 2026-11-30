package com.larpclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.larpclient.module.Module;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Stream;

public final class g2 {
   private static  List<String> m;
   private static  List<String> G;
   private static  List<String> g;
   private static  List<String> D;
   private static Map<String, Double> l;
   private static  List<String> u;
   private static  List<String> p;
   public static  List<String> K;
   private static  String[] a;
   private static  String[] b;

   public static JsonObject Q(JsonObject var0) {
      com.google.gson.JsonObject var19 = null;
      com.google.gson.JsonObject var51 = null;
      com.google.gson.JsonObject var29 = null;
      JsonObject var49 = null;
      JsonObject var53 = null;
      JsonObject var55 = null;
      JsonObject var56 = null;
      JsonObject var58 = null;
      JsonObject var59 = null;
      JsonObject var60 = null;
      JsonObject var62 = null;
      int var10000 = kz.z;
      JsonObject var2 = var0.deepCopy();
      int var1 = var10000;
      JsonObject var44 = var2;
      if (var1 == 0) {
         var44 = var2.has("modules") ? var2.getAsJsonObject("modules") : var2;
      }

      JsonObject var3 = var44;
      m.forEach(var3::remove);
      String[] var4 = new String[]{"Base Finder", "SusChunkFinder"};
      int var5 = var4.length;
      int var6 = 0;

      String var65;
      label352: {
         label347: {
            label346: {
               while (true) {
                  if (var6 < var5) {
                     String var7 = var4[var6];
                     label301:
                     if (var1 == 0) {
                        if (var1 != 0) {
                           break;
                        }

                        label339:
                        if (var3.has(var7)) {
                           JsonObject var45 = var3;
                           if (var1 == 0) {
                              if (!var3.get(var7).isJsonObject()) {
                                 break label339;
                              }

                              var45 = var3.getAsJsonObject(var7);
                           }

                           JsonObject var8 = var45;
                           JsonObject var9 = s(var8);
                           byte var46 = (byte)(com.larpclient.DecompiledValues.byteValue(var7.equals("Base Finder")));
                           if (var1 == 0) {
                              var46 = (byte)(var46 != 0 ? 320 : 128);
                           }

                           byte var10 = var46;
                           String[] var11 = new String[]{"Min Scan Y", "Max Scan Y"};
                           int var12 = var11.length;
                           int var13 = 0;

                           while (var13 < var12) {
                              String var14 = var11[var13];
                              if (var1 != 0) {
                                 break label301;
                              }

                              JsonElement var15 = var9.get(var14);
                              label329:
                              if (var1 == 0) {
                                 label327:
                                 if (var15 != null) {
                                    JsonElement var47 = var15;
                                    if (var1 == 0) {
                                       if (!var15.isJsonPrimitive()) {
                                          break label327;
                                       }

                                       var47 = var15;
                                    }

                                    if (var1 == 0) {
                                       if (!var47.getAsJsonPrimitive().isNumber()) {
                                          break label327;
                                       }

                                       var47 = var15;
                                    }

                                    double var16 = var47.getAsDouble();
                                    if (var1 != 0) {
                                       break label329;
                                    }

                                    label315:
                                    if (Double.isFinite(var16)) {
                                       double var48 = var16;
                                       if (var1 == 0) {
                                          if (!(var16 > 60.0)) {
                                             break label315;
                                          }

                                          var48 = var16;
                                       }

                                       if (var48 <= var10) {
                                          W(var8, var14, var15);
                                          var9.addProperty(var14, 60);
                                       }
                                    }
                                 }

                                 var13++;
                              }

                              if (var1 != 0) {
                                 break;
                              }
                           }
                        }

                        var6++;
                     }

                     if (var1 == 0) {
                        continue;
                     }
                  }

                  var49 = var3;
                  var65 = "AltLook";
                  if (var1 != 0) {
                     break label347;
                  }

                  if (var3.has(var65)) {
                     var49 = var3;
                     if (var1 != 0) {
                        break label346;
                     }

                     if (var3.get("AltLook").isJsonObject()) {
                        label292: {
                           var19 = var3.remove("AltLook").getAsJsonObject();
                           JsonObject var50 = var3;
                           if (var1 == 0) {
                              var5 = (com.larpclient.DecompiledValues.integer(var3.has("Freelook")));
                              if (var5 != 0) {
                                 var51 = var3.getAsJsonObject("Freelook");
                                 break label292;
                              }

                              var50 = var19;
                           }

                           var51 = var50.deepCopy();
                        }

                        JsonObject var33;
                        JsonObject var37;
                        var29 = var51;
                        var33 = s(var29);
                        var37 = s(var19);
                        var10000 = var5;
                        label286:
                        if (var1 == 0) {
                           if (var5 != 0) {
                              label360: {
                                 var53 = var19;
                                 var65 = "enabled";
                                 if (var1 == 0) {
                                    if (var19.has(var65)) {
                                       W(var29, "AltLook Enabled", var19.get("enabled"));
                                    }

                                    var53 = var19;
                                    if (var1 != 0) {
                                       break label360;
                                    }

                                    var65 = "keybind";
                                 }

                                 if (var53.has(var65)) {
                                    W(var29, "AltLook Keybind", var19.get("keybind"));
                                 }

                                 var53 = var37;
                              }

                              var10000 = (var53.has("Distance") ? 1 : 0);
                              if (var1 != 0) {
                                 break label286;
                              }

                              if (var10000 != 0) {
                                 W(var29, "AltLook Distance", var37.get("Distance"));
                              }
                           }

                           var10000 = 2;
                        }

                        String[] var54 = new String[var10000];
                        var54[0] = "Sensitivity";
                        var54[1] = "Smoothing";
                        String[] var39 = var54;
                        int var41 = var39.length;
                        int var42 = 0;

                        while (true) {
                           if (var42 < var41) {
                              String var43 = var39[var42];
                              var55 = var37;
                              if (var1 == 0) {
                                 var65 = var43;
                                 if (var1 != 0) {
                                    break;
                                 }

                                 if (var37.has(var43)) {
                                    W(var29, var43, var37.get(var43));
                                 }

                                 var33.remove(var43);
                              }

                              var42++;
                              if (var1 == 0) {
                                 continue;
                              }
                           }

                           var55 = var3;
                           var65 = "Freelook";
                           break;
                        }

                        var55.add(var65, var29);
                     }
                  }

                  var56 = var3;
                  var65 = "Criticals";
                  if (var1 != 0) {
                     break label352;
                  }

                  q(var3, var65, "Mode", "Packet", "Jump");
                  q(var3, "Reach", "Mode", "Spoof", "Normal");
                  q(var3, "Reach", "Mode", "Backtrack", "Normal");
                  break;
               }

               var49 = var3;
            }

            var65 = "Reach";
         }

         label248: {
            if (var49.has(var65)) {
               var56 = var3;
               if (var1 != 0) {
                  break label248;
               }

               if (var3.get("Reach").isJsonObject()) {
                  JsonObject var20 = var3.getAsJsonObject("Reach");
                  JsonObject var25 = s(var20);
                  String[] var30 = new String[]{"LagComp", "PacketSpoof", "Backtrack"};
                  int var34 = var30.length;
                  int var38 = 0;

                  while (var38 < var34) {
                     String var40 = var30[var38];
                     if (var1 == 0) {
                        var56 = var25;
                        var65 = var40;
                        if (var1 != 0) {
                           break label352;
                        }

                        if (var25.has(var40)) {
                           W(var20, var40, var25.remove(var40));
                        }

                        var38++;
                     }

                     if (var1 != 0) {
                        break;
                     }
                  }
               }
            }

            var56 = var3;
         }

         var65 = "AntiTrap";
      }

      label365: {
         if (var1 == 0) {
            label227: {
               label366: {
                  if (var56.has(var65)) {
                     var56 = var3;
                     if (var1 != 0) {
                        break label227;
                     }

                     if (var3.get("AntiTrap").isJsonObject()) {
                        JsonObject var21 = var3.getAsJsonObject("AntiTrap");
                        JsonObject var26 = s(var21);

                        for (String var35 : G) {
                           if (var1 != 0) {
                              break label366;
                           }

                           label218: {
                              JsonObject var57 = var26;
                              if (var1 == 0) {
                                 if (!var26.has(var35)) {
                                    break label218;
                                 }

                                 var57 = var21;
                              }

                              W(var57, var35, var26.remove(var35));
                           }

                           if (var1 != 0) {
                              break;
                           }
                        }
                     }
                  }

                  var58 = var3;
                  if (var1 != 0) {
                     break label365;
                  }

                  v(var3);
               }

               var56 = var3;
            }

            var65 = "Animations";
         }

         if (var56.has(var65)) {
            var58 = var3;
            if (var1 != 0) {
               break label365;
            }

            if (var3.get("Animations").isJsonObject()) {
               JsonObject var22 = var3.getAsJsonObject("Animations");
               JsonObject var27 = s(var22);
               var59 = var27;
               label195:
               if (var1 == 0) {
                  if (var27.has("Swing")) {
                     var59 = var27;
                     if (var1 != 0) {
                        break label195;
                     }

                     if (var27.get("Swing").isJsonPrimitive()) {
                        var59 = var27;
                        if (var1 != 0) {
                           break label195;
                        }

                        if (var27.getAsJsonPrimitive("Swing").isString()) {
                           var59 = var27;
                           if (var1 != 0) {
                              break label195;
                           }

                           String var32 = var27.get("Swing").getAsString();
                           String var36 = qi.M(var32);
                           if (!var32.equals(var36)) {
                              W(var22, "Mode", var27.get("Swing"));
                           }
                        }
                     }
                  }

                  var59 = var27;
               }

               qi.d(var59);
            }
         }

         J(var3);
         var58 = var3;
      }

      if (var1 == 0) {
         label178: {
            if (var58.has("Aim Assist")) {
               var60 = var3;
               var65 = "Aim Assist";
               if (var1 != 0) {
                  break label178;
               }

               if (var3.get(var65).isJsonObject()) {
                  var3.add("Aim Assist", j(var3.getAsJsonObject("Aim Assist")));
               }
            }

            var60 = var3;
            var65 = "Player Model";
         }

         var58 = var60.get(var65);
      }

      label369: {
         Object var28 = var58;
         var10000 = (int)var28;
         if (var1 == 0) {
            if (var28 instanceof JsonObject var23) {
               var3.add("Player Model", I(var23));
            }

            var62 = var3;
            if (var1 != 0) {
               break label369;
            }

            var28 = var3.get("Jesus");
            var10000 = (int)var28;
         }

         if (var10000 instanceof JsonObject) {
            JsonObject var24 = (JsonObject)var28;
            var3.add("Jesus", l(var24));
         }

         Q$V(var3);
         X(var3);
         k(var3);
         j(var3);
         A(var3);
         qa.U(var3);
         var62 = var2;
      }

      if (Module.Z) {
         kz.z = ++var1;
      }

      return var62;
   }

   private static void v(JsonObject var0) {
      JsonObject var16 = null;
      JsonObject var18 = null;
      JsonObject var19 = null;
      int var10000 = kz.z;
      JsonElement var3 = var0.get("KillAura");
      int var1 = var10000;
      JsonElement var14 = var3;
      if (var1 == 0) {
         if (!(var3 instanceof JsonObject)) {
            return;
         }

         var14 = var3;
      }

      JsonObject var2 = (JsonObject)var14;
      if (var1 == 0) {
         label89: {
            JsonElement var5 = var2.get("settings");
            JsonElement var15 = var5;
            if (var1 == 0) {
               if (!(var5 instanceof JsonObject)) {
                  var16 = new JsonObject();
                  break label89;
               }

               var15 = var5;
            }

            JsonObject var4 = (JsonObject)var15;
            var16 = var4;
         }

         JsonObject var8 = var16;
         if (var1 == 0) {
            v(var0, var2, var8);
            if (!var0.has("Aura")) {
               JsonObject var9;
               label100: {
                  JsonElement var6;
                  var9 = new JsonObject();
                  var6 = var2.get("enabled");
                  var10000 = (int)var6;
                  label78:
                  if (var1 == 0) {
                     if (var6 instanceof JsonPrimitive) {
                        var10000 = (int)((JsonPrimitive)var6);
                        if (var1 != 0) {
                           break label78;
                        }

                        Object var10 = var10000;
                        if (var10.isBoolean()) {
                           var9.add("enabled", var10.deepCopy());
                        }
                     }

                     var18 = var2;
                     if (var1 != 0) {
                        break label100;
                     }

                     var6 = var2.get("keybind");
                     var10000 = (int)var6;
                  }

                  if (var10000 instanceof JsonPrimitive) {
                     JsonPrimitive var11 = (JsonPrimitive)var6;
                     if (var11.isNumber()) {
                        var9.add("keybind", var11.deepCopy());
                     }
                  }

                  var18 = new JsonObject();
               }

               JsonObject var12 = var18;
               Iterator var13 = g.iterator();

               label102: {
                  String var10001;
                  while (true) {
                     if (var13.hasNext()) {
                        label62: {
                           String var7 = (String)var13.next();
                           var19 = var8;
                           if (var1 == 0) {
                              var10001 = var7;
                              if (var1 != 0) {
                                 break;
                              }

                              if (!var8.has(var7)) {
                                 break label62;
                              }

                              var19 = var12;
                           }

                           var19.add(var7, var8.get(var7).deepCopy());
                        }

                        if (var1 == 0) {
                           continue;
                        }
                     }

                     var19 = var8;
                     if (var1 != 0) {
                        break label102;
                     }

                     var10001 = "Range";
                     break;
                  }

                  if (var19.has(var10001)) {
                     var12.add("Attack Range", var8.get("Range").deepCopy());
                  }

                  var9.add("settings", var12);
                  var19 = var0;
               }

               var19.add("Aura", var9);
               gw.C("Config", "Replaced KillAura with Aura; shared range, target and indicator values carried over");
            }

            var0.remove("KillAura");
         }
      }
   }

   private static void v(JsonObject var0, JsonObject var1, JsonObject var2) {
      int var3 = kz.z;
      Object var10000 = var0;
      if (var3 == 0) {
         if (var0.has("TargetAura")) {
            return;
         }

         var10000 = var2;
      }

      if (var3 == 0) {
         if (!var10000.has("Indicator")) {
            return;
         }

         var10000 = var2.remove("Indicator");
      }

      Object var4 = var10000;
      if (var3 == 0) {
         if (var4 instanceof JsonPrimitive var5) {
            if (var3 != 0) {
               return;
            }

            if (var5.isBoolean()) {
               JsonObject var6;
               boolean var12;
               String var10001;
               label51: {
                  label72: {
                     var6 = new JsonObject();
                     var10001 = "enabled";
                     JsonPrimitive var10002 = var5;
                     if (var3 == 0) {
                        if (!var5.getAsBoolean()) {
                           break label72;
                        }

                        var10002 = var1.get("enabled");
                     }

                     Object var8 = var10002;
                     var10002 = var8;
                     if (var3 == 0) {
                        if (!(var8 instanceof JsonPrimitive)) {
                           break label72;
                        }

                        var10002 = var8;
                     }

                     JsonPrimitive var7 = (JsonPrimitive)var10002;
                     var10002 = var7;
                     if (var3 == 0) {
                        if (!var7.isBoolean()) {
                           break label72;
                        }

                        var10002 = var7;
                     }

                     var12 = var10002.getAsBoolean();
                     if (var3 != 0) {
                        break label51;
                     }

                     if (var12) {
                        var12 = true;
                        break label51;
                     }
                  }

                  var12 = false;
               }

               var6.addProperty(var10001, var12);
               JsonObject var9 = new JsonObject();
               var9.addProperty("Style", "Orbit");
               var9.addProperty("Source", "Aura");
               var6.add("settings", var9);
               var0.add("TargetAura", var6);
               gw.C("Config", "Migrated KillAura.Indicator to TargetAura (explicit TargetAura settings take priority)");
               return;
            }
         }

         gw.b("Config", "Invalid legacy target indicator ignored");
      }
   }

   private static void j(JsonObject var0) {
      JsonPrimitive var10 = null;
      JsonPrimitive var20 = null;
      JsonPrimitive var22 = null;
      JsonPrimitive var23 = null;
      boolean var27 = false;
      int var10000 = kz.z;
      JsonElement var4 = var0.get("HUD");
      int var1 = var10000;
      JsonElement var17 = var4;
      if (var1 == 0) {
         if (!(var4 instanceof JsonObject)) {
            return;
         }

         var17 = var4;
      }

      JsonObject var2 = (JsonObject)var17;
      JsonElement var18 = var2.get("settings");
      if (var1 == 0) {
         var4 = var18;
         if (!(var4 instanceof JsonObject)) {
            return;
         }

         var18 = var4;
      }

      JsonObject var3 = (JsonObject)var18;
      if (var1 == 0) {
         label144: {
            label160: {
               JsonElement var6 = var3.get("Staff List");
               JsonElement var19 = var6;
               if (var1 == 0) {
                  if (!(var6 instanceof JsonPrimitive)) {
                     break label160;
                  }

                  var19 = var6;
               }

               JsonPrimitive var5 = (JsonPrimitive)var19;
               var20 = var5;
               if (var1 != 0) {
                  break label144;
               }

               if (var5.isBoolean()) {
                  var20 = var5;
                  break label144;
               }
            }

            var20 = null;
         }

         label133: {
            label161: {
               var10 = var20;
               JsonElement var7 = var3.get("Staff Heads");
               JsonElement var21 = var7;
               if (var1 == 0) {
                  if (!(var7 instanceof JsonPrimitive)) {
                     break label161;
                  }

                  var21 = var7;
               }

               JsonPrimitive var12 = (JsonPrimitive)var21;
               var22 = var12;
               if (var1 != 0) {
                  break label133;
               }

               if (var12.isBoolean()) {
                  var22 = var12;
                  break label133;
               }
            }

            var22 = null;
         }

         JsonPrimitive var11;
         var11 = var22;
         var23 = var10;
         label122:
         if (var1 == 0) {
            if (var10 == null) {
               var23 = var11;
               if (var1 != 0) {
                  break label122;
               }

               if (var11 == null) {
                  return;
               }
            }

            var23 = var10;
         }

         if (var1 == 0) {
            if (var23 != null) {
               W(var2, "Staff List", var3.remove("Staff List"));
            }

            var23 = var11;
         }

         if (var23 != null) {
            W(var2, "Staff Heads", var3.remove("Staff Heads"));
         }

         var10000 = (int)var0;
         if (var1 == 0) {
            if (var0.has("Staff List")) {
               return;
            }

            var10000 = (int)var2.get("enabled");
         }

         label111: {
            label162: {
               Object var8 = var10000;
               JsonPrimitive var25 = (JsonPrimitive)var8;
               if (var1 == 0) {
                  if (!(var8 instanceof JsonPrimitive)) {
                     break label162;
                  }

                  var25 = (JsonPrimitive)var8;
               }

               JsonPrimitive var14 = var25;
               var25 = var14;
               if (var1 == 0) {
                  if (!var14.isBoolean()) {
                     break label162;
                  }

                  var25 = var14;
               }

               var27 = var25.getAsBoolean();
               if (var1 != 0) {
                  break label111;
               }

               if (!var27) {
                  var27 = true;
                  break label111;
               }
            }

            var27 = false;
         }

         JsonObject var15;
         boolean var28;
         String var10001;
         label94: {
            boolean var13 = !var27;
            var15 = new JsonObject();
            var10001 = "enabled";
            label93:
            if (var13) {
               JsonPrimitive var10002 = var10;
               if (var1 == 0) {
                  if (var10 == null) {
                     break label93;
                  }

                  var10002 = var10;
               }

               var28 = var10002.getAsBoolean();
               if (var1 != 0) {
                  break label94;
               }

               if (var28) {
                  var28 = true;
                  break label94;
               }
            }

            var28 = false;
         }

         var15.addProperty(var10001, var28);
         var15.addProperty("keybind", -1);
         JsonObject var16 = new JsonObject();
         if (var1 == 0) {
            if (var11 != null) {
               var16.add("Player Heads", var11.deepCopy());
            }

            var15.add("settings", var16);
            var0.add("Staff List", var15);
         }
      }
   }

   private static void A(JsonObject var0) {
      boolean var29 = false;
      boolean var24 = false;
      JsonObject var25 = null;
      JsonObject var28 = null;
      JsonObject var30 = null;
      int var10000 = kz.z;
      JsonElement var4 = var0.get("Pets");
      int var1 = var10000;
      JsonElement var20 = var4;
      if (var1 == 0) {
         if (!(var4 instanceof JsonObject)) {
            return;
         }

         var20 = var4;
      }

      JsonObject var2 = (JsonObject)var20;
      JsonElement var21 = var2.get("settings");
      if (var1 == 0) {
         var4 = var21;
         if (!(var4 instanceof JsonObject)) {
            return;
         }

         var21 = var4;
      }

      JsonObject var3 = (JsonObject)var21;
      if (var1 == 0) {
         label149: {
            label165: {
               JsonElement var6 = var3.get("Realism");
               JsonElement var22 = var6;
               if (var1 == 0) {
                  if (!(var6 instanceof JsonPrimitive)) {
                     break label165;
                  }

                  var22 = var6;
               }

               JsonPrimitive var5 = (JsonPrimitive)var22;
               JsonPrimitive var23 = var5;
               if (var1 == 0) {
                  if (!var5.isBoolean()) {
                     break label165;
                  }

                  var23 = var5;
               }

               var24 = var23.getAsBoolean();
               if (var1 != 0) {
                  break label149;
               }

               if (var24) {
                  var24 = true;
                  break label149;
               }
            }

            var24 = false;
         }

         boolean var11 = var24;
         String var12 = null;
         Iterator var13 = List.of(a(546, -12072), "Realistic Pet").iterator();

         while (true) {
            if (var13.hasNext()) {
               String var7 = (String)var13.next();
               var25 = var3;
               if (var1 != 0) {
                  break;
               }

               JsonElement var9 = var3.get(var7);
               JsonElement var26 = var9;
               if (var1 == 0) {
                  if (!(var9 instanceof JsonPrimitive)) {
                     continue;
                  }

                  var26 = var9;
               }

               JsonPrimitive var8 = (JsonPrimitive)var26;
               boolean var27 = var8.isString();
               if (var1 == 0) {
                  if (!var27) {
                     continue;
                  }

                  var27 = D.contains(var8.getAsString());
               }

               if (!var27) {
                  continue;
               }

               if (var7.equals(var11 ? "Realistic Pet" : "Pet")) {
                  var12 = var8.getAsString();
               }

               W(var2, var7, var3.remove(var7));
               if (var1 == 0) {
                  continue;
               }
            }

            if (var12 == null) {
               return;
            }

            var25 = var0;
            break;
         }

         if (var1 == 0) {
            if (var25.has("Crypto Pets")) {
               return;
            }

            var25 = new JsonObject();
         }

         JsonObject var14 = var25;
         var14.addProperty("enabled", A(var2));
         var14.addProperty("keybind", -1);
         JsonObject var15 = new JsonObject();
         Iterator var16 = D.iterator();

         String var10001;
         while (true) {
            if (var16.hasNext()) {
               String var18 = (String)var16.next();
               var28 = var15;
               var10001 = var18;
               if (var1 != 0) {
                  break;
               }

               var15.addProperty(var18, var18.equals(var12));
               if (var1 == 0) {
                  continue;
               }
            }

            var28 = var15;
            var10001 = "Count";
            break;
         }

         if (var1 == 0) {
            var28.addProperty(var10001, 1);
            var28 = var3;
            var10001 = var11 ? "Realistic Size" : "Size";
         }

         label169: {
            label92: {
               JsonElement var19 = var28.get(var10001);
               label91:
               if (var1 == 0) {
                  if (var19 instanceof JsonPrimitive var17) {
                     if (var1 != 0) {
                        break label91;
                     }

                     if (var17.isNumber()) {
                        var29 = Double.isFinite(var17.getAsDouble());
                        if (var1 != 0) {
                           break label92;
                        }

                        if (var29) {
                           var15.addProperty("Size", Math.clamp(var17.getAsDouble(), 0.5, 2.5));
                        }
                     }
                  }

                  var14.add("settings", var15);
                  var30 = var0;
                  if (var1 != 0) {
                     break label169;
                  }

                  var0.add("Crypto Pets", var14);
               }

               var29 = A$Z(var2);
            }

            if (!var29) {
               return;
            }

            W(var2, "Coin enabled", var2.get("enabled"));
            var30 = var2;
         }

         var30.addProperty("enabled", false);
      }
   }

   public static JsonObject j$JsonObject(JsonObject var0) {
      String var6 = null;
      JsonObject var2 = var0.deepCopy();
      int var10000 = kz.z;
      JsonObject var3 = s(var2);
      int var1 = var10000;
      JsonElement var4 = var3.remove("Mode");
      JsonElement var5 = var4;
      if (var1 == 0) {
         if (var4 == null) {
            return var2;
         }

         var5 = var4;
      }

      label39: {
         label48: {
            if (var1 == 0) {
               if (!var5.isJsonPrimitive()) {
                  break label48;
               }

               var5 = var4;
            }

            var6 = var5.toString();
            if (var1 != 0) {
               break label39;
            }

            label32:
            if (var6.length() <= 128) {
               label30: {
                  JsonElement var7 = var4;
                  if (var1 == 0) {
                     if (!var4.getAsJsonPrimitive().isNumber()) {
                        break label30;
                     }

                     var7 = var4;
                  }

                  if (!Double.isFinite(var7.getAsDouble())) {
                     break label32;
                  }
               }

               W(var2, "Mode", var4);
               if (var1 == 0) {
                  return var2;
               }
            }
         }

         var6 = "Config";
      }

      gw.b(var6, "Invalid retired Aim Assist.Mode ignored");
      return var2;
   }

   public static JsonObject l(JsonObject var0) {
      JsonObject var2;
      JsonElement var4;
      var2 = var0.deepCopy();
      int var10000 = kz.z;
      JsonElement var3 = s(var2).remove("Mode");
      int var1 = var10000;
      var4 = var3;
      label42:
      if (var1 == 0) {
         if (var3 != null) {
            var4 = var3;
            if (var1 != 0) {
               break label42;
            }

            if (var3.isJsonPrimitive()) {
               var4 = var3;
               if (var1 != 0) {
                  break label42;
               }

               label36:
               if (var3.toString().length() <= 128) {
                  label45: {
                     var4 = var3;
                     if (var1 == 0) {
                        if (!var3.getAsJsonPrimitive().isNumber()) {
                           break label45;
                        }

                        var4 = var3;
                     }

                     if (var1 != 0) {
                        break label42;
                     }

                     if (!Double.isFinite(var4.getAsDouble())) {
                        break label36;
                     }
                  }

                  W(var2, "Mode", var3);
                  if (var1 == 0) {
                     return var2;
                  }
               }
            }
         }

         var4 = var3;
      }

      if (var4 != null) {
         gw.b("Config", "Invalid retired Jesus.Mode ignored");
      }

      return var2;
   }

   public static JsonObject I(JsonObject var0) {
      String var8 = null;
      JsonObject var2 = var0.deepCopy();
      int var10002 = kz.z;
      JsonObject var3 = s(var2);
      int var1 = var10002;
      Iterator var4 = List.of(a(674, 14860), "Through Walls").iterator();

      JsonObject var10000;
      while (true) {
         if (var4.hasNext()) {
            String var5 = (String)var4.next();
            var10000 = var3;
            if (var1 != 0) {
               break;
            }

            JsonElement var6 = var3.remove(var5);
            JsonElement var7 = var6;
            if (var1 == 0) {
               if (var6 == null) {
                  continue;
               }

               var7 = var6;
            }

            label53: {
               label52: {
                  label63: {
                     if (var1 == 0) {
                        if (!var7.isJsonPrimitive()) {
                           break label63;
                        }

                        var7 = var6;
                     }

                     var8 = var7.toString();
                     if (var1 != 0) {
                        break label52;
                     }

                     label45:
                     if (var8.length() <= 128) {
                        label43: {
                           JsonElement var9 = var6;
                           if (var1 == 0) {
                              if (!var6.getAsJsonPrimitive().isNumber()) {
                                 break label43;
                              }

                              var9 = var6;
                           }

                           if (!Double.isFinite(var9.getAsDouble())) {
                              break label45;
                           }
                        }

                        W(var2, var5, var6);
                        if (var1 == 0) {
                           break label53;
                        }
                     }
                  }

                  var8 = "Config";
               }

               gw.b(var8, "Invalid retired Player Model.{} ignored", var5);
            }

            if (var1 == 0) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   private static void J(JsonObject var0) {

      boolean var27 = false;
      boolean var31 = false;
      Object var32 = null;
      JsonObject var33 = null;
      int var10000 = kz.z;
      JsonElement var3 = var0.get("Animations");
      int var1 = var10000;
      JsonElement var26 = var3;
      if (var1 == 0) {
         if (!(var3 instanceof JsonObject)) {
            return;
         }

         var26 = var3;
      }

      JsonObject var2 = (JsonObject)var26;
      if (var1 == 0) {
         var17 = v(var2);
         var27 = u.stream().anyMatch(var17::has);
         label198:
         if (var1 == 0) {
            if (!var27) {
               var27 = l.keySet().stream().anyMatch(var17::has);
               if (var1 != 0) {
                  break label198;
               }

               if (!var27) {
                  var27 = false;
                  break label198;
               }
            }

            var27 = true;
         }

         label190: {
            boolean var4 = var27;
            boolean var28 = var4;
            if (var1 == 0) {
               if (var4) {
                  break label190;
               }

               var28 = A$Z(var2);
            }

            if (!var28) {
               return;
            }
         }

         HashMap var5;
         label184: {
            label183: {
               label208: {
                  var5 = new HashMap();
                  l.forEach((var2x, var3x) -> {
                     JsonPrimitive var8x;
                     label31: {
                        label30: {
                           label33: {
                              int var4x = kz.z;
                              JsonElement var6x = var17.get(var2x);
                              JsonElement var10002x = var6x;
                              if (var4x == 0) {
                                 if (!(var6x instanceof JsonPrimitive)) {
                                    break label33;
                                 }

                                 var10002x = var6x;
                              }

                              JsonPrimitive var5x = (JsonPrimitive)var10002x;
                              var8x = var5x;
                              if (var4x == 0) {
                                 if (!var5x.isNumber()) {
                                    break label33;
                                 }

                                 var8x = var5x;
                              }

                              if (var4x != 0) {
                                 break label30;
                              }

                              if (Double.isFinite(var8x.getAsDouble())) {
                                 var8x = var5x;
                                 break label30;
                              }
                           }

                           var8x = var3x;
                           break label31;
                        }

                        var8x = var8x.getAsDouble();
                     }

                     var5.put(var2x, var8x);
                  });
                  JsonElement var9 = var17.get("Custom Position");
                  JsonElement var29 = var9;
                  if (var1 == 0) {
                     if (!(var9 instanceof JsonPrimitive)) {
                        break label208;
                     }

                     var29 = var9;
                  }

                  JsonPrimitive var8 = (JsonPrimitive)var29;
                  Object var30 = var8;
                  if (var1 == 0) {
                     if (!var8.isBoolean()) {
                        break label208;
                     }

                     var30 = var8;
                  }

                  if (var1 == 0) {
                     if (!var30.getAsBoolean()) {
                        break label208;
                     }

                     var9 = var17.get("Offsets only with aura");
                     var30 = var9;
                  }

                  var31 = var30 instanceof JsonPrimitive;
                  if (var1 != 0) {
                     break label184;
                  }

                  if (!var31) {
                     break label183;
                  }

                  JsonPrimitive var7 = (JsonPrimitive)var9;
                  var31 = var7.isBoolean();
                  if (var1 != 0) {
                     break label184;
                  }

                  if (!var31) {
                     break label183;
                  }

                  var31 = var7.getAsBoolean();
                  if (var1 != 0) {
                     break label184;
                  }

                  if (!var31) {
                     break label183;
                  }
               }

               var31 = false;
               break label184;
            }

            var31 = true;
         }

         boolean var6 = var31;
         Iterator var18 = Stream.concat(l.keySet().stream(), u.stream()).sorted().toList().iterator();

         label154: {
            while (true) {
               if (var18.hasNext()) {
                  String var20 = (String)var18.next();
                  if (var1 != 0) {
                     break;
                  }

                  label148: {
                     var32 = var17.remove(var20);
                     label147:
                     if (var1 == 0) {
                        Object var23 = var32;
                        if (var23 instanceof JsonPrimitive) {
                           var32 = var23;
                           if (var1 != 0) {
                              break label147;
                           }

                           JsonPrimitive var10 = (JsonPrimitive)var23;
                           label143:
                           if (var10.toString().length() <= 128) {
                              label211: {
                                 var32 = var10;
                                 if (var1 == 0) {
                                    if (!var10.isNumber()) {
                                       break label211;
                                    }

                                    var32 = var10;
                                 }

                                 if (var1 != 0) {
                                    break label147;
                                 }

                                 if (!Double.isFinite(var32.getAsDouble())) {
                                    break label143;
                                 }
                              }

                              W(var2, var20, var10);
                              if (var1 == 0) {
                                 break label148;
                              }
                           }
                        }

                        var32 = var23;
                     }

                     if (var32 != null) {
                        gw.b("Config", "Invalid retired Animations.{} ignored", var20);
                     }
                  }

                  if (var1 == 0) {
                     continue;
                  }
               }

               var33 = var0;
               if (var1 != 0) {
                  break label154;
               }

               if (var0.has("ViewModel")) {
                  return;
               }
               break;
            }

            var33 = new JsonObject();
         }

         JsonObject var19 = var33;

         label120:
         for (String var11 : new String[]{"Main", "Off"}) {
            String var34 = var11;

            label118:
            while (true) {
               if (var1 == 0) {
                  var34 = var34.equals("Main") ? "Right" : "Left";
               }

               String var12 = var34;
               JsonObject var35 = var19;
               String var10001 = var11 + " Scale";
               double var10002 = (Double)var5.get("Item Scale");
               double var10003 = 0.1;
               if (var1 == 0) {
                  var19.addProperty(var10001, Math.clamp(var10002, 0.1, 2.0));
                  var35 = var19;
                  var10001 = var11 + " X";
                  var10002 = (Double)var5.get("Hand X");
                  var10003 = var6 ? (Double)var5.get(var12 + " X") : 0.0;
               }

               var10002 += var10003;
               var10003 = -2.5;
               if (var1 == 0) {
                  var35.addProperty(var10001, Math.clamp(var10002, -2.5, 2.5));
                  var35 = var19;
                  var10001 = var11 + " Y";
                  var10002 = (Double)var5.get("Hand Y");
                  var10003 = var6 ? (Double)var5.get(var12 + " Y") : 0.0;
               }

               var10002 += var10003;
               var10003 = -2.0;
               if (var1 == 0) {
                  var35.addProperty(var10001, Math.clamp(var10002, -2.0, 2.0));
                  var35 = var19;
                  var10001 = var11 + " Z";
                  var10002 = (Double)var5.get("Hand Z");
                  var10003 = var6 ? (Double)var5.get(var12 + " Z") : 0.0;
               }

               var35.addProperty(var10001, Math.clamp(var10002 + var10003, -2.0, 1.0));
               String[] var13 = new String[]{"Pitch", "Yaw", "Roll"};
               int var14 = var13.length;
               int var15 = 0;

               while (var15 < var14) {
                  var34 = var13[var15];
                  if (var1 != 0) {
                     continue label118;
                  }

                  String var16 = var34;
                  var19.addProperty(var11 + " " + var16, Math.clamp((Double)var5.get(var16), -180.0, 180.0));
                  var15++;
                  if (var1 != 0) {
                     break;
                  }
               }

               if (var1 != 0) {
                  break label120;
               }
               break;
            }
         }

         JsonObject var22 = new JsonObject();
         var22.addProperty("enabled", A(var2));
         var22.addProperty("keybind", -1);
         var22.add("settings", var19);
         var0.add("ViewModel", var22);
         gw.C("Config", "Moved SwingAnimation hand size and position to ViewModel; old values archived");
      }
   }

   private static void Q$V(JsonObject var0) {
      int var10000 = kz.z;
      JsonElement var4 = var0.get("Crystal Optimizer");
      int var1 = var10000;
      JsonElement var10 = var4;
      if (var1 == 0) {
         if (!(var4 instanceof JsonObject)) {
            return;
         }

         var10 = var4;
      }

      JsonObject var2 = (JsonObject)var10;
      JsonObject var11 = var2;
      if (var1 == 0) {
         var4 = var2.get("settings");
         if (!(var4 instanceof JsonObject)) {
            return;
         }

         var11 = (JsonObject)var4;
      }

      JsonObject var3 = var11;
      if (var1 == 0) {
         for (String var5 : p) {
            JsonElement var7 = var3.get(var5);
            JsonElement var12 = var7;
            if (var1 == 0) {
               if (!(var7 instanceof JsonPrimitive)) {
                  continue;
               }

               var12 = var7;
            }

            JsonPrimitive var6 = (JsonPrimitive)var12;
            W(var2, var5, var6);
            var3.remove(var5);
            if (var1 != 0) {
               break;
            }
         }
      }
   }

   private static void X(JsonObject var0) {
      int var10000 = kz.z;
      JsonElement var3 = var0.get("AutoCrystal");
      int var1 = var10000;
      JsonElement var4 = var3;
      if (var1 == 0) {
         if (!(var3 instanceof JsonObject)) {
            return;
         }

         var4 = var3;
      }

      JsonObject var2 = (JsonObject)var4;
      var0.add("AutoCrystal", U(var2));
   }

   public static JsonObject U(JsonObject var0) {
      int var1 = kz.z;
      JsonObject var10000 = var0;
      if (var1 == 0) {
         if (!(var0.get("settings") instanceof JsonObject)) {
            return var0;
         }

         var10000 = var0.deepCopy();
      }

      JsonObject var2;
      JsonObject var3;
      label62: {
         var2 = var10000;
         var3 = var2.getAsJsonObject("settings");
         JsonElement var5 = var3.get("Anti Self");
         JsonElement var10 = var5;
         if (var1 == 0) {
            if (!(var5 instanceof JsonPrimitive)) {
               break label62;
            }

            var10 = var5;
         }

         JsonPrimitive var4;
         label63: {
            var4 = (JsonPrimitive)var10;
            boolean var11 = var4.isBoolean();
            if (var1 == 0) {
               if (!var11) {
                  break label62;
               }

               var10000 = var3;
               if (var1 != 0) {
                  break label63;
               }

               var11 = var3.has("Anti Suicide");
            }

            if (var11) {
               break label62;
            }

            var10000 = var3;
         }

         var10000.add("Anti Suicide", var4.deepCopy());
      }

      Iterator var8 = K.iterator();

      while (true) {
         if (var8.hasNext()) {
            String var9 = (String)var8.next();
            var10000 = var3;
            if (var1 != 0) {
               break;
            }

            JsonElement var7 = var3.get(var9);
            JsonElement var14 = var7;
            if (var1 == 0) {
               if (!(var7 instanceof JsonPrimitive)) {
                  continue;
               }

               var14 = var7;
            }

            JsonPrimitive var6 = (JsonPrimitive)var14;
            W(var2, var9, var6);
            var3.remove(var9);
            if (var1 == 0) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   private static void k(JsonObject var0) {
      com.google.gson.JsonElement var33 = null;
      int var26 = 0;
      int var28 = 0;
      int var1;
      JsonObject var21;
      label170: {
         int var10000 = kz.z;
         JsonElement var4 = var0.get("AutoLunge");
         var1 = var10000;
         JsonElement var20 = var4;
         if (var1 == 0) {
            if (!(var4 instanceof JsonObject)) {
               var21 = null;
               break label170;
            }

            var20 = var4;
         }

         JsonObject var3 = (JsonObject)var20;
         var21 = var3;
      }

      JsonObject var2;
      label164: {
         var2 = var21;
         JsonElement var5 = var0.get("Spear Swap");
         JsonElement var22 = var5;
         if (var1 == 0) {
            if (!(var5 instanceof JsonObject)) {
               var21 = null;
               break label164;
            }

            var22 = var5;
         }

         JsonObject var14 = (JsonObject)var22;
         var21 = var14;
      }

      JsonObject var13;
      var13 = var21;
      var21 = var2;
      label158:
      if (var1 == 0) {
         if (var2 == null) {
            var21 = var13;
            if (var1 != 0) {
               break label158;
            }

            if (var13 == null) {
               return;
            }
         }

         var21 = var0;
      }

      if (var1 == 0) {
         if (!var21.has("Lunge Swap")) {
            label147: {
               Object var25 = var2;
               if (var1 == 0) {
                  if (var2 == null) {
                     var26 = -1;
                     break label147;
                  }

                  var25 = v$JsonObject(var2).get("Lunge Bind");
               }

               var26 = Q((JsonElement)var25);
            }

            int var15;
            label141: {
               var15 = var26;
               var21 = var13;
               if (var1 == 0) {
                  if (var13 == null) {
                     var28 = -1;
                     break label141;
                  }

                  var21 = v$JsonObject(var13);
               }

               var28 = d(var21);
            }

            JsonObject var6;
            JsonObject var7;
            int var16;
            String var10001;
            boolean var10002;
            var16 = var28;
            var6 = E(var2, var15, var13, var16);
            var7 = new JsonObject();
            var10001 = "enabled";
            var10002 = A$Z(var2);
            label135:
            if (var1 == 0) {
               if (!var10002) {
                  var10002 = A$Z(var13);
                  if (var1 != 0) {
                     break label135;
                  }

                  if (!var10002) {
                     var10002 = false;
                     break label135;
                  }
               }

               var10002 = true;
            }

            label127: {
               var7.addProperty(var10001, var10002);
               JsonElement var9 = var6.get("keybind");
               JsonElement var29 = var9;
               if (var1 == 0) {
                  if (!(var9 instanceof JsonPrimitive)) {
                     break label127;
                  }

                  var29 = var9;
               }

               JsonPrimitive var8 = (JsonPrimitive)var29;
               if (var8.isNumber()) {
                  var7.add("keybind", var8.deepCopy());
               }
            }

            JsonObject var17 = new JsonObject();
            int var18 = var6 == var2 ? var15 : var16;
            int var30 = var18;
            if (var1 == 0) {
               if (var18 < 0) {
                  int var31 = var15;
                  if (var1 == 0) {
                     var31 = var15 >= 0 ? var15 : var16;
                  }

                  var18 = var31;
               }

               var30 = var18;
            }

            if (var30 >= 0) {
               var17.addProperty("Activation Key", var18);
            }

            label117: {
               var21 = var6;
               if (var1 == 0) {
                  if (var6 == var2) {
                     var33 = v$JsonObject(var2).get("Swap Back");
                     break label117;
                  }

                  var21 = v$JsonObject(var13);
               }

               var33 = var21.get("Switch Back");
            }

            label111: {
               JsonElement var10 = var33;
               JsonElement var34 = var10;
               if (var1 == 0) {
                  if (!(var10 instanceof JsonPrimitive)) {
                     break label111;
                  }

                  var34 = var10;
               }

               JsonPrimitive var11 = (JsonPrimitive)var34;
               if (var11.isBoolean()) {
                  var17.add("Swap Back", var11.deepCopy());
               }
            }

            label105: {
               label104: {
                  var21 = var2;
                  if (var1 == 0) {
                     if (var2 != null) {
                        var21 = v$JsonObject(var2);
                        var10001 = "Bind Hold Loop";
                        if (var1 != 0) {
                           break label104;
                        }

                        if (var21.get(var10001) instanceof JsonPrimitive var19) {
                           if (var1 != 0) {
                              break label105;
                           }

                           if (var19.isBoolean()) {
                              var17.add("Hold To Lunge", var19.deepCopy());
                           }
                        }
                     }

                     var7.add("settings", var17);
                     var21 = var0;
                  }

                  var10001 = "Lunge Swap";
               }

               var21.add(var10001, var7);
            }

            gw.C("Config", "Replaced AutoLunge and Spear Swap with Lunge Swap; toggle, binds and swap back carried over");
         }

         var0.remove("AutoLunge");
         var0.remove("Spear Swap");
      }
   }

   private static JsonObject E(JsonObject var0, int var1, JsonObject var2, int var3) {
      int var5 = 0;
      int var6 = 0;
      int var4;
      JsonObject var10000;
      label78: {
         label79: {
            label80: {
               label81: {
                  var4 = kz.z;
                  var10000 = var0;
                  if (var4 == 0) {
                     if (A$Z(var0)) {
                        var5 = var1;
                        if (var4 != 0) {
                           break label81;
                        }

                        if (var1 >= 0) {
                           return var0;
                        }
                     }

                     var10000 = var2;
                  }

                  if (var4 != 0) {
                     break label80;
                  }

                  var5 = A(var10000);
               }

               if (var5 != 0) {
                  var6 = var3;
                  if (var4 != 0) {
                     break label79;
                  }

                  if (var3 >= 0) {
                     return var2;
                  }
               }

               var10000 = var0;
            }

            if (var4 != 0) {
               break label78;
            }

            var6 = A(var10000);
         }

         if (var6 != 0) {
            return var0;
         }

         var10000 = var2;
      }

      int var7 = A(var10000);
      if (var4 == 0) {
         if (var7 != 0) {
            return var2;
         }

         var7 = var1;
      }

      if (var4 == 0) {
         if (var7 >= 0) {
            return var0;
         }

         var7 = var3;
      }

      if (var7 >= 0) {
         return var2;
      }

      var10000 = var0;
      if (var4 == 0) {
         var10000 = var0 != null ? var0 : var2;
      }

      return var10000;
   }

   private static boolean A$Z(JsonObject var0) {
      int var1 = kz.z;
      JsonPrimitive var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0.get("enabled");
      }

      Object var3 = var10000;
      var10000 = var3;
      if (var1 == 0) {
         if (!(var3 instanceof JsonPrimitive)) {
            return false;
         }

         var10000 = var3;
      }

      JsonPrimitive var2 = (JsonPrimitive)var10000;
      var10000 = var2;
      if (var1 == 0) {
         if (!var2.isBoolean()) {
            return false;
         }

         var10000 = var2;
      }

      boolean var6 = var10000.getAsBoolean();
      return var1 != 0 ? var6 : var6;
   }

   private static JsonObject v$JsonObject(JsonObject var0) {
      int var10000 = kz.z;
      JsonElement var3 = var0.get("settings");
      int var1 = var10000;
      JsonElement var4 = var3;
      if (var1 == 0) {
         if (!(var3 instanceof JsonObject)) {
            return new JsonObject();
         }

         var4 = var3;
      }

      return (JsonObject)var4;
   }

   private static int Q(JsonElement var0) {
      int var1 = kz.z;
      byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(var0 instanceof JsonPrimitive));
      if (var1 == 0) {
         label41:
         if (var10000 != 0) {
            JsonPrimitive var2 = (JsonPrimitive)var0;
            JsonPrimitive var5 = var2;
            if (var1 == 0) {
               if (!var2.isNumber()) {
                  break label41;
               }

               var5 = var2;
            }

            double var3 = var5.getAsDouble();
            double var6 = var3;
            if (var1 == 0) {
               if (var3 != Math.rint(var3)) {
                  return -1;
               }

               var6 = var3;
            }

            if (var1 != 0) {
               return (int)var6;
            }

            if (q_.l((int)var6)) {
               return (int)var3;
            }

            return -1;
         }

         var10000 = -1;
      }

      return var10000;
   }

   private static int d(JsonObject var0) {
      int var1;
      JsonElement var4;
      int var9;
      label67: {
         label70: {
            var9 = kz.z;
            var4 = var0.get("Lunge Input");
            var1 = var9;
            JsonElement var7 = var4;
            if (var1 == 0) {
               if (!(var4 instanceof JsonPrimitive)) {
                  break label70;
               }

               var7 = var4;
            }

            JsonPrimitive var3 = (JsonPrimitive)var7;
            JsonPrimitive var8 = var3;
            if (var1 == 0) {
               if (!var3.isString()) {
                  break label70;
               }

               var8 = var3;
            }

            var9 = (com.larpclient.DecompiledValues.integer(var8.getAsString().equals("Mouse")));
            if (var1 != 0) {
               break label67;
            }

            if (com.larpclient.DecompiledValues.bool(var9)) {
               var9 = 1;
               break label67;
            }
         }

         var9 = 0;
      }

      boolean var2 = com.larpclient.DecompiledValues.bool(var9);
      if (var1 == 0) {
         if (!var2) {
            return Q(var0.get("Lunge Key"));
         }

         var4 = var0.get("Lunge Mouse");
      }

      int var10 = (com.larpclient.DecompiledValues.integer(var4 instanceof JsonPrimitive));
      if (var1 == 0) {
         label47:
         if (var10 != 0) {
            JsonPrimitive var5 = (JsonPrimitive)var4;
            var10 = (com.larpclient.DecompiledValues.integer(var5.isString()));
            if (var1 == 0) {
               if (var10 == 0) {
                  break label47;
               }

               var10 = List.of(
                     "Unbound", "Left", "Right", "Middle", "Mouse 4", "Mouse 5", "Mouse 6", "Mouse 7", "Mouse 8"
                  )
                  .indexOf(var5.getAsString());
            }

            int var6 = var10;
            var10 = var6;
            if (var1 == 0) {
               var10 = var6 > 0 ? q_.o(var6 - 1) : -1;
            }

            return var10;
         }

         var10 = -1;
      }

      return var10;
   }

   private static JsonObject s(JsonObject var0) {
      int var1 = kz.z;
      JsonObject var10000 = var0;
      if (var1 == 0) {
         if (!var0.has("settings")) {
            var0.add("settings", new JsonObject());
         }

         var10000 = var0.getAsJsonObject("settings");
      }

      return var10000;
   }

   private static void q(JsonObject var0, String var1, String var2, String var3, String var4) {
      int var5;
      JsonObject var10000;
      label60: {
         var5 = kz.z;
         var10000 = var0;
         String var10001 = var1;
         if (var5 == 0) {
            if (!var0.has(var1)) {
               return;
            }

            var10000 = var0;
            if (var5 != 0) {
               break label60;
            }

            var10001 = var1;
         }

         if (!var10000.get(var10001).isJsonObject()) {
            return;
         }

         var10000 = var0.getAsJsonObject(var1);
      }

      JsonObject var6 = var10000;
      JsonObject var7 = s(var6);
      var10000 = var7;
      String var11 = var2;
      if (var5 == 0) {
         if (!var7.has(var2)) {
            return;
         }

         var10000 = var7;
         var11 = var2;
      }

      JsonElement var9 = var10000.get(var11);
      if (var5 == 0) {
         if (!var9.isJsonPrimitive()) {
            return;
         }

         var9 = var7.get(var2);
      }

      label63: {
         if (var5 == 0) {
            if (!var9.getAsJsonPrimitive().isString()) {
               return;
            }

            var10000 = var7;
            if (var5 != 0) {
               break label63;
            }

            var9 = var7.get(var2);
         }

         if (!var9.getAsString().equals(var3)) {
            return;
         }

         W(var6, var2, var7.get(var2));
         var10000 = var7;
      }

      var10000.addProperty(var2, var4);
   }

   private static void W(JsonObject var0, String var1, JsonElement var2) {
      int var3 = kz.z;
      JsonObject var10000 = var0;
      if (var3 == 0) {
         if (!var0.has("legacySettings")) {
            var0.add("legacySettings", new JsonObject());
         }

         var10000 = var0.getAsJsonObject("legacySettings");
      }

      var10000.add(var1, var2.deepCopy());
   }

   public static void I$V(JsonObject var0) {
      JsonElement var7 = null;
      int var1 = kz.z;
      JsonObject var10000 = var0;
      if (var1 == 0) {
         if (!var0.has("legacySettings")) {
            return;
         }

         var10000 = h7.L(var0.get("legacySettings"));
      }

      JsonObject var2 = var10000;
      if (var1 == 0) {
         if (var2.size() > 200) {
            throw new IllegalArgumentException("Too many legacy settings");
         }

         h7.G(var2, false);
      }

      for (Entry var4 : var2.entrySet()) {
         JsonElement var5;
         label92: {
            var5 = (JsonElement)var4.getValue();
            boolean var6 = ((String)var4.getKey()).equals("Text List");
            if (var1 == 0) {
               label80: {
                  if (var6) {
                     var7 = var5;
                     if (var1 != 0) {
                        break label80;
                     }

                     if (var5.isJsonPrimitive()) {
                        var7 = var5;
                        if (var1 != 0) {
                           break label80;
                        }

                        if (var5.getAsJsonPrimitive().isString()) {
                           var7 = var5;
                           if (var1 != 0) {
                              break label80;
                           }

                           if (var5.getAsString().length() <= 8192) {
                              continue;
                           }
                        }
                     }
                  }

                  var7 = var5;
               }

               if (var1 != 0) {
                  break label92;
               }

               var6 = var7.isJsonPrimitive();
            }

            if (!var6) {
               throw new IllegalArgumentException("Invalid legacy value");
            }

            var7 = var5;
         }

         if (var1 == 0) {
            if (var7.toString().length() > 128) {
               throw new IllegalArgumentException("Invalid legacy value");
            }

            var7 = var5;
         }

         label55: {
            if (var1 == 0) {
               if (!var7.getAsJsonPrimitive().isNumber()) {
                  break label55;
               }

               var7 = var5;
            }

            if (!Double.isFinite(var7.getAsDouble())) {
               throw new IllegalArgumentException("Invalid legacy number");
            }
         }

         if (var1 != 0) {
            break;
         }
      }
   }

   public static void V(JsonObject var0, JsonObject var1) {
      boolean var9 = false;

      int var10000 = kz.z;
      JsonObject var3 = var0.deepCopy();
      int var2 = var10000;
      JsonObject var8 = var3;
      if (var2 == 0) {
         var8 = var3.has("modules") ? var3.getAsJsonObject("modules") : var3;
      }

      JsonObject var4 = var8;
      ArrayList var5 = new ArrayList();
      Iterator var6 = m.iterator();

      label40: {
         while (true) {
            if (var6.hasNext()) {
               String var7 = (String)var6.next();
               if (var2 != 0) {
                  break;
               }

               if (var4.remove(var7) != null) {
                  var5.add(var7);
               }

               if (var2 == 0) {
                  continue;
               }
            }

            var9 = var5.isEmpty();
            if (var2 != 0) {
               break label40;
            }

            if (!var9) {
               gw.C("Config", "Ignored retired modules {}; original profile bytes retained until explicit save", var5);
            }
            break;
         }

         var9 = var3.equals(var1);
      }

      if (!var9) {
         gw.C("Config", "Migrated gameplay settings; retired values preserved in legacySettings. Unsupported combat variation/range claims retired; original values retained.");
      }
   }

   private g2() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
