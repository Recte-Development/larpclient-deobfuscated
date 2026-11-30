package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.ot;
import com.larpclient.module.xj;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class ho {
   private static Supplier<h> j;
   private static Map<ho.g, List<ry.h>> R;
   private static Object H;
   private static Object F;
   private static int E;
   private static int N;
   private static long Z;
   private static List<ho.e> O;
   private static long C;
   public static final int W = 8;
   public static final int r = 220;
   private static ho.g b;
   private static boolean D;
   private static final int Q = 21;
   private static final int P = 17;
   private static final int V = 224;
   private static final int o = 52;
   private static final int T = 36;
   private static final int X = 12;
   private static final int u = 79;
   private static  List<ho.m> G;
   public static  List<ho.g> S;
   private static  m1.o m;
   private static  EquipmentSlot[] a;
   private static  Set<String> g;
   private static  List<ho.g> B;
   private static  Set<String> c;
   private static  String[] d;
   private static  String[] e;

   public static void Q(Supplier<h> var0) {
      j = Objects.requireNonNull(var0);
   }

   private static h Q() {
      boolean var0 = mz.Y;
      Object var10000 = j;
      if (!var0) {
         if (j == null) {
            return null;
         }

         var10000 = j.get();
      }

      return (h)var10000;
   }

   public static void J(List<ho.e> var0) {
      O = List.copyOf(var0);
      C = m1.z;
   }

   public static void U(boolean var0) {
      D = var0;
   }

   public static boolean t() {
      boolean var10000 = mz.Y;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      Minecraft var2 = var1;
      if (!var0) {
         if (var1.player == null) {
            return false;
         }

         var2 = var1;
      }

      if (!var0) {
         if (var2.level == null) {
            return false;
         }

         var2 = var1;
      }

      if (!var0) {
         if (!var2.isWindowActive()) {
            return false;
         }

         var2 = var1;
      }

      if (!var0) {
         if (var2.gui.screen() == null) {
            return false;
         }

         var2 = var1;
      }

      return var2.gui.screen().getClass() == ChatScreen.class;
   }

   public static void J() {
      hq.g();
   }

   public static void c() {
      O = List.of();
      R.clear();
      H = null;
      F = null;
      p3.F();
      gm.H();
   }

   public static void Z(GuiGraphicsExtractor var0) {
      if (H != var0) {
         R.clear();
         H = var0;
         Minecraft var1 = Minecraft.getInstance();
         F = var1.level;
         E = var0.guiWidth();
         N = var0.guiHeight();
         Z = m1.z;
      }
   }

   public static void A(ho.g var0, ry.h var1) {
      boolean var2 = mz.Y;
      Object var10000 = var1;
      if (!var2) {
         if (var1.width() <= 0) {
            return;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (((ry.h)var10000).height() <= 0) {
            return;
         }

         var10000 = R.computeIfAbsent(var0, var0x -> new ArrayList<>());
      }

      ((List)var10000).add(var1);
   }

   public static String M(String var0) {
      boolean var1 = mz.Y;
      String var10000 = a(-11732, -25800);
      if (!var1) {
         var10000 = var10000.equals(var0) ? a(-11722, -15341) : null;
      }

      return var10000;
   }

   public static boolean W(ho.g var0) {
      boolean var10000 = mz.Y;
      String var2 = M(var0.k);
      boolean var1 = var10000;
      String var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.equals(var0.d());
      return var1 ? var10000 : var10000;
   }

   public static void E(ho.g var0) {
      b = var0;
   }

   public static ho.g B() {
      return b;
   }

   public static boolean n(ho.g var0, int var1, int var2) {
      boolean var10000 = mz.Y;
      String var4 = M(var0.k);
      boolean var3 = var10000;
      if (var4 != null) {
         if (var3) {
            return D;
         }

         if (D) {
            ry.h var5 = g(var4).k(var1, var2);
            ry.h var6 = var0.C(var1, var2);
            return k(var5, var6.x() + var6.width() / 2.0, var6.y() + var6.height() / 2.0);
         }
      }

      return false;
   }

   public static boolean k(ry.h var0, double var1, double var3) {
      boolean var5 = mz.Y;
      double var10000 = var1;
      if (!var5) {
         if (!(var1 >= var0.x() - 8)) {
            return false;
         }

         var10000 = var1;
      }

      int var10001 = var0.x();
      int var10002 = var0.width();
      if (!var5) {
         if (!(var10000 <= var10001 + var10002 + 8)) {
            return false;
         }

         var10000 = var3;
         var10001 = var0.y();
         var10002 = 8;
      }

      double var7 = var10001 - var10002;
      if (!var5) {
         if (!(var10000 >= var7)) {
            return false;
         }

         var10000 = var3;
         var7 = var0.y() + var0.height() + 8;
      }

      double var8;
      int var6 = (var8 = var10000 - var7) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
      return (boolean)(var5 ? (var6 != 0) : var6 <= 0);
   }

   private static boolean b(ho.g var0, boolean var1, boolean var2, ho.g var3) {
      boolean var10000 = mz.Y;
      boolean var5 = m(var0);
      boolean var4 = var10000;
      var10000 = var1;
      if (!var4) {
         if (!var1) {
            return var5;
         }

         var10000 = var5;
      }

      return ry.F(var10000, var2, var3 == var0);
   }

   public static List<ho.e> I() {
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = com.larpclient.DecompiledValues.bool(var10000);
      if (F == var1.level && Z == m1.z && var1.player != null) {
         label32: {
            var10000 = E;
            Minecraft var10001 = var1;
            if (!var0) {
               if (E != var1.getWindow().getGuiScaledWidth()) {
                  return List.of();
               }

               var10000 = N;
               if (var0) {
                  break label32;
               }

               var10001 = var1;
            }

            if (var10000 != var10001.getWindow().getGuiScaledHeight()) {
               return List.of();
            }

            var10000 = (com.larpclient.DecompiledValues.integer(var1.gameRenderer.gameRenderState().guiRenderState.isHudHidden));
         }

         if (var10000 == 0) {
            ArrayList var2 = new ArrayList();
            R.forEach((var1x, var2x) -> {
               boolean var3x = mz.Y;
               if (m(var1x)) {
                  for (ry.h var5 : var2x) {
                     var2.add(new ho.e(var1x, var5));
                     if (var3x) {
                        break;
                     }
                  }
               }
            });
            return List.copyOf(var2);
         }
      }

      return List.of();
   }

   public static Optional<ry.h> g(List<ho.e> var0, ho.g var1) {
      return var0.stream()
         .filter(var1x -> var1x.element() == var1)
         .map(ho.e::bounds)
         .reduce(
            (var0x, var1x) -> new ry.h(
               Math.min(var0x.x(), var1x.x()),
               Math.min(var0x.y(), var1x.y()),
               Math.max(var0x.x() + var0x.width(), var1x.x() + var1x.width()) - Math.min(var0x.x(), var1x.x()),
               Math.max(var0x.y() + var0x.height(), var1x.y() + var1x.height()) - Math.min(var0x.y(), var1x.y())
            )
         );
   }

   public static List<com.larpclient.module.p<?>> u(ho.g var0) {
      return gu.C(var0.k);
   }

   public static boolean z(List<ItemStack> var0) {
      return var0.stream().anyMatch(var0x -> {
         boolean var1 = mz.Y;
         boolean var10000 = var0x.isEmpty();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
   }

   private static boolean t(xj var0, Player var1) {
      boolean var2 = mz.Y;
      Object var10000 = var0;
      if (!var2) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0.n.getValue();
      }

      if ((Boolean)var10000) {
         Player var3 = var1;
         if (!var2) {
            if (var1 == null) {
               return false;
            }

            var3 = var1;
         }

         if (!var2) {
            if (!var3.isAlive()) {
               return false;
            }

            var3 = var1;
         }

         double var5;
         int var4 = (var5 = var3.getHealth() + Math.max(0.0F, var1.getAbsorptionAmount()) - var0.l.getValue() * 2.0) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
         if (var2) {
            return com.larpclient.DecompiledValues.bool(var4);
         }

         if (var4 <= 0) {
            return true;
         }
      }

      return false;
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String s(ho.g var0) {
      int var7 = 0;
      boolean var1 = mz.Y;
      ho.g var10000 = var0;
      if (!var1) {
         if (var0.A()) {
            return a(-11731, 8690);
         }

         var10000 = var0;
      }

      if (!m(var10000)) {
         return a(-11719, 5471);
      }

      Minecraft var2 = Minecraft.getInstance();
      if (var2.player == null) {
         return a(-11664, -1278);
      }

      String var4 = var0.k;
      byte var5 = -1;
      var7 = var4.hashCode();
      label111:
      if (!var1) {
         switch (var7) {
            case -880905839:
               var7 = (byte)(var4.equals(a(-11676, 31672)) ? 1 : 0);
               if (var1) {
                  break label111;
               }

               if (var7 == 0) {
                  break;
               }

               var5 = 0;
               if (!var1) {
                  break;
               }
            case -1833928446:
               var7 = (byte)(var4.equals(a(-11680, -7008)) ? 1 : 0);
               if (var1) {
                  break label111;
               }

               if (var7 == 0) {
                  break;
               }

               var5 = 1;
               if (!var1) {
                  break;
               }
            case 1227433863:
               var7 = (byte)(var4.equals(a(-11652, -31365)) ? 1 : 0);
               if (var1) {
                  break label111;
               }

               if (var7 == 0) {
                  break;
               }

               var5 = 2;
               if (!var1) {
                  break;
               }
            case 93086015:
               var7 = (byte)(var4.equals(a(-11670, 12101)) ? 1 : 0);
               if (var1) {
                  break label111;
               }

               if (var7 != 0) {
                  var5 = 3;
               }
         }

         var7 = var5;
      }

      boolean var3 = switch (var7) {
         case 0 -> r2.Q() == null ? hq.u() : true;
         case 1 -> var2.player.getActiveEffects().isEmpty();
         case 2 -> gu.A().E().stream().anyMatch(var0x -> var0x.isOperational());
         case 3 -> {
            xj var6 = xj.G();
            if (var6 == null) {
               yield false;
            }

            yield t(var6, var2.player);
         }
         default -> true;
      };
      return var3 ? a(-11758, 4560) : a(-11661, 4928);
   }

   public static List<ho.m> s() {
      return G;
   }

   public static ho.m X(String var0) {
      return G.stream().filter(var1 -> var1.F.equals(var0)).findFirst().orElseThrow();
   }

   private static List<ho.g> q(List<ho.g> var0) {
      ArrayList var1 = new ArrayList(var0);

      for (ho.m var3 : G) {
         var1.add(new ho.g(var3.F, 196, 80, 0.5, 0.1));
      }

      return List.copyOf(var1);
   }

   public static List<ho.g> w() {
      List var0 = ot.g() ? B : S;
      return var0.stream().filter(var0x -> gu.B(var0x.k)).toList();
   }

   public static List<ho.g> D() {
      return w().stream().filter(var0 -> {
         boolean var1 = mz.Y;
         boolean var10000 = c.contains(var0.k);
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      }).toList();
   }

   public static ho.g g(String var0) {
      return S.stream().filter(var1 -> var1.k.equals(var0)).findFirst().orElseThrow();
   }

   public static String I(String var0) {
      int var10000;
      String var2 = var0;
      boolean var1 = mz.Y;
      byte var3 = -1;
      var10000 = var2.hashCode();
      label195:
      if (!var1) {
         switch (var10000) {
            case -213424028:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11722, -15341))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case 109641799:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11724, 13278))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (!var1) {
                  break;
               }
            case 3237038:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11732, -25800))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 2;
               if (!var1) {
                  break;
               }
            case 1227433863:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11652, -31365))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 3;
               if (!var1) {
                  break;
               }
            case -880905839:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11676, 31672))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 4;
               if (!var1) {
                  break;
               }
            case -1833928446:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11680, -7008))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 5;
               if (!var1) {
                  break;
               }
            case 503572695:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11660, -27223))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 6;
               if (!var1) {
                  break;
               }
            case 93086015:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11670, 12101))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 7;
               if (!var1) {
                  break;
               }
            case 1272354024:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11674, 25134))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 8;
               if (!var1) {
                  break;
               }
            case 1397962786:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11663, -5117))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 9;
               if (!var1) {
                  break;
               }
            case 250472040:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11770, -1273))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 10;
               if (!var1) {
                  break;
               }
            case -892495469:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11747, 7423))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 11;
               if (!var1) {
                  break;
               }
            case -2020599460:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11668, 10802))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 12;
               if (!var1) {
                  break;
               }
            case 1123654140:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11755, 15262))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 13;
               if (!var1) {
                  break;
               }
            case 103900799:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11748, 29762))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 14;
               if (!var1) {
                  break;
               }
            case 230944667:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11728, 31800))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 15;
               if (!var1) {
                  break;
               }
            case -1179387371:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11727, 23514))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 16;
               if (!var1) {
                  break;
               }
            case 106669752:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11774, -12880))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 17;
               if (!var1) {
                  break;
               }
            case -1206091904:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11766, -22473))));
               if (var1) {
                  break label195;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 18;
               if (!var1) {
                  break;
               }
            case -1367569419:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(a(-11662, -397))));
               if (var1) {
                  break label195;
               }

               if (var10000 != 0) {
                  var3 = 19;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0 -> a(-11762, -8368);
         case 1 -> a(-11706, -22676);
         case 2 -> a(-11713, -20820);
         case 3 -> a(-11671, -18819);
         case 4 -> a(-11711, -2823);
         case 5 -> a(-11751, 16930);
         case 6 -> a(-11741, 14238);
         case 7 -> a(-11771, -342);
         case 8 -> a(-11666, -20680);
         case 9 -> a(-11677, 23463);
         case 10 -> a(-11739, -13267);
         case 11 -> a(-11756, -27621);
         case 12 -> a(-11775, -32254);
         case 13 -> a(-11743, -29794);
         case 14 -> a(-11730, 8146);
         case 15 -> a(-11726, 26903);
         case 16 -> a(-11669, -12466);
         case 17 -> a(-11750, -4132);
         case 18 -> a(-11768, -2429);
         case 19 -> a(-11654, 32697);
         default -> var0;
      };
   }

   public static boolean m(ho.g var0) {
      boolean var1 = mz.Y;
      ho.g var10000 = var0;
      if (!var1) {
         if (var0.A()) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = gu.z(var10000.k);
      return var1 ? var2 : var2;
   }

   public static void C() {
      Y(var0 -> true);
   }

   public static void Y(Predicate<ho.g> var0) {
      boolean var10000 = mz.Y;
      Iterator var2 = S.iterator();
      boolean var1 = var10000;

      while (var2.hasNext()) {
         ho.g var3 = (ho.g)var2.next();
         if (!var1) {
            if (!var0.test(var3)) {
               continue;
            }

            m1.c.remove(var3.k);
         }

         m1.o var4 = m1.D.get(var3.k);
         if (!var1 && var4 != null) {
            m1.D.put(var3.k, new m1.o(var3.c(), var4.hidden()));
         }

         if (var1) {
            break;
         }
      }
   }

   public static void o(ho.g var0, boolean var1) {
      i(var0, var1, var0x -> gu.A().A(var0x));
   }

   public static void i(ho.g var0, boolean var1, Function<String, Module> var2) {
      boolean var16 = false;

      ho.g var15 = null;
      boolean var3 = mz.Y;
      boolean var10001 = var1;
      if (!var3) {
         var10001 = !var1;
      }

      var0.N(var10001);
      int var10000 = (com.larpclient.DecompiledValues.integer(var1));
      if (!var3) {
         if (!var1) {
            return;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var0.k.equals(a(-11674, 25134))));
      }

      if ((var10000 == 0)) {
         label202: {
            String var14 = var0.k;
            if (!var3) {
               if (var0.k.equals(a(-11663, -5117))) {
                  var16 = a(-11659, 6011);
                  break label202;
               }

               var14 = var0.k;
            }

            label203: {
               String var10002 = a(-11676, 31672);
               if (!var3) {
                  if (var14.equals(var10002)) {
                     var16 = a(-11708, 10957);
                     break label202;
                  }

                  var15 = var0;
                  if (var3) {
                     break label203;
                  }

                  var14 = var0.k;
                  var10002 = a(-11747, 7423);
               }

               if (var14.equals(var10002)) {
                  var16 = a(-11753, 13869);
                  break label202;
               }

               var15 = var0;
            }

            var16 = var15.k;
            if (!var3) {
               var16 = var15.k.equals(a(-11727, 23514)) ? a(-11740, 14735) : a(-11761, -25015);
            }
         }

         Module var4 = (Module)var2.apply(var16);
         if (var4 != null) {
            String var6 = var0.k;
            byte var7 = -1;
            var10000 = var6.hashCode();
            label130:
            if (!var3) {
               switch (var10000) {
                  case -213424028:
                     var10000 = (com.larpclient.DecompiledValues.integer(var6.equals(a(-11722, -15341))));
                     if (var3) {
                        break label130;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var7 = 0;
                     if (!var3) {
                        break;
                     }
                  case 3237038:
                     var10000 = (com.larpclient.DecompiledValues.integer(var6.equals(a(-11732, -25800))));
                     if (var3) {
                        break label130;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var7 = 1;
                     if (!var3) {
                        break;
                     }
                  case 1227433863:
                     var10000 = (com.larpclient.DecompiledValues.integer(var6.equals(a(-11652, -31365))));
                     if (var3) {
                        break label130;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var7 = 2;
                     if (!var3) {
                        break;
                     }
                  case 93086015:
                     var10000 = (com.larpclient.DecompiledValues.integer(var6.equals(a(-11670, 12101))));
                     if (var3) {
                        break label130;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var7 = 3;
                     if (!var3) {
                        break;
                     }
                  case 503572695:
                     var10000 = (com.larpclient.DecompiledValues.integer(var6.equals(a(-11660, -27223))));
                     if (var3) {
                        break label130;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var7 = 4;
                     if (!var3) {
                        break;
                     }
                  case -1833928446:
                     var10000 = (com.larpclient.DecompiledValues.integer(var6.equals(a(-11680, -7008))));
                     if (var3) {
                        break label130;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var7 = 5;
                     if (!var3) {
                        break;
                     }
                  case 109641799:
                     var10000 = (com.larpclient.DecompiledValues.integer(var6.equals(a(-11724, 13278))));
                     if (var3) {
                        break label130;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var7 = 6;
                     if (!var3) {
                        break;
                     }
                  case 250472040:
                     var10000 = (com.larpclient.DecompiledValues.integer(var6.equals(a(-11770, -1273))));
                     if (var3) {
                        break label130;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var7 = 7;
                     if (!var3) {
                        break;
                     }
                  case -2020599460:
                     var10000 = (com.larpclient.DecompiledValues.integer(var6.equals(a(-11668, 10802))));
                     if (var3) {
                        break label130;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var7 = 8;
                     if (!var3) {
                        break;
                     }
                  case 1123654140:
                     var10000 = (com.larpclient.DecompiledValues.integer(var6.equals(a(-11755, 15262))));
                     if (var3) {
                        break label130;
                     }

                     if (var10000 != 0) {
                        var7 = 9;
                     }
               }

               var10000 = var7;
            }
            String var5 = switch (var10000) {
               case 0 -> a(-11723, -28673);
               case 1 -> a(-11764, -17092);
               case 2 -> a(-11776, 924);
               case 3 -> a(-11710, 23949);
               case 4 -> a(-11653, 4943);
               case 5 -> a(-11715, -8456);
               case 6 -> a(-11738, 31789);
               case 7 -> a(-11745, -14220);
               case 8 -> a(-11763, -31938);
               case 9 -> a(-11655, -3589);
               default -> "";
            };

            for (com.larpclient.module.p var10 : var4.getSettings()) {
               if (var3) {
                  return;
               }

               label217: {
                  com.larpclient.module.p var13 = var10;
                  if (!var3) {
                     if (!var10.P().equals(var5)) {
                        break label217;
                     }

                     var13 = var10;
                  }

                  if (!var3) {
                     if (!(var13 instanceof com.larpclient.module.q)) {
                        break label217;
                     }

                     var13 = var10;
                  }

                  com.larpclient.module.q var8 = (com.larpclient.module.q)var13;
                  var8.setValue(true);
               }

               if (var3) {
                  break;
               }
            }

            var4.setEnabled(true);
         }
      }
   }

   public void Y() {
      HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(a(-11678, 1662), a(-11734, -2544)), (var0, var1) -> {
         boolean var10000 = mz.Y;
         Minecraft var3 = Minecraft.getInstance();
         boolean var2 = var10000;
         Minecraft var5 = var3;
         if (!var2) {
            if (var3.player == null) {
               return;
            }

            var5 = var3;
         }

         var10000 = var5.gameRenderer.gameRenderState().guiRenderState.isHudHidden;
         if (!var2) {
            if (var10000) {
               return;
            }

            var10000 = gu.p();
         }

         if (!var2) {
            if (var10000) {
               return;
            }

            var10000 = var3.gui.screen() instanceof pm;
         }

         if (!var10000) {
            GuiGraphicsExtractor var4 = gu.i(var0);
            if (!var2) {
               if (var4 == null) {
                  return;
               }

               Z(var4);
               W(var4, false);
            }
         }
      });
      gw.C(a(-11737, 19285), a(-11667, 12751), S.size());
   }

   public static void O(Minecraft var0) {
      boolean var10000 = mz.Y;
      h var2 = Q();
      boolean var1 = var10000;
      h var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(var0);
   }

   public static void W(GuiGraphicsExtractor var0, boolean var1) {
      P(var0, var1, null, false);
   }

   public static void r(GuiGraphicsExtractor var0, ho.g var1, boolean var2) {
      P(var0, true, var1, var2);
   }

   public static List<ho.e> V() {
      return C == m1.z ? O : List.of();
   }

   public static void t$V() {
      O = List.of();
   }

   public static void n(GuiGraphicsExtractor var0, ho.g var1, boolean var2, boolean var3) {
      boolean var4 = mz.Y;
      if (var3) {
         Z(var0);
         W(var0, false);
         O = I();
         C = m1.z;
         if (!var4) {
            return;
         }
      }

      r(var0, var1, var2);
   }

   private static void P(GuiGraphicsExtractor var0, boolean var1, ho.g var2, boolean var3) {
      label18: {
         boolean var4 = mz.Y;
         h var5 = Q();
         if (!var4) {
            if (var5 == null) {
               break label18;
            }

            var5.render(var0, var1, var2, var3);
         }

         if (!var4) {
            return;
         }
      }

      if (var1) {
         t$V();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record e(ho.g element, ry.h bounds) {
   }

   public static final class g {
      public final String k;
      public int W;
      public int R;
      private double b = 4.0;
      private final m1.z c;
      private static  String[] a;
      private static  String[] d;

      g(String var1, int var2, int var3, double var4, double var6) {
         this.k = var1;
         this.W = var2;
         this.R = var3;
         this.c = new m1.z(var4, var6);
      }

      public double c() {
         int var10000;
         String var2 = this.k;
         byte var3 = -1;
         boolean var1 = mz.Y;
         var10000 = var2.hashCode();
         label91:
         if (!var1) {
            switch (var10000) {
               case -213424028:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("watermark")));
                  if (var1) {
                     break label91;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 0;
                  if (!var1) {
                     break;
                  }
               case 503572695:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("keybinds")));
                  if (var1) {
                     break label91;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 1;
                  if (!var1) {
                     break;
                  }
               case 1227433863:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("modules")));
                  if (var1) {
                     break label91;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 2;
                  if (!var1) {
                     break;
                  }
               case 3237038:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("info")));
                  if (var1) {
                     break label91;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 3;
                  if (!var1) {
                     break;
                  }
               case 103900799:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("miner")));
                  if (var1) {
                     break label91;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 4;
                  if (!var1) {
                     break;
                  }
               case 230944667:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("builder")));
                  if (var1) {
                     break label91;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 5;
                  if (!var1) {
                     break;
                  }
               case 106669752:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("pilot")));
                  if (var1) {
                     break label91;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 6;
                  if (!var1) {
                     break;
                  }
               case -1206091904:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("hunter")));
                  if (var1) {
                     break label91;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 7;
                  if (!var1) {
                     break;
                  }
               case -2020599460:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("inventory")));
                  if (var1) {
                     break label91;
                  }

                  if (var10000 != 0) {
                     var3 = 8;
                  }
            }

            var10000 = var3;
         }
         return switch (var10000) {
            case 0 -> 0.55;
            case 1, 2, 3 -> 0.7;
            case 4, 5, 6, 7 -> 0.8;
            case 8 -> 0.7;
            default -> 1.0;
         };
      }

      public double T() {
         boolean var10000 = mz.Y;
         m1.o var2 = m1.D.get(this.k);
         boolean var1 = var10000;
         m1.o var3 = var2;
         if (!var1) {
            if (var2 == null) {
               return this.c();
            }

            var3 = var2;
         }

         return var3.scale();
      }

      public void R(double var1) {
         this.b = var1;
      }

      public double L() {
         return Math.min(this.b, this.T());
      }

      public void T(int var1, int var2) {
         this.b = Math.max(0.1, Math.min(4.0, Math.min((double)Math.max(1, var1) / this.W, (double)Math.max(1, var2) / this.R)));
      }

      public ry.h k(int var1, int var2) {
         boolean var3 = mz.Y;
         int var10000 = (com.larpclient.DecompiledValues.integer(this.k.equals("crosshair")));
         if (!var3) {
            if (var10000 == 0) {
               return new ry.h(this.Q(var1), this.s(var2), this.v(), this.k.equals("notifications") ? (int)Math.round(30.0 * this.L()) : this.g());
            }

            var10000 = gu.j();
         }

         int var4 = var10000;
         return new ry.h(
            this.Q(var1) + (int)Math.round((this.W / 2.0 - var4) * this.L()),
            this.s(var2) + (int)Math.round((this.R / 2.0 - var4) * this.L()),
            (int)Math.ceil(var4 * 2 * this.L()),
            (int)Math.ceil(var4 * 2 * this.L())
         );
      }

      public ry.h C(int var1, int var2) {
         return new ry.h(this.Q(var1), this.s(var2), this.v(), this.g());
      }

      public void O() {
         m1.c.remove(this.k);
         m1.D.put(this.k, new m1.o(this.c(), this.A()));
      }

      public void D() {
         m1.c.remove(this.k);
         m1.D.remove(this.k);
      }

      public void Z() {
         m1.c.put(this.k, new m1.z(0.5, 0.5));
      }

      public boolean A() {
         return m1.D.getOrDefault(this.k, ho.m).hidden();
      }

      public int v() {
         return (int)Math.round(this.W * this.L());
      }

      public int g() {
         return (int)Math.round(this.R * this.L());
      }

      public void N(boolean var1) {
         m1.D.put(this.k, new m1.o(this.T(), var1, this.d()));
      }

      public void d(double var1) {
         m1.D.put(this.k, new m1.o(var1, this.A(), this.d()));
      }

      public String d() {
         boolean var10000 = mz.Y;
         m1.o var2 = m1.D.get(this.k);
         boolean var1 = var10000;
         m1.o var3 = var2;
         if (!var1) {
            if (var2 == null) {
               return null;
            }

            var3 = var2;
         }

         return var3.dock();
      }

      public void H(String var1) {
         m1.D.put(this.k, new m1.o(this.T(), this.A(), var1));
      }

      public void t(GuiGraphicsExtractor var1, int var2, int var3) {
         var1.pose().pushMatrix();
         var1.pose().translate(var2, var3).scale((float)this.L()).translate(-var2, -var3);
      }

      public void j(GuiGraphicsExtractor var1) {
         var1.pose().popMatrix();
      }

      public int Q(int var1) {
      java.util.Map<java.lang.String,com.larpclient.m1.z> var3 = null;
         boolean var2 = mz.Y;
         Object var10000 = this.k;
         if (!var2) {
            String var10001;
            label17: {
               if (this.k.equals("crosshair")) {
                  var3 = m1.c;
                  var10001 = this.k;
                  if (var2) {
                     break label17;
                  }

                  if (!m1.c.containsKey(this.k)) {
                     return Math.max(0, var1 / 2 - this.v() / 2);
                  }
               }

               var3 = m1.c;
               var10001 = this.k;
            }

            var10000 = var3.getOrDefault(var10001, this.c);
         }

         return (int)Math.round(((m1.z)var10000).x() * Math.max(0, var1 - this.v()));
      }

      public int s(int var1) {
         boolean var2 = mz.Y;
         Object var10000 = this;
         if (!var2) {
            if (this.k.equals("crosshair")) {
               if (var2) {
                  return (int)Math.round(((m1.z)m1.c).y() * Math.max(0, var1 - this.g()));
               }

               if (!m1.c.containsKey(this.k)) {
                  return Math.max(0, var1 / 2 - this.g() / 2);
               }
            }

            var10000 = m1.c.getOrDefault(this.k, this.c);
         }

         return (int)Math.round(((m1.z)var10000).y() * Math.max(0, var1 - this.g()));
      }

      public void S(int var1, int var2, int var3, int var4) {
         m1.c.put(this.k, new m1.z((double)var1 / Math.max(1, var3 - this.v()), (double)var2 / Math.max(1, var4 - this.g())));
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   public static final class m {
      public final String F;
      public final String u;
      final Supplier<? extends hu> v;
      final hu.g e;
      final sk z = new sk(0.0);
      boolean q;
      public hu.g Z;
      public double b;

      m(String var1, String var2, Supplier<? extends hu> var3, hu.g var4) {
         this.F = var1;
         this.u = var2;
         this.v = var3;
         this.e = var4;
      }

      hu.g q() {
         boolean var10000 = mz.Y;
         hu var2 = this.v.get();
         boolean var1 = var10000;
         hu var3 = var2;
         if (!var1) {
            if (var2 == null) {
               return null;
            }

            var3 = var2;
         }

         return var3.hudCard();
      }

      public void R(boolean var1) {
      double var8 = 0;

         boolean var10000 = mz.Y;
         hu.g var3 = this.q();
         boolean var2 = var10000;
         hu.g var10001 = var3;
         if (!var2) {
            var10001 = var3 != null ? var3 : (var1 ? this.e : null);
         }

         label63: {
            this.Z = var10001;
            ho.m var7 = this;
            if (!var2) {
               if (this.Z == null) {
                  var8 = 0.0;
                  break label63;
               }

               var7 = this;
            }

            var8 = var7.Z.progress();
         }

         label57: {
            this.b = var8;
            if (var3 != null) {
               var10000 = var1;
               if (var2) {
                  break label57;
               }

               if (!var1) {
                  ho.m var5 = this;
                  if (!var2) {
                     if (!this.q) {
                        this.z.r(Math.max(0.0, this.b));
                     }

                     var5 = this;
                  }

                  var5.b = this.z.L(Math.max(0.0, this.b), 450);
               }
            }

            var10000 = var1;
         }

         if (!var10000) {
            this.q = var3 != null;
         }

         ho.m var6 = this;
         if (!var2) {
            if (this.Z == null) {
               return;
            }

            var6 = this;
         }

         ho.g(var6.F).W = p3.E(this.u, this.Z.headline(), this.Z.value(), this.Z.action(), this.Z.time());
      }
   }
}
