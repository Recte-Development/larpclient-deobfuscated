package com.larpclient.module;

import com.larpclient.h_;
import com.larpclient.hy;
import com.larpclient.qe;
import com.larpclient.qm;
import com.larpclient.rj;
import com.larpclient.loader.features.q2.bs;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public final class vi extends rj.a implements hy.v {
   private final hy b = qm.x(this, var1 -> this.addSetting(var1), -1.0, -1.0);
   private static vi j;
   private static  boolean s;
   private static Supplier<com.larpclient.loader.g> m;
   private Object p;
   private Object M;
   private int k;
   private final com.larpclient.module.q h = this.H("Legs", "Place webs at the opponent's feet", true);
   private final com.larpclient.module.q D = this.H("Head", "Place webs at the opponent's head", true);
   private final com.larpclient.module.q q = this.H("Surround", "Web the lower perimeter", false);
   private final com.larpclient.module.q Q = this.H("Upper Surround", "Web the upper perimeter", false);
   private final com.larpclient.module.q E = this.H("Web Predict", "Predict movement unless the target is already in webs", false);
   private final z g = this.d("Predict Ticks", "Ticks of displacement prediction", 2.0, 0.0, 10.0, 0.5);
   private final com.larpclient.module.q R = this.H("Integrate With Trap", "Choose the footprint used by the active AutoTrap", false);
   private final com.larpclient.module.q B = this.H("Auto Sign", "Use ordinary hotbar signs at head positions instead of head webs", false);
   private static  String[] a;
   private static  String[] d;

   @Override
   public hy placementPreview() {
      return this.b;
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.b.onEnable();
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.b.clear();
      this.w();
   }

   public vi() {
      super("AutoWeb", "Places cobwebs on the people you fight");
      j = this;
      this.g.N(this.E::getValue);
      this.z.h(var1 -> {
         rj.A(this);
         this.w();
      });
   }

   public static vi Z() {
      return j;
   }

   @Override
   protected void aim(float var1, float var2) {
      vi var4;
      label27: {
         boolean var3 = v4.d;
         boolean var10000 = qe.R(qe.i.C);
         if (!var3) {
            if (!var10000) {
               return;
            }

            var4 = this;
            if (var3) {
               break label27;
            }

            super.aim(var1, var2);
            var10000 = h_.P(h_.d.W);
         }

         if (var10000) {
            this.p = mc.player;
            this.M = mc.level;
            this.k = mc.player.tickCount;
            qe.k(qe.i.C);
            if (!var3) {
               return;
            }
         }

         var4 = this;
      }

      var4.w();
   }

   private void w() {
      this.p = this.M = null;
      qe.i(qe.i.C);
   }

   public boolean z() {
      vi var5 = null;
      int var4 = 0;
      boolean var1 = v4.d;
      vi var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      if (var10000.z.b("Visible")) {
         label87: {
            var10000 = mc;
            if (!var1) {
               if (mc.player == null) {
                  return false;
               }

               var10000 = this;
               if (var1) {
                  break label87;
               }

               var10000 = (vi)this.p;
            }

            if (var10000 != mc.player) {
               return false;
            }

            var10000 = (vi)this.M;
         }

         if (var10000 == mc.level) {
            label89: {
               label90: {
                  var4 = mc.player.tickCount;
                  vi var10001 = this;
                  if (!var1) {
                     if (mc.player.tickCount < this.k) {
                        return false;
                     }

                     var4 = mc.player.tickCount;
                     if (var1) {
                        break label90;
                     }

                     var10001 = this;
                  }

                  if (var4 - var10001.k > 1) {
                     return false;
                  }

                  var5 = this;
                  if (var1) {
                     break label89;
                  }

                  var4 = this.V.getValue();
               }

               if (var4 != 0) {
                  var5 = mc.player;
                  if (var1) {
                     break label89;
                  }

                  if (mc.player.isUsingItem()) {
                     return false;
                  }
               }

               var5 = this.P.getValue();
            }

            boolean var6 = (Boolean)var5;
            if (var1) {
               return var6;
            }

            if (!var6) {
               return true;
            }

            boolean var7 = mc.options.keyAttack.isDown();
            if (var1) {
               return var7;
            }

            if (!var7) {
               return true;
            }
         }
      }

      return false;
   }

   public float E(float var1) {
      if (this.isRuntimeActive() && qe.E() == qe.i.C && h_.P(h_.d.W)) {
         mc.player.setYHeadRot(mc.player.getYRot());
         return mc.player.getYRot();
      } else {
         return var1;
      }
   }

   @Override
   public void onTick() {

      com.larpclient.module.vi var18 = null;
      com.larpclient.module.vi var20 = null;
      boolean var1;
      boolean var2;
      label194: {
         vi var14;
         label198: {
            boolean var10000 = v4.d;
            this.b.select(null);
            rj.A(this);
            var2 = this.X();
            var1 = var10000;
            boolean var13 = var2;
            if (!var1) {
               if (var2) {
                  break label194;
               }

               var14 = this;
               if (var1) {
                  break label198;
               }

               var13 = this.b.enabled();
            }

            if (!var13) {
               return;
            }

            var14 = this;
         }

         if (!var14.T()) {
            return;
         }
      }

      com.larpclient.loader.g var3 = X();
      if (!var1) {
         if (var3 != null) {
            Player var4 = this.f();
            if (!var1) {
               if (var4 != null) {
                  double var21;
                  ClientLevel var10002;
                  label172: {
                     var10002 = mc.level;
                     Object var10003 = this.E;
                     if (!var1) {
                        if (!this.E.getValue()) {
                           var21 = 0.0;
                           break label172;
                        }

                        var10003 = this.g.getValue();
                     }

                     var21 = (Double)var10003;
                  }

                  List var5;
                  Object var15;
                  var5 = var3.feet(var4, var10002, var21);
                  vb var6 = vb.p$vb();
                  var15 = this;
                  label166:
                  if (!var1) {
                     if (this.R.getValue()) {
                        var15 = var6;
                        if (var1) {
                           break label166;
                        }

                        if (var6 != null) {
                           var15 = var6;
                           if (var1) {
                              break label166;
                           }

                           if (var6.isRuntimeActive()) {
                              var5 = var3.trapFeet(var5, var6.c(var4));
                           }
                        }
                     }

                     var15 = this.B.getValue();
                  }

                  BlockPos var10;
                  label225: {
                     label153: {
                        label152: {
                           label226: {
                              label204: {
                                 Item var7 = (Boolean)var15 ? var3.sign(mc.player) : null;
                                 com.larpclient.loader.g.t var8 = var3.cells(
                                    var5, this.h.getValue(), this.D.getValue(), this.q.getValue(), this.Q.getValue(), var7 != null
                                 );
                                 Item var16 = Items.COBWEB;
                                 if (!var1) {
                                    if (rj.g(Items.COBWEB, this.J.getValue()) != -1) {
                                       for (BlockPos var30 : var8.webs()) {
                                          var10 = var30;
                                          if (var1) {
                                             break label204;
                                          }

                                          label143: {
                                             boolean var17 = var2;
                                             if (!var1) {
                                                if (var2) {
                                                   if (this.S(var10, Items.COBWEB, var4)) {
                                                      break label152;
                                                   }
                                                   break label143;
                                                }

                                                var18 = this;
                                                if (var1) {
                                                   break label225;
                                                }

                                                var17 = this.V(var10, Items.COBWEB);
                                             }

                                             if (var17) {
                                                break label152;
                                             }
                                          }

                                          if (var1) {
                                             break;
                                          }
                                       }
                                    }

                                    var16 = var7;
                                 }

                                 if (var16 != null) {
                                    for (BlockPos var31 : var8.signs()) {
                                       var10 = var31;
                                       if (var1) {
                                          return;
                                       }

                                       label127: {
                                          boolean var19 = var2;
                                          if (!var1) {
                                             if (var2) {
                                                if (this.S(var10, var7, var4)) {
                                                   break label226;
                                                }
                                                break label127;
                                             }

                                             var20 = this;
                                             if (var1) {
                                                break label153;
                                             }

                                             var19 = this.V(var10, var7);
                                          }

                                          if (var19) {
                                             break label226;
                                          }
                                       }

                                       if (var1) {
                                          break;
                                       }
                                    }
                                 }
                              }

                              this.c(rj.g(Items.COBWEB, this.J.getValue()) == -1 ? "Cobwebs missing from hotbar" : "No reachable empty web position: " + rj.I(this));
                              return;
                           }

                           var20 = this;
                           break label153;
                        }

                        var18 = this;
                        break label225;
                     }

                     if (!var1) {
                        var20.b.select(var10);
                        if (!var2) {
                           return;
                        }

                        var20 = this;
                     }

                     var20.c("Preparing sign placement");
                     return;
                  }

                  if (!var1) {
                     var18.b.select(var10);
                     if (!var2) {
                        return;
                     }

                     var18 = this;
                  }

                  var18.c("Preparing web placement");
                  return;
               }

               this.c("Waiting for a target");
            }

            return;
         }

         this.c("Waiting for the feature to load");
      }
   }

   private static com.larpclient.loader.g X() {
      boolean var0 = v4.d;
      com.larpclient.loader.g var1;
      if (s) {
         var1 = m;
         if (!var0) {
            if (m == null) {
               return null;
            }

            var1 = m.get();
         }

         var1 = var1;
      } else {
         var1 = bs.D;
      }

      return var1;
   }

   public static void Q(Supplier<com.larpclient.loader.g> var0) {
      if (!s) {
         throw new IllegalStateException("The streamed AutoWeb host requires its bootstrap marker");
      }

      m = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String c(int var0, int var1) { return ""; }
}
