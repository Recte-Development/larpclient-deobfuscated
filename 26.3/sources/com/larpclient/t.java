package com.larpclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.Identifier;

public class t implements HudElement {
   private static  t w;
   private final List<t.x> l = new ArrayList<>();
   private static final int U = 5;
   private static final int Y = 7;
   private static final int J = 260;
   private static final int z = 10;
   public static final int q = 30;
   private static final int N = 10;
   private static final int y = 52;
   private static final int f = 14;
   private static final int x = 5;
   private static final int L = 16;
   private static final int B = 12;
   private static final int M = 7;
   private static final int n = 20;
   private static final int g = 30;
   private static final int S = 5;
   private static final double e = 12.0;
   private static  double i;
   private static final int b = 330;
   private static final int v = 280;
   private static final int s = 240;
   private static final int o = 8;
   private static final int p = 14;
   private static final int W = -603321844;
   private static final int j = -1;
   private static final int V = -6908266;
   private static final int a = -5592406;
   private static final double D = 0.58;
   public static final String r = "Enabled";
   public static final String Z = "Disabled";
   private static final long h = 2000L;
   private static  String[] c;
   private static  String[] d;

   public static t i() {
      return w;
   }

   public void Y() {
      HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("larp-client", "notificationmanager"), this);
   }

   public void p(String var1, String var2, t.c var3, long var4) {
      boolean var6 = mz.Y;
      sc var7 = sc.K();
      if (!var6) {
         if (var7 != null && var7.A(var1, var2, var3.name(), var4)) {
            return;
         }

         this.H(var1, var2, var3, var4);
      }
   }

   public void H(String var1, String var2, t.c var3, long var4) {
      this.S(new t.x(var1, var2, var3, Math.max(0L, var4)));
   }

   public void i(String var1, String var2, t.c var3) {
      this.p(var1, var2, var3, 4000L);
   }

   public void r(String var1, boolean var2) {
      this.H(var2 ? "Enabled" : "Disabled", var1, t.c.L, 2000L);
   }

   private void S(t.x var1) {
      boolean var10000 = mz.Y;
      this.l.add(var1);
      int var3 = 0;
      boolean var2 = var10000;

      for (int var4 = this.l.size() - 5; var3 < var4; var3++) {
         this.l.get(var3).l();
         if (var2) {
            return;
         }
         break;
      }

      while (this.l.size() > 10) {
         this.l.removeFirst();
         if (var2) {
            return;
         }
      }
   }

   public void V() {
      this.l.clear();
   }

   private static String F() {
      return gu.z() ? "Zoom" : "Kill Aura";
   }

   public void U(String var1) {
      boolean var10000 = mz.Y;
      this.l.removeIf(var1x -> var1x.w.equals(var1));
      boolean var2 = var10000;
      sc var3 = sc.K();
      sc var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.F(var1);
   }

   public void extractRenderState(GuiGraphicsExtractor var1, DeltaTracker var2) {
      int var10000 = (mz.Y ? 1 : 0);
      Minecraft var4 = Minecraft.getInstance();
      var1 = h4.Q(var1, false, true);
      ho.Z(var1);
      boolean var3 = (var10000 != 0);
      Minecraft var21 = var4;
      if (!var3) {
         if (var4.player == null) {
            return;
         }

         var21 = var4;
      }

      if (!var3) {
         if (var21.gameRenderer.gameRenderState().guiRenderState.isHudHidden) {
            return;
         }

         var21 = var4;
      }

      Gui var22 = var21.gui;
      if (!var3) {
         if (var21.gui.screen() instanceof p1) {
            return;
         }

         var22 = var4.gui;
      }

      Screen var6 = var22.screen();
      label113:
      if (!var3) {
         if (var6 instanceof pm var5) {
            if (var3) {
               break label113;
            }

            if (!var5.i()) {
               return;
            }
         }

         r2.H(var1);
      }

      int var18 = var4.getWindow().getGuiScaledWidth();
      int var19 = var4.getWindow().getGuiScaledHeight();
      ho.g var7 = ho.g(a(-16787, 20182));
      var7.W = 260;
      var7.R = 178;
      var7.T(var18, var19);
      Iterator var8 = this.l.iterator();
      int var9 = 0;

      while (true) {
         if (var8.hasNext()) {
            if (var3) {
               break;
            }

            t.x var10 = (t.x)var8.next();
            t.x var23 = var10;
            if (!var3) {
               var10.z.f(1.0, 330, sk.y.j);
               if (var10.Y() > var10.Q) {
                  var10.Z.f(1.0, 280, sk.y.J);
               }

               var23 = var10;
            }

            double var24 = var23.Z.r();
            if (!var3) {
               if (var24 >= 0.95) {
                  var8.remove();
                  if (!var3) {
                     continue;
                  }
               }

               var24 = Math.clamp(1.0 - var10.Z.r(), 0.0, 1.0);
            }

            double var11 = var24;
            var10000 = (var7.A() ? 1 : 0);
            if (!var3) {
               if (var10000 != 0) {
                  continue;
               }

               double var28;
               var10000 = (var28 = var11 - 0.01) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
            }

            if (!var3) {
               if (var10000 <= 0) {
                  continue;
               }

               var10000 = G(var10.w, var10.k);
            }

            int var13 = var10000;
            int var14 = d(var7.Q(var18), var18, var13);
            int var15 = var9 * 37;
            var10000 = (var10.O ? 1 : 0);
            if (!var3) {
               if (!var10.O) {
                  var10.O = true;
                  var10.P.r(var15 - 14);
               }

               var10000 = var7.s(var19) + (int)Math.round(var10.P.f(var15, 240, sk.y.t) - (1.0 - var10.z.r()) * 8.0);
            }

            int var16 = var10000;
            m(var1, var7, var18, var19, var14, var16, var13, var10.w, var10.k, var10.W, var11);
            var9++;
            if (!var3) {
               continue;
            }
         }

         var10000 = var9;
         if (!var3) {
            if (var9 != 0) {
               break;
            }

            var10000 = (var7.A() ? 1 : 0);
         }

         if (!var3) {
            if (var10000 != 0) {
               break;
            }

            var10000 = (ho.t() ? 1 : 0);
         }

         if (!var3) {
            if (var10000 == 0) {
               break;
            }

            var10000 = G("Enabled", F());
         }

         int var20 = var10000;
         m(var1, var7, var18, var19, d(var7.Q(var18), var18, var20), var7.s(var19), var20, "Enabled", F(), t.c.L, 1.0);
         break;
      }
   }

   private static void m(
      GuiGraphicsExtractor var0, ho.g var1, int var2, int var3, int var4, int var5, int var6, String var7, String var8, t.c var9, double var10
   ) {
      var1.t(var0, var1.Q(var2), var1.s(var3));

      try {
         I(var0, var4, var5, var6, var7, var8, var9, var10);
      } finally {
         var1.j(var0);
      }

      ho.A(
         var1,
         new ry.h(
            var1.Q(var2) + (int)Math.floor((var4 - var1.Q(var2)) * var1.L()),
            var1.s(var3) + (int)Math.floor((var5 - var1.s(var3)) * var1.L()),
            (int)Math.ceil(var6 * var1.L()),
            (int)Math.ceil(30.0 * var1.L())
         )
      );
   }

   public boolean n() {
      return this.l.stream().anyMatch(var0 -> {
         boolean var1 = mz.Y;
         long var2;
         int var10000 = (var2 = var0.Y() - (var0.Q + 280L)) == 0L ? 0 : (var2 < 0L ? -1 : 1);
         if (!var1) {
            var10000 = var10000 < 0 ? 1 : 0;
         }

         return (var10000 != 0);
      });
   }

   private static int d(int var0, int var1, int var2) {
      boolean var3 = mz.Y;
      int var10001 = var0 + 130;
      if (!var3) {
         var10001 = var10001 > var1 / 2 ? 260 - var2 : 0;
      }

      return var0 + var10001;
   }

   private static int m(String var0, String var1) {
      boolean var2 = mz.Y;
      String var10000 = var0;
      if (!var2) {
         if (var0.isBlank()) {
            return p3.b(var1, 12.0);
         }

         var10000 = var0;
      }

      int var3 = p3.b(var10000, 12.0);
      int var4 = (var1.isBlank() ? 1 : 0);
      if (!var2) {
         if (var4 != 0) {
            return var3;
         }

         var4 = var3 + 5;
      }

      return var4 + p3.b(var1, 12.0);
   }

   private static int G(String var0, String var1) {
      return Math.min(260, 52 + m(var0, var1) + 14);
   }

   private static t.e S(String var0) {
      boolean var1 = mz.Y;
      String var10000 = "Enabled";
      String var10001 = var0;
      if (!var1) {
         if (var10000.equals(var0)) {
            return ((t.e)null).S;
         }

         var10000 = "Disabled";
         var10001 = var0;
      }

      return var10000.equals(var10001) ? ((t.e)null).a : ((t.e)null).s;
   }

   private static String U(String var0, t.c var1) {
      boolean var2 = mz.Y;
      String var10000 = var0;
      if (!var2) {
         if (S(var0) == ((t.e)null).s) {
            return switch (var1) {
               case L, m -> "bell";
               case w -> "x";
               case O -> "badge-check";
            };
         }

         var10000 = "power";
      }

      return var10000;
   }

   private static int M(String var0, t.c var1) {
      boolean var10000 = mz.Y;
      t.e var3 = S(var0);
      boolean var2 = var10000;
      t.e var4 = var3;
      if (!var2) {
         if (var3 == ((t.e)null).s) {
            return switch (var1) {
               case L, O -> mk.W;
               case m -> -996986;
               case w -> -6908266;
            };
         }

         var4 = var3;
      }

      return var4 == ((t.e)null).S ? mk.W : -6908266;
   }

   public static void k(GuiGraphicsExtractor var0, int var1, int var2) {
      Minecraft var3 = Minecraft.getInstance();
      int var4 = G("Enabled", F());
      I(var0, d(var1, var3.getWindow().getGuiScaledWidth(), var4), var2, var4, "Enabled", F(), t.c.L, 1.0);
   }

   private static void I(GuiGraphicsExtractor var0, int var1, int var2, int var3, String var4, String var5, t.c var6, double var7) {
      qo.g(var0, var1, var2, var3, 30.0F, 10.0F, gb.b(-603321844, var7));
      boolean var10000 = mz.Y;
      p3.A(var0, U(var4, var6), var1 + 12, var2 + 7, 16, gb.b(M(var4, var6), var7));
      p3.A(var0, "chevron-right", var1 + 30, var2 + 5, 20, gb.b(-5592406, var7 * 0.58));
      boolean var9 = var10000;
      int var10 = var3 - 52 - 14;
      String var13 = var4;
      if (!var9) {
         if (var4.isBlank()) {
            p3.w(var0, p3.a(var5, var10, 12.0), var1 + 52, var2 + i, 12.0, gb.b(-1, var7));
            return;
         }

         var13 = p3.a(var4, var10, 12.0);
      }

      String var11 = var13;
      p3.w(var0, var11, var1 + 52, var2 + i, 12.0, gb.b(-1, var7));
      String var14 = var5;
      if (!var9) {
         if (var5.isBlank()) {
            return;
         }

         var14 = var11;
      }

      int var12 = p3.b(var14, 12.0) + 5;
      p3.w(var0, p3.a(var5, var10 - var12, 12.0), var1 + 52 + var12, var2 + i, 12.0, gb.b(mk.W, var7));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum c {
      L(),
      m(),
      w(),
      O();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   private enum e {
      s(),
      S(),
      a();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   private static final class x {
      final String w;
      final String k;
      final t.c W;
      final long Q;
      long i = System.nanoTime();
      boolean O;
      final sk z = new sk(0.0);
      final sk Z;
      final sk P;

      x(String var1, String var2, t.c var3, long var4) {
         boolean var10000 = mz.Y;
         this.Z = new sk(0.0);
         this.P = new sk(0.0);
         boolean var6 = var10000;
         String var10001 = var1;
         if (!var6) {
            var10001 = var1 == null ? "" : var1;
         }

         this.w = var10001;
         var10001 = var2;
         if (!var6) {
            var10001 = var2 == null ? "" : var2;
         }

         this.k = var10001;
         this.W = var3;
         this.Q = var4;
      }

      long Y() {
         return (System.nanoTime() - this.i) / 1000000L;
      }

      void l() {
         this.i = Math.min(this.i, System.nanoTime() - this.Q * 1000000L);
      }
   }
}
