package com.larpclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.larpclient.module.Category;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class m1 {
   public static long z;
   public static String g;
   public static  m1.n i;
   public static m1.n y;
   public static m1.h H;
   public static Map<String, m1.o> D;
   public static Map<String, m1.z> c;
   private static  String[] a;
   private static  String[] b;

   public static String N(String var0) {
      int var1;
      int var10000;
      String var3 = var0;
      byte var4 = -1;
      var1 = kz.z;
      var10000 = var3.hashCode();
      label114:
      if (var1 == 0) {
         switch (var10000) {
            case -1402880153:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("Modules")));
               if (var1 != 0) {
                  break label114;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 0;
               if (var1 == 0) {
                  break;
               }
            case -1679196847:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("Configs")));
               if (var1 != 0) {
                  break label114;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 1;
               if (var1 == 0) {
                  break;
               }
            case 1499275331:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("Settings")));
               if (var1 != 0) {
                  break label114;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 2;
               if (var1 == 0) {
                  break;
               }
            case -504784764:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("Appearance")));
               if (var1 != 0) {
                  break label114;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 3;
               if (var1 == 0) {
                  break;
               }
            case 487334413:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("Account")));
               if (var1 != 0) {
                  break label114;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 4;
               if (var1 == 0) {
                  break;
               }
            case -1620505354:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("HUD Editor")));
               if (var1 != 0) {
                  break label114;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 5;
               if (var1 == 0) {
                  break;
               }
            case 73592651:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("Local")));
               if (var1 != 0) {
                  break label114;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 6;
               if (var1 == 0) {
                  break;
               }
            case 65203733:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("Cloud")));
               if (var1 != 0) {
                  break label114;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 7;
               if (var1 == 0) {
                  break;
               }
            case -2100928571:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("Import")));
               if (var1 != 0) {
                  break label114;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 8;
               if (var1 == 0) {
                  break;
               }
            case 1968779819:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("Marketplace")));
               if (var1 != 0) {
                  break label114;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 9;
               if (var1 == 0) {
                  break;
               }
            case -240242424:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("Experimental")));
               if (var1 != 0) {
                  break label114;
               }

               if (var10000 != 0) {
                  var4 = 10;
               }
         }

         var10000 = var4;
      }
      String var2 = switch (var10000) {
         case 0, 1, 2 -> var0;
         case 3, 4, 5 -> "Settings";
         case 6, 7, 8, 9, 10 -> "Configs";
         default -> "Modules";
      };
      String var6 = var2;
      if (var1 == 0) {
         if (!var2.equals(var0)) {
            gw.C("GUI", "Restored obsolete destination {} as {}", var0, var2);
         }

         var6 = var2;
      }

      return var6;
   }

   public static JsonObject M() {
      JsonObject var0 = new JsonObject();
      var0.addProperty("category", g);
      var0.add("clickGui", y.save());
      var0.addProperty("accent", mk.W);
      var0.addProperty("secondary", mk.x);
      qj.R(var0);
      JsonObject var1 = new JsonObject();
      c.forEach((var1x, var2x) -> {
         JsonArray var3x = new JsonArray();
         var3x.add(var2x.x());
         var3x.add(var2x.y());
         var1.add(var1x, var3x);
      });
      var0.add("hud", var1);
      JsonObject var2 = new JsonObject();
      D.forEach((var1x, var2x) -> {
         int var10000 = kz.z;
         JsonObject var4 = new JsonObject();
         int var3x = var10000;
         var4.addProperty("scale", var2x.scale());
         JsonObject var5 = var4;
         String var10001 = "hidden";
         if (var3x == 0) {
            var4.addProperty(var10001, var2x.hidden());
            if (var2x.dock() != null) {
               var4.addProperty("dock", var2x.dock());
            }

            var5 = var2;
            var10001 = var1x;
         }

         var5.add(var10001, var4);
      });
      var0.add("hudStyles", var2);
      JsonObject var3 = new JsonObject();
      var3.addProperty("x", H.panel().x());
      var3.addProperty("y", H.panel().y());
      var3.addProperty("collapsed", H.collapsed());
      var3.addProperty("snapping", H.snapping());
      var3.addProperty("grid", H.grid());
      var0.add("hudEditor", var3);
      return var0;
   }

   public static void j(JsonObject var0) {
      int var20 = 0;
      JsonElement var23 = null;
      int var10000 = kz.z;
      z++;
      D.clear();
      int var1 = var10000;
      c.clear();
      H = new m1.h(new m1.z(1.0, 0.05), false, true, false);
      y = i;

      for (Entry var3 : var0.entrySet()) {
         try {
            label329: {
               JsonElement var4 = (JsonElement)var3.getValue();
               String var19 = (String)var3.getKey();

               label318:
               while (true) {
                  String var5 = var19;
                  byte var6 = -1;
                  var20 = var5.hashCode();
                  label161:
                  if (var1 == 0) {
                     switch (var20) {
                        case 50511102:
                           var20 = (byte)(var5.equals("category") ? 1 : 0);
                           if (var1 != 0) {
                              break label161;
                           }

                           if (var20 == 0) {
                              break;
                           }

                           var6 = 0;
                           if (var1 == 0) {
                              break;
                           }
                        case 906430099:
                           var20 = (byte)(var5.equals("clickGui") ? 1 : 0);
                           if (var1 != 0) {
                              break label161;
                           }

                           if (var20 == 0) {
                              break;
                           }

                           var6 = 1;
                           if (var1 == 0) {
                              break;
                           }
                        case -1423461174:
                           var20 = (byte)(var5.equals("accent") ? 1 : 0);
                           if (var1 != 0) {
                              break label161;
                           }

                           if (var20 == 0) {
                              break;
                           }

                           var6 = 2;
                           if (var1 == 0) {
                              break;
                           }
                        case -817598092:
                           var20 = (byte)(var5.equals("secondary") ? 1 : 0);
                           if (var1 != 0) {
                              break label161;
                           }

                           if (var20 == 0) {
                              break;
                           }

                           var6 = 3;
                           if (var1 == 0) {
                              break;
                           }
                        case 93832707:
                           var20 = (byte)(var5.equals("bloom") ? 1 : 0);
                           if (var1 != 0) {
                              break label161;
                           }

                           if (var20 == 0) {
                              break;
                           }

                           var6 = 4;
                           if (var1 == 0) {
                              break;
                           }
                        case -1814526608:
                           var20 = (byte)(var5.equals("bloomIntensity") ? 1 : 0);
                           if (var1 != 0) {
                              break label161;
                           }

                           if (var20 == 0) {
                              break;
                           }

                           var6 = 5;
                           if (var1 == 0) {
                              break;
                           }
                        case 2052149365:
                           var20 = (byte)(var5.equals("bloomRadius") ? 1 : 0);
                           if (var1 != 0) {
                              break label161;
                           }

                           if (var20 == 0) {
                              break;
                           }

                           var6 = 6;
                           if (var1 == 0) {
                              break;
                           }
                        case 3027047:
                           var20 = (byte)(var5.equals("blur") ? 1 : 0);
                           if (var1 != 0) {
                              break label161;
                           }

                           if (var20 == 0) {
                              break;
                           }

                           var6 = 7;
                           if (var1 == 0) {
                              break;
                           }
                        case -619262652:
                           var20 = (byte)(var5.equals("hudEditor") ? 1 : 0);
                           if (var1 != 0) {
                              break label161;
                           }

                           if (var20 == 0) {
                              break;
                           }

                           var6 = 8;
                           if (var1 == 0) {
                              break;
                           }
                        case -203209543:
                           var20 = (byte)(var5.equals("hudStyles") ? 1 : 0);
                           if (var1 != 0) {
                              break label161;
                           }

                           if (var20 == 0) {
                              break;
                           }

                           var6 = 9;
                           if (var1 == 0) {
                              break;
                           }
                        case 103671:
                           var20 = (byte)(var5.equals("hud") ? 1 : 0);
                           if (var1 != 0) {
                              break label161;
                           }

                           if (var20 != 0) {
                              var6 = 10;
                           }
                     }

                     var20 = var6;
                  }

                  label342: {
                     label362: {
                        label313: {
                           label312: {
                              label311: {
                                 label310: {
                                    label309: {
                                       label344: {
                                          label345: {
                                             String var10001;
                                             label346: {
                                                if (var1 == 0) {
                                                   switch (var20) {
                                                      case 0:
                                                         var19 = var4.getAsString();
                                                         var10001 = "COSMETICS";
                                                         if (var1 != 0) {
                                                            break label346;
                                                         }

                                                         var20 = (byte)(var19.equals(var10001) ? 1 : 0);
                                                         break;
                                                      case 1:
                                                         break label309;
                                                      case 2:
                                                         break label310;
                                                      case 3:
                                                         break label311;
                                                      case 4:
                                                      case 5:
                                                      case 6:
                                                      case 7:
                                                         break label312;
                                                      case 8:
                                                         break label313;
                                                      case 9:
                                                         break label362;
                                                      case 10:
                                                         break label342;
                                                      default:
                                                         break label318;
                                                   }
                                                }

                                                if (var20 != 0) {
                                                   var19 = "COSMETICS";
                                                   break label344;
                                                }

                                                var19 = var4.getAsString();
                                                if (var1 != 0) {
                                                   break label345;
                                                }

                                                var10001 = "BASE_FINDING";
                                             }

                                             if (var19.equals(var10001)) {
                                                var19 = "BASE_FINDING";
                                                break label344;
                                             }

                                             var19 = var4.getAsString();
                                          }

                                          if (var1 == 0) {
                                             if (var19.equals("MISC")) {
                                                var19 = "MISC";
                                                break label344;
                                             }

                                             var19 = var4.getAsString();
                                          }

                                          label348: {
                                             if (var1 == 0) {
                                                if (var19.equals("DONUT_RIGS")) {
                                                   var19 = "DONUT_RIGS";
                                                   break label344;
                                                }

                                                var23 = var4;
                                                if (var1 != 0) {
                                                   break label348;
                                                }

                                                var19 = var4.getAsString();
                                             }

                                             if (var19.equals("WORLD")) {
                                                var19 = "RENDER";
                                                break label344;
                                             }

                                             var23 = var4;
                                          }

                                          var19 = Category.valueOf(var23.getAsString()).name();
                                       }

                                       g = var19;
                                       if (var1 == 0) {
                                          break label329;
                                       }
                                    }

                                    y = m1.n.load(var4.getAsJsonObject());
                                    if (var1 == 0) {
                                       break label329;
                                    }
                                 }

                                 mk.W = var4.getAsInt();
                                 if (var1 == 0) {
                                    break label329;
                                 }
                              }

                              mk.x = var4.getAsInt();
                              if (var1 == 0) {
                                 break label329;
                              }
                           }

                           qj.j((String)var3.getKey(), var4);
                           if (var1 == 0) {
                              break label329;
                           }
                        }

                        JsonObject var7 = var4.getAsJsonObject();
                        H = new m1.h(
                           new m1.z(var7.has("x") ? var7.get("x").getAsDouble() : 1.0, var7.has("y") ? var7.get("y").getAsDouble() : 0.05),
                           var7.has("collapsed") && var7.get("collapsed").getAsBoolean(),
                           !var7.has("snapping") || var7.get("snapping").getAsBoolean(),
                           var7.has("grid") && var7.get("grid").getAsBoolean()
                        );
                        if (var1 == 0) {
                           break label329;
                        }
                     }

                     for (Entry var8 : var4.getAsJsonObject().entrySet()) {
                        try {
                           var19 = var8;
                           if (var1 != 0) {
                              continue label318;
                           }

                           JsonObject var9 = ((JsonElement)var8.getValue()).getAsJsonObject();
                           D.put(
                              (String)var8.getKey(),
                              new m1.o(
                                 var9.has("scale") ? var9.get("scale").getAsDouble() : 1.0,
                                 var9.has("hidden") && var9.get("hidden").getAsBoolean(),
                                 var9.get("dock") instanceof JsonPrimitive var10 && var10.isString() ? var10.getAsString() : null
                              )
                           );
                        } catch (RuntimeException var13) {
                           gw.b("Config", "Invalid HUD style {} ignored", var8.getKey());
                        }

                        if (var1 != 0) {
                           break;
                        }
                     }

                     if (var1 == 0) {
                        break label329;
                     }
                  }

                  for (Entry var17 : var4.getAsJsonObject().entrySet()) {
                     try {
                        var19 = (JsonElement)var17.getValue();
                        if (var1 != 0) {
                           continue label318;
                        }

                        JsonArray var18 = var19.getAsJsonArray();
                        c.put((String)var17.getKey(), new m1.z(var18.get(0).getAsDouble(), var18.get(1).getAsDouble()));
                     } catch (RuntimeException var12) {
                        gw.b("Config", "Invalid HUD position {} ignored: {}", var17.getKey(), var12.toString());
                     }

                     if (var1 != 0) {
                        break;
                     }
                  }

                  if (var1 == 0) {
                     break label329;
                  }
                  break;
               }

               gw.b("Config", "Unknown UI setting {} ignored", var3.getKey());
            }
         } catch (RuntimeException var14) {
            gw.b("Config", "Invalid UI setting {} ignored: {}", var3.getKey(), var14.toString());
         }

         if (var1 != 0) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record h(m1.z panel, boolean collapsed, boolean snapping, boolean grid) {
   }

   public record n(String page, String module, String query, int moduleScroll, int settingScroll) {
      private static  String[] a;
      private static  String[] b;

      public n(String page, String module, String query, int moduleScroll, int settingScroll) {
         if (!Set.of(a(28048, 14920), "Configs", "Settings").contains(page)) {
            throw new IllegalArgumentException("Unknown ClickGUI page");
         }

         if (module != null && query != null && module.length() <= 128 && query.length() <= 256) {
            if (module.equals("Trails") || module.equals("BreadCrumbs")) {
               module = "Player Trail";
            }

            moduleScroll = Math.clamp(moduleScroll, 0, 100000);
            settingScroll = Math.clamp(settingScroll, 0, 100000);
            this.page = page;
            this.module = module;
            this.query = query;
            this.moduleScroll = moduleScroll;
            this.settingScroll = settingScroll;
         } else {
            throw new IllegalArgumentException("Invalid ClickGUI selection/search");
         }
      }

      public JsonObject save() {
         JsonObject var1 = new JsonObject();
         var1.addProperty("page", this.page);
         var1.addProperty("module", this.module);
         var1.addProperty("query", this.query);
         var1.addProperty("moduleScroll", this.moduleScroll);
         var1.addProperty("settingScroll", this.settingScroll);
         return var1;
      }

      public static m1.n load(JsonObject var0) {
         return new m1.n(
            m1.N(var0.has("page") ? var0.get("page").getAsString() : "Modules"),
            var0.has("module") ? var0.get("module").getAsString() : "",
            var0.has("query") ? var0.get("query").getAsString() : "",
            var0.has("moduleScroll") ? var0.get("moduleScroll").getAsInt() : 0,
            var0.has("settingScroll") ? var0.get("settingScroll").getAsInt() : 0
         );
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   public record o(double scale, boolean hidden, String dock) {
      public static final double MIN_SCALE = 0.2;
      public static final double MAX_SCALE = 4.0;
      public static final double CLOUD_MIN_SCALE = 0.5;
      public static final double CLOUD_MAX_SCALE = 2.5;
      private static  String a;

      public o(double scale, boolean hidden, String dock) {
         if (!Double.isFinite(scale)) {
            throw new IllegalArgumentException(a);
         }

         scale = Math.clamp(scale, 0.2, 4.0);
         if (dock != null && (dock.isBlank() || dock.length() > 64)) {
            dock = null;
         }

         this.scale = scale;
         this.hidden = hidden;
         this.dock = dock;
      }

      public o(double var1, boolean var3) {
         this(var1, var3, null);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   public record z(double x, double y) {
      private static  String a;

      public z(double x, double y) {
         if (Double.isFinite(x) && Double.isFinite(y)) {
            x = Math.clamp(x, 0.0, 1.0);
            y = Math.clamp(y, 0.0, 1.0);
            this.x = x;
            this.y = y;
         } else {
            throw new IllegalArgumentException(a);
         }
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
