package com.larpclient.loader.features.q2;

import com.larpclient.by;
import com.larpclient.ek;
import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.m3;
import com.larpclient.m_;
import com.larpclient.q7;
import com.larpclient.h_.d;
import com.larpclient.loader.f6;
import com.larpclient.loader.features.q2.k.h;
import com.larpclient.loader.features.q2.n.p;
import com.larpclient.mixin.CombatMinecraftAccessor;
import com.larpclient.mixin.LungeGameModeAccessor;
import com.larpclient.module.Module;
import com.larpclient.module.v6;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class l implements f6 {
   private static final int e = 20;
   private static final long c = 250000000L;
   private static final int r = 20;
   private static final double b = 0.5;
   private com.larpclient.loader.f6.n E;
   private Module B;
   private Minecraft X;
   private com.larpclient.module.i N;
   private com.larpclient.module.z T;
   private com.larpclient.module.z L;
   private com.larpclient.module.z v;
   private m3 a;
   private final com.larpclient.loader.features.q2.n Q = new com.larpclient.loader.features.q2.n();
   private final com.larpclient.loader.features.q2.n.s z = new com.larpclient.loader.features.q2.n.s();
   private String h;
   private long P;
   private LocalPlayer M;
   private ClientLevel Y;
   private Player R;
   private Player O;
   private FishingHook k;
   private ItemStack m = ItemStack.EMPTY;
   private int S = -1;
   private int q = -1;
   private int y;
   private String o = "Enable Kill Aura";
   private static  String[] d;
   private static  String[] f;

   public void attach(com.larpclient.loader.f6.n var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var2 == 0) {
         if (this.E != null) {
            return;
         }

         this.E = var1;
         this.B = var1.module();
         this.X = Minecraft.getInstance();
         this.N = var1.mode();
         this.T = var1.range();
         this.L = var1.delay();
         this.v = var1.timeout();
         var10000 = this;
      }

      var10000.a = new m3(this.B);
   }

   public String status() {
      return this.o;
   }

   public void manualSelection() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var1 == 0) {
         if (this.E == null) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.B.isRuntimeActive()) {
            return;
         }

         this.k("Manual slot selection", false);
         var10000 = this;
      }

      var10000.Q.L(System.nanoTime());
   }

   public boolean holdingRod() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var1 == 0) {
         if (this.E == null) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.B.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.Q.B()) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.a.L();
      return var1 != 0 ? var2 : var2;
   }

   public void yieldForAttack() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var1 == 0) {
         if (!this.holdingRod()) {
            return;
         }

         var10000 = this;
      }

      var10000.k("Your attack", true);
   }

   public double trackingRange() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      Object var10000 = this;
      if (var1 == 0) {
         if (this.E == null) {
            return 0.0;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!((l)var10000).B.isRuntimeActive()) {
            return 0.0;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (((l)var10000).M == null) {
            return 0.0;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (((l)var10000).Q() < 0) {
            return 0.0;
         }

         var10000 = this.T.getValue();
      }

      return (Double)var10000;
   }

   public Vec3 auraAim(LivingEntity var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var2 == 0) {
         if (this.E == null) {
            return null;
         }

         var10000 = this;
      }

      return var10000.B(var1);
   }

   public void modeChanged() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var1 == 0) {
         if (this.E == null) {
            return;
         }

         var10000 = this;
      }

      var10000.k("Mode changed", true);
   }

   public void enable() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var1 == 0) {
         if (this.E == null) {
            return;
         }

         this.M = this.X.player;
         this.Y = this.X.level;
         this.Q.V();
         this.z.f();
         this.f();
         this.o = "Ready";
         var10000 = this;
      }

      var10000.h = null;
      gw.C(
         "RodSwap",
         "Auto Rod enabled; mode={}, range={}, delay={}ms, timeout={}ms",
         new Object[]{this.N.getValue(), this.T.getValue(), ((Double)this.L.getValue()).longValue(), ((Double)this.v.getValue()).longValue()}
      );
   }

   public void disable() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var1 == 0) {
         if (this.E == null) {
            return;
         }

         this.k("Disabled or disconnected", true);
         this.f();
         this.M = null;
         var10000 = this;
      }

      var10000.Y = null;
   }

   private boolean B() {
      boolean var3 = false;
      Minecraft var2 = this.X;
      int var1 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var1 == 0) {
         if (this.M == null) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.M != var2.player) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.Y == null) {
            return false;
         }

         var10000 = this;
      }

      if (var10000.Y == var2.level) {
         label67: {
            var3 = m_.J(var2);
            label44:
            if (var1 == 0) {
               if (!var3) {
                  var3 = m_.R(var2, com.larpclient.qe.i.j);
                  if (var1 != 0) {
                     break label44;
                  }

                  if (!var3) {
                     return false;
                  }
               }

               var10000 = this;
               if (var1 != 0) {
                  break label67;
               }

               var3 = this.M.isSpectator();
            }

            if (var3) {
               return false;
            }

            var10000 = this;
         }

         boolean var5 = var10000.M.isAlive();
         if (var1 != 0) {
            return var5;
         }

         if (var5) {
            return true;
         }
      }

      return false;
   }

   private boolean v() {
      KeyMapping[] var2 = this.X.options.keyHotbarSlots;
      int var3 = var2.length;
      int var1 = com.larpclient.loader.features.q2.f.p;
      int var4 = 0;

      boolean var10000;
      while (true) {
         if (var4 < var3) {
            KeyMapping var5 = var2[var4];
            if (var1 == 0) {
               var10000 = m_.Y(var5);
               if (var1 != 0) {
                  break;
               }

               if (var10000) {
                  return true;
               }

               var4++;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   private boolean k() {
      int var1;
      l var4;
      label64: {
         var1 = com.larpclient.loader.features.q2.f.p;
         var4 = this;
         if (var1 == 0) {
            if (this.M == null) {
               return false;
            }

            var4 = this;
         }

         if (var1 != 0) {
            return (var4.S != 0);
         }

         if (var4.S >= 0) {
            var4 = this;
            if (var1 != 0) {
               break label64;
            }

            if (this.S < 9) {
               var4 = this;
               break label64;
            }
         }

         return false;
      }

      ItemStack var2 = var4.M.getInventory().getItem(this.S);
      ItemStack var5 = var2;
      if (var1 == 0) {
         if (var2.is(Items.FISHING_ROD)) {
            return false;
         }

         var5 = this.m;
      }

      boolean var6 = ItemStack.isSameItemSameComponents(var5, var2);
      return var1 != 0 ? var6 : var6;
   }

   private boolean i(int var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var2 == 0) {
         if (this.M == null) {
            return false;
         }

         var10000 = this;
      }

      if (var10000.Y != null) {
         if (var2 != 0) {
            return (var1 != 0);
         }

         if (var1 >= 0) {
            if (var2 != 0) {
               return (var1 != 0);
            }

            if (var1 < 9) {
               ItemStack var3 = this.M.getInventory().getItem(var1);
               ItemStack var5 = var3;
               if (var2 == 0) {
                  if (!var3.is(Items.FISHING_ROD)) {
                     return false;
                  }

                  var5 = var3;
               }

               if (var2 == 0) {
                  if (var5.nextDamageWillBreak()) {
                     return false;
                  }

                  var5 = var3;
               }

               boolean var6 = var5.isItemEnabled(this.Y.enabledFeatures());
               if (var2 == 0) {
                  if (!var6) {
                     return false;
                  }

                  var6 = this.M.getCooldowns().isOnCooldown(var3);
               }

               if (var2 != 0) {
                  return var6;
               }

               if (!var6) {
                  return true;
               }

               return false;
            }
         }
      }

      return false;
   }

   private int Q() {
      int var2 = 0;
      int var1 = com.larpclient.loader.features.q2.f.p;

      byte var10000;
      while (true) {
         if (var2 < 9) {
            var10000 = (byte)(this.i(var2) ? 1 : 0);
            if (var1 != 0) {
               break;
            }

            if (var1 != 0) {
               return var10000;
            }

            if (var10000 != 0) {
               return var2;
            }

            var2++;
            if (var1 == 0) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   private boolean w(Entity var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      Entity var10000 = var1;
      if (var2 == 0) {
         if (!(var1 instanceof Player)) {
            return false;
         }

         var10000 = var1;
      }

      Player var3 = (Player)var10000;
      Object var4 = this.M;
      if (var2 == 0) {
         if (!m_.W(this.M, var3)) {
            return false;
         }

         var4 = this.M;
      }

      if (var2 == 0) {
         if (var4.isAlliedTo(var3)) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.isPickable();
      return var2 != 0 ? var5 : var5;
   }

   private static Vec3 L(Entity var0) {
      return var0.position().subtract(var0.xo, var0.yo, var0.zo);
   }

   private double w(Player var1) {
      return by.Z(this.M.getEyePosition(), var1.getBoundingBox());
   }

   private Entity M() {
      com.larpclient.loader.features.q2.k.z var2 = com.larpclient.loader.features.q2.k.H(this.M.getEyePosition(), this.M.getYRot(), this.M.getXRot());
      int var10000 = com.larpclient.loader.features.q2.f.p;
      List var3 = this.Y.getEntities(this.M, this.M.getBoundingBox().inflate((Double)this.T.getValue() + 4.0), var1x -> {
         int var2x = com.larpclient.loader.features.q2.f.p;
         Entity var10000x = var1x;
         if (var2x == 0) {
            if (!var1x.isAlive()) {
               return false;
            }

            var10000x = var1x;
         }

         if (var2x == 0) {
            if (var10000x.isSpectator()) {
               return false;
            }

            var10000x = var1x;
         }

         if (var2x == 0) {
            if (!var10000x.canBeHitByProjectile()) {
               return false;
            }

            var10000x = var1x;
         }

         return var10000x != this.M.getVehicle();
      });
      int var1 = var10000;
      int var4 = 0;

      label52:
      while (var4 < 20) {
         Vec3 var5 = var2.position();
         Vec3 var6 = var2.collisionEnd();
         BlockHitResult var7 = this.Y.clip(new ClipContext(var5, var6, Block.COLLIDER, Fluid.ANY, this.M));
         double var8 = var7.getType() == Type.MISS ? Double.POSITIVE_INFINITY : var5.distanceToSqr(var7.getLocation());
         Entity var10 = null;
         Iterator var11 = var3.iterator();

         while (true) {
            if (var11.hasNext()) {
               Entity var12 = (Entity)var11.next();
               if (var1 != 0) {
                  break;
               }

               label44: {
                  AABB var13 = var12.getBoundingBox()
                     .move(com.larpclient.loader.features.q2.k.N(L(var12), var4))
                     .inflate(com.larpclient.loader.features.q2.k.M(var4));
                  double var14 = com.larpclient.loader.features.q2.k.H(var5, var6, var13);
                  if (var1 == 0) {
                     if (!(var14 < var8)) {
                        break label44;
                     }

                     var8 = var14;
                  }

                  var10 = var12;
               }

               if (var1 == 0) {
                  continue;
               }
            }

            if (var1 != 0) {
               return var10;
            }

            if (var10 == null && var7.getType() == Type.MISS) {
               var2 = var2.next();
               var4++;
               if (var1 == 0) {
                  continue label52;
               }

               return null;
            }
            break;
         }

         return var10;
      }

      return null;
   }

   private String J(Player var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      Player var10000 = var1;
      if (var2 == 0) {
         if (var1.isSpectator()) {
            return "creative or spectator";
         }

         var10000 = var1;
      }

      if (!var10000.isCreative()) {
         l var3 = this;
         if (var2 == 0) {
            if (this.M.connection.getPlayerInfo(var1.getUUID()) == null) {
               return "no player-list entry";
            }

            var3 = this;
         }

         if (var2 == 0) {
            if (var3.M.isAlliedTo(var1)) {
               return "teammate";
            }

            var3 = this;
         }

         Object var4 = var3.M;
         if (var2 == 0) {
            if (!var3.M.canHarmPlayer(var1)) {
               return "teammate";
            }

            var4 = var1;
         }

         if (var2 == 0) {
            if (!var4.isPickable()) {
               return "not attackable";
            }

            var4 = var1;
         }

         return var4.isAttackable() ? "friend" : "not attackable";
      } else {
         return "creative or spectator";
      }
   }

   private void P(String var1) {
      long var3;
      l var6;
      label26: {
         int var10000 = com.larpclient.loader.features.q2.f.p;
         var3 = System.nanoTime();
         int var2 = var10000;
         String var5 = var1;
         if (var2 == 0) {
            if (var1.equals(this.h)) {
               return;
            }

            var6 = this;
            if (var2 != 0) {
               break label26;
            }

            var5 = this.h;
         }

         if (var5 != null && var3 - this.P < 1000000000L) {
            return;
         }

         this.h = var1;
         var6 = this;
      }

      var6.P = var3;
      gw.C("RodSwap", "Waiting: {}", new Object[]{var1});
   }

   private String U(long var1) {
      int var3 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var3 == 0) {
         if (this.M.getMainHandItem().is(Items.FISHING_ROD)) {
            return "Hold your weapon, not the rod";
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (var10000.M.getOffhandItem().is(Items.FISHING_ROD)) {
            return "Move the offhand rod to the hotbar";
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (var10000.M.fishing != null) {
            return "Existing bobber";
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (var10000.Q() < 0) {
            return "No usable rod in hotbar";
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (!var10000.Q.a(var1)) {
            return "Manual slot selection";
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (var10000.v()) {
            return "Manual slot selection";
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (var10000.M.isInWater()) {
            return "In water";
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (!m_.R(var10000.X, this.M)) {
            return "Your hands are busy";
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (m_.O(var10000.X)) {
            return "Your hands are busy";
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (m_.R(var10000.X)) {
            return "Your hands are busy";
         }

         var10000 = this;
      }

      boolean var4 = m3.W(var10000.B);
      if (var3 == 0) {
         if (!var4) {
            return "Another module owns the hotbar";
         }

         var4 = q7.G();
      }

      return var4 ? "Critical hit pending" : null;
   }

   private boolean d(long var1) {
      int var3 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var3 == 0) {
         if (!this.B.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (!var10000.B()) {
            return false;
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (var10000.Q.B()) {
            return false;
         }

         var10000 = this;
      }

      if (var10000.U(var1) == null) {
         label61: {
            boolean var4 = h_.P(com.larpclient.h_.d.X);
            if (var3 == 0) {
               if (!var4) {
                  return false;
               }

               var10000 = this;
               if (var3 != 0) {
                  break label61;
               }

               var4 = m_.Z(this.M);
            }

            if (var4) {
               return false;
            }

            var10000 = this;
         }

         int var6 = ((CombatMinecraftAccessor)var10000.X).larpUseDelay();
         if (var3 != 0) {
            return (var6 != 0);
         }

         if (var6 <= 0) {
            return true;
         }
      }

      return false;
   }

   private Vec3 B(LivingEntity var1) {
      l var10000;
      int var2 = com.larpclient.loader.features.q2.f.p;
      var10000 = this;
      label76:
      if (var2 == 0) {
         if (this.B.isRuntimeActive()) {
            var10000 = this;
            if (var2 != 0) {
               break label76;
            }

            label72:
            if (!this.Q.B()) {
               LivingEntity var11 = var1;
               if (var2 == 0) {
                  if (!(var1 instanceof Player)) {
                     break label72;
                  }

                  var11 = var1;
               }

               Player var3 = (Player)var11;
               if (var2 != 0) {
                  return null;
               }

               if (this.B()) {
                  String var6;
                  label80: {
                     long var4 = System.nanoTime();
                     var6 = this.n(var3, var4);
                     if (var2 == 0) {
                        if (var6 == null) {
                           h var7 = this.p(var3);
                           if (var2 == 0) {
                              if (var7 != null) {
                                 var10000 = this;
                                 if (var2 == 0) {
                                    if (this.O != var3) {
                                       this.O = var3;
                                       this.y = 0;
                                    }

                                    var10000 = this;
                                 }

                                 if (var2 == 0) {
                                    if (++var10000.y > 20) {
                                       gw.C("RodSwap", "Throw at {} did not line up within {} ticks; retrying shortly", new Object[]{var3.getName().getString(), 20});
                                       this.z.f(var4, 250000000L);
                                       this.f();
                                       return null;
                                    }

                                    this.o = "Aiming";
                                    var10000 = this;
                                 }

                                 Vec3 var8 = var10000.M.getEyePosition();
                                 double var9 = Math.max(1.0, var8.distanceTo(var3.getBoundingBox().getCenter()));
                                 return var8.add(Vec3.directionFromRotation(var7.pitch(), var7.yaw()).scale(var9));
                              }

                              this.f();
                              this.P("No rod arc reaches " + var3.getName().getString());
                           }

                           return null;
                        }

                        var10000 = this;
                        if (var2 != 0) {
                           break label80;
                        }

                        this.f();
                     }

                     if (var6.isEmpty()) {
                        return null;
                     }

                     var10000 = this;
                  }

                  var10000.P(var6);
                  return null;
               }
            }
         }

         var10000 = this;
      }

      var10000.f();
      return null;
   }

   private String n(Player var1, long var2) {

      int var4 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var4 == 0) {
         if (!this.z.r(var2)) {
            this.o = "Delay";
            return "";
         }

         var10000 = this;
      }

      if (!(var10000.w(var1) != 0)) {
         return "Kill Aura target " + var1.getName().getString() + " ignored: " + this.J(var1);
      }

      v6 var5 = v6.t();
      if (var5 == null) {
         return "";
      }

      double var6 = this.w(var1);
      double var9 = var6;
      double var10001 = var5.u() + 0.5;
      if (var4 == 0) {
         if (var6 <= var10001) {
            this.o = "Inside sword reach";
            return "";
         }

         var9 = var6;
         var10001 = (Double)this.T.getValue();
      }

      if (var9 > var10001) {
         this.o = "Beyond Range";
         return "";
      }

      String var8 = this.U(var2);
      String var10 = var8;
      if (var4 == 0) {
         if (var8 != null) {
            this.o = var8;
         }

         var10 = var8;
      }

      return var10;
   }

   private h p(Player var1) {
      h var8 = null;
      int var10000 = com.larpclient.loader.features.q2.f.p;
      Vec3 var3 = this.M.getEyePosition();
      Vec3 var4 = var1.getBoundingBox().getCenter();
      Vec3 var5 = L(var1);
      int var2 = var10000;
      h var6 = com.larpclient.loader.features.q2.k.K(var3, var4, 20);
      int var7 = 0;

      while (true) {
         if (var7 < 2) {
            var8 = var6;
            if (var2 != 0 || var2 != 0) {
               break;
            }

            if (var6 != null) {
               var6 = com.larpclient.loader.features.q2.k.K(var3, var4.add(com.larpclient.loader.features.q2.k.N(var5, var6.ticks())), 20);
               var7++;
               if (var2 == 0) {
                  continue;
               }
            }
         }

         var8 = var6;
         break;
      }

      return var8;
   }

   private void f() {
      this.O = null;
      this.y = 0;
   }

   public void beforeInput() {
      net.minecraft.world.entity.@org.jspecify.annotations.Nullable Entity var9 = null;
      com.larpclient.loader.features.q2.n var13 = null;
      int var12 = 0;
      FishingHook var8 = null;
      int var1 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var1 == 0) {
         if (this.E == null) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.B.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      label305: {
         label304: {
            if (var1 == 0) {
               if (var10000.M == this.X.player) {
                  var10000 = this;
                  if (var1 != 0) {
                     break label305;
                  }

                  if (this.Y == this.X.level) {
                     break label304;
                  }
               }

               this.k("World changed", false);
               this.z.f();
               this.f();
               this.M = this.X.player;
               var10000 = this;
            }

            var10000.Y = this.X.level;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.B()) {
            this.k("Paused", true);
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.v()) {
            this.k("Manual slot selection", false);
            this.Q.L(System.nanoTime());
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.Q.B()) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.a.L()) {
            this.k("Slot ownership changed", false);
            this.Q.L(System.nanoTime());
            return;
         }

         var10000 = this;
      }

      label255:
      if (var1 == 0) {
         if (var10000.k()) {
            var10000 = this;
            if (var1 != 0) {
               break label255;
            }

            if (this.i(this.q)) {
               var10000 = this;
               if (var1 != 0) {
                  break label255;
               }

               if (m3.W(this.B)) {
                  var10000 = this;
                  if (var1 != 0) {
                     break label255;
                  }

                  if (m_.R(this.X, this.M)) {
                     var10000 = this;
                     if (var1 != 0) {
                        break label255;
                     }

                     if (!m_.R(this.X)) {
                        var10000 = this;
                        if (var1 != 0) {
                           break label255;
                        }

                        label259:
                        if (!m_.O(this.X)) {
                           var10000 = this;
                           label283:
                           if (var1 == 0) {
                              if (this.X.options.keyAttack.isDown()) {
                                 var10000 = this;
                                 if (var1 != 0) {
                                    break label283;
                                 }

                                 if (this.X.hitResult != null) {
                                    var10000 = this;
                                    if (var1 != 0) {
                                       break label283;
                                    }

                                    if (this.X.hitResult.getType() == Type.BLOCK) {
                                       break label259;
                                    }
                                 }
                              }

                              var10000 = this;
                           }

                           if (var1 == 0) {
                              if (!(var10000.w(this.R) != 0)) {
                                 this.k("Target unavailable", true);
                                 return;
                              }

                              var10000 = this;
                           }

                           label346: {
                              FishingHook var2;
                              var2 = var10000.M.fishing;
                              var8 = var2;
                              label243:
                              if (var1 == 0) {
                                 if (var2 != null) {
                                    var8 = var2;
                                    if (var1 == 0) {
                                       if (var2.getPlayerOwner() != this.M) {
                                          break label346;
                                       }

                                       var8 = var2;
                                    }

                                    if (var1 == 0) {
                                       if (var8.level() != this.Y) {
                                          break label346;
                                       }

                                       var8 = var2;
                                    }

                                    if (var1 != 0) {
                                       break label243;
                                    }

                                    if (var8.isRemoved()) {
                                       break label346;
                                    }
                                 }

                                 var8 = this.k;
                              }

                              label225:
                              if (var1 == 0) {
                                 if (var8 != null) {
                                    var8 = var2;
                                    if (var1 != 0) {
                                       break label225;
                                    }

                                    if (var2 != null) {
                                       var8 = var2;
                                       if (var1 != 0) {
                                          break label225;
                                       }

                                       if (var2 != this.k) {
                                          this.k("Bobber replaced", true);
                                          return;
                                       }
                                    }
                                 }

                                 var8 = var2;
                              }

                              label215:
                              if (var1 == 0) {
                                 if (var8 != null) {
                                    var8 = this.k;
                                    if (var1 != 0) {
                                       break label215;
                                    }

                                    if (this.k == null) {
                                       this.k = var2;
                                       gw.a("RodSwap", "Owned bobber observed; entity={}", new Object[]{this.k.getId()});
                                    }
                                 }

                                 var8 = var2;
                              }

                              label208: {
                                 if (var1 == 0) {
                                    if (var8 == null) {
                                       var9 = null;
                                       break label208;
                                    }

                                    var8 = var2;
                                 }

                                 var9 = var8.getHookedIn();
                              }

                              Entity var3;
                              label202: {
                                 label324: {
                                    var3 = var9;
                                    FishingHook var10 = var2;
                                    if (var1 == 0) {
                                       if (var2 == null) {
                                          break label324;
                                       }

                                       var10 = var2;
                                    }

                                    if (var1 == 0) {
                                       if (var10.tickCount <= 2) {
                                          break label324;
                                       }

                                       var10 = var2;
                                    }

                                    double var11 = var10.position().subtract(this.R.getBoundingBox().getCenter()).dot(var2.getDeltaMovement());
                                    if (var1 == 0) {
                                       if (!(var11 > 0.0)) {
                                          break label324;
                                       }

                                       var11 = var2.distanceToSqr(this.R);
                                    }

                                    double var17;
                                    var12 = (var17 = var11 - 2.25) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
                                    if (var1 != 0) {
                                       break label202;
                                    }

                                    if (var12 > 0) {
                                       var12 = 1;
                                       break label202;
                                    }
                                 }

                                 var12 = 0;
                              }

                              int var4;
                              boolean var15;
                              long var10001;
                              boolean var10002;
                              boolean var10003;
                              label180: {
                                 label179: {
                                    var4 = var12;
                                    var13 = this.Q;
                                    var10001 = System.nanoTime();
                                    var10002 = var2 != null;
                                    var10003 = var3 == this.R;
                                    Entity var10004 = var3;
                                    if (var1 == 0) {
                                       if (var3 == null) {
                                          break label179;
                                       }

                                       var10004 = var3;
                                    }

                                    if (var10004 != this.R) {
                                       var15 = true;
                                       break label180;
                                    }
                                 }

                                 var15 = false;
                              }

                              boolean var16;
                              label171: {
                                 label325: {
                                    FishingHook var10005 = var2;
                                    if (var1 == 0) {
                                       if (var2 == null) {
                                          break label325;
                                       }

                                       var10005 = var2;
                                    }

                                    var16 = var10005.onGround();
                                    if (var1 != 0) {
                                       break label171;
                                    }

                                    if (var16) {
                                       var16 = true;
                                       break label171;
                                    }
                                 }

                                 var16 = false;
                              }

                              p var5 = var13.v(var10001, var10002, var10003, var15, var16, (var4 != 0));
                              p var14 = var5;
                              if (var1 == 0) {
                                 if (var5 == p.l) {
                                    this.k(var3 == this.R ? "Hit" : "Missed or timed out", true);
                                    if (var1 == 0) {
                                       return;
                                    }
                                 }

                                 var14 = var5;
                              }

                              if (var14 == p.j) {
                                 this.o = "Player hooked";
                              }

                              return;
                           }

                           this.k("Bobber unavailable", true);
                           return;
                        }
                     }
                  }
               }
            }
         }

         var10000 = this;
      }

      var10000.k("Your input takes priority", true);
   }

   public void tick() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var1 == 0) {
         if (this.E == null) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.B()) {
            this.k("Paused", true);
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.Q.B()) {
            v6 var2 = v6.t();
            if (var1 == 0) {
               label92:
               if (var2 != null) {
                  v6 var9 = var2;
                  if (var1 == 0) {
                     if (!var2.isRuntimeActive()) {
                        break label92;
                     }

                     var9 = var2;
                  }

                  label113: {
                     LivingEntity var4 = var9.J();
                     if (var1 == 0) {
                        if (var4 instanceof Player var3 && var1 == 0) {
                           if (this.O != var3) {
                              return;
                           }

                           long var7 = System.nanoTime();
                           var10000 = this;
                           if (var1 == 0) {
                              if (!this.d(var7)) {
                                 String var8 = this.U(var7);
                                 String var10001 = var8;
                                 if (var1 == 0) {
                                    var10001 = var8 == null ? "Aiming" : var8;
                                 }

                                 this.o = var10001;
                                 return;
                              }

                              var10000 = this;
                           }

                           if (var1 == 0) {
                              if (var10000.M() != var3) {
                                 this.o = "Aiming";
                                 return;
                              }

                              var10000 = this;
                           }

                           int var6 = var10000.Q();
                           q7.j(this.B, () -> this.d(var3, var6), () -> {
                              int var4x = com.larpclient.loader.features.q2.f.p;
                              l var10000x = this;
                              if (var4x == 0) {
                                 if (!this.d(System.nanoTime())) {
                                    return false;
                                 }

                                 var10000x = this;
                              }

                              if (var4x == 0) {
                                 if (!var10000x.i(var6)) {
                                    return false;
                                 }

                                 var10000x = this;
                              }

                              if (var4x == 0) {
                                 if (!(var10000x.w(var3) != 0)) {
                                    return false;
                                 }

                                 var10000x = this;
                              }

                              Object var5 = var10000x.O;
                              if (var4x == 0) {
                                 if (var10000x.O != var3) {
                                    return false;
                                 }

                                 var5 = var2.J();
                              }

                              if (var4x == 0) {
                                 if (var5 != var3) {
                                    return false;
                                 }

                                 var5 = this.M();
                              }

                              return var5 == var3;
                           });
                           return;
                        }

                        var10000 = this;
                        if (var1 != 0) {
                           break label113;
                        }

                        this.f();
                     }

                     if (this.o.equals("Delay")) {
                        return;
                     }

                     var10000 = this;
                  }

                  var10000.o = "No player target";
                  return;
               }

               this.f();
               this.o = "Enable Kill Aura";
            }

            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.Q.x() != n.r.E) {
            return;
         }

         var10000 = this;
      }

      q7.j(var10000.B, this::S, this::W);
   }

   private void d(Player var1, int var2) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      this.S = this.M.getInventory().getSelectedSlot();
      this.m = this.M.getMainHandItem().copy();
      this.q = var2;
      int var3 = var10000;
      this.f();
      if (var3 == 0) {
         if (!this.a.h(this.M, var2)) {
            this.z.f(System.nanoTime(), 250000000L);
            this.k("Hotbar busy", false);
            return;
         }

         this.R = var1;
         this.k = null;
         this.Q.R(System.nanoTime(), ((Double)this.v.getValue()).longValue() * 1000000L, this.N.b("Hook and Reel"));
      }

      boolean var4 = this.X.gameMode.useItem(this.M, InteractionHand.MAIN_HAND).consumesAction();
      if (var3 == 0) {
         if (!var4) {
            this.k("Throw rejected locally", true);
            return;
         }

         ek.m(this.M, InteractionHand.MAIN_HAND);
         ((CombatMinecraftAccessor)this.X).larpUseDelay(4);
         this.o = "Thrown";
         this.h = null;
         gw.C(
            "RodSwap",
            "Throw; mode={}, rodSlot={}, returnSlot={}, target={}, distance={}, yaw={}, pitch={}",
            new Object[]{
               this.N.getValue(),
               var2 + 1,
               this.S + 1,
               this.R.getName().getString(),
               String.format("%.2f", this.w(this.R)),
               String.format("%.1f", this.M.getYRot()),
               String.format("%.1f", this.M.getXRot())
            }
         );
      }
   }

   private boolean W() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var1 == 0) {
         if (!this.B.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.B()) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.Q.x() != n.r.E) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.a.L()) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.k()) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.i(this.q)) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!m3.W(var10000.B)) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!m_.R(var10000.X, this.M)) {
            return false;
         }

         var10000 = this;
      }

      label138: {
         Minecraft var2 = var10000.X;
         if (var1 == 0) {
            if (m_.R(var10000.X)) {
               return false;
            }

            var10000 = this;
            if (var1 != 0) {
               break label138;
            }

            var2 = this.X;
         }

         if (m_.O(var2)) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (m_.Z(var10000.M)) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (((CombatMinecraftAccessor)var10000.X).larpUseDelay() > 0) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.k == null) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.M.fishing != this.k) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.k.getHookedIn() != this.R) {
            return false;
         }

         var10000 = this;
      }

      boolean var4 = var10000.w(this.R);
      return var1 != 0 ? var4 : var4;
   }

   private void S() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      l var10000 = this;
      if (var1 == 0) {
         if (!this.W()) {
            return;
         }

         this.Q.H();
         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.X.gameMode.useItem(this.M, InteractionHand.MAIN_HAND).consumesAction()) {
            this.k("Reel rejected locally", true);
            return;
         }

         ek.m(this.M, InteractionHand.MAIN_HAND);
         ((CombatMinecraftAccessor)this.X).larpUseDelay(4);
         var10000 = this;
      }

      var10000.o = "Reeled";
      gw.a("RodSwap", "Reel requested for confirmed target {}; awaiting bobber removal", new Object[]{this.R.getId()});
   }

   private void k(String var1, boolean var2) {
      int var10 = 0;
      String var13 = null;
      Object var14 = null;
      int var3;
      int var8;
      var8 = com.larpclient.loader.features.q2.f.p;
      q7.y(this.B);
      var3 = var8;
      var8 = (this.Q.B() ? 1 : 0);
      label135:
      if (var3 == 0) {
         if (var8 == 0) {
            var8 = (this.a.k() ? 1 : 0);
            if (var3 != 0) {
               break label135;
            }

            if (var8 == 0) {
               var8 = 0;
               break label135;
            }
         }

         var8 = 1;
      }

      byte var4;
      n.r var5;
      label127: {
         label138: {
            var4 = (byte)var8;
            var5 = this.Q.x();
            l var9 = this;
            if (var3 == 0) {
               if (this.M == null) {
                  break label138;
               }

               var9 = this;
            }

            if (var3 == 0) {
               if (var9.M != this.X.player) {
                  break label138;
               }

               var9 = this;
            }

            if (var3 == 0) {
               if (var9.Y != this.X.level) {
                  break label138;
               }

               var9 = this;
            }

            var10 = (((var9.M.isAlive() ? 1 : 0) != 0) ? 1 : 0);
            if (var3 != 0) {
               break label127;
            }

            if (var10 != 0) {
               var10 = 1;
               break label127;
            }
         }

         var10 = 0;
      }

      byte var6 = var10;
      byte var11 = var6;
      if (var3 == 0) {
         var11 = (byte)(var6 != 0 ? this.M.getInventory().getSelectedSlot() : -1);
      }

      byte var7;
      byte var10002;
      label105: {
         label139: {
            var7 = var11;
            var10002 = (byte)(var2 ? 1 : 0);
            if (var3 == 0) {
               if (var2 == false) {
                  break label139;
               }

               var10002 = var6;
            }

            if (var3 == 0) {
               if (var10002 == 0) {
                  break label139;
               }

               var10002 = (byte)(this.k() ? 1 : 0);
            }

            if (var3 != 0) {
               break label105;
            }

            if (var10002 != 0) {
               var10002 = 1;
               break label105;
            }
         }

         var10002 = 0;
      }

      this.a.g(this.X, (var10002 != 0));
      var11 = var6;
      label89:
      if (var3 == 0) {
         if (var6 != 0 && this.X.gameMode != null) {
            var11 = var7;
            if (var3 != 0) {
               break label89;
            }

            if (var7 != this.M.getInventory().getSelectedSlot()) {
               ((LungeGameModeAccessor)this.X.gameMode).larpSyncCarriedItem();
            }
         }

         var11 = var4;
      }

      if (var3 == 0) {
         if (var11 != 0) {
            this.z.i(System.nanoTime(), ((Double)this.L.getValue()).longValue() * 1000000L);
         }

         this.Q.V();
         this.R = null;
         this.k = null;
         this.m = ItemStack.EMPTY;
         this.S = -1;
         this.q = -1;
         this.o = var1;
         var11 = var4;
      }

      if (var11 != 0) {
         String var10001;
         byte var10005;
         label78: {
            label140: {
               var13 = "RodSwap";
               var10001 = "Throw ended: {} at {}; weapon slot restored={}";
               var14 = new Object[]{var1, var5, null};
               var10005 = var6;
               if (var3 == 0) {
                  if (var6 == 0) {
                     break label140;
                  }

                  var10005 = var7;
               }

               if (var3 != 0) {
                  break label78;
               }

               if (var10005 != this.M.getInventory().getSelectedSlot()) {
                  var10005 = 1;
                  break label78;
               }
            }

            var10005 = 0;
         }

         var14[2] = Boolean.valueOf((var10005 != 0));
         gw.C(var13, var10001, var14);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
