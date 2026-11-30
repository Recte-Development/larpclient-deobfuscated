package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.pk;
import com.larpclient.qe;
import com.larpclient.qm;
import com.larpclient.loader.nw;
import com.larpclient.loader.features.q5.n1;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec3;

public final class dy extends Module {
   private static dy n;
   private final i B = this.addSetting(new i("Mode", "Native presses real movement keys at normal speed for anti-cheat servers; Fast overrides your speed and will flag on them", "Native", "Native", "Fast"));
   private final z O = this.addSetting(new z("Distance", "Distance to hold from the target center, capped inside actual attack reach", 2.4, 1.5, 3.0, 0.1));
   private final z p = this.addSetting(new z("Speed", "Horizontal orbit speed in blocks per tick", 1.0, 0.1, 1.2, 0.1));
   private final z m = this.addSetting(new z("Radius", "Distance from the target center, capped inside actual attack reach", 1.0, 1.0, 3.0, 0.1));
   private final i d = this.addSetting(new i("Direction", "Starting orbit direction; reverse when the path is blocked", "Clockwise", "Clockwise", "Counterclockwise"));
   private final com.larpclient.module.q i = this.addSetting(new com.larpclient.module.q("Auto Jump", "Jump while orbiting when grounded with clear headroom", false));
   private final com.larpclient.module.q a = this.addSetting(new com.larpclient.module.q("Avoid Edges", "Require ground below the orbit path; sneak pauses automatic movement", true));
   private long I;
   private String X = "Waiting for Kill Aura";
   private static  boolean C;
   private static Supplier<nw> T;
   private static Supplier<nw> s;
   private final nw u;
   private nw k;
   private final nw.i c;
   private static  String[] b;
   private static  String[] e;

   public dy() {
      super("Target Strafe", "Circles around Kill Aura's target for you", Category.MOVEMENT, -1);
      this.u = C ? null : new n1();
      this.k = this.u;
      this.c = new nw.i() {
         private static  String a;

         @Override
         public boolean active() {
            return dy.this.isRuntimeActive();
         }

         @Override
         public boolean fast() {
            return dy.this.d();
         }

         @Override
         public double distance() {
            return dy.this.O.getValue();
         }

         @Override
         public double speed() {
            return dy.this.p.getValue();
         }

         @Override
         public double radius() {
            return dy.this.m.getValue();
         }

         @Override
         public boolean clockwise() {
            return dy.this.d.b(a);
         }

         @Override
         public String direction() {
            return dy.this.d.getValue();
         }

         @Override
         public boolean autoJump() {
            return dy.this.i.getValue();
         }

         @Override
         public boolean avoidEdges() {
            return dy.this.a.getValue();
         }

         @Override
         public LivingEntity availableTarget() {
            return dy.this.S$LivingEntity();
         }

         @Override
         public double reach() {
            return v6.t().O();
         }

         @Override
         public void status(String var1) {
            dy.this.W(var1);
         }

         @Override
         public void diagnostic(String var1) {
            dy.this.R(var1);
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }
      };
      n = this;
      this.O.N(() -> {
         boolean var1 = d0.Q;
         boolean var10000 = this.d();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.p.N(this::d);
      this.m.N(this::d);
   }

   private boolean d() {
      return this.B.b("Fast");
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M, y.U);
   }

   @Override
   public String getStatus() {
      boolean var1 = d0.Q;
      dy var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return "Inactive";
         }

         var10000 = this;
      }

