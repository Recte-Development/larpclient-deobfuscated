package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.hs;
import com.larpclient.mk;

public final class wu extends Module {
   private static wu O;
   public final i N = this.addSetting(new i("Style", "Flying world ambience", "Both", "Both", "Sparkles", "Comets"));
   public final z P = this.e("Radius", "Spawn region in blocks", 12.0, 4.0, 32.0, 1.0);
   public final z c = this.e("Height", "Spawn region height in blocks", 10.0, 2.0, 24.0, 1.0);
   public final z r = this.e("Density", "Sparkles per second; fills the region on enable", 160.0, 0.0, 512.0, 1.0);
   public final z R = this.e("Lifetime", "Sparkle lifetime in seconds", 5.0, 1.0, 8.0, 0.25);
   public final z u = this.e("Speed", "Motion multiplier; zero freezes flight", 1.5, 0.0, 6.0, 0.1);
   public final z M = this.e("Vertical Travel", "Peak-to-peak rise and fall in blocks", 3.0, 0.0, 8.0, 0.25);
   public final z b = this.e("Sideways Travel", "Peak-to-peak sideways motion in blocks", 2.5, 0.0, 8.0, 0.25);
   public final z F = this.e("Motion Period", "Seconds per rise and fall at Speed 1", 5.0, 1.0, 12.0, 0.25);
   public final z d = this.e("Maximum Particles", "Hard ambient sprite limit, independent of combat", 1536.0, 128.0, 2048.0, 64.0);
   public final z z = this.e("Size", "Sparkle radius in blocks", 0.05, 0.015, 0.15, 0.005);
   public final z G;
   public final z E;
   public final z I;
   public final com.larpclient.module.q o;
   public final f J;
   public final f Y;
   public final z q;
   public final com.larpclient.module.q p;
   private final hs H;
   private static  String[] a;
   private static  String[] e;

   private z e(String var1, String var2, double var3, double var5, double var7, double var9) {
      return this.addSetting(new z(var1, var2, var3, var5, var7, var9));
   }

   public wu() {
      super("Ambient Particles", "Puts sparkles and comets around you", Category.VISUALS, -1);
      boolean var10000 = wm.h;
      this.G = this.e("Comet Count", "Maximum simultaneous flying comets", 12.0, 0.0, 32.0, 1.0);
      boolean var1 = var10000;
      this.E = this.e("Trail Length", "Comet history in seconds", 0.8, 0.2, 2.0, 0.1);
      this.I = this.e("Trail Width", "Comet ribbon width in blocks", 0.025, 0.01, 0.08, 0.005);
      this.o = this.addSetting(new com.larpclient.module.q("Theme Colors", "Use the current theme palette", true));
      this.J = this.addSetting(new f("Color", "Sparkles and comet heads", -1517057));
      this.Y = this.addSetting(new f("Tail Color", "Custom comet tails and sparkle fade", -6794006));
      this.q = this.e("Opacity", "Ambient effect strength", 0.7, 0.1, 1.0, 0.05);
      this.p = this.addSetting(new com.larpclient.module.q("Bloom", "Shared world glow", true));
      this.H = new hs();
      O = this;
      this.r.N(() -> {
         boolean var1x = wm.h;
         boolean var10000x = this.N.b("Comets");
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      this.R.N(() -> {
         boolean var1x = wm.h;
         boolean var10000x = this.N.b("Comets");
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      p[] var2 = new p[]{this.G, this.E, this.I};
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            p var5 = var2[var4];
            if (var1) {
               break;
            }

            var5.N(() -> {
               boolean var1x = wm.h;
               boolean var10000x = this.N.b("Sparkles");
               if (!var1x) {
                  var10000x = !var10000x;
               }

               return var10000x;
            });
            var4++;
            if (!var1) {
               continue;
            }
         }

         this.F.N(() -> {
            boolean var1x = wm.h;
            double var2x;
            int var10000x = (var2x = this.M.getValue() - 0.0) == 0.0 ? 0 : (var2x < 0.0 ? -1 : 1);
            if (!var1x) {
               if (var10000x <= 0) {
                  double var3x;
                  var10000x = (var3x = this.b.getValue() - 0.0) == 0.0 ? 0 : (var3x < 0.0 ? -1 : 1);
                  if (var1x) {
                     return (boolean)(var10000x != 0);
                  }

                  if (var10000x <= 0) {
                     return false;
                  }
               }

               var10000x = 1;
            }

            return (boolean)(var10000x != 0);
         });
         this.J.N(() -> {
            boolean var1x = wm.h;
            boolean var10000x = this.o.getValue();
            if (!var1x) {
               var10000x = !var10000x;
            }

            return var10000x;
         });
         this.Y.N(() -> {
            boolean var1x = wm.h;
            boolean var10000x = this.o.getValue();
            if (!var1x) {
               var10000x = !var10000x;
            }

            return var10000x;
         });
         this.o.h(var0 -> gw.C("Ambient Particles", "Theme colors: {}", var0));
         this.N.h(var1x -> this.m());
         break;
      }
   }

   public hs.p z() {
      return new hs.p(
         !this.N.b("Comets"),
         !this.N.b("Sparkles"),
         this.P.getValue(),
         this.c.getValue(),
         this.r.getValue(),
         this.R.getValue(),
         this.u.getValue(),
         this.z.getValue(),
         this.G.getValue().intValue(),
         this.E.getValue(),
         this.I.getValue(),
         this.o.getValue() ? mk.W : this.J.getValue(),
         this.o.getValue() ? mk.x : this.Y.getValue(),
         this.q.getValue(),
         this.p.getValue(),
         this.M.getValue(),
         this.b.getValue(),
         this.F.getValue(),
         this.d.getValue().intValue()
      );
   }

   public static wu k() {
      return O;
   }

   public hs G() {
      return this.H;
   }

   public void m() {
      this.H.v();
   }

   @Override
   public void onTick() {
      boolean var1 = wm.h;
      boolean var10000 = this.isInGame();
      if (!var1) {
         if (!var10000) {
            return;
         }

         var10000 = mc.isPaused();
      }

      if (!var10000) {
         this.H.V(mc.gameRenderer.mainCamera().position(), this.z());
      }
   }

   @Override
   public void onEnable() {
      this.m();
      gw.C("Ambient Particles", "Enabled {}; density={}/s; sprite limit={}; comets={}; vertical travel={} blocks", this.N.getValue(), this.r.getValue(), this.d.getValue(), this.G.getValue(), this.M.getValue());
   }

   @Override
   public void onDisable() {
      this.m();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
