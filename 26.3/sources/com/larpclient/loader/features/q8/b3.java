package com.larpclient.loader.features.q8;

import com.larpclient.loader.f7;
import com.larpclient.module.wk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.TextColor;

public final class b3 implements f7 {
   private com.larpclient.mv N;
   private com.larpclient.loader.f7.z F;
   private static  String[] a;
   private static  String[] b;

   public com.larpclient.mv build(com.larpclient.loader.f7.z var1) {
      int var2 = __$h.e;
      b3 var10000 = this;
      if (var2 == 0) {
         if (this.N != null && var1.equals(this.F)) {
            return this.N;
         }

         var10000 = this;
      }

      int var10001;
      String var3 = var1.server();
      byte var4 = -1;
      var10001 = var3.hashCode();
      label35:
      if (var2 == 0) {
         switch (var10001) {
            case 1241475828:
               var10001 = (var3.equals("DonutSMP") ? 1 : 0);
               if (var2 != 0) {
                  break label35;
               }

               if (var10001 == 0) {
                  break;
               }

               var4 = 0;
               if (var2 == 0) {
                  break;
               }
            case 2029746065:
               var10001 = (var3.equals("Custom") ? 1 : 0);
               if (var2 != 0) {
                  break label35;
               }

               if (var10001 != 0) {
                  var4 = 1;
               }
         }

         var10001 = var4;
      }
      var10000.N = switch (var10001) {
         case 0 -> Z(var1.donutRank(), var1.symbolColor());
         case 1 -> new com.larpclient.mv(
            com.larpclient.mv.f(var1.prefix().strip()), var1.nameColor() == null ? null : TextColor.fromLegacyFormat(var1.nameColor()), false
         );
         default -> F(var1.hypixelRank(), var1.plusColor(), var1.goldTag());
      };
      this.F = var1;
      return this.N;
   }

   public void clear() {
      this.N = null;
      this.F = null;
   }

   public boolean onServer(String var1, String var2) {
      return x(var1, var2);
   }

   public <T> List<T> placeInTab(List<T> var1, int var2, com.larpclient.mv var3, Function<T, String> var4) {
      return w(var1, var2, N(var3.g()), var4);
   }

