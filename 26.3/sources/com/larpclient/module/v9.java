package com.larpclient.module;

import com.google.gson.JsonObject;
import com.larpclient.gw;
import com.larpclient.pk;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.loader.f9;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class v9 extends Module {
   private static v9 n;
   private final i d = this.addSetting(new i("Activation", "Hold each attack/use bind, or click while the module is enabled", "Hold", "Hold", "Automatic"));
   private final com.larpclient.module.q Y = this.addSetting(new com.larpclient.module.q("Left Click", "Repeat attacks", true));
   private final com.larpclient.module.q J;
   private final z a;
   private final z X;
   private final com.larpclient.module.q D;
   private final z m;
   private final z P;
   private final com.larpclient.module.q v;
   private final com.larpclient.module.q S;
   private final com.larpclient.module.q I;
   private final com.larpclient.module.q o;
   private static  boolean i;
   private static Supplier<f9> z;
   private static Supplier<f9> T;
   private f9 c;
   private boolean F;
   private String f;
   private long Q;
   private int B;
   private int W;
   private static  String[] b;
   private static  String[] e;

   public v9() {

      super("AutoClicker", "Clicks attack and use for you at the speed you set", Category.COMBAT, -1);
      boolean var10000 = v4.d;
      this.J = this.addSetting(new com.larpclient.module.q("Right Click", "Repeat item use and placement", false));
      this.a = this.addSetting(new z("CPS", "Maximum left clicks per second", 10.0, 1.0, 20.0, 1.0));
      this.X = this.addSetting(new z("Right CPS", "Maximum right clicks per second", 10.0, 1.0, 20.0, 1.0));
      this.D = this.addSetting(new com.larpclient.module.q("Randomize CPS", "Choose a rate within each button's range after a click", false));
      this.m = this.addSetting(new z("Min CPS", "Minimum left rate, capped by CPS", 8.0, 1.0, 20.0, 1.0));
      boolean var1 = var10000;
      this.P = this.addSetting(new z("Min Right CPS", "Minimum right rate, capped by Right CPS", 8.0, 1.0, 20.0, 1.0));
      this.v = this.addSetting(new com.larpclient.module.q("Only Weapon", "Only click while holding a weapon", false));
      this.S = this.addSetting(new com.larpclient.module.q("Wait Cooldown", "Wait for a fully charged attack", false));
      this.I = this.addSetting(new com.larpclient.module.q("Only Entities", "Left clicks require an entity under your actual aim", false));
      this.o = this.addSetting(new com.larpclient.module.q("Break Blocks", "Keep native continuous mining while aiming at blocks", true));
      this.f = "Waiting for input";
      n = this;
      this.a.N(this.Y::getValue);
      this.X.N(this.J::getValue);
      this.m.N(() -> {
         boolean var1x = v4.d;
         Boolean var10000x = this.Y.getValue();
         if (!var1x) {
            if (!var10000x) {
               return false;
            }

            var10000x = this.D.getValue();
         }

         boolean var2 = var10000x;
         return var1x ? var2 : var2;
      });
      this.P.N(() -> {
         boolean var1x = v4.d;
         Object var10000x = this.J;
         if (!var1x) {
            if (!this.J.getValue()) {
               return false;
            }

            var10000x = this.D.getValue();
         }

         boolean var2 = (Boolean)var10000x;
         return var1x ? var2 : var2;
      });
      this.S.N(this.Y::getValue);
      this.I.N(this.Y::getValue);
      this.o.N(() -> {
         boolean var1x = v4.d;
         Object var10000x = this.Y;
         if (!var1x) {
            if (!this.Y.getValue()) {
               return false;
            }

            var10000x = this.I.getValue();
         }

         boolean var2 = (Boolean)var10000x;
         return var1x ? var2 : !var2;
      });

      for (p var3 : this.getSettings()) {
         var3.h(var1x -> this.O());
         if (var1) {
            break;
         }
      }
   }

   public static v9 D() {
      return n;
   }

   public static void Z(JsonObject var0) {
      boolean var1 = v4.d;
      JsonObject var10000 = var0;
      if (!var1) {
         if (var0.has("Right CPS")) {
            return;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (!var10000.has("CPS")) {
            return;
         }

         var10000 = var0;
      }

      var10000.add("Right CPS", var0.get("CPS").deepCopy());
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M);
   }

   public List<p<?>> i() {
      return List.of(this.d, this.Y, this.J, this.v);
   }

   public List<p<?>> N() {
      return List.of(this.a, this.X, this.D, this.m, this.P, this.S);
   }

   public List<p<?>> v() {
      return List.of(this.I, this.o);
   }

   private boolean h() {
      boolean var1 = v4.d;
      v9 var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.D() == null) {
            return false;
         }

         var10000 = this;
      }

      if (var10000.isInGame()) {
         Minecraft var2 = mc;
         if (!var1) {
            if (mc.gameMode == null) {
               return false;
            }

            var2 = mc;
         }

         label88: {
            LocalPlayer var3 = var2.player;
            if (!var1) {
               if (!var2.player.isAlive()) {
                  return false;
               }

               var4 = mc;
               if (var1) {
                  break label88;
               }

               var3 = mc.player;
            }

            if (var3.isSpectator()) {
               return false;
            }

            var4 = mc;
         }

         if (!var1) {
            if (!var4.isWindowActive()) {
               return false;
            }

            var4 = mc;
         }

         if (!var1) {
            if (((Minecraft)var4).gui.screen() != null) {
               return false;
            }

            var4 = mc;
         }

         if (!var1) {
            if (((Minecraft)var4).gui.overlay() != null) {
               return false;
            }

            var4 = this.v.getValue();
         }

         boolean var5 = (Boolean)var4;
         if (var1) {
            return var5;
         }

         if (!var5) {
            return true;
         }

         boolean var6 = ve.w();
         if (var1) {
            return var6;
         }

         if (var6) {
            return true;
         }
      }

      return false;
   }

   public boolean c() {
      boolean var1 = v4.d;
      Object var10000 = this;
      if (!var1) {
         if (!this.h()) {
            return false;
         }

         var10000 = this.Y.getValue();
      }

      boolean var2 = (Boolean)var10000;
      if (!var1) {
         if (!var2) {
            return false;
         }

         var2 = mc.player.getMainHandItem().has(DataComponents.PIERCING_WEAPON);
      }

      return var1 ? var2 : !var2;
   }

   public boolean S() {
      boolean var1 = v4.d;
      Object var10000 = this;
      if (!var1) {
         if (!this.h()) {
            return false;
         }

         var10000 = this.J.getValue();
      }

      boolean var2 = (Boolean)var10000;
      return var1 ? var2 : var2;
   }

   public boolean Y() {
      return this.F;
   }

   private boolean G(boolean var1) {
      boolean var2 = v4.d;
      boolean var10000 = this.d.b("Automatic");
      if (!var2) {
         if (!var10000) {
            var10000 = (var1 ? mc.options.keyUse : mc.options.keyAttack).isDown();
            if (var2) {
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

   private boolean P() {
      boolean var1 = v4.d;
      boolean var10000 = pk.A(b(-17748, -28428));
      if (!var1) {
         var10000 = var10000 || qe.E() != qe.i.K;
      }

      return var10000;
   }

   private boolean M(boolean var1) {
      net.minecraft.client.Minecraft var5 = null;
      boolean var2;
      v9 var3;
      label78: {
         label77: {
            var2 = v4.d;
            boolean var10000 = var1;
            if (!var2) {
               if (var1) {
                  if (!this.S()) {
                     return false;
                  }
                  break label77;
               }

               var3 = this;
               if (var2) {
                  break label78;
               }

               var10000 = this.c();
            }

            if (!var10000) {
               return false;
            }
         }

         var3 = this;
      }

      boolean var4 = var3.G(var1);
      if (!var2) {
         if (!var4) {
            return false;
         }

         var4 = q7.n();
      }

      if (!var2) {
         if (!var4) {
            return false;
         }

         var4 = this.P();
      }

      label85: {
         if (!var2) {
            if (var4) {
               return false;
            }

            var5 = mc;
            if (var2) {
               break label85;
            }

            var4 = mc.player.isUsingItem();
         }

         if (var4) {
            return false;
         }

         var5 = mc;
      }

      boolean var6 = var5.player.isHandsBusy();
      if (!var2) {
         if (var6) {
            return false;
         }

         var6 = var1;
      }

      if (var2) {
         return var6;
      }

      if (var6) {
         return true;
      }

      boolean var7 = mc.options.keyUse.isDown();
      return var2 ? var7 : !var7;
   }

   public boolean B() {
      boolean var1 = v4.d;
      v9 var10000 = this;
      if (!var1) {
         if (!this.S()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.d.b("Automatic")) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.P();
      if (!var1) {
         if (var2) {
            return false;
         }

         var2 = q7.n();
      }

      if (!var1) {
         if (!var2) {
            return false;
         }

         var2 = mc.player.isUsingItem();
      }

      return var1 ? var2 : var2;
   }

   @Override
   public void onTick() {

      boolean var12 = false;
      boolean var13 = false;
      boolean var14 = false;
      boolean var1 = v4.d;
      f9 var2 = this.V();
      if (!var1) {
         if (var2 != null) {
            v9 var10000;
            var10000 = this;
            label149:
            if (!var1) {
               label147:
               if (this.h()) {
                  boolean var10 = q7.n();
                  if (!var1) {
                     if (!var10) {
                        break label147;
                     }

                     var10000 = this;
                     if (var1) {
                        break label149;
                     }

                     var10 = this.P();
                  }

                  if (!var10) {
                     long var3 = System.nanoTime();
                     this.f = mc.player.isUsingItem() ? "Using held item" : "Waiting for input";
                     var10000 = this;
                     boolean var10001 = false;
                     if (!var1) {
                        if (!this.M(false)) {
                           var2.clear(false);
                        }

                        var10000 = this;
                        var10001 = true;
                     }

                     if (!var1) {
                        if (!var10000.M(var10001)) {
                           var2.clear(true);
                        }

                        var10000 = this;
                        var10001 = true;
                     }

                     label132: {
                        label157: {
                           var12 = var10000.M(var10001);
                           if (!var1) {
                              if (!var12) {
                                 break label157;
                              }

                              var12 = var2.ready(true, var3);
                           }

                           if (var1) {
                              break label132;
                           }

                           if (var12) {
                              var12 = true;
                              break label132;
                           }
                        }

                        var12 = false;
                     }

                     boolean var5;
                     var5 = var12;
                     var13 = var5;
                     label121:
                     if (!var1) {
                        if (var5) {
                           var13 = var2.preferRight();
                           if (var1) {
                              break label121;
                           }

                           if (var13) {
                              this.N$V();
                              return;
                           }
                        }

                        var13 = false;
                     }

                     boolean var6;
                     var6 = var13;
                     var14 = this.M(false);
                     label114:
                     if (!var1) {
                        if (var14) {
                           var14 = var2.ready(false, var3);
                           if (var1) {
                              break label114;
                           }

                           label110:
                           if (var14) {
                              HitResult var7 = this.U();
                              Object var15 = var7;
                              if (!var1) {
                                 if (var7 instanceof EntityHitResult var8) {
                                    label104: {
                                       label103: {
                                          boolean var16 = this.S.getValue();
                                          if (!var1) {
                                             if (!var16) {
                                                break label103;
                                             }

                                             var16 = q7.L();
                                          }

                                          if (!var16) {
                                             break label104;
                                          }
                                       }

                                       Entity var9 = var8.getEntity();
                                       q7.I(this, var9, mc.player.entityInteractionRange(), this.S.getValue(), () -> {
                                          boolean var2x = v4.d;
                                          v9 var10000x = this;
                                          if (!var2x) {
                                             if (!this.M(false)) {
                                                return false;
                                             }

                                             var10000x = this;
                                          }

                                          HitResult var4 = var10000x.U();
                                          HitResult var5x = var4;
                                          if (!var2x) {
                                             if (!(var4 instanceof EntityHitResult)) {
                                                return false;
                                             }

                                             var5x = var4;
                                          }

                                          EntityHitResult var3x = (EntityHitResult)var5x;
                                          return var3x.getEntity() == var9;
                                       }, 1, () -> this.f(false), var1x -> this.f = "Waiting: " + var1x);
                                       var6 = true;
                                       if (!var1) {
                                          break label110;
                                       }
                                    }

                                    this.f = "Waiting for attack cooldown";
                                    if (!var1) {
                                       break label110;
                                    }
                                 }

                                 var15 = var7;
                              }

                              if (!var1) {
                                 if (var15.getType() != Type.MISS) {
                                    break label110;
                                 }

                                 var15 = this.I.getValue();
                              }

                              var14 = (Boolean)var15;
                              if (var1) {
                                 break label114;
                              }

                              if (!var14) {
                                 q7.j(this, () -> this.h(() -> {
                                    mc.startAttack();
                                    this.f(false);
                                 }), () -> {
                                    boolean var1x;
                                    v9 var2x;
                                    label49: {
                                       var1x = v4.d;
                                       Object var10000x = this;
                                       if (!var1x) {
                                          if (!this.M(false)) {
                                             return false;
                                          }

                                          var2x = this;
                                          if (var1x) {
                                             break label49;
                                          }

                                          var10000x = this.I.getValue();
                                       }

                                       if ((Boolean)var10000x) {
                                          return false;
                                       }

                                       var2x = this;
                                    }

                                    Object var3x = var2x.U();
                                    if (!var1x) {
                                       if (var3x.getType() != Type.MISS) {
                                          return false;
                                       }

                                       var3x = this.S.getValue();
                                    }

                                    boolean var4 = (Boolean)var3x;
                                    if (var1x) {
                                       return var4;
                                    }

                                    if (!var4) {
                                       return true;
                                    }

                                    var4 = q7.L();
                                    return var1x ? var4 : var4;
                                 });
                                 var6 = true;
                              }
                           }
                        }

                        var14 = var5;
                     }

                     if (!var1) {
                        if (!var14) {
                           return;
                        }

                        var14 = var6;
                     }

                     if (!var14) {
                        this.N$V();
                     }

                     return;
                  }
               }

               this.O();
               var10000 = this;
            }

            var10000.f = "Paused: camera or input unavailable";
            return;
         }

         this.O();
         this.f = "Waiting for the feature to load";
      }
   }

   private void N$V() {
      q7.j(this, () -> this.h(() -> {
         mc.startUseItem();
         this.f(true);
      }), () -> this.M(true));
   }

   public void c(Consumer<Boolean> var1, boolean var2) {
      boolean var3 = v4.d;
      v9 var10000 = this;
      if (!var3) {
         if (!this.c()) {
            var1.accept(var2);
            return;
         }

         var10000 = this;
      }

      var10000.h(() -> {
         boolean var4;
         label32: {
            label35: {
               boolean var2x = v4.d;
               Object var10000x = this;
               if (!var2x) {
                  if (!this.M(false)) {
                     break label35;
                  }

                  var10000x = this.o.getValue();
               }

               if (!var2x) {
                  if (!(Boolean)var10000x) {
                     break label35;
                  }

                  var10000x = this.I.getValue();
               }

               if (!(Boolean)var10000x && mc.hitResult.getType() == Type.BLOCK) {
                  var4 = true;
                  break label32;
               }
            }

            var4 = false;
         }

         boolean var3x = var4;
         var1.accept(var3x);
         if (var3x) {
            this.f = "Mining";
         }
      });
   }

   private void h(Runnable var1) {
      HitResult var2 = mc.hitResult;
      boolean var3 = this.F;
      mc.hitResult = this.U();
      this.F = true;

      try {
         var1.run();
      } finally {
         mc.hitResult = var2;
         this.F = var3;
      }
   }

   private HitResult U() {
      return mc.player.raycastHitResult(1.0F, mc.player);
   }

   private void f(boolean var1) {


      boolean var2;
      long var3;
      double var5;
      double var11;
      label60: {
         boolean var10000 = v4.d;
         var3 = System.nanoTime();
         var2 = var10000;
         var5 = (var1 ? this.X : this.a).getValue();
         boolean var10 = this.D.getValue();
         if (!var2) {
            if (!var10) {
               var11 = var5;
               break label60;
            }

            var10 = var1;
         }

         var11 = (var10 ? this.P : this.m).getValue();
      }

      label50: {
         double var7 = var11;
         f9 var9 = this.D$f9();
         f9 var12 = var9;
         if (!var2) {
            if (var9 == null) {
               break label50;
            }

            var12 = var9;
         }

         var12.completed(var1, var3, var7, var5);
      }

      label44: {
         if (var1) {
            this.W++;
            if (!var2) {
               break label44;
            }
         }

         this.B++;
      }

      this.f = var1 ? "Using" : "Clicking";
      if (!var2) {
         if (var3 - this.Q < 1000000000L) {
            return;
         }

         this.Q = var3;
      }

      gw.a("AutoClicker", "Native clicks: left={}, right={}; activation={}", this.B, this.W, this.d.getValue());
   }

   private void O() {
      boolean var1 = v4.d;
      f9 var2 = this.D$f9();
      if (!var1) {
         if (var2 != null) {
            var2.clear();
         }

         q7.y(this);
      }
   }

   private f9 V() {
      boolean var1 = v4.d;
      f9 var2;
      if (i) {
         var2 = z;
         if (!var1) {
            if (z == null) {
               return null;
            }

            var2 = z.get();
         }

         var2 = var2;
      } else {
         var2 = this.H();
      }

      return var2;
   }

   private f9 D$f9() {
      boolean var1 = v4.d;
      f9 var2;
      if (i) {
         var2 = T;
         if (!var1) {
            if (T == null) {
               return null;
            }

            var2 = T.get();
         }

         var2 = var2;
      } else {
         var2 = this.H();
      }

      return var2;
   }

   private f9 H() {
      boolean var1 = v4.d;
      v9 var10000 = this;
      if (!var1) {
         if (this.c == null) {
            this.c = new com.larpclient.loader.features.q2.u();
         }

         var10000 = this;
      }

      return var10000.c;
   }

   public static void q(Supplier<f9> var0, Supplier<f9> var1) {
      if (!i) {
         throw new IllegalStateException("The streamed AutoClicker host requires its bootstrap marker");
      }

      z = Objects.requireNonNull(var0);
      T = Objects.requireNonNull(var1);
   }

   @Override
   public void onEnable() {
      boolean var10000 = v4.d;
      this.O();
      boolean var1 = var10000;
      f9 var2 = this.D$f9();
      if (!var1) {
         if (var2 != null) {
            var2.reset();
         }

         this.B = this.W = 0;
         this.Q = 0L;
         this.f = "Waiting for input";
         gw.a("AutoClicker", "Enabled: activation={}, left={} CPS, right={} CPS, cooldown={}", this.d.getValue(), this.a.getValue(), this.X.getValue(), this.S.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.O();
      this.f = "Waiting for input";
      gw.a("AutoClicker", "Released pending clicks and button timers");
   }

   @Override
   public String getStatus() {
      return this.f;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
