package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.xj;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;

public final class p3 {
   public static final int O = 32;
   public static final int r = 12;
   public static final int X = 13;
   public static final int J = -267645934;
   private static Map<Module, Float> k;
   private static Map<Identifier, Float> h;
   private static Object p;
   private static Object m;
   private static long I;
   private static long w;
   private static Map<Identifier, p3.s> z;
   public static final int N = 196;
   public static final int c = 300;
   public static final int V = 80;
   private static final int U = -41892;
   private static final int u = -30070;
   static final float i = 1.6F;
   static final float b = 12.0F;
   private static final double A = 11.0;
   private static  String[] a;
   private static  String[] d;

   private p3() {
   }

   public static void F() {
      k.clear();
      h.clear();
      z.clear();
      m = null;
      p = null;
      w = 0L;
      I = 0L;
   }

   private static void z() {
      boolean var0 = mz.Y;
      Minecraft var1 = Minecraft.getInstance();
      if (!var0) {
         if (p == var1.level && m == var1.player) {
            return;
         }

         F();
         p = var1.level;
      }

      m = var1.player;
   }

   public static int b(String var0) {
      return b(var0, 13.0);
   }

   public static int b(String var0, double var1) {
      return (int)Math.ceil(ai.z(var0, var1));
   }

   public static String a(String var0, double var1, double var3) {
      return ai.z(var0, var1, var3);
   }

   public static int Q(int var0, int var1) {
      return var0 + var1 + (int)Math.ceil(54.0);
   }

   public static int E(int var0, int var1, int var2) {
      return 26 + (int)Math.ceil(16.799999999999997) + var2 + var0 + 48 + var1;
   }

   public static float q(float var0, boolean var1) {
      return H(var0, var1, 0.016666666666666666);
   }

   public static float H(float var0, boolean var1, double var2) {
      boolean var10000 = mz.Y;
      double var5 = 1.0 - Math.pow(0.85, Math.clamp(var2, 0.0, 0.25) * 60.0);
      boolean var4 = var10000;
      double var7 = var0;
      byte var10001 = (byte)(var1 ? 1 : 0);
      if (!var4) {
         var10001 = (byte)((var1 ? 1 : 0) != 0 ? 1 : 0);
      }

      return (float)(var7 + (var10001 - var0) * var5);
   }

   private static double P(long var0, long var2) {
      boolean var4 = mz.Y;
      long var10000 = var0;
      if (!var4) {
         if (var0 == 0L) {
            return 0.016666666666666666;
         }

         var10000 = Math.max(0L, var2 - var0);
      }

      return var10000 / 1.0E9;
   }

   public static String t(int var0, boolean var1) {
      int var2 = Math.max(0, var0 / 20);
      return var1 ? "∞" : String.format(Locale.ROOT, a(-733, 30999), var2 / 60, var2 % 60);
   }

   private static p3.a k(String var0, List<p3.s> var1, boolean var2) {
      boolean var10000 = mz.Y;
      int var4 = Math.max(168, b(var0) + 28 + 24);
      boolean var3 = var10000;
      double var5 = 48.0;

      for (p3.s var8 : var1) {
         var4 = Math.max(var4, var8.width());
         byte var10001 = (byte)(var2 ? 1 : 0);
         if (!var3) {
            var10001 = (byte)((var2 ? 1 : 0) != 0 ? 22 : 23);
         }

         var5 += var10001 * var8.alpha();
         if (var3) {
            break;
         }
      }

      return new p3.a(var0, List.copyOf(var1), var4, (int)Math.ceil(var5), (boolean)var2);
   }