   public static com.larpclient.mv F(String var0, ChatFormatting var1, boolean var2) {
      String var4;
      String var5;
      int var10;
      var10 = __$h.e;
      var4 = var1.toString();
      int var3 = var10;
      var5 = var2 ? "\u00a76" : "\u00a7b";
      String var7 = var0;
      byte var8 = -1;
      var10 = var7.hashCode();
      label145:
      if (var3 == 0) {
         switch (var10) {
            case 84989:
               var10 = (var7.equals("VIP") ? 1 : 0);
               if (var3 != 0) {
                  break label145;
               }

               if (var10 == 0) {
                  break;
               }

               var8 = 0;
               if (var3 == 0) {
                  break;
               }
            case -2051499011:
               var10 = (var7.equals("VIP Plus") ? 1 : 0);
               if (var3 != 0) {
                  break label145;
               }

               if (var10 == 0) {
                  break;
               }

               var8 = 1;
               if (var3 == 0) {
                  break;
               }
            case 76743:
               var10 = (var7.equals("MVP") ? 1 : 0);
               if (var3 != 0) {
                  break label145;
               }

               if (var10 == 0) {
                  break;
               }

               var8 = 2;
               if (var3 == 0) {
                  break;
               }
            case -1904276877:
               var10 = (var7.equals("MVP Plus") ? 1 : 0);
               if (var3 != 0) {
                  break label145;
               }

               if (var10 == 0) {
                  break;
               }

               var8 = 3;
               if (var3 == 0) {
                  break;
               }
            case 2138928967:
               var10 = (var7.equals("MVP Plus Plus") ? 1 : 0);
               if (var3 != 0) {
                  break label145;
               }

               if (var10 == 0) {
                  break;
               }

               var8 = 4;
               if (var3 == 0) {
                  break;
               }
            case 671954723:
               var10 = (var7.equals("YouTube") ? 1 : 0);
               if (var3 != 0) {
                  break label145;
               }

               if (var10 == 0) {
                  break;
               }

               var8 = 5;
               if (var3 == 0) {
                  break;
               }
            case 80238:
               var10 = (var7.equals("Pig") ? 1 : 0);
               if (var3 != 0) {
                  break label145;
               }

               if (var10 == 0) {
                  break;
               }

               var8 = 6;
               if (var3 == 0) {
                  break;
               }
            case -2137064498:
               var10 = (var7.equals("Helper") ? 1 : 0);
               if (var3 != 0) {
                  break label145;
               }

               if (var10 == 0) {
                  break;
               }

               var8 = 7;
               if (var3 == 0) {
                  break;
               }
            case 77538:
               var10 = (var7.equals("Mod") ? 1 : 0);
               if (var3 != 0) {
                  break label145;
               }

               if (var10 == 0) {
                  break;
               }

               var8 = 8;
               if (var3 == 0) {
                  break;
               }
            case 2278:
               var10 = (var7.equals("GM") ? 1 : 0);
               if (var3 != 0) {
                  break label145;
               }

               if (var10 == 0) {
                  break;
               }

               var8 = 9;
               if (var3 == 0) {
                  break;
               }
            case 63116079:
               var10 = (var7.equals("Admin") ? 1 : 0);
               if (var3 != 0) {
                  break label145;
               }

               if (var10 == 0) {
                  break;
               }

               var8 = 10;
               if (var3 == 0) {
                  break;
               }
            case 76612243:
               var10 = (var7.equals("Owner") ? 1 : 0);
               if (var3 != 0) {
                  break label145;
               }

               if (var10 == 0) {
                  break;
               }

               var8 = 11;
               if (var3 == 0) {
                  break;
               }
            case -1984757262:
               var10 = (var7.equals("Mojang") ? 1 : 0);
               if (var3 != 0) {
                  break label145;
               }

               if (var10 == 0) {
                  break;
               }

               var8 = 12;
               if (var3 == 0) {
                  break;
               }
            case 2087505209:
               var10 = (var7.equals("Events") ? 1 : 0);
               if (var3 != 0) {
                  break label145;
               }

               if (var10 != 0) {
                  var8 = 13;
               }
         }

         var10 = var8;
      }
      String var6 = switch (var10) {
         case 0 -> "\u00a7a[VIP]";
         case 1 -> "\u00a7a[VIP\u00a76+\u00a7a]";
         case 2 -> "\u00a7b[MVP]";
         case 3 -> "§b[MVP" + var4 + "+§b]";
         case 4 -> var5 + "[MVP" + var4 + "++" + var5 + "]";
         case 5 -> "\u00a7c[\u00a7fYOUTUBE\u00a7c]";
         case 6 -> "\u00a7d[PIG\u00a7b+++\u00a7d]";
         case 7 -> "\u00a79[HELPER]";
         case 8 -> "\u00a72[MOD]";
         case 9 -> "\u00a72[GM]";
         case 10 -> "\u00a7c[ADMIN]";
         case 11 -> "\u00a7c[OWNER]";
         case 12 -> "\u00a76[MOJANG]";
         case 13 -> "\u00a76[EVENTS]";
         default -> "\u00a7c[MCP]";
      };
      ChatFormatting var9 = ChatFormatting.getByCode(var6.charAt(1));
      return new com.larpclient.mv(var6, TextColor.fromLegacyFormat(var9), true);
   }

