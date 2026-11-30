package com.larpclient;

import com.larpclient.module.Category;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public final class p9 {
   public static  Identifier R;
   public static  Identifier h;
   public static  Identifier c;
   public static  Identifier e;
   private static Map<String, Identifier> g;
   private static  String[] a;
   private static  String[] b;

   public static Identifier K(String var0) {
      return g.computeIfAbsent(var0, p9::z);
   }

   public static String J(Category var0) {
      return switch (var0) {
         case COMBAT -> "swords";
         case MOVEMENT -> "footprints";
         case RENDER -> "eye";
         case VISUALS -> "sparkles";
         case PLAYER -> "user";
      };
   }

   public static String C(String var0) {
      int var10000;
      String var2 = var0;
      int var1 = gw.v;
      byte var3 = -1;
      var10000 = var2.hashCode();
      label197:
      if (var1 == 0) {
         switch (var10000) {
            case -213424028:
               var10000 = (var2.equals("watermark") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 == 0) {
                  break;
               }
            case 3237038:
               var10000 = (var2.equals("info") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 == 0) {
                  break;
               }
            case 109641799:
               var10000 = (var2.equals("speed") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 == 0) {
                  break;
               }
            case 250472040:
               var10000 = (var2.equals("cooldowns") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 3;
               if (var1 == 0) {
                  break;
               }
            case -892495469:
               var10000 = (var2.equals("staffs") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 4;
               if (var1 == 0) {
                  break;
               }
            case -2020599460:
               var10000 = (var2.equals("inventory") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 5;
               if (var1 == 0) {
                  break;
               }
            case 108270342:
               var10000 = (var2.equals("radar") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 6;
               if (var1 == 0) {
                  break;
               }
            case 104263205:
               var10000 = (var2.equals("music") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 7;
               if (var1 == 0) {
                  break;
               }
            case -1179387371:
               var10000 = (var2.equals("island") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 8;
               if (var1 == 0) {
                  break;
               }
            case 1227433863:
               var10000 = (var2.equals("modules") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 9;
               if (var1 == 0) {
                  break;
               }
            case -880905839:
               var10000 = (var2.equals("target") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 10;
               if (var1 == 0) {
                  break;
               }
            case 1397962786:
               var10000 = (var2.equals("crosshair") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 11;
               if (var1 == 0) {
                  break;
               }
            case 503572695:
               var10000 = (var2.equals("keybinds") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 12;
               if (var1 == 0) {
                  break;
               }
            case 1123654140:
               var10000 = (var2.equals("keystrokes") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 13;
               if (var1 == 0) {
                  break;
               }
            case -1833928446:
               var10000 = (var2.equals("effects") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 14;
               if (var1 == 0) {
                  break;
               }
            case 93086015:
               var10000 = (var2.equals("armor") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 15;
               if (var1 == 0) {
                  break;
               }
            case -1367569419:
               var10000 = (var2.equals("casino") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 16;
               if (var1 == 0) {
                  break;
               }
            case 103900799:
               var10000 = (var2.equals("miner") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 17;
               if (var1 == 0) {
                  break;
               }
            case 230944667:
               var10000 = (var2.equals("builder") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 18;
               if (var1 == 0) {
                  break;
               }
            case 106669752:
               var10000 = (var2.equals("pilot") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 19;
               if (var1 == 0) {
                  break;
               }
            case -1206091904:
               var10000 = (var2.equals("hunter") ? 1 : 0);
               if (var1 != 0) {
                  break label197;
               }

               if (var10000 != 0) {
                  var3 = 20;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0 -> "gauge";
         case 1 -> "map-pin";
         case 2, 3 -> "gauge";
         case 4 -> "user";
         case 5 -> "panels-top-left";
         case 6 -> "crosshair";
         case 7, 8 -> "bell";
         case 9 -> "list";
         case 10, 11 -> "crosshair";
         case 12, 13 -> "keyboard";
         case 14 -> "flask-conical";
         case 15 -> "shield";
         case 16 -> "store";
         case 17, 18, 19, 20 -> "scan";
         default -> "bell";
      };
   }

   private p9() {
   }

   public static Identifier z(String var0) {
      return Identifier.fromNamespaceAndPath("larp-client", "textures/gui/icons/" + var0 + ".png");
   }

   public static void u(GuiGraphicsExtractor var0, Identifier var1, int var2, int var3, int var4, int var5) {
      var0.blit(RenderPipelines.GUI_TEXTURED, var1, var2, var3, 0.0F, 0.0F, var4, var4, 96, 96, 96, 96, g5.q(var5));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
