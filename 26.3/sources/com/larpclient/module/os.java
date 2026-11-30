package com.larpclient.module;

import com.larpclient.g6;
import com.larpclient.gw;
import com.larpclient.mk;
import com.larpclient.r2;
import com.larpclient.loader.f8;
import com.larpclient.loader.features.q8.mg;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.world.phys.Vec3;

public final class os extends Module {
   private static  boolean w;
   private static Supplier<f8> u;
   private static Supplier<f8> K;
   private static os f;
   private static final int s = 3;
   private final i O = this.addSetting(
      new i(
         "Style",
         "Movement effect",
         "Ribbon",
         "Ribbon",
         "Glow",
         "Comet",
         "Ghost Echo",
         "Helix",
         "Stardust"
      )
   );
   private final i Q = this.addSetting(
      new i("Alpha Curve", "Trail lifetime fade", "LINEAR", "LINEAR", "SMOOTH", "FADE_IN_OUT", "HOLD_FADE", "QUICK_FADE")
   );
   private final i V = this.addSetting(
      new i("Width Curve", "Strand taper", "TAPER_TAIL", "CONSTANT", "TAPER_TAIL", "TAPER_BOTH", "HEAD_HEAVY")
   );
   private final z H = this.addSetting(new z("Snapshot Interval", "Seconds between frozen poses", 1.2, 0.1, 4.0, 0.1));
   private final z A;
   private final z r;
   private final z v;
   private final i y;
   private final i S;
   private final com.larpclient.module.q I;
   private final com.larpclient.module.q P;
   private final com.larpclient.module.q J;
   private final com.larpclient.module.q l;
   private final z p;
   private final z B;
   private final com.larpclient.module.q j;
   private final com.larpclient.module.q h;
   private final f k;
   private final f m;
   private final com.larpclient.module.q x;
   private final z q;
   private final f8 g;
   private static  String[] a;
   private static  String[] b;

   public os() {
      super("Player Trail", "Leaves a fading trail and copies of your player behind you", Category.VISUALS, -1);
      boolean var10000 = wm.h;
      this.A = this.addSetting(new z("Ghost Lifetime", "Seconds until fully faded", 2.4, 0.3, 8.0, 0.1));
      this.r = this.addSetting(new z("Maximum Ghosts", "Hard snapshot limit", 6.0, 1.0, 12.0, 1.0));
      this.v = this.addSetting(new z("Ghost Opacity", "Starting opacity", 0.45, 0.05, 0.9, 0.05));
      boolean var1 = var10000;
      this.y = this.addSetting(
         new i("Ghost Style", "Snapshot material", "Original", "Original", "Theme Tint", "Custom Tint", "Hologram", "Silhouette")
      );
      this.S = this.addSetting(new i("Ghost Fade", "Lifetime opacity", "Smooth", "Smooth", "Linear"));
      this.I = this.addSetting(new com.larpclient.module.q("Player", "Trail behind yourself", true));
      this.P = this.addSetting(new com.larpclient.module.q("Entities", "Nearby living entities", false));
      this.J = this.addSetting(new com.larpclient.module.q("Projectiles", "Arrows and projectiles", true));
      this.l = this.addSetting(new com.larpclient.module.q("Full Body", "Span the whole body instead of a low band at the feet", true));
      this.p = this.addSetting(new z("Width", "Strand thickness", 0.12, 0.02, 0.6, 0.01));
      this.B = this.addSetting(new z("Lifetime", "Seconds", 1.2, 0.2, 5.0, 0.1));
      this.j = this.addSetting(new com.larpclient.module.q("Bloom", "Submit glow mask", true));
      this.h = this.addSetting(new com.larpclient.module.q("Smoothing", "Smooth trail curves", true));
      this.k = this.addSetting(new f("Color", "Head color", mk.W));
      this.m = this.addSetting(new f("Gradient", "Tail color", mk.x));
      this.x = this.addSetting(new com.larpclient.module.q("Trail Particles", "Style particles shed from the whole body while moving", true));
      this.q = this.addSetting(new z("Particle Density", "Particles per block travelled", 1.0, 0.25, 3.0, 0.05));
      this.g = w ? null : new mg();
      f = this;
      p[] var2 = new p[]{this.H, this.A, this.r, this.v, this.y, this.S};
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            p var5 = var2[var4];
            if (var1) {
               break;
            }

            var5.N(() -> this.O.b("Ghost Echo"));
            var4++;
            if (!var1) {
               continue;
            }
         }

         for (p var9 : new p[]{this.Q, this.I, this.P, this.J, this.l, this.p, this.B, this.h, this.m}) {
            var9.N(() -> {
               boolean var1x = wm.h;
               boolean var10000x = this.O.b("Ghost Echo");
               if (!var1x) {
                  var10000x = !var10000x;
               }

               return var10000x;
            });
            if (var1) {
               return;
            }

            if (var1) {
               break;
            }
         }

