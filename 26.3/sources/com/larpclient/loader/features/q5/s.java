package com.larpclient.loader.features.q5;

import com.larpclient.ek;
import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.m3;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.rj;
import com.larpclient.loader.ub;
import com.larpclient.loader.ub.w;
import com.larpclient.mixin.CombatMinecraftAccessor;
import com.larpclient.mixin.LungeGameModeAccessor;
import com.larpclient.module.Module;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class s implements ub {
   public static final int o = 2;
   public static final long p = 60000L;
   private static final double J = 0.4;
   private static final int i = 512;
   private w y;
   private Module C;
   private Minecraft a;
   private com.larpclient.module.z t;
   private com.larpclient.module.z q;
   private com.larpclient.module.q W;
   private com.larpclient.module.q Q;
   private m3 z;
   private final Map<BlockPos, int[]> L = new HashMap<>();
   private final Map<BlockPos, Long> Z = new HashMap<>();
   private LocalPlayer l;
   private ClientLevel V;
   private BlockPos x;
   private Vec3 v;
   private boolean F;
   private float e;
   private float U;
   private int b;
   private int O;
   private String s = "Ready";
   private static  String[] c;
   private static  String[] d;

   public static int A(double var0, int var2, double var3, int var5) {
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      int var7 = Double.compare(var3, var0);
      boolean var6 = (var10000 != 0);
      var10000 = var7;
      if (!var6) {
         if (var7 != 0) {
            return var7;
         }

         var10000 = var5;
      }

      return Integer.compare(var10000, var2);
   }

   public static boolean h(int var0, boolean var1) {
      boolean var2 = com.larpclient.loader.features.q5.e.d;
      int var10000 = var0;
      if (!var2) {
         if (var0 != 1) {
            if (var2) {
               return (boolean)var1;
            }

            if (var1 == false) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public static boolean t(int var0) {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      int var10000 = var0;
      if (!var1) {
         var10000 = var0 >= 2 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public void attach(w var1) {
      boolean var2 = com.larpclient.loader.features.q5.e.d;
      s var10000 = this;
      if (!var2) {
         if (this.y != null) {
            return;
         }

         this.y = var1;
         this.C = var1.module();
         this.a = Minecraft.getInstance();
         this.t = var1.range();
         this.q = var1.delay();
         this.W = var1.waterlogged();
         this.Q = var1.ignoreOwn();
         var10000 = this;
      }

      var10000.z = new m3(this.C);
   }

   public String status() {
      return this.s;
   }

   public void enable() {
      this.p();
      this.l = this.a.player;
      this.V = this.a.level;
      this.s = "Ready";
      gw.C("AutoDrain", "Enabled; range {}, delay {} ticks, waterlogged={}, ignore own={}", new Object[]{this.t.getValue(), ((Double)this.q.getValue()).intValue(), this.W.getValue(), this.Q.getValue()});
   }

   public void disable() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      s var10000 = this;
      if (!var1) {
         if (this.C == null) {
            return;
         }

         var10000 = this;
      }

      label29:
      if (!var1) {
         if (var10000.F) {
            var10000 = this;
            if (var1) {
               break label29;
            }

            if (this.l != null) {
               var10000 = this;
               if (var1) {
                  break label29;
               }

               if (this.l == this.a.player) {
                  this.z.g(this.a, true);
                  this.l.setYRot(this.e);
                  this.l.setXRot(this.U);
               }
            }
         }

         this.p();
         this.l = null;
         var10000 = this;
      }

      var10000.V = null;
   }

   private void p() {
      q7.y(this.C);
      this.F = false;
      this.x = null;
      this.v = null;
      this.b = 0;
      this.O = 0;
      this.L.clear();
      this.Z.clear();
   }

   private boolean l() {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      com.larpclient.qe.i var2 = qe.E$qei();
      boolean var1 = var10000;
      var10000 = q7.n();
      if (!var1) {
         var10000 = !var10000 || this.a.gui.screen() != null || var2 != com.larpclient.qe.i.K;
      }

      return var10000;
   }

   public void tick() {
      String var13 = null;
      boolean var1;
      s var5;
      label123: {
         label122: {
            var1 = com.larpclient.loader.features.q5.e.d;
            var5 = this;
            if (!var1) {
               if (this.l == this.a.player) {
                  var5 = this;
                  if (var1) {
                     break label123;
                  }

                  if (this.V == this.a.level) {
                     break label122;
                  }
               }

               this.z.g(this.a, false);
               this.p();
               this.y.clearOwnWater();
               this.l = this.a.player;
               var5 = this;
            }

            var5.V = this.a.level;
         }

         var5 = this;
      }

      if (!var1) {
         if (var5.l == null) {
            return;
         }

         var5 = this;
      }

      if (!var1) {
         if (var5.V == null) {
            return;
         }

         var5 = this;
      }

      if (!var1) {
         if (var5.l()) {
            var5 = this;
            if (!var1) {
               if (!this.F) {
                  return;
               }

               var5 = this;
            }

            var5.s = "Paused";
            return;
         }

         this.P(System.currentTimeMillis());
         var5 = this;
      }

      int var6 = var5.b;
      if (!var1) {
         if (var5.b > 0) {
            this.b--;
            return;
         }

         var6 = rj.g(Items.BUCKET, true);
      }

      int var2 = var6;
      int var7 = var2;
      if (!var1) {
         if (var2 == -1) {
            this.k("No empty buckets");
            return;
         }

         var7 = var2;
      }

      ItemStack var3 = var7 == -2 ? this.l.getOffhandItem() : this.l.getInventory().getItem(var2);
      int var8 = var3.getCount();
      int var10001 = this.l.getInventory().getFreeSlot();
      if (!var1) {
         var10001 = var10001 != -1 ? 1 : 0;
      }

      label127: {
         boolean var9 = h(var8, (var10001 != 0));
         if (!var1) {
            if (!var9) {
               this.k("Inventory full");
               return;
            }

            var5 = this;
            if (var1) {
               break label127;
            }

            var9 = this.s();
         }

         if (!var9) {
            label86: {
               s var12 = this;
               if (!var1) {
                  if (this.O <= 0) {
                     var13 = "No water in reach";
                     break label86;
                  }

                  var12 = this;
               }

               var13 = "Drained " + var12.O;
            }

            this.k(var13);
            return;
         }

         var5 = this;
      }

      if (!var1) {
         if (!var5.F) {
            this.F = true;
            this.O = 0;
            this.e = this.l.getYRot();
            this.U = this.l.getXRot();
            gw.a("AutoDrain", "Run started at {}", new Object[]{this.x});
         }

         this.s = "Draining";
         var5 = this;
      }

      float[] var4 = h_.J(var5.l.getEyePosition(), this.v);
      h_.S(this.C, com.larpclient.h_.d.V, var4[0], var4[1], 1.0);
      q7.j(this.C, this::n, this::D);
   }

   private boolean s() {
      double var2 = Math.min((Double)this.t.getValue(), this.l.blockInteractionRange());
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      Vec3 var4 = this.l.getEyePosition();
      int var5 = (int)Math.ceil(var2);
      boolean var1 = (var10000 != 0);
      BlockPos var6 = BlockPos.containing(var4);
      long var7 = System.currentTimeMillis();
      BlockPos var9 = null;
      Vec3 var10 = null;
      double var11 = 0.0;
      Iterator var13 = BlockPos.betweenClosed(var6.offset(-var5, -var5, -var5), var6.offset(var5, var5, var5)).iterator();

      while (true) {
         if (var13.hasNext()) {
            BlockPos var14 = (BlockPos)var13.next();
            if (var1) {
               break;
            }

            if (!this.f(var14, var7)) {
               continue;
            }

            Vec3 var15 = Vec3.atBottomCenterOf(var14).add(0.0, 0.4, 0.0);
            double var16 = var4.distanceTo(var15);
            if (var16 > var2) {
               continue;
            }

            label40: {
               if (var9 != null) {
                  var10000 = A(var16, var14.getY(), var11, var9.getY());
                  if (var1) {
                     break label40;
                  }

                  if (var10000 >= 0) {
                     continue;
                  }
               }

               var10000 = (this.J(var14, var4, var15.subtract(var4), var2) ? 1 : 0);
            }

            if (var10000 == 0) {
               continue;
            }

            var9 = var14.immutable();
            var10 = var15;
            var11 = var16;
            if (!var1) {
               continue;
            }
         }

         this.x = var9;
         this.v = var10;
         break;
      }

      return var9 != null;
   }

   private boolean f(BlockPos var1, long var2) {
      s var10 = null;
      s var11 = null;
      boolean var4 = com.larpclient.loader.features.q5.e.d;
      s var10000 = this;
      if (!var4) {
         if (!this.V.getFluidState(var1).isSourceOfType(Fluids.WATER)) {
            return false;
         }

         var10000 = this;
      }

      BlockState var5 = var10000.V.getBlockState(var1);
      BlockState var8 = var5;
      if (!var4) {
         if (!(var5.getBlock() instanceof BucketPickup)) {
            return false;
         }

         var8 = var5;
      }

      label92: {
         label93: {
            boolean var9 = var8.getBlock() instanceof LiquidBlock;
            if (!var4) {
               label80: {
                  if (!var9) {
                     var10 = this;
                     if (var4) {
                        break label80;
                     }

                     if (!(Boolean)this.W.getValue()) {
                        return false;
                     }
                  }

                  var10 = this;
               }

               if (var4) {
                  break label93;
               }

               var9 = ((s)var10).l.getBoundingBox().intersects(new AABB(var1));
            }

            if (var9) {
               return false;
            }

            var11 = this.Q;
            if (var4) {
               break label92;
            }

            var10 = this.Q.getValue();
         }

         if ((Boolean)var10) {
            var11 = this;
            if (var4) {
               break label92;
            }

            Long var6 = this.y.ownWater(var1);
            if (var6 != null) {
               long var15;
               int var12 = (var15 = var2 - var6 - 120000L) == 0L ? 0 : (var15 < 0L ? -1 : 1);
               if (var4) {
                  return (var12 != 0);
               }

               if (var12 < 0) {
                  return false;
               }
            }
         }

         var11 = this.L.get(var1);
      }

      int[] var7 = (int[])var11;
      int[] var13 = var7;
      if (!var4) {
         if (var7 == null) {
            return true;
         }

         var13 = var7;
      }

      return (boolean)(var4 ? (var13[0] != 0) : !t(var13[0]));
   }

   private boolean J(BlockPos var1, Vec3 var2, Vec3 var3, double var4) {
      Vec3 var7 = var2.add(var3.normalize().scale(var4));
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      BlockHitResult var8 = this.V.clip(new ClipContext(var2, var7, Block.OUTLINE, Fluid.SOURCE_ONLY, this.l));
      boolean var6 = var10000;
      BlockHitResult var9 = var8;
      if (!var6) {
         if (var8.getType() != Type.BLOCK) {
            return false;
         }

         var9 = var8;
      }

      var10000 = var9.getBlockPos().equals(var1);
      return var6 ? var10000 : var10000;
   }

   private boolean D() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      boolean var10000 = this.F;
      if (!var1) {
         label41:
         if (this.F) {
            s var4 = this;
            if (!var1) {
               if (this.x == null) {
                  break label41;
               }

               var4 = this;
            }

            var10000 = var4.l.isUsingItem();
            if (var1) {
               return var10000;
            }

            label34:
            if (!var10000) {
               Object var5 = this;
               if (!var1) {
                  if (!this.z()) {
                     break label34;
                  }

                  var5 = this;
               }

               if (!var1) {
                  if (!((s)var5).V.getFluidState(this.x).isSourceOfType(Fluids.WATER)) {
                     return false;
                  }

                  var5 = this.t.getValue();
               }

               double var2 = Math.min((Double)var5, this.l.blockInteractionRange());
               return this.J(this.x, this.l.getEyePosition(), this.l.getLookAngle(), var2);
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   private boolean z() {
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      int var2 = rj.g(Items.BUCKET, true);
      boolean var1 = (var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (var2 != -2) {
            var10000 = var2;
            if (!var1) {
               if (var2 < 0) {
                  return false;
               }

               var10000 = var2;
            }

            if (var1) {
               return (var10000 != 0);
            }

            if (var10000 != this.l.getInventory().getSelectedSlot()) {
               boolean var5 = m3.W(this.C);
               if (var1) {
                  return var5;
               }

               if (!var5) {
                  return false;
               }
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private InteractionHand A() {
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      int var2 = rj.g(Items.BUCKET, true);
      boolean var1 = (var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (var2 == -2) {
            return InteractionHand.OFF_HAND;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000 < 0) {
            return null;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000 == this.l.getInventory().getSelectedSlot()) {
            return InteractionHand.MAIN_HAND;
         }

         var10000 = (this.z.h(this.l, var2) ? 1 : 0);
      }

      return var10000 == 0 ? null : InteractionHand.MAIN_HAND;
   }

   private void n() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      s var10000 = this;
      if (!var1) {
         if (!this.D()) {
            return;
         }

         var10000 = this;
      }

      InteractionHand var2 = var10000.A();
      if (var2 != null) {
         BlockPos var3 = this.x;
         boolean var4 = this.a.gameMode.useItem(this.l, var2).consumesAction();
         var10000 = this;
         if (!var1) {
            this.b = ((Double)this.q.getValue()).intValue();
            if (!var4) {
               this.s = "Scoop rejected";
               gw.a("AutoDrain", "Scoop at {} rejected locally", new Object[]{var3});
               return;
            }

            ek.m(this.l, var2);
            var10000 = this;
         }

         ((CombatMinecraftAccessor)var10000.a).larpUseDelay(4);
         long var5 = System.currentTimeMillis();
         int[] var7 = this.L.computeIfAbsent(var3, var0 -> new int[1]);
         var7[0]++;
         this.Z.put(var3, var5);
         if (!var1) {
            this.O++;
            if (t(var7[0])) {
               gw.a("AutoDrain", "{} refills; skipped for {} s", new Object[]{var3, 60L});
            }

            gw.a("AutoDrain", "Scooped {} ({} this run)", new Object[]{var3, this.O});
         }
      }
   }

   private void k(String var1) {
      boolean var2 = com.larpclient.loader.features.q5.e.d;
      s var10000 = this;
      if (!var2) {
         this.s = var1;
         if (!this.F) {
            return;
         }

         var10000 = this;
      }

      int var3 = var10000.l.getInventory().getSelectedSlot();
      var10000 = this;
      if (!var2) {
         this.z.g(this.a, true);
         if (this.a.gameMode != null && var3 != this.l.getInventory().getSelectedSlot()) {
            ((LungeGameModeAccessor)this.a.gameMode).larpSyncCarriedItem();
         }

         h_.S(this.C, com.larpclient.h_.d.V, this.e, this.U, 1.0);
         gw.a("AutoDrain", "Run ended after {} scoops: {}", new Object[]{this.O, var1});
         this.F = false;
         this.x = null;
         var10000 = this;
      }

      var10000.v = null;
   }

   private void P(long var1) {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      this.y.pruneOwnWater(var1);
      boolean var3 = var10000;
      s var4 = this;
      if (!var3) {
         this.Z.entrySet().removeIf(var3x -> {
            boolean var4x = com.larpclient.loader.features.q5.e.d;
            long var7;
            int var10000x = (var7 = var1 - var3x.getValue() - 60000L) == 0L ? 0 : (var7 < 0L ? -1 : 1);
            if (!var4x) {
               var10000x = var10000x >= 0 ? 1 : 0;
            }

            int var5 = var10000x;
            var10000x = var5;
            if (!var4x) {
               if (var5 != 0) {
                  this.L.remove(var3x.getKey());
               }

               var10000x = var5;
            }

            return (var10000x != 0);
         });
         if (this.L.size() <= 512) {
            return;
         }

         this.L.clear();
         var4 = this;
      }

      var4.Z.clear();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
