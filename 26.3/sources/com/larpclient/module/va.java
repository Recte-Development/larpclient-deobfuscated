package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.qe;
import com.larpclient.rj;
import com.larpclient.loader.ns;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

public final class va extends rj.a {
   private static va j;
   private static  boolean H;
   private static Supplier<ns> a;
   private final com.larpclient.module.q Y = this.H("Only On Ground", "Wait while jumping or falling, since the trap cells move with you", true);
   private Object d;
   private Object F;
   private Object h;
   private Object M;
   private int e;
   private int A;
   private BlockPos n;
   private static  String[] b;
   private static  String[] f;

   public va() {
      super("AntiTrap", "Places end crystals next to you so people can't trap you", 1);
      j = this;
      this.z.h(var1 -> {
         rj.A(this);
         this.T();
      });
   }

   public static va y() {
      return j;
   }

   private boolean m(BlockPos var1) {
      boolean var10000 = v4.d;
      ns var3 = j();
      boolean var2 = var10000;
      ns var5 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var5 = var3;
      }

      List var4 = var5.feet(mc.player);
      ns var6 = var3;
      if (!var2) {
         if (!var3.bases(var4).contains(var1)) {
            return false;
         }

         var6 = var3;
      }

      if (!var2) {
         if (!var6.crystalSpot(mc.level, var1)) {
            return false;
         }

         var6 = var3;
      }