         this.q.N(this.x::getValue);
         this.k.N(() -> {
            boolean var1x = wm.h;
            boolean var10000x = this.O.b("Ghost Echo");
            if (!var1x) {
               if (var10000x) {
                  var10000x = this.y.b("Custom Tint");
                  if (var1x) {
                     return var10000x;
                  }

                  if (!var10000x) {
                     var10000x = this.y.b("Hologram");
                     if (var1x) {
                        return var10000x;
                     }

                     if (!var10000x) {
                        var10000x = this.y.b("Silhouette");
                        if (var1x) {
                           return var10000x;
                        }

                        if (!var10000x) {
                           return false;
                        }
                     }
                  }
               }

               var10000x = true;
            }

            return var10000x;
         });
         this.V.N(() -> {
            boolean var1x = wm.h;
            i var10000x = this.O;
            String var10001 = "Ghost Echo";
            if (!var1x) {
               if (var10000x.b(var10001)) {
                  return false;
               }

               var10000x = this.O;
               var10001 = "Comet";
            }

            if (!var1x) {
               if (var10000x.b(var10001)) {
                  return false;
               }

               var10000x = this.O;
               var10001 = "Stardust";
            }

            boolean var2x = var10000x.b(var10001);
            return var1x ? var2x : !var2x;
         });
         this.O.h(var1x -> {
            r2.I.E(3);
            r2.M.J();
            r2.O.I();
            this.k();
            gw.C(b(-9826, -334), "Style changed: {}", var1x);
         });
         break;
      }
   }

   public static os y() {
      return f;
   }

   public List<p<?>> G() {
      return List.of(this.O, this.I, this.P, this.J, this.l, this.y);
   }

   public List<p<?>> p() {
      return List.of(this.p, this.k, this.m, this.j, this.v);
   }

   public List<p<?>> M() {
      return List.of(this.B, this.Q, this.V, this.h, this.x, this.q, this.H, this.A, this.S);
   }

   public List<p<?>> X() {
      return List.of(this.r);
   }

   @Override
   public void onEnable() {
      gw.C("Trails", "Style: {}; full body: {}; particles: {} at density {}", this.O.getValue(), this.l.getValue(), this.x.getValue(), this.q.getValue());
      gw.C("GhostEcho", "Snapshot interval: {}s; lifetime: {}s; limit: {}", this.H.getValue(), this.A.getValue(), this.r.getValue());
   }

   @Override
   public void onTick() {
      boolean var1 = wm.h;
      os var10000 = this;
      if (!var1) {
         if (!this.isInGame()) {
            return;
         }

         var10000 = this;
      }

      f8 var2 = var10000.B();
      f8 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(mc, this.R());
   }

   private f8.j R() {
      return new f8.j(
         this.O.getValue(),
         this.Q.getValue(),
         this.V.getValue(),
         this.H.getValue(),
         this.A.getValue(),
         this.r.getValue().intValue(),
         this.v.getValue(),
         this.y.getValue(),
         this.S.getValue(),
         this.I.getValue(),
         this.P.getValue(),
         this.J.getValue(),
         this.l.getValue(),
         this.p.getValue(),
         this.B.getValue(),
         this.j.getValue(),
         this.h.getValue(),
         this.k.getValue(),
         this.m.getValue(),
         this.x.getValue(),
         this.q.getValue()
      );
   }

   @Override
   public void onDisable() {
      r2.I.E(3);
      r2.M.J();
      r2.O.I();
      this.k();
   }

   private void k() {
      boolean var10000 = wm.h;
      f8 var2 = this.p$f8();
      boolean var1 = var10000;
      f8 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clearGhosts();
   }

   public static void r(Vec3 var0) {
      boolean var10000 = wm.h;
      f8 var2 = T();
      boolean var1 = var10000;
      f8 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.prepareGhosts(var0);
   }

   public static void L() {
      boolean var10000 = wm.h;
      f8 var1 = T();
      boolean var0 = var10000;
      f8 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.tickGhosts();
   }

   public static boolean W() {
      boolean var10000 = wm.h;
      f8 var1 = T();
      boolean var0 = var10000;
      f8 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      var10000 = var2.ghostsGlowing();
      return var0 ? var10000 : var10000;
   }

   public static void C(PoseStack var0, g6 var1, boolean var2) {
      boolean var10000 = wm.h;
      f8 var4 = T();
      boolean var3 = var10000;
      f8 var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.renderGhosts(var0, var1, var2);
   }

   public static void C() {
      boolean var10000 = wm.h;
      f8 var1 = T();
      boolean var0 = var10000;
      f8 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.clearGhosts();
   }

   private static f8 T() {
      os var1 = f;
      boolean var0 = wm.h;
      os var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      return var10000.p$f8();
   }

   private f8 B() {
      boolean var1 = wm.h;
      f8 var2;
      if (w) {
         var2 = u;
         if (!var1) {
            if (u == null) {
               return null;
            }

            var2 = u.get();
         }

         var2 = var2;
      } else {
         var2 = this.g;
      }

      return var2;
   }

   private f8 p$f8() {
      boolean var1 = wm.h;
      f8 var2;
      if (w) {
         var2 = K;
         if (!var1) {
            if (K == null) {
               return null;
            }

            var2 = K.get();
         }

         var2 = var2;
      } else {
         var2 = this.g;
      }

      return var2;
   }

   public static void H(Supplier<f8> var0, Supplier<f8> var1) {
      if (!w) {
         throw new IllegalStateException("The streamed Player Trail host requires its bootstrap marker");
      }

      u = Objects.requireNonNull(var0);
      K = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
