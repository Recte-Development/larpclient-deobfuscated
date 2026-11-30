package com.larpclient.module;

import com.larpclient.g6;
import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.mk;
import com.larpclient.rm;
import com.larpclient.sd;
import com.larpclient.loader.f1;
import com.larpclient.loader.features.q8.b7;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

public final class oq extends Module {
   public static final String F = "Luminous";
   public static final String U = "Ender Dragon";
   private static oq W;
   private final com.larpclient.module.q g = this.addSetting(new com.larpclient.module.q("Self", "Show your wings in third person", true));
   private final com.larpclient.module.q R = this.addSetting(new com.larpclient.module.q("Friends", "Show wings on friends", true));
   private final com.larpclient.module.q k = this.addSetting(new com.larpclient.module.q("Others", "Show wings on other players", false));
   private final z j = this.addSetting(new z("Size", "Wing size", 1.0, 0.75, 1.35, 0.05));
   private final com.larpclient.module.q O = this.addSetting(new com.larpclient.module.q("Custom Colors", "Cycle between your two colors", true));
   private final f P = this.addSetting(new f("Color 1", "First wing color", -52586));
   private final f D = this.addSetting(new f("Color 2", "Second wing color", -13461761));
   private final i K = this.addSetting(new i("Style", "Wing design", "Luminous", "Luminous", "Ender Dragon"));
   private final f o = this.addSetting(new f("Dragon Color", "Tints the Ender Dragon texture; white keeps it vanilla and alpha sets opacity", -1));
   private final com.larpclient.module.q s = this.addSetting(new com.larpclient.module.q("Replace Elytra", "Wear the wings in place of an elytra, opening, diving and beating with the flight", true));
   public static final int p = 32;
   private static  boolean x;
   private static Supplier<f1> u;
   private static Supplier<f1> S;
   private final f1 f;
   private static  String[] a;
   private static  String[] b;

   public oq() {
      super("Wings", "Wear glowing wings or Ender Dragon wings", Category.VISUALS, -1);
      this.f = x ? null : new b7();
      W = this;
      this.O.N(() -> this.K.b("Luminous"));
      this.P.N(() -> {
         boolean var1 = wm.h;
         Object var10000 = this.K;
         if (!var1) {
            if (!this.K.b("Luminous")) {
               return false;
            }

            var10000 = this.O.getValue();
         }

         boolean var2 = (Boolean)var10000;
         return var1 ? var2 : var2;
      });
      this.D.N(() -> {
         boolean var1 = wm.h;
         Object var10000 = this;
         if (!var1) {
            if (!this.K.b("Luminous")) {
               return false;
            }

            var10000 = this.O.getValue();
         }

         boolean var2 = (Boolean)var10000;
         return var1 ? var2 : var2;
      });
      this.o.N(() -> this.K.b("Ender Dragon"));
      this.K.h(var0 -> gw.C("Wings", "Style={}", var0));
      this.s.h(var0 -> gw.C("Wings", var0 ? "Replace Elytra on; wings show in place of a worn elytra" : "Replace Elytra off; elytra wearers keep the vanilla elytra and show no wings"));
   }

   public static oq i() {
      return W;
   }

   public List<p<?>> W() {
      return List.of(this.g, this.R, this.k, this.s);
   }

   public List<p<?>> y() {
      return List.of(this.K, this.j, this.O, this.P, this.D, this.o);
   }

   public boolean f() {
      return this.K.b("Ender Dragon");
   }

   public oq.q K() {
      boolean var1;
      Object var2;
      label48: {
         var1 = wm.h;
         var2 = this;
         if (!var1) {
            if (!this.isOperational()) {
               return null;
            }

            var2 = this;
            if (var1) {
               break label48;
            }

            var2 = this.g.getValue();
         }

         if (!(Boolean)var2) {
            return null;
         }

         var2 = this;
      }

      if (!var1) {
         if (!((oq)var2).f()) {
            return new oq.q(
               false, this.j.getValue().floatValue(), this.O.getValue() ? this.P.getValue() : mk.W, this.O.getValue() ? this.D.getValue() : mk.x, 0
            );
         }

         var2 = this.o.getValue();
      }

      return (Integer)var2 >>> 24 == 0 ? null : new oq.q(true, this.j.getValue().floatValue(), 0, 0, this.o.getValue());
   }

   public static int z(int var0, int var1, double var2) {
      return gb.o(var0, var1, (Math.sin(var2 * 2.0) + 1.0) / 2.0);
   }

   public static int T(int var0, int var1, double var2) {
      return gb.o(var0, var1, (Math.sin(var2 * 2.0 + 2.1) + 1.0) / 2.0);
   }

   @Override
   public void onEnable() {
      gw.C("Wings", (this.f() ? "Ender Dragon wings enabled; vanilla dragon wing parts on the native torso, 32 nearby previews" : "Articulated membrane wings enabled on the native torso; shared bloom, 146 base quads per wearer, 32 nearby previews") + (this.s.getValue() ? "; replacing worn elytras" : "; elytra wearers keep the vanilla elytra"));
   }

