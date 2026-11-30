package com.larpclient.mixin;

import com.larpclient.bx;
import com.larpclient.qe;
import com.larpclient.module.d7;
import com.larpclient.module.dt;
import com.larpclient.module.dy;
import com.larpclient.module.v6;
import com.larpclient.module.va;
import com.larpclient.module.vb;
import com.larpclient.module.vi;
import com.larpclient.module.vk;
import com.larpclient.module.vq;
import com.larpclient.module.xn;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value = LivingEntity.class, remap = false)
public class LivingEntityMixin {
   @ModifyArg(
      method = "handleRelativeFrictionAndCalculateMovement(Lnet/minecraft/world/phys/Vec3;F)Lnet/minecraft/world/phys/Vec3;",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V"
      ),
      index = 1
   )
   private Vec3 targetStrafeMovement(Vec3 var1) {
      return this instanceof LocalPlayer var2 ? dy.K(var2, var1) : var1;
   }

   @Inject(method = "aiStep()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;pushEntities()V"))
   private void collisionSpeed(CallbackInfo var1) {
      if (this instanceof LocalPlayer var2) {
         dt.q(var2);
      }
   }

   @ModifyVariable(method = "tickHeadTurn(F)V", at = @At("HEAD"), argsOnly = true)
   private float combatBodyDirection(float var1) {
      if (this != Minecraft.getInstance().player) {
         return var1;
      }

      d7 var2 = d7.U();
      if (var2 != null) {
         var1 = var2.t(var1);
      }

      vb var3 = vb.p$vb();
      if (var3 != null) {
         var1 = var3.x(var1);
      }

      vi var4 = vi.Z();
      if (var4 != null) {
         var1 = var4.E(var1);
      }

      vk var5 = vk.r();
      if (var5 != null) {
         var1 = var5.g(var1);
      }

      va var6 = va.y();
      if (var6 != null) {
         var1 = var6.W(var1);
      }

      vq var7 = vq.X();
      return var7 == null ? var1 : var7.f(var1);
   }

   @Inject(method = "jumpFromGround()V", at = @At("HEAD"))
   private void observeGroundJump(CallbackInfo var1) {
      if (this == Minecraft.getInstance().player) {
         v6.o((LocalPlayer)this, "jump-before");
         xn var2 = xn.F();
         if (var2 != null) {
            var2.v();
         }
      }
   }

   @Inject(method = "jumpFromGround()V", at = @At("RETURN"))
   private void observeJumpImpulse(CallbackInfo var1) {
      if (this == Minecraft.getInstance().player) {
         v6.o((LocalPlayer)this, "jump-after");
      }
   }

   @Redirect(method = "jumpFromGround()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getYRot()F"))
   private float scaffoldJumpDirection(LivingEntity var1) {
      if (var1 != Minecraft.getInstance().player) {
         return var1.getYRot();
      } else {
         float var2 = d7.a();
         if (!Float.isNaN(var2)) {
            return var2;
         } else {
            return qe.E() == qe.i.Q ? qe.F() : var1.getYRot();
         }
      }
   }

   @ModifyArgs(
      method = "knockback(DDDLnet/minecraft/world/damagesource/DamageSource;FZ)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;setDeltaMovement(DDD)V")
   )
   private void knockback(Args var1, double var2, double var4, double var6, DamageSource var8, float var9, boolean var10) {
      if (this == Minecraft.getInstance().player) {
         Vec3 var11 = ((LivingEntity)this).getDeltaMovement();
         Vec3 var12 = new Vec3((Double)var1.get(0), (Double)var1.get(1), (Double)var1.get(2));
         Vec3 var13 = var11.add(bx.z(var12.subtract(var11), var8 != null && var8.is(DamageTypeTags.IS_EXPLOSION)));
         var1.set(0, var13.x);
         var1.set(1, var13.y);
         var1.set(2, var13.z);
      }
   }
}
