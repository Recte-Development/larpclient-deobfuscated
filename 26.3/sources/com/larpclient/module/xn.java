package com.larpclient.module;

import com.larpclient.bb;
import com.larpclient.gw;
import com.larpclient.sd;
import com.larpclient.loader.fm;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderType;

public final class xn extends Module {
   private static  boolean R;
   private static Supplier<fm> G;
   private static Supplier<fm> Y;
   private static xn D;
   private final i p = this.addSetting(
      new i(
         "Mode",
         "Terrain outlines, stars and Larp jump effects",
         "Star of David",
         "Terrain",
         "Star of David",
         "Ripple",
         "Shockwave",
         "Rune",
         "Bloom",
         "Corona",
         "Vortex",
         "Spectrum",
         "Cloud",
         "End Rod",
         "Crit",
         "Flame",
         "Soul Flame",
         "Happy Villager"
      )
   );
   private final i P = this.addSetting(new i("Trigger", "Movement transition", "Land", "Jump", "Land", "Both"));
   private final z b = this.addSetting(new z("Maximum Radius", "Blocks", 1.0, 1.0, 8.0, 0.25));
   private final z y = this.addSetting(new z("Pulse Duration", "Seconds", 1.0, 0.3, 3.0, 0.05));
   private final z l = this.addSetting(new z("Wave Width", "Soft wave band in blocks", 0.9, 0.5, 3.0, 0.05));
   private final z L = this.addSetting(new z("Outline Thickness", "World-space stroke width", 0.04, 0.005, 0.08, 0.005) {
      private static  String d;

      @Override
      public String getValueAsString() {
         return String.format(Locale.ROOT, d, this.getValue());
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   });
   private final i r = this.addSetting(new i("Color Theme", "Theme gradient, white or custom color", "Custom", "Theme", "White", "Custom"));
   private final f w;
   private final z z;
   private final z q;
   private final f x;
   private final f o;
   private final z H;
   private final z u;
   private final com.larpclient.module.q K;
   private final z U;
   private final z Q;
   private final com.larpclient.module.q I;
   private final fm d;
   private static  String[] a;
   private static  String[] c;

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public xn() {
      java.lang.Object var7 = null;
      super("JumpFX", "Adds glowing effects when you jump and land", Category.VISUALS, -1);
      boolean var10000 = wm.h;
      this.w = this.addSetting(new f("Color", "Custom outline color", -15204097));
      this.z = this.addSetting(new z("Opacity", "Outline opacity", 0.35, 0.05, 1.0, 0.05));
      this.q = this.addSetting(new z("Glow Intensity", "Soft strokes and quality-controlled bloom", 2.0, 0.0, 2.0, 0.05));
      this.x = this.addSetting(new f("Circle Colour", "Primary circle color", -9452545));
      this.o = this.addSetting(new f("Circle Colour 2", "Secondary circle color", -3703297));
      boolean var1 = var10000;
      this.H = this.addSetting(new z("Circle Size", "Circle scale in blocks", 1.6, 0.5, 6.0, 0.1));
      this.u = this.addSetting(new z("Circle Duration", "Seconds", 0.9, 0.2, 3.0, 0.1));
      this.K = this.addSetting(new com.larpclient.module.q("Circle Through Walls", "Show circles through terrain", false));
      this.U = this.addSetting(new z("Radius", "Particle ring radius in blocks", 0.6, 0.1, 3.0, 0.1));
      this.Q = this.addSetting(new z("Points", "Particles per jump or landing", 16.0, 4.0, 64.0, 1.0));
      this.I = this.addSetting(new com.larpclient.module.q("Only Sprinting", "Emit Larp effects only while sprinting", false));
      this.d = R ? null : new com.larpclient.loader.features.q8.k();
      D = this;
      this.w.N(() -> {
         boolean var1x = wm.h;
         xn var10000x = this;
         if (!var1x) {
            if (!this.F$Z()) {
               return false;
            }

            var10000x = this;
         }

         boolean var2x = var10000x.r.b("Custom");
         return var1x ? var2x : var2x;
      });
      Iterator var2 = List.of(this.b, this.y, this.L, this.r, this.z).iterator();

      while (true) {
         if (var2.hasNext()) {
            var7 = var2.next();
            if (var1) {
               break;
            }

            p var3 = (p)var7;
            var3.N(this::F);
            if (!var1) {
               continue;
            }
         }

         for (p var8 : List.of(this.x, this.o, this.H, this.u, this.K)) {
            if (var1) {
               return;
            }

            p var5 = var8;
            var5.N(() -> {
               boolean var1x = wm.h;
               int var10000x = fm.j(this.p.getValue());
               if (!var1x) {
                  var10000x = var10000x >= 0 ? 1 : 0;
               }

               return (boolean)(var10000x != 0);
            });
            if (var1) {
               break;
            }
         }

         var2 = List.of(this.U, this.Q).iterator();
         if (!var2.hasNext()) {
            this.I.N(() -> fm.c(this.p.getValue()));
            this.q.N(() -> {
               boolean var1x = wm.h;
               int var10000x = this.F();
               if (!var1x) {
                  if (!(var10000x != 0)) {
                     var10000x = fm.j(this.p.getValue());
                     if (var1x) {
                        return (boolean)(var10000x != 0);
                     }

                     if (var10000x < 0) {
                        return false;
                     }
                  }

                  var10000x = 1;
               }

               return (boolean)(var10000x != 0);
            });
            this.l.N(() -> this.p.b("Terrain"));
            this.p.h(var1x -> {
               this.d();
               gw.C(b(5359, 15539), "Mode changed: {}; active pulses cleared", var1x);
            });
            return;
         }

         var7 = var2.next();
         break;
      }

      while (true) {
         z var6 = (z)var7;
         var6.N(() -> fm.a(this.p.getValue()));
         if (var1) {
            break;
         }

         if (var1) {
            this.I.N(() -> fm.c(this.p.getValue()));
            this.q.N(() -> {
               boolean var1x = wm.h;
               int var10000x = this.F();
               if (!var1x) {
                  if (!(var10000x != 0)) {
                     var10000x = fm.j(this.p.getValue());
                     if (var1x) {
                        return (boolean)(var10000x != 0);
                     }

                     if (var10000x < 0) {
                        return false;
                     }
                  }

                  var10000x = 1;
               }

               return (boolean)(var10000x != 0);
            });
            this.l.N(() -> this.p.b("Terrain"));
            this.p.h(var1x -> {
               this.d();
               gw.C(b(5359, 15539), "Mode changed: {}; active pulses cleared", var1x);
            });
            break;
         }

         if (!var2.hasNext()) {
            this.I.N(() -> fm.c(this.p.getValue()));
            this.q.N(() -> {
               boolean var1x = wm.h;
               int var10000x = this.F();
               if (!var1x) {
                  if (!(var10000x != 0)) {
                     var10000x = fm.j(this.p.getValue());
                     if (var1x) {
                        return (boolean)(var10000x != 0);
                     }

                     if (var10000x < 0) {
                        return false;
                     }
                  }

                  var10000x = 1;
               }

               return (boolean)(var10000x != 0);
            });
            this.l.N(() -> this.p.b("Terrain"));
            this.p.h(var1x -> {
               this.d();
               gw.C(b(5359, 15539), "Mode changed: {}; active pulses cleared", var1x);
            });
            break;
         }

         var7 = var2.next();
      }
   }

   public p<?> V() {
      return this.p;
   }

   public List<p<?>> q() {
      return List.of(this.p, this.P, this.I);
   }

   public List<p<?>> l() {
      return List.of(this.b, this.y, this.l, this.L, this.H, this.u, this.K, this.U, this.Q);
   }

   public List<p<?>> c() {
      return List.of(this.r, this.w, this.z, this.q, this.x, this.o);
   }

   public static xn F() {
      return D;
   }

   @Override
   public void onEnable() {
      this.t();
      gw.C("JumpFX", "Enabled; mode={}, trigger={}, bounded world effects and native particles", this.p.getValue(), this.P.getValue());
   }

   @Override
   public void onDisable() {
      this.t();
   }

   private boolean F$Z() {
      boolean var1 = wm.h;
      boolean var10000 = this.p.b("Terrain");
      if (!var1) {
         if (!var10000) {
            var10000 = this.p.b("Star of David");
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private void d() {
      boolean var10000 = wm.h;
      fm var2 = this.V$fm();
      boolean var1 = var10000;
      fm var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clearEffects();
   }

   public void t() {
      boolean var10000 = wm.h;
      fm var2 = this.V$fm();
      boolean var1 = var10000;
      fm var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   private fm.b k() {
      return new fm.b(
         this.p.getValue(),
         this.P.getValue(),
         this.b.getValue(),
         this.y.getValue(),
         this.l.getValue(),
         this.L.getValue(),
         this.r.getValue(),
         this.w.getValue(),
         this.z.getValue(),
         this.q.getValue(),
         this.x.getValue(),
         this.o.getValue(),
         this.H.getValue(),
         this.u.getValue(),
         this.K.getValue(),
         this.U.getValue(),
         this.Q.getValue().intValue(),
         this.I.getValue()
      );
   }

   public void i() {
      boolean var10000 = wm.h;
      fm var2 = this.X();
      boolean var1 = var10000;
      fm var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.prepare(this.k(), this.isRuntimeActive());
   }

   private boolean O() {
      com.larpclient.module.Module var5 = null;
      boolean var1;
      Module var3;
      Module var4;
      LocalPlayer var10000;
      label100: {
         LocalPlayer var2;
         label101: {
            label102: {
               label103: {
                  label104: {
                     label105: {
                        label106: {
                           boolean var10001 = wm.h;
                           var2 = this.getPlayer();
                           var1 = var10001;
                           var3 = com.larpclient.bb.G(b(5325, -27983));
                           var4 = com.larpclient.bb.G("Freecam");
                           var10000 = var2;
                           if (!var1) {
                              if (var2 == null) {
                                 return false;
                              }

                              var10000 = var2;
                              if (var1) {
                                 break label106;
                              }
                           }

                           if (!var10000.isAlive()) {
                              return false;
                           }

                           var10000 = var2;
                           if (var1) {
                              break label105;
                           }
                        }

                        if (var10000.isSpectator()) {
                           return false;
                        }

                        var10000 = var2;
                        if (var1) {
                           break label104;
                        }
                     }

                     if (var10000.isInWater()) {
                        return false;
                     }

                     var10000 = var2;
                     if (var1) {
                        break label103;
                     }
                  }

                  if (var10000.isInLava()) {
                     return false;
                  }

                  var10000 = var2;
                  if (var1) {
                     break label102;
                  }
               }

               if (var10000.onClimbable()) {
                  return false;
               }

               var10000 = var2;
               if (var1) {
                  break label101;
               }
            }

            if (var10000.isPassenger()) {
               return false;
            }

            var10000 = var2;
            if (var1) {
               break label100;
            }
         }

         if (var10000.isFallFlying()) {
            return false;
         }

         var10000 = var2;
      }

      if (!var10000.getAbilities().flying) {
         var5 = var3;
         label63:
         if (!var1) {
            if (var3 != null) {
               var5 = var3;
               if (var1) {
                  break label63;
               }

               if (var3.isOperational()) {
                  return false;
               }
            }

            var5 = var4;
         }

         if (!var1) {
            if (var5 == null) {
               return true;
            }

            var5 = var4;
         }

         boolean var6 = var5.isOperational();
         if (var1) {
            return var6;
         }

         if (!var6) {
            return true;
         }
      }

      return false;
   }

   public void v() {
      boolean var1 = wm.h;
      xn var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.isInGame()) {
            return;
         }

         var10000 = this;
      }

      fm var2 = var10000.X();
      fm var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.groundJump(this.k(), getMc().level, this.getPlayer(), this.O());
   }

   public void V$V() {
      boolean var1 = wm.h;
      xn var10000 = this;
      if (!var1) {
         label30:
         if (this.isRuntimeActive()) {
            var10000 = this;
            if (!var1) {
               if (!this.isInGame()) {
                  break label30;
               }

               var10000 = this;
            }

            fm var2 = var10000.X();
            fm var4 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var4 = var2;
            }

            var4.afterMovement(this.k(), getMc().level, this.getPlayer(), this.O());
            return;
         }

         var10000 = this;
      }

      var10000.t();
   }

   public boolean k$Z() {
      boolean var1 = wm.h;
      xn var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      fm var2 = var10000.X();
      fm var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.glowing();
      return var1 ? var4 : var4;
   }

   public void T(sd var1, boolean var2) {
      boolean var3 = wm.h;
      xn var10000 = this;
      if (!var3) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      fm var4 = var10000.X();
      fm var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.render(var1, var2);
   }

   public static RenderType S(int var0, boolean var1) {
      boolean var2;
      fm var5;
      label25: {
         xn var3 = D;
         var2 = wm.h;
         xn var10000 = var3;
         if (!var2) {
            if (var3 == null) {
               var5 = null;
               break label25;
            }

            var10000 = var3;
         }

         var5 = var10000.V$fm();
      }

      fm var4 = var5;
      var5 = var4;
      if (!var2) {
         if (var4 == null) {
            return null;
         }

         var5 = var4;
      }

      return var5.circleType(var0, var1);
   }

   public static boolean L(PreparedRenderType var0, ExecuteInfo var1) {
      boolean var2;
      fm var5;
      label33: {
         xn var3 = D;
         var2 = wm.h;
         xn var10000 = var3;
         if (!var2) {
            if (var3 == null) {
               var5 = null;
               break label33;
            }

            var10000 = var3;
         }

         var5 = var10000.V$fm();
      }

      fm var4 = var5;
      var5 = var4;
      if (!var2) {
         if (var4 == null) {
            return false;
         }

         var5 = var4;
      }

      boolean var7 = var5.drawCircle(var0, var1);
      return var2 ? var7 : var7;
   }

   private fm X() {
      boolean var1 = wm.h;
      fm var2;
      if (R) {
         var2 = G;
         if (!var1) {
            if (G == null) {
               return null;
            }

            var2 = G.get();
         }

         var2 = var2;
      } else {
         var2 = this.d;
      }

      return var2;
   }

   private fm V$fm() {
      boolean var1 = wm.h;
      fm var2;
      if (R) {
         var2 = Y;
         if (!var1) {
            if (Y == null) {
               return null;
            }

            var2 = Y.get();
         }

         var2 = var2;
      } else {
         var2 = this.d;
      }

      return var2;
   }

   public static void b(Supplier<fm> var0, Supplier<fm> var1) {
      if (!R) {
         throw new IllegalStateException("The streamed JumpFX host requires its bootstrap marker");
      }

      G = Objects.requireNonNull(var0);
      Y = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