   @Override
   public void onDisable() {
      boolean var10000 = wm.h;
      f1 var2 = this.L();
      boolean var1 = var10000;
      f1 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   public static boolean C(HumanoidRenderState var0) {
      oq var2 = W;
      boolean var1 = wm.h;
      oq var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      f1 var3 = var10000.L();
      f1 var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.covers(var0);
      return var1 ? var5 : var5;
   }

   public void c(float var1) {
      boolean var2;
      oq var10;
      label67: {
         var2 = wm.h;
         var10 = this;
         if (!var2) {
            if (this.isOperational()) {
               var10 = this;
               if (var2) {
                  break label67;
               }

               if (this.isInGame()) {
                  var10 = this;
                  break label67;
               }
            }

            var10 = this;
         }

         f1 var3 = var10.L();
         f1 var11 = var3;
         if (!var2) {
            if (var3 == null) {
               return;
            }

            var11 = var3;
         }

         var11.prepare(null, var1);
         return;
      }

      f1 var8 = var10.n();
      f1 var12 = var8;
      if (!var2) {
         if (var8 != null) {
            w0 var9 = rm.O(w0.class);
            boolean var5 = this.R.getValue();
            boolean var6 = this.k.getValue();
            Predicate var7 = var3x -> {
               boolean var4x = wm.h;
               w0 var10000x = var9;
               if (!var4x) {
                  if (var9 == null) {
                     return var6;
                  }

                  var10000x = var9;
               }

               boolean var5x = var10000x.p(var3x.getName().getString());
               if (var4x) {
                  return var5x;
               } else {
                  return var5x ? var5 : var6;
               }
            };
            var8.prepare(
               new f1.w(
                  this.g.getValue(),
                  var7,
                  this.j.getValue().floatValue(),
                  this.O.getValue() ? this.P.getValue() : mk.W,
                  this.O.getValue() ? this.D.getValue() : mk.x,
                  this.f(),
                  this.o.getValue(),
                  this.s.getValue(),
                  this.K.getValue()
               ),
               var1
            );
            return;
         }

         var12 = this.L();
      }

      f1 var4 = var12;
      f1 var13 = var4;
      if (!var2) {
         if (var4 == null) {
            return;
         }

         var13 = var4;
      }

      var13.prepare(null, var1);
   }

   public boolean s(PoseStack var1, g6 var2) {
      boolean var3 = wm.h;
      oq var10000 = this;
      if (!var3) {
         if (!this.isOperational()) {
            return false;
         }

         var10000 = this;
      }

      f1 var4 = var10000.L();
      f1 var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return false;
         }

         var5 = var4;
      }

      boolean var6 = var5.renderDragon(var1, var2);
      return var3 ? var6 : var6;
   }

   public void f(sd var1, g6 var2) {
      boolean var3 = wm.h;
      oq var10000 = this;
      if (!var3) {
         if (!this.isOperational()) {
            return;
         }

         var10000 = this;
      }

      f1 var4 = var10000.L();
      f1 var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.render(var1, var2);
   }

   public boolean z() {
      boolean var1 = wm.h;
      oq var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return false;
         }

         var10000 = this;
      }

      f1 var2 = var10000.L();
      f1 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.glowing();
      return var1 ? var4 : var4;
   }

   public void x(sd var1, g6 var2) {
      boolean var3 = wm.h;
      oq var10000 = this;
      if (!var3) {
         if (!this.z()) {
            return;
         }

         var10000 = this;
      }

      f1 var4 = var10000.L();
      f1 var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.renderGlow(var1, var2);
   }

   public oq.q l() {
      boolean var1 = wm.h;
      oq var10000 = this;
      if (!var1) {
         if (this.P() == null) {
            return null;
         }

         var10000 = this;
      }

      return var10000.K();
   }

   public f1.d f(f1.d var1) {
      boolean var10000 = wm.h;
      f1 var3 = this.P();
      boolean var2 = var10000;
      f1 var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return null;
         }

         var4 = var3;
      }

      return var4.menuWearer(var1);
   }

   private f1 P() {
      boolean var1 = wm.h;
      oq var10000 = this;
      if (!var1) {
         if (this.isOperational()) {
            return this.n();
         }

         var10000 = this;
      }

      return var10000.L();
   }

   private f1 n() {
      boolean var1 = wm.h;
      f1 var2;
      if (x) {
         var2 = u;
         if (!var1) {
            if (u == null) {
               return null;
            }

            var2 = u.get();
         }

         var2 = var2;
      } else {
         var2 = this.f;
      }

      return var2;
   }

   private f1 L() {
      boolean var1 = wm.h;
      f1 var2;
      if (x) {
         var2 = S;
         if (!var1) {
            if (S == null) {
               return null;
            }

            var2 = S.get();
         }

         var2 = var2;
      } else {
         var2 = this.f;
      }

      return var2;
   }

   public static void e(Supplier<f1> var0, Supplier<f1> var1) {
      if (!x) {
         throw new IllegalStateException("The streamed Wings host requires its bootstrap marker");
      }

      u = Objects.requireNonNull(var0);
      S = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   public record q(boolean dragon, float size, int first, int second, int dragonColor) {
   }
}