   public static p3.a F(boolean var0) {
      int var19 = 0;
      java.lang.String var22 = null;
      java.util.ArrayList var24 = null;
      z();
      long var2 = System.nanoTime();
      int var10000 = (mz.Y ? 1 : 0);
      double var4 = P(I, var2);
      boolean var1 = (boolean)(var10000 != 0);
      if ((var0 ? 1 : 0) == 0) {
         I = var2;
      }

      ArrayList var6 = new ArrayList();
      Iterator var7 = gu.A().iterator();

      label139:
      while (true) {
         var10000 = (var7.hasNext() ? 1 : 0);

         while (var10000 != 0) {
            Module var8 = (Module)var7.next();
            if (var1) {
               return k(a(-723, 28868), var6, true);
            }

            label133: {
               label132: {
                  label145: {
                     xj var9 = xj.G();
                     Module var15 = var8;
                     if (!var1) {
                        if (var8.getKeyBind() < 0) {
                           break label145;
                        }

                        var15 = var8;
                     }

                     var10000 = (var15.isEnabled() ? 1 : 0);
                     if (var1) {
                        break label133;
                     }

                     if (var10000 != 0) {
                        break label132;
                     }

                     xj var17 = var9;
                     if (!var1) {
                        if (var9 == null) {
                           break label145;
                        }

                        var17 = var9;
                     }

                     var10000 = (var17.N.b(a(-726, 13519)) ? 1 : 0);
                     if (var1) {
                        break label133;
                     }

                     if (var10000 != 0) {
                        break label132;
                     }
                  }

                  var10000 = (byte)0;
                  break label133;
               }

               var10000 = (byte)1;
            }

            byte var10;
            label146: {
               var10 = var10000;
               var10000 = (var0 ? 1 : 0);
               if (!var1) {
                  if ((var0 ? 1 : 0) == 0) {
                     var19 = H(k.getOrDefault(var8, 0.0F), (boolean)(var10 != 0), var4);
                     break label146;
                  }

                  var10000 = var10;
               }

               if (!var1) {
                  var10000 = (byte)(var10000 != 0 ? 1 : 0);
               }

               var19 = var10000;
            }

            float var11;
            var11 = var19;
            float var25;
            var10000 = (var25 = var11 - 0.05F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
            label106:
            if (!var1) {
               if (var10000 < 0) {
                  var10000 = var10;
                  if (var1) {
                     break label106;
                  }

                  if (var10 == 0) {
                     var10000 = (var0 ? 1 : 0);
                     if (var1) {
                        continue;
                     }

                     if ((var0 ? 1 : 0) != 0) {
                        continue label139;
                     }

                     k.remove(var8);
                     if (!var1) {
                        continue label139;
                     }
                  }
               }

               var10000 = (var0 ? 1 : 0);
            }

            if (!var1) {
               if (var10000 == 0) {
                  k.put(var8, var11);
               }

               float var26;
               var10000 = (var26 = var11 - 0.05F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
            }

            if (var10000 <= 0) {
               continue label139;
            }

            String var12;
            label92: {
               var12 = var8.getDisplayName();
               Module var21 = var8;
               if (!var1) {
                  if (var8.getKeyBind() < 0) {
                     var22 = a(-722, 1015);
                     break label92;
                  }

                  var21 = var8;
               }

               var22 = q_.R(var21.getKeyBind()).toUpperCase(Locale.ROOT);
            }

            String var13 = var22;
            var6.add(new p3.s(var12, var13, null, Q(b(var12), b(var13)), var11));
            if (!var1) {
               continue label139;
            }
            break;
         }

         label148: {
            byte var23 = (byte)(var0 ? 1 : 0);
            if (!var1) {
               if ((var0 ? 1 : 0) == 0) {
                  break;
               }

               var24 = var6;
               if (var1) {
                  break label148;
               }

               var23 = (byte)(var6.isEmpty() ? 1 : 0);
            }

            if (var23 == 0) {
               break;
            }

            var6.add(new p3.s(a(-724, -32248), "R", null, Q(b(a(-729, -24327)), b("R")), 1.0F));
            var24 = var6;
         }

         var24.add(new p3.s(a(-730, 4039), "V", null, Q(b(a(-709, 7170)), b("V")), 1.0F));
         break;
      }

      return k(a(-723, 28868), var6, true);
   }

   public static p3.a w(boolean var0) {
      boolean var10000 = mz.Y;
      String var2 = gu.Q();
      boolean var1 = var10000;
      List var3 = gu.h();
      ArrayList var4 = new ArrayList();

      for (String[] var6 : var3) {
         var4.add(new p3.s(var6[0], var6[1], null, Q(b(var6[0]), b(var6[1])), 1.0F));
         if (var1) {
            break;
         }
      }

      p3.a var7 = k(var2, var4, true);
      return new p3.a(var7.title(), var7.rows(), var7.width(), var7.height(), true, a(-735, 21679));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static p3.a g(boolean var0) {
      java.util.ArrayList var24 = null;
      z();
      boolean var10000 = mz.Y;
      long var2 = System.nanoTime();
      double var4 = P(w, var2);
      boolean var1 = var10000;
      if (!var0) {
         w = var2;
      }

      Object var21 = null;
      ArrayList var7;
      label145: {
         label144: {
            Iterator var9;
            label150: {
               HashSet var8;
               label142: {
                  Minecraft var6 = Minecraft.getInstance();
                  var7 = new ArrayList();
                  var8 = new HashSet();
                  if (!var1) {
                     if (var6.player == null) {
                        break label142;
                     }

                     var9 = var6.player.getActiveEffects().iterator();
                  }

                  for (MobEffectInstance var29 : var6.player.getActiveEffects()) {
                     if (var1) {
                        break label150;
                     }

                     MobEffectInstance var10 = var29;
                     Identifier var11 = BuiltInRegistries.MOB_EFFECT.getKey((MobEffect)var10.getEffect().value());
                     float var22;
                     if (!var1) {
                        var8.add(var11);
                        var22 = var0 ? 1.0F : H(h.getOrDefault(var11, 0.0F), true, var4);
                     } else {
                        var22 = H((Float)var8, true, var4);
                     }

                     float var12 = var22;
                     if (!var0) {
                        h.put(var11, var12);
                     }

                     String var13 = ((MobEffect)var10.getEffect().value()).getDisplayName().getString()
                        + (!var1 ? (var10.getAmplifier() > 0 ? " " + (var10.getAmplifier() + 1) : "") : " " + (var10.getAmplifier() + 1));
                     String var14 = t(var10.getDuration(), var10.isInfiniteDuration());
                     Identifier var15 = Identifier.fromNamespaceAndPath(var11.getNamespace(), "mob_effect/" + var11.getPath());
                     p3.s var16 = new p3.s(var13, var14, var15, E(b(var13), b(var14), b(">")), var12);
                     if (!var1) {
                        var7.add(var16);
                        if (!var0) {
                           z.put(var11, var16);
                        }
                     }

                     if (var1) {
                        break;
                     }
                  }
               }

               var10000 = var0;
               if (!var1) {
                  label127:
                  if (!var0) {
                     var9 = h.entrySet().iterator();

                     while (var9.hasNext()) {
                        Entry var17 = (Entry)var9.next();
                        var21 = var8;
                        if (var1) {
                           break label150;
                        }

                        if (!var1) {
                           if (var8.contains(var17.getKey())) {
                              continue;
                           }

                           var21 = var17.getValue();
                        }

                        float var19 = H((Float)var21, false, var4);
                        if (!var1) {
                           if (var19 <= 0.05F) {
                              var9.remove();
                              z.remove(var17.getKey());
                              if (!var1) {
                                 continue;
                              }

                              var17.setValue(var19);
                           } else {
                              var17.setValue(var19);
                           }
                        }

                        p3.s var20 = z.get(var17.getKey());
                        if (var20 != null) {
                           var7.add(new p3.s(var20.label(), var20.value(), var20.icon(), var20.width(), var19));
                        }

                        if (var1) {
                           var10000 = var0;
                           break label127;
                        }
                     }

                     var10000 = var0;
                  } else {
                     var10000 = var0;
                  }
               }

               if (!var1) {
                  if (!var10000) {
                     var24 = var7;
                     break label145;
                  }

                  var24 = var7;
                  if (var1) {
                     break label145;
                  }

                  var10000 = var7.isEmpty();
               }

               if (!var10000) {
                  break label144;
               }

               var9 = List.of(new String[]{a(-734, -15719), a(-727, 6168), a(-721, 4540)}, new String[]{a(-725, -8496), a(-732, 3419), a(-711, 28307)})
                  .iterator();
               if (!var9.hasNext()) {
                  break label144;
               }

               var21 = var9.next();
            }

            while (true) {
               String[] var18 = (String[])var21;
               if (var1) {
                  return k(a(-710, 20450), var7, false);
               }

               var7.add(new p3.s(var18[0], var18[1], Identifier.withDefaultNamespace("mob_effect/" + var18[2]), E(b(var18[0]), b(var18[1]), b(">")), 1.0F));
               if (var1 || !var9.hasNext()) {
                  break;
               }

               var21 = var9.next();
            }
         }

         var24 = var7;
      }

      var24.sort(Comparator.comparingInt(p3.s::width).reversed());
      return k(a(-710, 20450), var7, false);
   }

   public static void a(GuiGraphicsExtractor var0, String var1, double var2, double var4, int var6) {
      w(var0, var1, var2, var4, 13.0, var6);
   }

   public static void w(GuiGraphicsExtractor var0, String var1, double var2, double var4, double var6, int var8) {
      ai.V(var0, var1, var2, var4, var6, var8);
   }

   public static void G(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, int var5) {
      Identifier var6 = Identifier.fromNamespaceAndPath(a(-736, 20655), "textures/gui/larp/" + var1 + ".png");
      var0.blit(RenderPipelines.GUI_TEXTURED, var6, var2, var3, 0.0F, 0.0F, var4, var4, 16, 16, 16, 16, g5.q(var5));
   }

   public static void A(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, int var5) {
      boolean var6 = mz.Y;
      GuiGraphicsExtractor var10000 = var0;
      if (!var6) {
         if (ai.c(var0, var1, var2, var3, var4, var5)) {
            return;
         }

         var10000 = var0;
      }

      p9.u(var10000, p9.K(var1), var2, var3, var4, var5);
   }

   private static int w(p3.a var0) {
      boolean var1 = mz.Y;
      byte var10000 = (byte)(var0.keys() ? 1 : 0);
      if (!var1) {
         var10000 = (byte)(var10000 != 0 ? 22 : 23);
      }

      return var10000;
   }

   public static List<ry.h> l(p3.a var0, int var1, int var2, boolean var3) {
      byte var10000 = (byte)(mz.Y ? 1 : 0);
      ArrayList var5 = new ArrayList();
      var5.add(new ry.h(var1, var2, var0.width(), var0.height()));
      boolean var4 = (boolean)(var10000 != 0);
      double var6 = var2 + 39;

      for (p3.s var9 : var0.rows()) {
         var10000 = (byte)(var0.keys() ? 1 : 0);
         if (!var4) {
            var10000 = (byte)(var10000 != 0 ? 22 : 23);
         }

         byte var10 = var10000;
         var5.add(new ry.h(var1, (int)Math.floor(var6), var0.width(), (int)Math.ceil(var10 * var9.alpha())));
         var6 += var10 * var9.alpha();
         if (var4) {
            break;
         }
      }

      return var5;
   }

   public static void t(GuiGraphicsExtractor var0, p3.a var1, int var2, int var3, boolean var4) {
      boolean var5;
      int var6;
      String var30;
      int var10003;
      int var10004;
      String var10005;
      label121: {
         var5 = mz.Y;
         var6 = var1.icon() != null ? 1 : 0;
         var10003 = var1.width();
         var10004 = var1.height();
         var10005 = var1.title();
         int var10006 = var6;
         if (!var5) {
            if (var6 != 0) {
               var30 = var1.icon();
               break label121;
            }

            var10006 = (var1.keys() ? 1 : 0);
         }

         var30 = var10006 != 0 ? a(-731, -12650) : a(-728, 10446);
      }

      p6.N(var0, var2, var3, var10003, var10004, var10005, var30, true);
      List var7 = l(var1, var2, var3, var4);
      int var8 = 0;

      while (var8 < var1.rows().size()) {
         p3.s var9 = var1.rows().get(var8);
         ry.h var10 = (ry.h)var7.get(var8 + 1);
         int var11 = var10.y();
         int var12 = var10.height();
         double var13 = var9.alpha();
         var0.enableScissor(var2, var11, var2 + var1.width(), var11 + var12);

         try {
            double var15;
            int var17;
            int var10000;
            var15 = ai.I(var11, w(var1), 13.0) - (w(var1) - var12) / 2.0;
            var17 = var2 + 12;
            var10000 = (var1.keys() ? 1 : 0);
            label108:
            if (!var5) {
               if (var10000 == 0) {
                  var10000 = var6;
                  if (var5) {
                     break label108;
                  }

                  if (var6 == 0) {
                     var0.blitSprite(RenderPipelines.GUI_TEXTURED, var9.icon(), var17, var11 + (var12 - 15) / 2, 15, 15, gb.b(-1, var13));
                     var17 += 22;
                  }
               }

               var10000 = b(var9.value());
            }

            int var20;
            int var21;
            label101: {
               int var18 = var10000;
               int var19 = var18 + 12;
               var20 = var2 + var1.width() - 12 - var18;
               var21 = -1250068;
               var10000 = (var1.keys() ? 1 : 0);
               if (!var5) {
                  if (var10000 == 0) {
                     break label101;
                  }

                  var10000 = var6;
               }

               if (var10000 == 0) {
                  com.larpclient.module.m var22 = gu.A();
                  byte var23 = var22.E().stream().anyMatch(var1x -> {
                     boolean var2x = mz.Y;
                     Module var10000x = var1x;
                     if (!var2x) {
                        if (!var1x.isEnabled()) {
                           return false;
                        }

                        var10000x = var1x;
                     }

                     boolean var3x = var10000x.getDisplayName().equals(var9.label());
                     return var2x ? var3x : var3x;
                  });
                  byte var29 = var23;
                  if (!var5) {
                     var29 = (byte)(var23 != 0 ? mk.W : -1494422292);
                  }

                  var21 = var29;
                  qo.g(var0, var20 - 6, var11 + (var12 - 17) / 2, var19, 17.0F, 4.0F, gb.b(-1275068416, var13));
               }
            }

            String var27 = a(var9.label(), var20 - var17 - 14, 13.0);
            a(var0, var27, var17, var15, gb.b(var21, var13));
            a(var0, var9.value(), var20, var15, gb.b(-4671294, var13));
         } finally {
            var0.disableScissor();
         }

         var8++;
         if (var5) {
            break;
         }
      }
   }

   public static float[][] b(float var0, float var1, float var2, float var3, float var4) {
      boolean var10000 = mz.Y;
      var4 = Math.max(0.0F, Math.min(var4, Math.min(var2, var3) / 2.0F));
      ArrayList var6 = new ArrayList();
      var6.add(new float[]{var0, var1 + var3 / 2.0F});
      float[][] var7 = new float[][]{
         {var0 + var4, var1 + var4, (float) Math.PI},
         {var0 + var2 - var4, var1 + var4, (float) (Math.PI * 3.0 / 2.0)},
         {var0 + var2 - var4, var1 + var3 - var4, 0.0F},
         {var0 + var4, var1 + var3 - var4, (float) (Math.PI / 2)}
      };
      int var8 = Math.max(2, (int)Math.ceil(var4 / 1.5F));
      boolean var5 = var10000;
      float[][] var9 = var7;
      int var10 = var9.length;
      int var11 = 0;

      while (true) {
         if (var11 < var10) {
            float[] var12 = var9[var11];
            if (var5) {
               break;
            }

            int var13 = 0;

            while (var13 <= var8) {
               double var14 = var12[2] + (Math.PI / 2) * var13 / var8;
               if (var5) {
                  return var6.toArray(new float[0][]);
               }

               var6.add(new float[]{(float)(var12[0] + Math.cos(var14) * var4), (float)(var12[1] + Math.sin(var14) * var4)});
               var13++;
               if (var5) {
                  break;
               }
            }

            var11++;
            if (!var5) {
               continue;
            }
         }

         var6.add(new float[]{var0, var1 + var3 / 2.0F});
         break;
      }

      return var6.toArray(new float[0][]);
   }

   public static float S(float[][] var0) {
      float var2 = 0.0F;
      boolean var1 = mz.Y;
      int var3 = 1;

      float var10000;
      while (true) {
         if (var3 < var0.length) {
            var10000 = var2;
            if (var1) {
               break;
            }

            var2 += (float)Math.hypot(var0[var3][0] - var0[var3 - 1][0], var0[var3][1] - var0[var3 - 1][1]);
            var3++;
            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   private static void B(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, double var5, int var7) {
      int var10000 = (mz.Y ? 1 : 0);
      float var9 = 0.8F;
      bo.M(var0, var1, var2, var3, var4, 12.0F, 486539263);
      boolean var8 = (boolean)(var10000 != 0);
      double var27;
      var10000 = (var27 = var5 - 0.001) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1);
      if (!var8) {
         if (var10000 <= 0) {
            return;
         }

         var10000 = var1;
      }

      float[][] var10;
      float var12;
      float var13;
      label45: {
         var10 = b(var10000 + var9, var2 + var9, var3 - var9 * 2.0F, var4 - var9 * 2.0F, 12.0F - var9);
         float var11 = S(var10);
         var12 = var11 * (float)Math.min(1.0, var5);
         var13 = 0.0F;
         var10000 = var7;
         if (!var8) {
            if (var7 == -41892) {
               var10000 = var7;
               break label45;
            }

            var10000 = var7;
         }

         var10000 = gb.o(var10000, mk.x | 0xFF000000, 0.6);
      }

      int var14 = var10000;
      int var15 = 1;

      while (var15 < var10.length && var13 < var12) {
         label35: {
            float[] var16 = var10[var15 - 1];
            float[] var17 = var10[var15];
            float var18 = (float)Math.hypot(var17[0] - var16[0], var17[1] - var16[1]);
            float var26 = var18;
            if (!var8) {
               if (var18 <= 0.0F) {
                  break label35;
               }

               var26 = Math.min(1.0F, (var12 - var13) / var18);
            }

            float var19 = var26;
            float var20 = var16[0] + (var17[0] - var16[0]) * var19;
            float var21 = var16[1] + (var17[1] - var16[1]) * var19;
            int var22 = gb.o(var14, var7, Math.min(1.0F, (var13 + var18 * var19 / 2.0F) / Math.max(1.0F, var12)));
            qo.c(var0, var16[0], var16[1], var20, var21, 1.6F, var22);
            var13 += var18 * var19;
         }

         var15++;
         if (var8) {
            break;
         }
      }
   }

   public static int E(String var0, String var1, String var2, String var3, String var4) {
      int var5 = b(var0) + 28 + 24;
      int var6 = b(var1) + b(var2) + 14 + 24;
      int var7 = b(var3, 11.0) + b(var4, 11.0) + 14 + 24;
      return Math.clamp(Math.max(var5, Math.max(var6, var7)), 196, 300);
   }

   public static void g(
      GuiGraphicsExtractor var0,
      int var1,
      int var2,
      int var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      String var9,
      double var10,
      boolean var12
   ) {
      boolean var13;
      int var14;
      int var15;
      int var23;
      label70: {
         p6.N(var0, var1, var2, var3, 80, var4, var5, true);
         var14 = var1 + 12;
         var15 = var1 + var3 - 12;
         var13 = mz.Y;
         var23 = (var12 ? 1 : 0);
         if (!var13) {
            if ((var12 ? 1 : 0) != 0) {
               var23 = -41892;
               break label70;
            }

            var23 = mk.W;
         }

         var23 |= -16777216;
      }

      int var16;
      double var17;
      label64: {
         var16 = var23;
         var17 = ai.I(var2 + 37, 18.0, 13.0);
         String var24 = var7;
         if (!var13) {
            if (var7.isEmpty()) {
               var23 = 0;
               break label64;
            }

            var24 = var7;
         }

         var23 = b(var24);
      }

      int var19 = var23;
      String var10001 = a(var6, var15 - var14 - var19 - 10, 13.0);
      double var10002 = var14;
      byte var10005 = (byte)(var12 ? 1 : 0);
      if (!var13) {
         var10005 = (byte)((var12 ? 1 : 0) != 0 ? -30070 : -1250068);
      }

      w(var0, var10001, var10002, var17, 13.0, var10005);
      if (!var13) {
         if (!var7.isEmpty()) {
            w(var0, var7, var15 - var19, var17, 13.0, var16);
         }

         B(var0, var1, var2, var3, 80, var10, var16);
      }

      double var20;
      label55: {
         var20 = ai.F(var2 + 57, 14.0, 11.0);
         String var26 = var9;
         if (!var13) {
            if (var9.isEmpty()) {
               var23 = 0;
               break label55;
            }

            var26 = var9;
         }

         var23 = b(var26, 11.0);
      }

      int var22 = var23;
      GuiGraphicsExtractor var28 = var0;
      int var30 = var15 - var14;
      int var10003 = var22;
      if (!var13) {
         var30 -= var22;
         var10003 = var9.isEmpty() ? 0 : 10;
      }

      var10001 = a(var8, var30 - var10003, 11.0);
      var10002 = var14;
      if (!var13) {
         w(var0, var10001, var10002, var20, 11.0, -4671294);
         if (var9.isEmpty()) {
            return;
         }

         var28 = var0;
         var10001 = var9;
         var10002 = var15 - var22;
      }

      w(var28, var10001, var10002, var20, 11.0, -7697770);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record a(String title, List<p3.s> rows, int width, int height, boolean keys, String icon) {
      public a(String var1, List<p3.s> var2, int var3, int var4, boolean var5) {
         this(var1, var2, var3, var4, var5, null);
      }
   }

   public record s(String label, String value, Identifier icon, int width, float alpha) {
   }
}
