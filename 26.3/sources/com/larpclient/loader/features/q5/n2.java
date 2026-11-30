package com.larpclient.loader.features.q5;

import com.larpclient.ek;
import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.m3;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.rj;
import com.larpclient.loader.nt;
import com.larpclient.loader.nt.w;
import com.larpclient.mixin.CombatMinecraftAccessor;
import com.larpclient.mixin.LungeGameModeAccessor;
import com.larpclient.module.Module;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class n2 implements nt {
   public static final float N = 89.5F;
   public static final double I = -0.6;
   public static final int c = 3;
   public static final int b = 40;
   private Module o;
   private Minecraft X;
   private com.larpclient.module.z C;
   private com.larpclient.module.q D;
   private m3 L;
   private n2.e d = n2.e.F;
   private LocalPlayer F;
   private ClientLevel x;
   private float Z;
   private int O;
   private String l = "Ready";
   private static  String[] a;
   private static  String[] e;

   public static boolean Z(boolean var0, boolean var1, double var2, double var4, double var6) {
      double var9 = 0;
      boolean var8 = com.larpclient.loader.features.q5.e.d;
      int var10000 = (var0 ? 1 : 0);
      if (!var8) {
         if (var0 != false) {
            return false;
         }

         var10000 = (var1 ? 1 : 0);
      }

      label42: {
         if (!var8) {
            if (var10000 != 0) {
               return false;
            }

            var9 = var2;
            if (var8) {
               break label42;
            }

            double var11;
            var10000 = (var11 = var2 - var6) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
         }

         if (var10000 < 0) {
            return false;
         }

         var9 = var4;
      }

      double var12;
      var10000 = (var12 = var9 - -0.6) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
      return (boolean)(var8 ? (var10000 != 0) : var10000 < 0);
   }

   public static boolean o(boolean var0, boolean var1, int var2) {
      boolean var3 = com.larpclient.loader.features.q5.e.d;
      int var10000 = (var0 ? 1 : 0);
      if (!var3) {
         if (var0 == false) {
            if (var3) {
               return (boolean)(var3 ? var1 : (var1 ? 1 : 0) >= 3);
            }

            if (var1 == false) {
               return false;
            }
         }

         var10000 = var2;
      }

      return (boolean)(var3 ? (var10000 != 0) : var10000 >= 3);
   }

   public void attach(w var1) {
      boolean var2 = com.larpclient.loader.features.q5.e.d;
      n2 var10000 = this;
      if (!var2) {
         if (this.o != null) {
            return;
         }

         this.o = var1.module();
         this.X = Minecraft.getInstance();
         this.C = var1.fallDistance();
         this.D = var1.pickUp();
         var10000 = this;
      }

      var10000.L = new m3(this.o);
   }

   public String status() {
      return this.l;
   }

   public void enable() {
      this.T();
      this.F = this.X.player;
      this.x = this.X.level;
      this.l = "Ready";
      gw.C("AutoMLG", "Enabled; fall distance {} blocks, pick up={}", new Object[]{((Double)this.C.getValue()).intValue(), this.D.getValue()});
   }

   public void disable() {
      n2 var2;
      label34: {
         boolean var1 = com.larpclient.loader.features.q5.e.d;
         var2 = this;
         if (!var1) {
            if (this.o == null) {
               return;
            }

            var2 = this;
            if (var1) {
               break label34;
            }

            q7.y(this.o);
            var2 = this;
         }

         if (var2.d != n2.e.F) {
            var2 = this;
            if (var1) {
               break label34;
            }

            if (this.F != null) {
               var2 = this;
               if (var1) {
                  break label34;
               }

               if (this.F == this.X.player) {
                  this.L.g(this.X, true);
                  this.F.setXRot(this.Z);
               }
            }
         }

         this.T();
         this.F = null;
         var2 = this;
      }

      var2.x = null;
   }

   private void T() {
      q7.y(this.o);
      this.d = n2.e.F;
      this.O = 0;
   }

   private boolean B() {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      com.larpclient.qe.i var2 = qe.E$qei();
      boolean var1 = var10000;
      var10000 = q7.n();
      if (!var1) {
         var10000 = !var10000 || this.X.gui.screen() != null || var2 != com.larpclient.qe.i.K;
      }

      return var10000;
   }

   public void tick() {
      boolean var1;
      n2 var2;
      label64: {
         label63: {
            var1 = com.larpclient.loader.features.q5.e.d;
            var2 = this;
            if (!var1) {
               if (this.F == this.X.player) {
                  var2 = this;
                  if (var1) {
                     break label64;
                  }

                  if (this.x == this.X.level) {
                     break label63;
                  }
               }

               this.L.g(this.X, false);
               this.T();
               this.F = this.X.player;
               var2 = this;
            }

            var2.x = this.X.level;
         }

         var2 = this;
      }

      if (!var1) {
         if (var2.B()) {
            var2 = this;
            if (!var1) {
               if (this.d == n2.e.F) {
                  return;
               }

               var2 = this;
            }

            var2.l = "Paused";
            return;
         }

         var2 = this;
      }

      label51: {
         label50: {
            label49: {
               if (!var1) {
                  switch (var2.d) {
                     case F:
                        var2 = this;
                        break;
                     case e:
                        break label49;
                     case C:
                        break label50;
                     case t:
                        break label51;
                     default:
                        return;
                  }
               }

               var2.J();
               if (!var1) {
                  return;
               }
            }

            this.b();
            if (!var1) {
               return;
            }
         }

         this.g();
         if (!var1) {
            return;
         }
      }

      this.H();
   }

   private void J() {
      n2 var5 = null;
      n2 var9 = null;
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      Abilities var2 = this.F.getAbilities();
      boolean var1 = (var10000 != 0);
      Abilities var3 = var2;
      if (!var1) {
         if (var2.flying) {
            return;
         }

         var3 = var2;
      }

      label66: {
         var10000 = (var3.invulnerable ? 1 : 0);
         if (!var1) {
            if (var3.invulnerable) {
               return;
            }

            var5 = this;
            if (var1) {
               break label66;
            }

            var10000 = (this.F.isFallFlying() ? 1 : 0);
         }

         if (var10000 != 0) {
            return;
         }

         var5 = this;
      }

      LocalPlayer var6 = var5.F;
      if (!var1) {
         if (var5.F.isPassenger()) {
            return;
         }

         var6 = this.F;
      }

      label68: {
         label69: {
            var10000 = (var6.onGround() ? 1 : 0);
            if (!var1) {
               if (!Z((var10000 != 0), this.F.isInWater(), this.F.fallDistance, this.F.getDeltaMovement().y, (Double)this.C.getValue())) {
                  return;
               }

               var8 = Items.WATER_BUCKET;
               if (var1) {
                  break label69;
               }

               var10000 = rj.g(Items.WATER_BUCKET, true);
            }

            if (var10000 == -1) {
               this.l = "No water bucket in hotbar or hands";
               return;
            }

            var9 = this;
            if (var1) {
               break label68;
            }

            var8 = this.x.environmentAttributes().getValue(EnvironmentAttributes.WATER_EVAPORATES, this.F.blockPosition());
         }

         if ((Boolean)var8) {
            this.l = "Water evaporates here";
            return;
         }

         this.Z = this.F.getXRot();
         this.O = 0;
         this.d = n2.e.e;
         this.l = "Falling";
         this.k(Items.WATER_BUCKET);
         gw.a(
            "AutoMLG",
            "Armed after {} blocks at {} blocks per tick",
            new Object[]{
               String.format(Locale.ROOT, "%.1f", this.F.fallDistance), String.format(Locale.ROOT, "%.2f", this.F.getDeltaMovement().y)
            }
         );
         var9 = this;
      }

      var9.b();
   }

   private void b() {
      n2 var10000;
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      var10000 = this;
      label22:
      if (!var1) {
         if (!this.F.onGround()) {
            var10000 = this;
            if (var1) {
               break label22;
            }

            label26:
            if (!this.F.isInWater()) {
               label43: {
                  var10000 = this;
                  if (!var1) {
                     if (this.F.fallDistance <= 0.0) {
                        break label26;
                     }

                     var10000 = this;
                     if (var1) {
                        break label43;
                     }

                     this.n();
                     this.l = "Falling";
                     var10000 = this;
                  }

                  if (var10000.z(this.F.getYRot(), 89.5F) == null) {
                     return;
                  }

                  var10000 = this;
               }

               q7.j(var10000.o, this::M, this::h);
               return;
            }
         }

         this.d = n2.e.t;
         var10000 = this;
      }

      var10000.H();
   }

   private void g() {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      this.n();
      boolean var1 = var10000;
      n2 var2 = this;
      if (!var1) {
         this.O++;
         if (this.O > 40) {
            this.l = "Pick up timed out";
            this.d = n2.e.t;
            return;
         }

         var2 = this;
      }

      if (!var1) {
         if (!o(var2.F.onGround(), this.F.isInWater(), this.O)) {
            return;
         }

         var2 = this;
      }

      q7.j(var2.o, this::j, () -> {
         boolean var1x = com.larpclient.loader.features.q5.e.d;
         n2 var10000x = this;
         if (!var1x) {
            if (this.d != n2.e.C) {
               return false;
            }

            var10000x = this;
         }

         boolean var2x = var10000x.w(Items.BUCKET);
         return var1x ? var2x : var2x;
      });
   }

   private void H() {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      int var2 = this.F.getInventory().getSelectedSlot();
      boolean var1 = var10000;
      this.L.g(this.X, true);
      if (!var1) {
         if (this.X.gameMode != null && var2 != this.F.getInventory().getSelectedSlot()) {
            ((LungeGameModeAccessor)this.X.gameMode).larpSyncCarriedItem();
         }

         h_.S(this.o, com.larpclient.h_.d.B, this.F.getYRot(), this.Z, 1.0);
         this.T();
         this.l = "Ready";
      }
   }

   private void n() {
      h_.S(this.o, com.larpclient.h_.d.B, this.F.getYRot(), 89.5F, 1.0);
   }

   private Vec3 z(float var1, float var2) {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      Vec3 var4 = this.F.getEyePosition();
      boolean var3 = var10000;
      Vec3 var5 = var4.add(Vec3.directionFromRotation(var2, var1).scale(this.F.blockInteractionRange()));
      BlockHitResult var6 = this.x.clip(new ClipContext(var4, var5, Block.OUTLINE, Fluid.NONE, this.F));
      BlockHitResult var7 = var6;
      if (!var3) {
         if (var6.getType() != Type.BLOCK) {
            return null;
         }

         var7 = var6;
      }

      return var7.getLocation();
   }

   private boolean h() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      n2 var10000 = this;
      if (!var1) {
         if (this.d != n2.e.e) {
            return false;
         }

         var10000 = this;
      }

      label62: {
         LocalPlayer var2 = var10000.F;
         if (!var1) {
            if (var10000.F.onGround()) {
               return false;
            }

            var10000 = this;
            if (var1) {
               break label62;
            }

            var2 = this.F;
         }

         if (var2.isInWater()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!(Math.abs(var10000.F.getXRot() - 89.5F) < 0.5F)) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.F.isUsingItem()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.w(Items.WATER_BUCKET)) {
            return false;
         }

         var10000 = this;
      }

      return var10000.z(this.F.getYRot(), this.F.getXRot()) != null;
   }

   private boolean w(Item var1) {
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      int var3 = rj.g(var1, true);
      boolean var2 = (var10000 != 0);
      var10000 = var3;
      if (!var2) {
         if (var3 != -2) {
            var10000 = var3;
            if (!var2) {
               if (var3 < 0) {
                  return false;
               }

               var10000 = var3;
            }

            if (var2) {
               return (var10000 != 0);
            }

            if (var10000 != this.F.getInventory().getSelectedSlot()) {
               boolean var6 = m3.W(this.o);
               if (var2) {
                  return var6;
               }

               if (!var6) {
                  return false;
               }
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private InteractionHand k(Item var1) {
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      int var3 = rj.g(var1, true);
      boolean var2 = (var10000 != 0);
      var10000 = var3;
      if (!var2) {
         if (var3 == -2) {
            return InteractionHand.OFF_HAND;
         }

         var10000 = var3;
      }

      if (!var2) {
         if (var10000 < 0) {
            return null;
         }

         var10000 = var3;
      }

      if (!var2) {
         if (var10000 == this.F.getInventory().getSelectedSlot()) {
            return InteractionHand.MAIN_HAND;
         }

         var10000 = (this.L.h(this.F, var3) ? 1 : 0);
      }

      return var10000 == 0 ? null : InteractionHand.MAIN_HAND;
   }

   private boolean r(Item var1) {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      InteractionHand var3 = this.k(var1);
      boolean var2 = var10000;
      if (var3 == null) {
         return false;
      }

      boolean var4 = this.X.gameMode.useItem(this.F, var3).consumesAction();
      var10000 = var4;
      if (!var2) {
         if (var4) {
            ek.m(this.F, var3);
            ((CombatMinecraftAccessor)this.X).larpUseDelay(4);
         }

         var10000 = var4;
      }

      return var10000;
   }

   private void M() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      n2 var10000 = this;
      if (!var1) {
         if (!this.h()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.r(Items.WATER_BUCKET)) {
            this.l = "Water placement rejected";
            return;
         }

         var10000 = this;
      }

      var10000.d = this.D.getValue() ? n2.e.C : n2.e.t;
      this.O = 0;
      this.l = "Water placed";
      gw.a("AutoMLG", "Water placed after {} blocks", new Object[]{String.format(Locale.ROOT, "%.1f", this.F.fallDistance)});
   }

   private void j() {
      boolean var1 = this.r(Items.BUCKET);
      this.l = var1 ? "Water picked up" : "Pick up rejected";
      this.d = n2.e.t;
      gw.a("AutoMLG", "Pick up {}", new Object[]{var1 ? "requested" : "rejected locally"});
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum e {
      F(),
      e(),
      C(),
      t();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