   public static com.larpclient.mv Z(String var0, ChatFormatting var1) {
      int var10000;
      String var3 = var0;
      int var2 = __$h.e;
      byte var4 = -1;
      var10000 = var3.hashCode();
      label33:
      if (var2 == 0) {
         switch (var10000) {
            case 80204480:
               var10000 = (var3.equals("Staff") ? 1 : 0);
               if (var2 != 0) {
                  break label33;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 0;
               if (var2 == 0) {
                  break;
               }
            case -989617128:
               var10000 = (var3.equals("Donut Plus") ? 1 : 0);
               if (var2 != 0) {
                  break label33;
               }

               if (var10000 != 0) {
                  var4 = 1;
               }
         }

         var10000 = var4;
      }
      return switch (var10000) {
         case 0 -> new com.larpclient.mv(var1 + "★", null, false);
         case 1 -> new com.larpclient.mv(var1 + "+", null, false);
         default -> new com.larpclient.mv("\u00a7f\ud83d\udcf9", wk.V, null, false);
      };
   }

   public static boolean x(String var0, String var1) {
      int var2 = __$h.e;
      String var10000 = var1;
      if (var2 == 0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (var2 == 0) {
         var10000 = var10000.equals("DonutSMP") ? "donutsmp.net" : "hypixel.net";
      }

      String var3 = var10000;
      boolean var4 = var1.equals(var3);
      if (var2 == 0) {
         if (!var4) {
            boolean var5 = var1.endsWith("." + var3);
            if (var2 != 0) {
               return var5;
            }

            if (!var5) {
               return false;
            }
         }

         var4 = true;
      }

      return var4;
   }

   public static int N(String var0) {
      int var2 = var0.indexOf(91);
      int var10000 = __$h.e;
      int var3 = var0.indexOf(93);
      int var1 = var10000;
      var10000 = var2;
      if (var1 == 0) {
         if (var2 >= 0) {
            if (var1 != 0) {
               return var3;
            }

            if (var3 > var2) {
               String var4 = var0.substring(var2 + 1, var3).replace(" ", "").toUpperCase(Locale.ROOT);
               byte var5 = -1;
               var10000 = var4.hashCode();
               label181:
               if (var1 == 0) {
                  switch (var10000) {
                     case 75627155:
                        var10000 = (var4.equals("OWNER") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 0;
                        if (var1 == 0) {
                           break;
                        }
                     case 62130991:
                        var10000 = (var4.equals("ADMIN") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 1;
                        if (var1 == 0) {
                           break;
                        }
                     case 2278:
                        var10000 = (var4.equals("GM") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 2;
                        if (var1 == 0) {
                           break;
                        }
                     case 1839670484:
                        var10000 = (var4.equals("GAMEMASTER") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 3;
                        if (var1 == 0) {
                           break;
                        }
                     case 76514:
                        var10000 = (var4.equals("MOD") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 4;
                        if (var1 == 0) {
                           break;
                        }
                     case 781890789:
                        var10000 = (var4.equals("MODERATOR") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 5;
                        if (var1 == 0) {
                           break;
                        }
                     case 2127365038:
                        var10000 = (var4.equals("HELPER") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 6;
                        if (var1 == 0) {
                           break;
                        }
                     case -2015295022:
                        var10000 = (var4.equals("MOJANG") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 7;
                        if (var1 == 0) {
                           break;
                        }
                     case 2056967449:
                        var10000 = (var4.equals("EVENTS") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 8;
                        if (var1 == 0) {
                           break;
                        }
                     case 76154:
                        var10000 = (var4.equals("MCP") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 9;
                        if (var1 == 0) {
                           break;
                        }
                     case -273762557:
                        var10000 = (var4.equals("YOUTUBE") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 10;
                        if (var1 == 0) {
                           break;
                        }
                     case 2843:
                        var10000 = (var4.equals("YT") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 11;
                        if (var1 == 0) {
                           break;
                        }
                     case -1935060323:
                        var10000 = (var4.equals("PIG+++") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 12;
                        if (var1 == 0) {
                           break;
                        }
                     case 73751399:
                        var10000 = (var4.equals("MVP++") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 13;
                        if (var1 == 0) {
                           break;
                        }
                     case 2379076:
                        var10000 = (var4.equals("MVP+") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 14;
                        if (var1 == 0) {
                           break;
                        }
                     case 76743:
                        var10000 = (var4.equals("MVP") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 15;
                        if (var1 == 0) {
                           break;
                        }
                     case 2634702:
                        var10000 = (var4.equals("VIP+") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var5 = 16;
                        if (var1 == 0) {
                           break;
                        }
                     case 84989:
                        var10000 = (var4.equals("VIP") ? 1 : 0);
                        if (var1 != 0) {
                           break label181;
                        }

                        if (var10000 != 0) {
                           var5 = 17;
                        }
                  }

                  var10000 = var5;
               }

               if (var1 == 0) {
                  switch (var10000) {
                     case 0:
                        var10000 = 200;
                        break;
                     case 1:
                        var10000 = 190;
                        break;
                     case 2:
                     case 3:
                        var10000 = 180;
                        break;
                     case 4:
                     case 5:
                        var10000 = 170;
                        break;
                     case 6:
                        var10000 = 160;
                        break;
                     case 7:
                     case 8:
                     case 9:
                        var10000 = 150;
                        break;
                     case 10:
                     case 11:
                        var10000 = 100;
                        break;
                     case 12:
                        var10000 = 90;
                        break;
                     case 13:
                        var10000 = 80;
                        break;
                     case 14:
                        var10000 = 70;
                        break;
                     case 15:
                        var10000 = 60;
                        break;
                     case 16:
                        var10000 = 50;
                        break;
                     case 17:
                        var10000 = 40;
                        break;
                     default:
                        var10000 = 30;
                  }
               }

               return var10000;
            }
         }

         var10000 = 0;
      }

      return var10000;
   }

   public static <T> List<T> w(List<T> var0, int var1, int var2, Function<T, String> var3) {
      int var10000 = __$h.e;
      ArrayList var5 = new ArrayList(var0);
      Object var6 = var5.remove(var1);
      int var7 = 0;
      int var4 = var10000;
      Iterator var8 = var5.iterator();

      while (true) {
         if (var8.hasNext()) {
            Object var9 = var8.next();
            if (var4 != 0) {
               break;
            }

            if (N((String)var3.apply(var9)) > var2) {
               var7++;
            }

            if (var4 == 0) {
               continue;
            }
         }

         var5.add(Math.min(var7, var5.size()), var6);
         break;
      }

      return var5;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
