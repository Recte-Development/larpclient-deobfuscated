package com.larpclient;

import com.larpclient.module.xj;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerFaceExtractor;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class p6 {
   private static  List<String> B;
   private static  String S;
   private static  String N;
   private static  Pattern H;
   private static  Pattern y;
   private static Map<String, Boolean> W;
   private static final int o = 5;
   private static final int J = 22;
   private static final int m = 21;
   private static final int i = 20;
   private static final int s = 7;
   private static final int d = 11;
   private static final float I = 1.25F;
   private static final int x = 197;
   private static final int j = 65;
   private static final int O = 20;
   private static final int n = 3;
   private static final int f = 6;
   private static final int A = 6;
   private static final int D = 5;
   private static final int a = 14;
   private static final int K = 12;
   private static final int Y = 140;
   private static  String V;
   private static  String[] b;
   private static  String[] c;

   private p6() {
   }

   public static boolean n(String var0) {
      boolean var1 = mz.Y;
      int var10000 = (com.larpclient.DecompiledValues.integer(var0.isBlank()));
      if (!var1) {
         if (var10000 != 0) {
            return false;
         }

         if (var1) {
            return (Boolean)W;
         }

         var10000 = W.size();
      }

      if (var10000 > 1024) {
         W.clear();
      }

      return W.computeIfAbsent(var0, p6::m);
   }

   private static boolean m(String var0) {
      String var11 = null;
      String var14 = null;
      String var2 = Normalizer.normalize(H.matcher(var0).replaceAll(""), Form.NFKC).toLowerCase(Locale.ROOT);
      boolean var10000 = mz.Y;
      StringBuilder var3 = new StringBuilder(var2.length());
      int var4 = 0;
      boolean var1 = var10000;

      while (true) {
         if (var4 < var2.length()) {
            var11 = "\u1d00\u0299\u1d04\u1d05\u1d07\ua730\u0262\u029c\u026a\u1d0a\u1d0b\u029f\u1d0d\u0274\u1d0f\u1d18\u01eb\u0280\ua731\u1d1b\u1d1c\u1d20\u1d21\u028f\u1d22";
            if (var1) {
               break;
            }

            int var5 = var11.indexOf(var2.charAt(var4));
            int var10001 = var5;
            if (!var1) {
               var10001 = var5 < 0 ? var2.charAt(var4) : "abcdefghijklmnopqrstuvwyz".charAt(var5);
            }

            var3.append((char)var10001);
            var4++;
            if (!var1) {
               continue;
            }
         }

         var11 = var3.toString();
         break;
      }

      String var9 = var11;
      var10000 = B.stream().anyMatch(var9::contains);
      if (!var1) {
         if (!var10000) {
            String[] var10 = y.split(var9);
            int var6 = var10.length;
            int var7 = 0;

            while (true) {
               if (var7 < var6) {
                  String var8 = var10[var7];
                  var10000 = var8.endsWith("mod");
                  if (var1) {
                     return var10000;
                  }

                  if (var1) {
                     return var10000;
                  }

                  if (var10000) {
                     break;
                  }

                  var10000 = var8.endsWith("\u043c\u043e\u0434");
                  if (var1) {
                     return var10000;
                  }

                  if (var10000) {
                     break;
                  }

                  var10000 = var8.equals("mods");
                  if (var1) {
                     return var10000;
                  }

                  if (var10000) {
                     break;
                  }

                  var10000 = var8.equals("dev");
                  if (var1) {
                     return var10000;
                  }

                  if (var10000) {
                     break;
                  }

                  label112: {
                     label113: {
                        var14 = var8;
                        String var15 = "moder";
                        if (!var1) {
                           if (var8.contains(var15)) {
                              var10000 = var8.contains("modern");
                              if (var1) {
                                 return var10000;
                              }

                              if (!var10000) {
                                 break;
                              }
                           }

                           var14 = var8;
                           if (var1) {
                              break label113;
                           }

                           var15 = "\u043c\u043e\u0434\u0435\u0440";
                        }

                        if (!var14.contains(var15)) {
                           break label112;
                        }

                        var14 = var8;
                     }

                     var10000 = var14.contains("\u043c\u043e\u0434\u0435\u0440\u043d");
                     if (var1) {
                        return var10000;
                     }

                     if (!var10000) {
                        break;
                     }
                  }

                  var7++;
                  if (!var1) {
                     continue;
                  }
               }

               return false;
            }

            return true;
         }

         var10000 = true;
      }

      return var10000;
   }

   private static int j(p6.f var0) {
      boolean var1 = mz.Y;
      int var10000 = (com.larpclient.DecompiledValues.integer(var0.value().isEmpty()));
      if (!var1) {
         var10000 = var10000 == 0 ? 1 : 0;
      }

      int var3;
      byte var2 = (byte)var10000;
      var3 = f(var0) + 12;
      var10000 = var2;
      label32:
      if (!var1) {
         if (var2 != 0) {
            var10000 = (com.larpclient.DecompiledValues.integer(gu.f()));
            if (var1) {
               break label32;
            }

            if (var10000 != 0) {
               var3 += 23;
            }
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000 != 0) {
            var3 += 3 + p3.b(var0.value(), 13.0) + 12;
         }

         var10000 = var3;
      }

      return var10000;
   }

   private static int f(p6.f var0) {
      return Math.min(140, p3.b(var0.label(), 13.0));
   }

   private static int Y() {
      return 23 + p3.b("Staff", 13.0) + 6;
   }

   private static p6.a M(List<p6.f> var0) {
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      int var2 = Y();
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      Iterator var3 = var0.iterator();

      int var10001;
      while (true) {
         if (var3.hasNext()) {
            p6.f var4 = (p6.f)var3.next();
            var10000 = var2;
            var10001 = j(var4);
            if (var1) {
               break;
            }

            var2 = Math.max(var2, var10001);
            if (!var1) {
               continue;
            }
         }

         var10000 = 26 + var0.size() * 20;
         var10001 = Math.max(0, var0.size() - 1) * 3;
         break;
      }

      int var5 = var10000 + var10001;
      return new p6.a("Staff", "shield", var2, var5, List.copyOf(var0));
   }

   public static p6.a O(String var0, boolean var1) {
      boolean var15 = false;
      ArrayList var13 = null;
      ArrayList var17 = null;
      boolean var2;
      Minecraft var3;
      xj var4;
      ArrayList var5;
      int var10000;
      var3 = Minecraft.getInstance();
      var4 = xj.G();
      var5 = new ArrayList();
      String var6 = var0;
      var2 = mz.Y;
      byte var7 = -1;
      var10000 = var6.hashCode();
      label151:
      if (!var2) {
         switch (var10000) {
            case 250472040:
               var10000 = (com.larpclient.DecompiledValues.integer(var6.equals("cooldowns")));
               if (var2) {
                  break label151;
               }

               if (var10000 == 0) {
                  break;
               }

               var7 = 0;
               if (!var2) {
                  break;
               }
            case -892495469:
               var10000 = (com.larpclient.DecompiledValues.integer(var6.equals("staffs")));
               if (var2) {
                  break label151;
               }

               if (var10000 == 0) {
                  break;
               }

               var7 = 1;
               if (!var2) {
                  break;
               }
            case -2020599460:
               var10000 = (com.larpclient.DecompiledValues.integer(var6.equals("inventory")));
               if (var2) {
                  break label151;
               }

               if (var10000 != 0) {
                  var7 = 2;
               }
         }

         var10000 = var7;
      }

      switch (var10000) {
         case 0:
            if (var3.player != null) {
               HashSet var8 = new HashSet();
               ItemCooldowns var9 = var3.player.getCooldowns();
               int var10 = 0;

               while (var10 < var3.player.getInventory().getContainerSize()) {
                  ItemStack var11 = var3.player.getInventory().getItem(var10);
                  if (var2) {
                     return q("Cooldowns", "gauge", var5, 23);
                  }

                  if (!var2) {
                     label109:
                     if (!var11.isEmpty()) {
                        label121: {
                           label161: {
                              xj var14 = var4;
                              if (!var2) {
                                 if (var4 == null) {
                                    break label161;
                                 }

                                 var14 = var4;
                              }

                              var15 = var14.k.b("Combat");
                              if (var2) {
                                 break label121;
                              }

                              if (var15) {
                                 var15 = ((p6.o)null).C.contains(var11.getItem());
                                 if (var2) {
                                    break label121;
                                 }

                                 if (!var15) {
                                    break label109;
                                 }
                              }
                           }

                           var15 = var9.isOnCooldown(var11);
                        }

                        if (!var2) {
                           if (!var15) {
                              break label109;
                           }

                           var15 = var8.add(var9.getCooldownGroup(var11));
                        }

                        if (!var2 && var15) {
                           var5.add(
                              new p6.f(
                                 var11.getHoverName().getString(),
                                 String.format(Locale.ROOT, "%.1fs", var9.getCooldownPercent(var11, 0.0F) * 3.0F),
                                 var11.copy(),
                                 null,
                                 -1250068
                              )
                           );
                        }
                     }

                     var10++;
                  }

                  if (var2) {
                     break;
                  }
               }
            }

            label162: {
               boolean var16 = var1;
               if (!var2) {
                  if (!var1) {
                     return q("Cooldowns", "gauge", var5, 23);
                  }

                  var17 = var5;
                  if (var2) {
                     break label162;
                  }

                  var16 = var5.isEmpty();
               }

               if (!var16) {
                  return q("Cooldowns", "gauge", var5, 23);
               }

               var17 = var5;
            }

            var17.add(new p6.f("Ender Pearl", "1.8s", new ItemStack(Items.ENDER_PEARL), null, -1250068));
            return q("Cooldowns", "gauge", var5, 23);
         case 1:
            boolean var12 = var5.addAll(gu.E());
            if (!var2) {
               label74: {
                  if (var1) {
                     var13 = var5;
                     if (var2) {
                        break label74;
                     }

                     if (var5.isEmpty()) {
                        var5.add(new p6.f("Staff", "Online", ItemStack.EMPTY, null, -10551483));
                     }
                  }

                  var13 = var5;
               }

               if (var2) {
                  return M(var13);
               }

               var12 = var13.isEmpty();
            }

            if (var12) {
               var5.add(new p6.f("No staff online", "", ItemStack.EMPTY, null, -7697772));
            }

            return M(var5);
         case 2:
            return N(var4);
         default:
            throw new IllegalArgumentException(var0);
      }
   }

   private static int g(boolean var0) {
      boolean var1 = mz.Y;
      byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(var0));
      if (!var1) {
         var10000 = (byte)(var0 != false ? 24 : 5);
      }

      return var10000;
   }

   private static p6.a N(xj var0) {

      boolean var3;
      label22: {
         label24: {
            boolean var1 = mz.Y;
            Object var10000 = var0;
            if (!var1) {
               if (var0 == null) {
                  break label24;
               }

               var10000 = var0.d.getValue();
            }

            var3 = (Boolean)var10000;
            if (var1) {
               break label22;
            }

            if (!var3) {
               var3 = false;
               break label22;
            }
         }

         var3 = true;
      }

      boolean var2 = var3;
      return new p6.a("Inventory", "panels-top-left", 207, g(var2) + 65 + 5, List.of());
   }

   private static p6.a q(String var0, String var1, List<p6.f> var2, int var3) {
      int var5 = 168;
      boolean var10000 = mz.Y;
      Iterator var6 = var2.iterator();
      boolean var4 = var10000;

      while (var6.hasNext()) {
         p6.f var7 = (p6.f)var6.next();
         var5 = Math.max(var5, Math.min(300, p3.b(var7.label(), 13.0) + p3.b(var7.value(), 13.0) + 64));
         if (var4) {
            break;
         }
      }

      return new p6.a(var0, var1, var5, 48 + var2.size() * var3, List.copyOf(var2));
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean y(String var0, p6.a var1) {
      String var3 = var0;
      boolean var2 = mz.Y;
      byte var4 = -1;
      int var10000 = var3.hashCode();
      if (!var2) {
         switch (var10000) {
            case 250472040:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("cooldowns")));
               if (var2) {
                  break;
               }

               if (var10000 != 0) {
                  var4 = 0;
               }
            default:
               var10000 = var4;
         }
      }
      return switch (var10000) {
         case 0 -> {
            if (var1 == null) {
               yield false;
            }

            yield var1.rows().isEmpty();
         }
         default -> true;
      };
   }

   public static void N(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, String var5, String var6, boolean var7) {
      boolean var8 = mz.Y;
      byte var10007 = (byte)(com.larpclient.DecompiledValues.byteValue(var7));
      if (!var8) {
         var10007 = (byte)(var7 != false ? 32 : 0);
      }

      H(var0, var1, var2, var3, var4, var5, var6, var10007, 12, 13);
   }

   private static void H(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, String var5, String var6, int var7, int var8, int var9) {
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      hm.e(var0, var1, var2, var3, var4, var8);
      boolean var10 = com.larpclient.DecompiledValues.bool(var10000);
      GuiGraphicsExtractor var15 = var0;
      float var10001 = var1;
      float var10002 = var2;
      float var10003 = var3;
      float var10004 = var4;
      if (!var10) {
         qo.g(var0, var10001, var10002, var10003, var10004, var8, -603321844);
         if (var7 > 0) {
            var0.enableScissor(var1, var2, var1 + var3, var2 + var7);

            try {
               qo.g(var0, var1, var2, var3, var4, var8, -267645934);
            } finally {
               var0.disableScissor();
            }
         }

         var15 = var0;
         var10001 = var1;
         var10002 = var2;
         var10003 = var3;
         var10004 = var4;
      }

      r8.W(var15, var10001, var10002, var10003, var10004, var8);
      r8.p(var0, var1, var2, var3, var4, var8);
      var10000 = var7;
      if (!var10) {
         if (var7 <= 0) {
            return;
         }

         var10000 = Math.max(6, var8);
      }

      int var11 = var10000;
      int var12 = var9 + 1;
      bo.a(var0, var1 + 2, var2 + var7, var3 - 4, 1.0F, 0.5F, 675036230);
      p3.w(var0, var5, var1 + var11, ai.I(var2, var7, var9), var9, -1250068);
      p3.A(var0, var6, var1 + var3 - var11 - var12, var2 + (var7 - var12) / 2, var12, mk.W);
   }

   public static void b(GuiGraphicsExtractor var0, String var1, p6.a var2, int var3, int var4, boolean var5) {
      net.minecraft.world.item.ItemStack var31 = null;
      boolean var6;
      Minecraft var7;
      xj var8;
      int var27;
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      var7 = Minecraft.getInstance();
      var6 = com.larpclient.DecompiledValues.bool(var10000);
      var8 = xj.G();
      String var9 = var1;
      byte var10 = -1;
      var27 = var9.hashCode();
      label302:
      if (!var6) {
         switch (var27) {
            case -892495469:
               var27 = (com.larpclient.DecompiledValues.integer(var9.equals("staffs")));
               if (var6) {
                  break label302;
               }

               if (var27 == 0) {
                  break;
               }

               var10 = 0;
               if (!var6) {
                  break;
               }
            case -2020599460:
               var27 = (com.larpclient.DecompiledValues.integer(var9.equals("inventory")));
               if (var6) {
                  break label302;
               }

               if (var27 != 0) {
                  var10 = 1;
               }
         }

         var27 = var10;
      }

      if (!var6) {
         label307: {
            switch (var27) {
               case 0:
                  g(var0, var2, var3, var4);
                  if (!var6) {
                     return;
                  }
               case 1:
                  break;
               default:
                  break label307;
            }

            label283: {
               label308: {
                  Object var28 = var8;
                  if (!var6) {
                     if (var8 == null) {
                        break label308;
                     }

                     var28 = var8.d.getValue();
                  }

                  var10000 = (Boolean)var28;
                  if (var6) {
                     break label283;
                  }

                  if (var10000 == 0) {
                     var10000 = (byte)0;
                     break label283;
                  }
               }

               var10000 = (byte)1;
            }

            byte var11 = var10000;
            int var10003 = var2.width();
            int var10004 = var2.height();
            String var10005 = var2.title();
            String var10006 = var2.icon();
            byte var10007 = var11;
            if (!var6) {
               var10007 = (byte)(var11 != 0 ? 20 : 0);
            }

            H(var0, var3, var4, var10003, var10004, var10005, var10006, var10007, 7, 11);
            int var12 = (com.larpclient.DecompiledValues.bool(var4 + g((var11 != 0))) ? 1 : 0);
            float var13 = 0.5F;
            int var14 = 0;

            while (var14 < 27) {
               int var15 = var3 + 5 + var14 % 9 * 22;
               if (var6) {
                  return;
               }

               int var16;
               label268: {
                  var16 = var12 + var14 / 9 * 22;
                  Minecraft var30 = var7;
                  if (!var6) {
                     if (var7.player == null) {
                        var31 = ItemStack.EMPTY;
                        break label268;
                     }

                     var30 = var7;
                  }

                  var31 = var30.player.getInventory().getItem(var14 + 9);
               }

               ItemStack var17;
               label310: {
                  var17 = var31;
                  var10000 = (com.larpclient.DecompiledValues.integer(var5));
                  if (!var6) {
                     if (var5 == false) {
                        break label310;
                     }

                     var10000 = (com.larpclient.DecompiledValues.integer(var17.isEmpty()));
                  }

                  if (!var6) {
                     if (var10000 == 0) {
                        break label310;
                     }

                     var10000 = var14;
                  }

                  if (var10000 < 3) {
                     var17 = new ItemStack(var14 == 0 ? Items.ENDER_PEARL : (var14 == 1 ? Items.DIAMOND_SWORD : Items.GOLDEN_APPLE));
                  }
               }

               float var10001 = var15;
               float var10002 = var16;
               byte var40 = (byte)(com.larpclient.DecompiledValues.byteValue(var17.isEmpty()));
               if (!var6) {
                  var40 = (byte)(var40 != 0 ? 452984831 : 788529151);
               }

               qo.g(var0, var10001, var10002, 21.0F, 21.0F, 3.0F, var40);
               if (!var6 && !var17.isEmpty()) {
                  var0.pose().pushMatrix();

                  try {
                     var0.pose().translate(var15 + var13, var16 + var13);
                     var0.pose().scale(1.25F, 1.25F);
                     var0.item(var17, 0, 0);
                     var0.itemDecorations(var7.font, var17, 0, 0);
                  } finally {
                     var0.pose().popMatrix();
                  }
               }

               var14++;
               if (var6) {
                  break;
               }
            }

            if (!var6) {
               return;
            }
         }

         N(var0, var3, var4, var2.width(), var2.height(), var2.title(), var2.icon(), true);
         var27 = 23;
      }

      int var21 = var27;
      int var22 = var4 + 39;

      for (p6.f var24 : var2.rows()) {
         int var25 = var3 + 12;
         var10000 = (com.larpclient.DecompiledValues.integer(var24.item().isEmpty()));
         if (!var6) {
            if (var10000 == 0) {
               var0.item(var24.item(), var25, var22 + (var21 - 16) / 2);
               var25 += 22;
            }

            var10000 = var22;
         }

         double var26;
         label233: {
            var26 = ai.I(var10000, var21, 13.0);
            String var34 = var24.value();
            if (!var6) {
               if (var34.isEmpty()) {
                  var10000 = 0;
                  break label233;
               }

               var34 = var24.value();
            }

            var10000 = p3.b(var34, 13.0) + 8;
         }

         String var36;
         double var37;
         int var39;
         label227: {
            int var18 = var10000;
            var36 = p3.a(var24.label(), var3 + var2.width() - 12 - var18 - var25, 13.0);
            var37 = var25;
            p6.f var38 = var24;
            if (!var6) {
               if (!var24.value().isEmpty()) {
                  var39 = -1250068;
                  break label227;
               }

               var38 = var24;
            }

            var39 = var38.tint();
         }

         p3.w(var0, var36, var37, var26, 13.0, var39);
         p3.w(var0, var24.value(), var3 + var2.width() - 12 - p3.b(var24.value(), 13.0), var26, 13.0, var24.tint());
         var22 += var21;
         if (var6) {
            break;
         }
      }
   }

   private static void f(GuiGraphicsExtractor var0, PlayerInfo var1, int var2, int var3) {
      PlayerFaceExtractor.extractRenderState(var0, var1.getSkin(), var2, var3, 14);
   }

   private static void K(GuiGraphicsExtractor var0, int var1, int var2, int var3) {
      hm.e(var0, var1, var2, var3, 20.0F, 5.0F);
      qo.g(var0, var1, var2, var3, 20.0F, 5.0F, -603321844);
      r8.W(var0, var1, var2, var3, 20.0F, 5.0F);
      r8.p(var0, var1, var2, var3, 20, 5);
   }

   private static void g(GuiGraphicsExtractor var0, p6.a var1, int var2, int var3) {
      byte var5 = (byte)(com.larpclient.DecompiledValues.byteValue(gu.f()));
      K(var0, var2, var3, Y());
      p3.A(var0, var1.icon(), var2 + 6, var3 + 4, 12, mk.W);
      p3.w(var0, var1.title(), var2 + 6 + 12 + 5, ai.I(var3, 20.0, 13.0), 13.0, -1250068);
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      int var6 = var3 + 20 + 6;
      Iterator var7 = var1.rows().iterator();
      boolean var4 = com.larpclient.DecompiledValues.bool(var10000);

      while (var7.hasNext()) {
         p6.f var8 = (p6.f)var7.next();
         var10000 = (com.larpclient.DecompiledValues.integer(var8.value().isEmpty()));
         if (!var4) {
            var10000 = (byte)(var10000 == 0 ? 1 : 0);
         }

         int var9;
         double var10;
         int var12;
         var9 = var10000;
         var10 = ai.I(var6, 20.0, 13.0);
         var12 = var2;
         var10000 = var9;
         label61:
         if (!var4) {
            if (var9 != 0) {
               var10000 = var5;
               if (var4) {
                  break label61;
               }

               if (var5 != 0) {
                  label55: {
                     label54: {
                        K(var0, var12, var6, 20);
                        byte var13 = 3;
                        if (!var4) {
                           if (var8.player() == null) {
                              break label54;
                           }

                           f(var0, var8.player(), var12 + var13, var6 + var13);
                        }

                        if (!var4) {
                           break label55;
                        }
                     }

                     p3.A(var0, "user", var12 + 4, var6 + 4, 12, -7697772);
                  }

                  var12 += 23;
               }
            }

            var10000 = f(var8);
         }

         int var16 = var10000;
         K(var0, var12, var6, var16 + 12);
         String var10001 = p3.a(var8.label(), var16, 13.0);
         double var10002 = var12 + 6;
         byte var10005 = var9;
         if (!var4) {
            var10005 = (byte)(var9 != 0 ? -1250068 : var8.tint());
         }

         p3.w(var0, var10001, var10002, var10, 13.0, var10005);
         if (!var4) {
            var12 += var16 + 12 + 3;
            if (var9 != 0) {
               int var14 = p3.b(var8.value(), 13.0);
               K(var0, var12, var6, var14 + 12);
               p3.w(var0, var8.value(), var12 + 6, var10, 13.0, var8.tint());
            }

            var6 += 23;
         }

         if (var4) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record a(String title, String icon, int width, int height, List<p6.f> rows) {
   }

   public record f(String label, String value, ItemStack item, PlayerInfo player, int tint) {
   }

   private static final class o {
      static final Set<Item> C = Set.of(Items.ENDER_PEARL, Items.CHORUS_FRUIT, Items.GOLDEN_APPLE, Items.ENCHANTED_GOLDEN_APPLE, Items.SHIELD);
   }
}