      return var10000.X;
   }

   private nw S() {
      boolean var1 = d0.Q;
      if (!C) {
         return this.u;
      }

      nw var3;
      label31: {
         var3 = T;
         if (!var1) {
            if (T == null) {
               var3 = null;
               break label31;
            }

            var3 = T.get();
         }

         var3 = var3;
      }

      nw var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != this.k) {
            this.k = var2;
            if (var1) {
               return var2;
            }

            if (var2 != null) {
               gw.a("TargetStrafe", "Orbit attached in {} mode", this.B.getValue());
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private nw U() {
      boolean var1 = d0.Q;
      if (!C) {
         return this.u;
      }

      nw var3;
      label36: {
         var3 = s;
         if (!var1) {
            if (s == null) {
               var3 = null;
               break label36;
            }

            var3 = s.get();
         }

         var3 = var3;
      }

      nw var2 = var3;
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
         return var3 == this.k ? var2 : null;
      }
   }

   public static void l(Supplier<nw> var0, Supplier<nw> var1) {
      if (!C) {
         throw new IllegalStateException("The streamed Target Strafe host requires its bootstrap marker");
      }

      T = Objects.requireNonNull(var0);
      s = Objects.requireNonNull(var1);
   }

   @Override
   public void onEnable() {
      boolean var1 = d0.Q;
      nw var2 = this.U();
      if (!var1) {
         if (var2 != null) {
            var2.reset();
         }

         this.W("Waiting for Kill Aura");
         gw.a(
            "TargetStrafe",
            "Enabled: mode={}, distance={}, fast speed={} blocks/tick, fast radius={}, auto jump={}, edge checks={}",
            this.B.getValue(),
            this.O.getValue(),
            this.p.getValue(),
            this.m.getValue(),
            this.i.getValue(),
            this.a.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      boolean var1 = d0.Q;
      nw var2 = this.U();
      if (!var1) {
         if (var2 != null) {
            var2.reset();
         }

         this.W("Inactive");
      }
   }

   private void W(String var1) {
      boolean var2 = d0.Q;
      dy var10000 = this;
      if (!var2) {
         if (!this.X.equals(var1)) {
            this.R(var1);
         }

         var10000 = this;
      }

      var10000.X = var1;
   }

   private void R(String var1) {
      boolean var2 = d0.Q;
      long var3 = System.nanoTime();
      if (!var2) {
         if (var3 - this.I < 1000000000L) {
            return;
         }

         gw.a("TargetStrafe", "{}", var1);
      }

      this.I = var3;
   }

   @Override
   public void onTick() {
      boolean var1 = d0.Q;
      nw var2 = this.S();
      if (!var1) {
         if (var2 == null) {
            this.W("Waiting for the feature to load");
            return;
         }

         var2.tick(this.c);
      }
   }

   private LivingEntity S$LivingEntity() {
      net.minecraft.client.Minecraft var10 = null;
      boolean var14 = false;
      net.minecraft.world.entity.LivingEntity var19 = null;
      boolean var1 = d0.Q;
      dy var10000 = this;
      if (!var1) {
         label251:
         if (this.isInGame()) {
            label265: {
               boolean var9 = pk.G();
               if (!var1) {
                  if (!var9) {
                     break label251;
                  }

                  var10 = mc;
                  if (var1) {
                     break label265;
                  }

                  var9 = mc.isWindowActive();
               }

               if (!var9) {
                  break label251;
               }

               var10 = mc;
            }

            if (!var1) {
               if (var10.gui.screen() != null) {
                  break label251;
               }

               var10 = mc;
            }

            if (!var1) {
               if (var10.isPaused()) {
                  break label251;
               }

               var10 = mc;
            }

            label267: {
               LocalPlayer var2;
               ds var4;
               d0 var5;
               label233: {
                  var2 = var10.player;
                  dc var3 = dc.j();
                  var4 = ds.e();
                  var5 = d0.Z();
                  dc var11 = var3;
                  if (!var1) {
                     if (var3 == null) {
                        break label233;
                     }

                     var11 = var3;
                  }

                  if (var11.j$Z()) {
                     break label267;
                  }
               }

               label225: {
                  ds var12 = var4;
                  if (!var1) {
                     if (var4 == null) {
                        break label225;
                     }

                     var12 = var4;
                  }

                  if (var12.H()) {
                     break label267;
                  }
               }

               label217: {
                  label268: {
                     d0 var13 = var5;
                     if (!var1) {
                        if (var5 == null) {
                           break label268;
                        }

                        var13 = var5;
                     }

                     var14 = var13.T();
                     if (var1) {
                        break label217;
                     }

                     if (var14) {
                        break label267;
                     }
                  }

                  var14 = qm.Y();
               }

               label206:
               if (!var14) {
                  qe.i var15 = qe.E$qei();
                  if (!var1) {
                     if (var15 == qe.i.O) {
                        break label206;
                     }

                     var15 = qe.E$qei();
                  }

                  if (!var1) {
                     if (var15 == qe.i.C) {
                        break label206;
                     }

                     var15 = qe.E$qei();
                  }

                  if (!var1) {
                     if (var15 == qe.i.d) {
                        break label206;
                     }

                     var15 = qe.E$qei();
                  }

                  if (var15 != qe.i.r) {
                     label270: {
                        LocalPlayer var16 = var2;
                        if (!var1) {
                           if (var2.isPassenger()) {
                              break label270;
                           }

                           var16 = var2;
                        }

                        if (!var1) {
                           if (var16.isSpectator()) {
                              break label270;
                           }

                           var16 = var2;
                        }

                        if (!var1) {
                           if (var16.getAbilities().flying) {
                              break label270;
                           }

                           var16 = var2;
                        }

                        label271: {
                           if (!var1) {
                              if (var16.isFallFlying()) {
                                 break label270;
                              }

                              var16 = var2;
                              if (var1) {
                                 break label271;
                              }
                           }

                           if (var16.isInWater()) {
                              break label270;
                           }

                           var16 = var2;
                        }

                        if (!var1) {
                           if (var16.isInLava()) {
                              break label270;
                           }

                           var16 = var2;
                        }

                        if (!var1) {
                           if (var16.onClimbable()) {
                              break label270;
                           }

                           var16 = var2;
                        }

                        label272: {
                           if (!var1) {
                              if (var16.isSleeping()) {
                                 break label270;
                              }

                              var16 = var2;
                              if (var1) {
                                 break label272;
                              }
                           }

                           if (var16.isMobilityRestricted()) {
                              break label270;
                           }

                           var16 = var2;
                        }

                        if (!var1) {
                           if (var16.noPhysics) {
                              break label270;
                           }

                           var16 = var2;
                        }

                        label273: {
                           if (!var1) {
                              if (var16.isUsingItem()) {
                                 break label270;
                              }

                              var16 = var2;
                              if (var1) {
                                 break label273;
                              }
                           }

                           if (var16.isCrouching()) {
                              break label270;
                           }

                           var16 = var2;
                        }

                        int var17 = (var16.isShiftKeyDown() ? 1 : 0);
                        if (!var1) {
                           if (var17 != 0) {
                              break label270;
                           }

                           var17 = (mc.options.keyShift.isDown() ? 1 : 0);
                        }

                        if (!var1) {
                           if (var17 != 0) {
                              break label270;
                           }

                           var17 = (this.d() ? 1 : 0);
                        }

                        label126: {
                           if (!var1) {
                              if (var17 == 0) {
                                 break label126;
                              }

                              var17 = var2.hurtTime;
                           }

                           if (var17 > 0) {
                              this.W("Paused for knockback");
                              return null;
                           }
                        }

                        v6 var6;
                        label120: {
                           var6 = v6.t();
                           v6 var18 = var6;
                           if (!var1) {
                              if (var6 == null) {
                                 var19 = null;
                                 break label120;
                              }

                              var18 = var6;
                           }

                           var19 = var18.J();
                        }

                        LivingEntity var7 = var19;
                        if (!var1) {
                           if (var7 != null) {
                              nw var8 = this.U();
                              if (!var1) {
                                 if (var8 != null && !(var8.ring(var2.getEyePosition(), var7.getBoundingBox(), this.i(), var6.O()) <= 0.0)) {
                                    return var7;
                                 }

                                 this.W("Target is outside vertical attack reach");
                              }

                              return null;
                           }

                           this.W("Waiting for Kill Aura target");
                        }

                        return null;
                     }

                     this.W("Paused for player movement or item use");
                     return null;
                  }
               }
            }

            this.W("Paused for another movement controller");
            return null;
         }

         var10000 = this;
      }

      var10000.W("Waiting for gameplay");
      return null;
   }

   private double i() {
      boolean var1 = d0.Q;
      Object var10000 = this;
      if (!var1) {
         if (this.d()) {
            return this.m.getValue();
         }

         var10000 = this.O.getValue();
      }

      return (Double)var10000;
   }

   public static boolean y() {
      dy var1 = n;
      boolean var0 = d0.Q;
      dy var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      nw var2 = var10000.U();
      if (var2 == null) {
         return false;
      }

      try {
         boolean var5 = var1.isRuntimeActive();
         if (!var0) {
            if (!var5) {
               return false;
            }

            var5 = var2.prepared(var1.c, getMc().player);
         }

         return var0 ? var5 : var5;
      } catch (RuntimeException var4) {
         var1.g("movement ownership", var4);
         return false;
      }
   }

   public static boolean i$Z() {
      dy var1 = n;
      boolean var0 = d0.Q;
      dy var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      boolean var2 = var10000.d();
      if (!var0) {
         if (!var2) {
            return false;
         }

         var2 = y();
      }

      return var0 ? var2 : var2;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static Input i(LocalPlayer var0, Input var1) {
      dy var3 = n;
      boolean var2 = d0.Q;
      dy var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return var1;
         }

         var10000 = var3;
      }

      nw var4 = var10000.U();
      nw var8 = var4;
      label22:
      if (var2) {
         try {
            return var8.assistInput(var3.c, var0, var1);
         } catch (RuntimeException var6) {
            var3.g("input", var6);
            return var1;
         }
      } else {
         if (var4 == null) {
            return var1;
         }

         try {
            var8 = var4;
            break label22;
         } catch (RuntimeException var7) {
            var3.g("input", var7);
            return var1;
         }
      }
   }

   public static boolean g() {
      dy var1 = n;
      boolean var0 = d0.Q;
      dy var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      nw var2 = var10000.U();
      nw var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.usingOrbitInput();
      return var0 ? var4 : var4;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static Vec3 K(LocalPlayer var0, Vec3 var1) {
      dy var3 = n;
      boolean var2 = d0.Q;
      dy var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return var1;
         }

         var10000 = var3;
      }

      nw var4 = var10000.U();
      nw var8 = var4;
      label22:
      if (var2) {
         try {
            return var8.movement(var3.c, var0, var1);
         } catch (RuntimeException var6) {
            var3.g("movement", var6);
            return var1;
         }
      } else {
         if (var4 == null) {
            return var1;
         }

         try {
            var8 = var4;
            break label22;
         } catch (RuntimeException var7) {
            var3.g("movement", var7);
            return var1;
         }
      }
   }

   private void g(String var1, RuntimeException var2) {
      gw.F("TargetStrafe", "Failed during " + var1 + "; disabling and releasing orbit input", var2);
      this.disable();
   }

   public static void S(LocalPlayer var0) {
      dy var2 = n;
      boolean var1 = d0.Q;
      dy var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      if (var10000.isRuntimeActive() && var0 == getMc().player) {
         nw var3 = var2.U();
         nw var4 = var3;
         if (!var1) {
            if (var3 == null) {
               return;
            }

            var4 = var3;
         }

         if (var4.corrected()) {
            gw.C("TargetStrafe", "Position correction while active: mode=" + var2.B.getValue() + ", status=" + var2.X + "; pausing for 20 ticks");
         }

         var2.W("Recovering after position correction");
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
