package com.larpclient.loader.features.q8;

import com.larpclient.loader.u7;
import java.util.function.Predicate;

public final class y implements u7 {
   public static  u7 k;
   private static  String[] a;
   private static  String[] b;

   public boolean removesStatusFog(Predicate<String> var1) {
      int var2 = __$h.e;
      boolean var10000 = var1.test("nausea");
      if (var2 == 0) {
         if (!var10000) {
            var10000 = var1.test("blindness");
            if (var2 != 0) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var1.test("darkness");
               if (var2 != 0) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public boolean removesNauseaWarp(Predicate<String> var1) {
      return this.removesStatusFog(var1);
   }

   public boolean blocksSound(String var1, Predicate<String> var2) {
      int var10 = 0;
      int var3 = __$h.e;
      String var10000 = var1;
      if (var3 == 0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      String var4;
      label228: {
         int var10001;
         label232: {
            int var5 = var10000.indexOf(58);
            int var8 = var5;
            if (var3 == 0) {
               if (var5 < 0) {
                  var4 = var1;
                  if (var3 == 0) {
                     break label228;
                  }
               }

               var10000 = var1;
               var10001 = 0;
               if (var3 != 0) {
                  break label232;
               }

               var8 = (var1.substring(0, var5).equals("minecraft") ? 1 : 0);
            }

            if (var8 == 0) {
               return false;
            }

            var10000 = var1;
            var10001 = var5 + 1;
         }

         var4 = var10000.substring(var10001);
      }

      String var6 = var4;
      byte var7 = -1;
      var10 = var6.hashCode();
      label217:
      if (var3 == 0) {
         switch (var10) {
            case -1619234820:
               var10 = (byte)(var6.equals("block.beacon.activate") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 0;
               if (var3 == 0) {
                  break;
               }
            case 1879986799:
               var10 = (byte)(var6.equals("block.beacon.ambient") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 1;
               if (var3 == 0) {
                  break;
               }
            case -1700505601:
               var10 = (byte)(var6.equals("block.beacon.power_select") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 2;
               if (var3 == 0) {
                  break;
               }
            case -1049506499:
               var10 = (byte)(var6.equals("block.beacon.deactivate") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 3;
               if (var3 == 0) {
                  break;
               }
            case -398842546:
               var10 = (byte)(var6.equals("weather.rain") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 4;
               if (var3 == 0) {
                  break;
               }
            case 225739517:
               var10 = (byte)(var6.equals("weather.rain.above") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 5;
               if (var3 == 0) {
                  break;
               }
            case -598251445:
               var10 = (byte)(var6.equals("entity.lightning_bolt.thunder") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 6;
               if (var3 == 0) {
                  break;
               }
            case -44001003:
               var10 = (byte)(var6.equals("entity.parrot.imitate.phantom") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 7;
               if (var3 == 0) {
                  break;
               }
            case 1095096492:
               var10 = (byte)(var6.equals("entity.phantom.ambient") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 8;
               if (var3 == 0) {
                  break;
               }
            case -537979036:
               var10 = (byte)(var6.equals("entity.phantom.bite") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 9;
               if (var3 == 0) {
                  break;
               }
            case -537857567:
               var10 = (byte)(var6.equals("entity.phantom.flap") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 10;
               if (var3 == 0) {
                  break;
               }
            case 504229256:
               var10 = (byte)(var6.equals("entity.phantom.death") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 11;
               if (var3 == 0) {
                  break;
               }
            case -537788805:
               var10 = (byte)(var6.equals("entity.phantom.hurt") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 12;
               if (var3 == 0) {
                  break;
               }
            case 518631616:
               var10 = (byte)(var6.equals("entity.phantom.swoop") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 13;
               if (var3 == 0) {
                  break;
               }
            case 1501152767:
               var10 = (byte)(var6.equals("ambient.underwater.enter") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 14;
               if (var3 == 0) {
                  break;
               }
            case -90113769:
               var10 = (byte)(var6.equals("ambient.underwater.exit") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 15;
               if (var3 == 0) {
                  break;
               }
            case -89913699:
               var10 = (byte)(var6.equals("ambient.underwater.loop") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 16;
               if (var3 == 0) {
                  break;
               }
            case -1260642586:
               var10 = (byte)(var6.equals("ambient.underwater.loop.additions") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 17;
               if (var3 == 0) {
                  break;
               }
            case -1321285974:
               var10 = (byte)(var6.equals("ambient.underwater.loop.additions.rare") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 18;
               if (var3 == 0) {
                  break;
               }
            case -475255459:
               var10 = (byte)(var6.equals("ambient.underwater.loop.additions.ultra_rare") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 19;
               if (var3 == 0) {
                  break;
               }
            case -8083125:
               var10 = (byte)(var6.equals("block.lava.ambient") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 20;
               if (var3 == 0) {
                  break;
               }
            case 1822997124:
               var10 = (byte)(var6.equals("block.lava.pop") ? 1 : 0);
               if (var3 != 0) {
                  break label217;
               }

               if (var10 != 0) {
                  var7 = 21;
               }
         }

         var10 = var7;
      }

      if (var3 == 0) {
         switch (var10) {
            case 0:
            case 1:
            case 2:
            case 3:
               var10 = (byte)(var2.test("beacon") ? 1 : 0);
               break;
            case 4:
            case 5:
            case 6:
               var10 = (byte)(var2.test("weatherSound") ? 1 : 0);
               break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
               var10 = (byte)(var2.test("phantoms") ? 1 : 0);
               break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
               var10 = (byte)(var2.test("waterSound") ? 1 : 0);
               break;
            case 20:
            case 21:
               var10 = (byte)(var2.test("lavaSound") ? 1 : 0);
               break;
            default:
               var10 = 0;
         }
      }

      return (boolean)(var10 != 0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
