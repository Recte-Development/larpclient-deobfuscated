package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.q_;
import com.larpclient.qe;
import com.larpclient.loader.pr;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class w8 extends Module {
   private final z W = this.addSetting(new z(b(-11358, -19901), b(-11392, -15729), 1.0, 0.1, 50.0, 0.1));
   private final z e = this.addSetting(new z(b(-11378, 6183), b(-11357, 22075), 1.0, 0.2, 5.0, 0.05) {
      private static  String d;

      @Override
      public String getValueAsString() {
         return String.format(Locale.ROOT, d, this.getValue());
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   });
   private final com.larpclient.module.q i = this.addSetting(new com.larpclient.module.q(b(-11386, -24703), b(-11380, -13639), true));
   private final com.larpclient.module.q F = this.addSetting(new com.larpclient.module.q(b(-11382, 3418), b(-11383, 17424), true));
   private final com.larpclient.module.q X = this.addSetting(new com.larpclient.module.q(b(-11374, -17878), b(-11379, 10996), true));
   private final com.larpclient.module.q v = this.addSetting(new com.larpclient.module.q(b(-11365, 6726), b(-11367, 25879), false));
   private final com.larpclient.module.q M = this.addSetting(new com.larpclient.module.q(b(-11370, -21409), b(-11384, -17374), true));
   private final com.larpclient.module.q m = this.addSetting(new com.larpclient.module.q(b(-11389, 29628), b(-11359, -6153), true));
   private final com.larpclient.module.q O = this.addSetting(new com.larpclient.module.q(b(-11385, 8773), b(-11373, -1619), true));
   private final z P = this.addSetting(new z(b(-11377, -32478), b(-11371, 17317), 12.0, 2.0, 32.0, 1.0));
   private final i h = this.addSetting(new i(b(-11387, -24779), b(-11372, 9258), b(-11366, -31094), b(-11361, 1329), b(-11362, -27597)));
   private static w8 r;
   private boolean g;
   private double z;
   private static  boolean H;
   private static Supplier<pr> x;
   private static Supplier<pr> C;
   private final pr.w G = new pr.w() {
      @Override
      public Minecraft client() {
         return w8.getMc();
      }

      @Override
      public double speed() {
         return w8.this.W.getValue();
      }

      @Override
      public double vertical() {
         return w8.this.e.getValue();
      }

      @Override
      public boolean smooth() {
         return w8.this.i.getValue();
      }

      @Override
      public boolean keysMoveBody() {
         return w8.this.v.getValue();
      }

      @Override
      public boolean keepWalking() {
         return w8.this.M.getValue();
      }

      @Override
      public boolean resetScroll() {
         return w8.this.O.getValue();
      }

      @Override
      public int chunks() {
         return w8.this.P.getValue().intValue();
      }

      @Override
      public double guidedSpeed() {
         return w8.this.z;
      }

      @Override
      public String activation() {
         return w8.this.h.getValue();
      }
   };
   private final pr Q;
   private pr R;
   public static boolean S;
   private static  String[] a;
   private static  String[] b;

   @Override
   public Module.q getTickPhase() {
      return Module.q.Q;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M);
   }

   public w8() {
      super(b(-11375, -12128), b(-11376, 9167), Category.PLAYER, -1);
      this.Q = H ? null : new com.larpclient.loader.features.q5.q();
      this.R = this.Q;
      r = this;
      this.O.N(this.m::getValue);
      this.W.h(var1 -> {
         boolean var10000 = S;
         pr var3 = this.f();
         boolean var2 = var10000;
         pr var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return;
            }

            var4 = var3;
         }

         var4.resetScroll();
      });
      this.M.h(var1 -> {
         boolean var10000 = S;
         pr var3 = this.f();
         boolean var2 = var10000;
         if (!var1) {
            pr var4 = var3;
            if (!var2) {
               if (var3 == null) {
                  return;
               }

               var4 = var3;
            }

            var4.clearWalking();
         }
      });
      this.h.h(var1 -> {
         w8 var10000;
         boolean var2 = S;
         var10000 = this;
         label18:
         if (!var2) {
            if (!this.b()) {
               var10000 = this;
               if (var2) {
                  break label18;
               }

               if (!this.g) {
                  return;
               }
            }

            var10000 = this;
         }

         var10000.setEnabled(false);
      });
   }

   public boolean b() {
      return this.h.b(b(-11363, 27655));
   }

   private pr u() {
      boolean var1 = S;
      if (!H) {
         return this.Q;
      }

      pr var3;
      label31: {
         var3 = x;
         if (!var1) {
            if (x == null) {
               var3 = null;
               break label31;
            }

            var3 = x.get();
         }

         var3 = var3;
      }

      pr var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != this.R) {
            this.R = var2;
            if (var1) {
               return var2;
            }

            if (var2 != null) {
               gw.a(b(-11391, 16952), b(-11381, 30416));
               var2.start(this.G);
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private pr f() {
      boolean var1 = S;
      if (!H) {
         return this.Q;
      }

      pr var3;
      label36: {
         var3 = C;
         if (!var1) {
            if (C == null) {
               var3 = null;
               break label36;
            }

            var3 = C.get();
         }

         var3 = var3;
      }

      pr var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (var1) {
         return var3;
      } else {
         return var3 == this.R ? var2 : null;
      }
   }

   public static void j(Supplier<pr> var0, Supplier<pr> var1) {
      if (!H) {
         throw new IllegalStateException(b(-11368, 452));
      }

      x = Objects.requireNonNull(var0);
      C = Objects.requireNonNull(var1);
   }

   public void p(double var1) {
      this.z = Math.clamp(var1, 1.0, 40.0);
      gw.C(b(-11375, -12128), b(-11364, 23296), this.z, this.W.getValue());
   }

   public void X() {
      this.z = 0.0;
   }

   public double y() {
      return this.z;
   }

   private boolean B() {
      return q_.i(getMc().getWindow().handle(), this.getKeyBind());
   }

   public boolean i() {
      boolean var1 = S;
      boolean var10000 = this.b();
      if (!var1) {
         label20:
         if (var10000) {
            w8 var2 = this;
            if (!var1) {
               if (!this.B()) {
                  break label20;
               }

               this.g = true;
               this.enable();
               var2 = this;
            }

            return var2.isEnabled();
         }

         var10000 = false;
      }

      return var10000;
   }

   @Override
   public void enable() {
      w8 var10000;
      boolean var1 = S;
      var10000 = this;
      label18:
      if (!var1) {
         if (this.b()) {
            var10000 = this;
            if (var1) {
               break label18;
            }

            if (!this.g) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.enable();
   }

   @Override
   public void disable() {
      this.g = false;
      super.disable();
   }

   @Override
   public void suspendForDisconnect() {
      boolean var1 = S;
      w8 var10000 = this;
      if (!var1) {
         if (this.b()) {
            this.disable();
            if (!var1) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.suspendForDisconnect();
   }

   public static void Q() {
      boolean var7 = false;
      w8 var1 = r;
      boolean var0 = S;
      w8 var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!var10000.b()) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.isEnabled()) {
         label98: {
            label114: {
               Minecraft var2 = getMc();
               pr var3 = var1.f();
               Minecraft var4 = var2;
               if (!var0) {
                  if (var2 == null) {
                     break label114;
                  }

                  var4 = var2;
               }

               if (!var0) {
                  if (var4.player == null) {
                     break label114;
                  }

                  var4 = var2;
               }

               if (!var0) {
                  if (var4.level == null) {
                     break label114;
                  }

                  var4 = var2;
               }

               if (!var0) {
                  if (!var4.player.isAlive()) {
                     break label114;
                  }

                  var4 = var2;
               }

               if (!var0) {
                  if (var4.gui.screen() != null) {
                     break label114;
                  }

                  var4 = var2;
               }

               if (!var0) {
                  if (var4.gui.overlay() != null) {
                     break label114;
                  }

                  var4 = var2;
               }

               boolean var5 = var4.isWindowActive();
               if (!var0) {
                  if (!var5) {
                     break label114;
                  }

                  var5 = com.larpclient.auth.v.I();
               }

               label62:
               if (var5) {
                  label115: {
                     label116: {
                        pr var6 = var3;
                        if (!var0) {
                           if (var3 == null) {
                              break label116;
                           }

                           var6 = var3;
                        }

                        var7 = var6.sessionChanged(var2);
                        if (var0) {
                           break label115;
                        }

                        if (var7) {
                           break label62;
                        }
                     }

                     var10000 = var1;
                     if (var0) {
                        break label98;
                     }

                     var7 = var1.B();
                  }

                  if (var7) {
                     return;
                  }
               }
            }

            var10000 = var1;
         }

         var10000.setEnabled(false);
      }
   }

   @Override
   public void setKeyBind(int var1) {
      boolean var2 = S;
      w8 var10000 = this;
      if (!var2) {
         if (this.b() && var1 != this.getKeyBind()) {
            this.setEnabled(false);
         }

         var10000 = this;
      }

      var10000.setKeyBind(var1);
   }

   @Override
   public void onEnable() {
      boolean var10000 = S;
      pr var2 = this.f();
      boolean var1 = var10000;
      pr var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.start(this.G);
   }

   @Override
   public void onDisable() {
      boolean var1 = S;

      try {
         label36: {
            pr var2 = this.f();
            if (!var1) {
               if (var2 == null) {
                  break label36;
               }

               var2.stop(this.G);
            }

            if (!var1) {
               return;
            }
         }

         qe.i(qe.i.D);
      } finally {
         this.g = false;
         this.z = 0.0;
      }
   }

   @Override
   public void onTick() {
      boolean var10000 = S;
      Q();
      boolean var1 = var10000;
      w8 var3 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var3 = this;
      }

      pr var2 = var3.u();
      pr var4 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var4 = var2;
      }

      var4.tick(this.G);
   }

   public static boolean t() {
      return qe.q();
   }

   public static boolean P() {
      boolean var0 = S;
      Object var10000 = r;
      if (!var0) {
         if (r == null) {
            return false;
         }

         var10000 = r.F.getValue();
      }

      boolean var1 = (Boolean)var10000;
      return var0 ? var1 : var1;
   }

   public static boolean m() {
      boolean var0 = S;
      Object var10000 = r;
      if (!var0) {
         if (r == null) {
            return false;
         }

         var10000 = r.X.getValue();
      }

      boolean var1 = (Boolean)var10000;
      return var0 ? var1 : var1;
   }

   public static Input G(Input var0) {
      w8 var2 = r;
      boolean var10000 = S;
      Minecraft var3 = Minecraft.getInstance();
      boolean var1 = var10000;
      if (var2 != null) {
         Minecraft var5 = var3;
         if (!var1) {
            if (var3.gui.screen() != null) {
               return Input.EMPTY;
            }

            var5 = var3;
         }

         if (var5.isWindowActive()) {
            pr var4 = var2.f();
            pr var6 = var4;
            if (!var1) {
               if (var4 == null) {
                  return Input.EMPTY;
               }

               var6 = var4;
            }

            return var6.bodyInput(var0, var2.v.getValue());
         }
      }

      return Input.EMPTY;
   }

   public static Vec2 F(Input var0) {
      boolean var1;
      pr var4;
      label25: {
         w8 var2 = r;
         var1 = S;
         w8 var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               var4 = null;
               break label25;
            }

            var10000 = var2;
         }

         var4 = var10000.f();
      }

      pr var3 = var4;
      var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return Vec2.ZERO;
         }

         var4 = var3;
      }

      return var4.moveVector(var0);
   }

   public static Vec3 Y(float var0, double var1, double var3, boolean var5) {
      boolean var6;
      pr var9;
      label25: {
         w8 var7 = r;
         var6 = S;
         w8 var10000 = var7;
         if (!var6) {
            if (var7 == null) {
               var9 = null;
               break label25;
            }

            var10000 = var7;
         }

         var9 = var10000.f();
      }

      pr var8 = var9;
      var9 = var8;
      if (!var6) {
         if (var8 == null) {
            return Vec3.ZERO;
         }

         var9 = var8;
      }

      return var9.step(var0, t$Input(), var1, var3, var5);
   }

   public static Input t$Input() {
      Options var0 = Minecraft.getInstance().options;
      return new Input(
         var0.keyUp.isDown(),
         var0.keyDown.isDown(),
         var0.keyLeft.isDown(),
         var0.keyRight.isDown(),
         var0.keyJump.isDown(),
         var0.keyShift.isDown(),
         var0.keySprint.isDown()
      );
   }

   public static Input S() {
      w8 var1 = r;
      boolean var10000 = S;
      Minecraft var2 = Minecraft.getInstance();
      boolean var0 = var10000;
      if (var1 != null) {
         Minecraft var4 = var2;
         if (!var0) {
            if (var2.gui.screen() != null) {
               return Input.EMPTY;
            }

            var4 = var2;
         }

         if (var4.isWindowActive()) {
            pr var3 = var1.f();
            pr var5 = var3;
            if (!var0) {
               if (var3 == null) {
                  return Input.EMPTY;
               }

               var5 = var3;
            }

            return var5.previewBodyInput(t$Input(), var1.v.getValue());
         }
      }

      return Input.EMPTY;
   }

   public static void R() {
      boolean var0 = S;
      w8 var10000 = r;
      if (!var0) {
         if (r == null) {
            return;
         }

         var10000 = r;
      }

      pr var1 = var10000.f();
      pr var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.serverAbilities();
   }

   public static boolean k(double var0) {
      pr var9 = null;
      w8 var3 = r;
      boolean var2 = S;
      Minecraft var4 = Minecraft.getInstance();
      if (var3 != null) {
         int var10000 = (qe.q() ? 1 : 0);
         if (var2) {
            return (var10000 != 0);
         }

         if (var10000 != 0) {
            label113: {
               w8 var6 = var3;
               if (!var2) {
                  if (var3.m.getValue()) {
                     break label113;
                  }

                  var6 = var3;
               }

               double var14;
               var10000 = (var14 = var6.z - 0.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
               if (var2) {
                  return (var10000 != 0);
               }

               if (var10000 <= 0) {
                  return false;
               }
            }

            Minecraft var7 = var4;
            if (!var2) {
               if (var4.gui.screen() != null) {
                  return false;
               }

               var7 = var4;
            }

            if (!var2) {
               if (var7.gui.overlay() != null) {
                  return false;
               }

               var7 = var4;
            }

            int var18 = (var7.isWindowActive() ? 1 : 0);
            if (var2) {
               return (var18 != 0);
            }

            if (var18 != 0) {
               pr var5 = var3.f();
               if (var5 == null) {
                  return false;
               }

               label115: {
                  double var15;
                  var18 = (var15 = var3.z - 0.0) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
                  if (!var2) {
                     if (var18 > 0) {
                        int var12 = (Double.isFinite(var0) ? 1 : 0);
                        if (!var2) {
                           label68:
                           if (var12 != 0) {
                              double var16;
                              var12 = (var16 = var0 - 0.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
                              if (!var2) {
                                 if ((var12 == 0)) {
                                    break label68;
                                 }

                                 var3.z = var5.guidedScroll(var3.z, var0);
                                 gw.a(b(-11375, -12128), b(-11388, -22152), var3.z);
                                 var12 = 1;
                              }

                              return (var12 != 0);
                           }

                           var12 = 0;
                        }

                        return (var12 != 0);
                     }

                     var9 = var5;
                     if (var2) {
                        break label115;
                     }

                     var18 = (var5.scroll(var0, var3.W.getValue(), var3.O.getValue()) ? 1 : 0);
                  }

                  if (var18 == 0) {
                     return false;
                  }

                  var9 = var3.O.getValue();
               }

               boolean var10 = (Boolean)var9;
               if (!var2) {
                  if (!var10) {
                     z var11 = var3.W;
                     double var10001 = var3.W.getValue();
                     double var10002 = var0;
                     if (!var2) {
                        var10002 = var0 > 0.0 ? 1.2 : 0.8333333333333334;
                     }

                     var11.Q(var10001 * var10002);
                  }

                  gw.a(b(-11375, -12128), b(-11369, -23226), var5.speed(var3.W.getValue(), var3.O.getValue()));
                  var10 = true;
               }

               return var10;
            }
         }
      }

      return false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