      var10000 = var6.covered(var1, var3.trapCells(var4)).stream().anyMatch(var1x -> var3.open(mc.level, var1x));
      return var2 ? var10000 : var10000;
   }

   @Override
   protected void aim(float var1, float var2) {
      va var4;
      label27: {
         boolean var3 = v4.d;
         boolean var10000 = qe.R(qe.i.r);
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
            this.h = mc.player;
            this.M = mc.level;
            this.e = mc.player.tickCount;
            qe.k(qe.i.r);
            if (!var3) {
               return;
            }
         }

         var4 = this;
      }

      var4.T();
   }

   private void T() {
      this.h = this.M = null;
      qe.i(qe.i.r);
   }

   public boolean P() {
      boolean var1 = v4.d;
      va var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      if (var10000.z.b("Visible")) {
         var10000 = mc;
         if (!var1) {
            if (mc.player == null) {
               return false;
            }

            var10000 = (va)this.h;
         }

         if (!var1) {
            if (var10000 != mc.player) {
               return false;
            }

            var10000 = (va)this.M;
         }

         if (var10000 == mc.level) {
            Object var3 = mc.player;
            if (!var1) {
               if (mc.player.tickCount < this.e) {
                  return false;
               }

               var3 = mc.player;
            }

            if (!var1) {
               if (((LocalPlayer)var3).tickCount - this.e > 1) {
                  return false;
               }

               var3 = this.V.getValue();
            }

            label66:
            if (!var1) {
               if ((Boolean)var3) {
                  var3 = mc.player;
                  if (var1) {
                     break label66;
                  }

                  if (mc.player.isUsingItem()) {
                     return false;
                  }
               }

               var3 = this.P.getValue();
            }

            boolean var4 = (Boolean)var3;
            if (var1) {
               return var4;
            }

            if (!var4) {
               return true;
            }

            var4 = mc.options.keyAttack.isDown();
            if (var1) {
               return var4;
            }

            if (!var4) {
               return true;
            }
         }
      }

      return false;
   }

   public float W(float var1) {
      if (this.isRuntimeActive() && qe.E() == qe.i.r && h_.P(h_.d.W)) {
         mc.player.setYHeadRot(mc.player.getYRot());
         return mc.player.getYRot();
      } else {
         return var1;
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.n = null;
      gw.C("AntiTrap", "Trap denial active; opponents within {} blocks, only on ground={}", this.W.getValue(), this.Y.getValue());
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.n = null;
      this.d = this.F = null;
      this.T();
   }

   @Override
   public void onTick() {
      int var15 = 0;
      int var17 = 0;
      boolean var1;
      va var13;
      label134: {
         label133: {
            var1 = v4.d;
            var13 = this;
            if (!var1) {
               rj.A(this);
               if (this.d == mc.level) {
                  var13 = this;
                  if (var1) {
                     break label134;
                  }

                  if (this.F == mc.player) {
                     break label133;
                  }
               }

               this.n = null;
               this.d = mc.level;
               var13 = this;
            }

            var13.F = mc.player;
         }

         var13 = this;
      }

      if (var13.T()) {
         ns var2 = j();
         if (!var1) {
            if (var2 != null) {
               Player var3 = this.f();
               Object var14 = var3;
               if (!var1) {
                  if (var3 == null) {
                     this.n = null;
                     this.c("Waiting for an opponent in range");
                     return;
                  }

                  var14 = this.Y.getValue();
               }

               var15 = (Boolean)var14;
               label117:
               if (!var1) {
                  if (var15 != 0) {
                     var15 = (mc.player.onGround() ? 1 : 0);
                     if (var1) {
                        break label117;
                     }

                     if (var15 == 0) {
                        this.c("Waiting until you land");
                        return;
                     }
                  }

                  var15 = rj.g(Items.END_CRYSTAL, this.J.getValue());
               }

               if (var15 == -1) {
                  this.c("End crystals missing from hotbar");
                  return;
               }

               if (this.n != null) {
                  label107: {
                     ns var16 = var2;
                     ClientLevel var10001 = mc.level;
                     BlockPos var10002 = this.n;
                     if (!var1) {
                        if (var2.crystalSpot(mc.level, this.n)) {
                           var17 = mc.player.tickCount;
                           if (var1) {
                              break label107;
                           }

                           if (mc.player.tickCount - this.A < 10) {
                              this.c("Waiting for crystal spawn");
                              return;
                           }
                        }

                        var16 = var2;
                        var10001 = mc.level;
                        var10002 = this.n;
                     }

                     var17 = (var16.crystalSpot(var10001, var10002) ? 1 : 0);
                  }

                  if (var17 != 0) {
                     gw.C("AntiTrap", "No crystal appeared on {}; retrying", this.n.toShortString());
                  }

                  this.n = null;
               }

               List var4 = var2.feet(mc.player);
               List var5 = var2.trapCells(var4);
               List var6 = var5.stream().filter(var1x -> var2.open(mc.level, var1x)).toList();
               if (var6.isEmpty()) {
                  this.c(var5.stream().anyMatch(rj::K) ? "Trap cells covered" : "Head cells and roof are already blocked");
                  return;
               }

               Vec3 var7 = mc.player.getEyePosition();
               List var8 = var2.candidates(mc.level, var4, var6, var7);
               boolean var18 = var8.isEmpty();
               if (!var1) {
                  if (var18) {
                     this.c(var2.bases(var4).stream().anyMatch(var1x -> var2.crystalSpot(mc.level, var1x)) ? "Crystal bases beside you cover no open trap cell" : "Stand beside obsidian or bedrock so crystals can cover your trap cells");
                     return;
                  }

                  var18 = this.X();
               }

               if (!var18) {
                  return;
               }

               Iterator var9 = var8.iterator();

               while (true) {
                  if (var9.hasNext()) {
                     BlockPos var10 = (BlockPos)var9.next();
                     int var11 = var2.covered(var10, var6).size();
                     if (var1) {
                        break;
                     }

                     boolean var12 = rj.n(this, var10, Items.END_CRYSTAL, this.T.getValue(), this.z.b("Visible"), this.J.getValue(), () -> {
                        boolean var3x = v4.d;
                        va var10000x = this;
                        if (!var3x) {
                           if (!this.X()) {
                              return false;
                           }

                           var10000x = this;
                        }

                        if (!var3x) {
                           if (!var10000x.T(var3)) {
                              return false;
                           }

                           var10000x = this;
                        }

                        boolean var4x = var10000x.m(var10);
                        return var3x ? var4x : var4x;
                     }, () -> true, var4x -> {
                        boolean var5x = v4.d;
                        va var10000x = this;
                        if (!var5x) {
                           this.p(var4x);
                           if (!var4x) {
                              return;
                           }

                           this.n = var10;
                           var10000x = this;
                        }

                        var10000x.A = mc.player.tickCount;
                        gw.C("AntiTrap", "Crystal placed on {} to cover {} open trap cells; nearest opponent {}", var10.toShortString(), var11, var3.getName().getString());
                     });
                     if (var1) {
                        return;
                     }

                     if (var12) {
                        this.c("Preparing crystal placement");
                        return;
                     }

                     if (!var1) {
                        continue;
                     }
                  }

                  this.c("Crystal bases beside you are out of reach or hidden from view");
                  break;
               }

               return;
            }

            this.n = null;
            this.c("Waiting for the feature to load");
         }
      }
   }

   private static ns j() {
      boolean var0 = v4.d;
      ns var1;
      if (H) {
         var1 = a;
         if (!var0) {
            if (a == null) {
               return null;
            }

            var1 = a.get();
         }

         var1 = var1;
      } else {
         var1 = com.larpclient.loader.features.q2.y.a;
      }

      return var1;
   }

   public static void o(Supplier<ns> var0) {
      if (!H) {
         throw new IllegalStateException("The streamed AntiTrap host requires its bootstrap marker");
      }

      a = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String c(int var0, int var1) { return ""; }
}
