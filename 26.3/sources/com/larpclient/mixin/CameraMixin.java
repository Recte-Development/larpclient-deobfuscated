package com.larpclient.mixin;

import com.larpclient.qe;
import com.larpclient.loader.s;
import com.larpclient.module.oc;
import com.larpclient.module.ow;
import com.larpclient.module.w5;
import com.larpclient.module.wn;
import com.larpclient.module.xg;
import com.larpclient.module.xk;
import com.larpclient.module.xz;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Camera.class, remap = false)
public abstract class CameraMixin implements s.w {
   @Unique
   private float K = 4.0F;
   @Shadow
   private float eyeHeight;
   @Shadow
   private float eyeHeightOld;

   @Inject(method = "extractRenderState", at = @At("TAIL"))
   private void larpFreecamCulling(CameraRenderState var1, DeltaTracker var2, CallbackInfo var3) {
      if (qe.q()) {
         var1.smartCull = false;
      }
   }

   @Shadow
   protected abstract void setRotation(float var1, float var2);

   @Shadow
   protected abstract void move(float var1, float var2, float var3);

   @Invoker("getMaxZoom")
   protected abstract float invokeGetMaxZoom(float var1);

   @Shadow
   protected abstract void setPosition(double var1, double var3, double var5);

   @Override
   public void orbitRotate(float var1, float var2) {
      this.setRotation(var1, var2);
   }

   @Override
   public void orbitPlace(double var1, double var3, double var5) {
      this.setPosition(var1, var3, var5);
   }

   @Override
   public void orbitMove(float var1, float var2, float var3) {
      this.move(var1, var2, var3);
   }

   @Inject(
      method = "alignWithEntity",
      at = {
            @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setPosition(DDD)V", shift = Shift.AFTER),
            @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setPosition(Lnet/minecraft/world/phys/Vec3;)V", shift = Shift.AFTER)
      }
   )
   private void larpSmoothCameraPivot(float var1, CallbackInfo var2) {
      if (!qe.s()) {
         wn var3 = wn.I();
         if (var3 != null) {
            Camera var4 = (Camera)this;
            Vec3 var5 = var3.B(var4, var4.position());
            this.setPosition(var5.x, var5.y, var5.z);
         }
      }
   }

   @ModifyArg(method = "alignWithEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;getMaxZoom(F)F"), index = 0)
   private float larpPerspectiveDistance(float var1) {
      this.K = var1;
      xk var2 = xk.e();
      return var2 != null && var2.F() ? var1 * var2.s(true) : var1;
   }

   @Inject(method = "alignWithEntity", at = @At("TAIL"))
   private void larpFirstPersonTransition(float var1, CallbackInfo var2) {
      Minecraft var3 = Minecraft.getInstance();
      xk var4 = xk.e();
      if (var4 != null && var4.F() && var3.options.getCameraType().isFirstPerson() && var3.player != null && !var3.player.isSleeping()) {
         float var5 = var4.s(false);
         if (var5 > 0.001F) {
            this.move(-this.invokeGetMaxZoom(this.K * var5), 0.0F, 0.0F);
         }
      }
   }

   @Inject(method = "calculateFov", at = @At("RETURN"), cancellable = true)
   private void larpFov(float var1, CallbackInfoReturnable<Float> var2) {
      float var3 = (Float)var2.getReturnValue();
      if (xg.q("fov")) {
         if (!((Camera)this).isPanoramicMode()) {
            var3 = ((Integer)Minecraft.getInstance().options.fov().get()).floatValue();
         }
      } else {
         xk var4 = xk.e();
         if (var4 != null) {
            var3 = var4.W(var3);
         }
      }

      if (!((Camera)this).isPanoramicMode()) {
         var3 = w5.I(var3);
      }

      var2.setReturnValue(oc.W(var3, ((Camera)this).isPanoramicMode()));
   }

   @Inject(method = "calculateHudFov", at = @At("RETURN"), cancellable = true)
   private void larpHudFov(float var1, CallbackInfoReturnable<Float> var2) {
      var2.setReturnValue(w5.I((Float)var2.getReturnValue()));
   }

   @Inject(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;alignWithEntity(F)V", shift = Shift.AFTER))
   private void onCameraUpdate(DeltaTracker var1, CallbackInfo var2) {
      Entity var3 = ((Camera)this).entity();
      if (qe.q()) {
         Vec3 var14 = qe.h(((Camera)this).getCameraEntityPartialTicks(var1));
         this.setRotation(qe.H(), qe.x());
         this.setPosition(var14.x, var14.y, var14.z);
      } else if (qe.s() && var3 != null) {
         Minecraft var13 = Minecraft.getInstance();
         float var15 = qe.H();
         float var16 = qe.x();
         this.setRotation(var15, var16);
         float var7 = ((Camera)this).getCameraEntityPartialTicks(var1);
         Vec3 var8 = var3.getPosition(var7).add(0.0, var3.getEyeHeight(), 0.0);
         wn var9 = wn.I();
         if (var9 != null) {
            var8 = var9.B((Camera)this, var8);
         }

         this.setPosition(var8.x, var8.y, var8.z);
         if (!var13.options.getCameraType().isFirstPerson()) {
            float var10 = 4.0F;
            float var11 = 1.0F;
            if (var3 instanceof LivingEntity var12) {
               var10 = (float)var12.getAttributeValue(Attributes.CAMERA_DISTANCE);
               var11 = var12.getScale();
            }

            this.move(-this.invokeGetMaxZoom(var10 * var11), 0.0F, 0.0F);
         }
      } else {
         s var4 = xz.x();
         if (xz.W() && var3 != null && var4 != null) {
            float var5 = ((Camera)this).getCameraEntityPartialTicks(var1);
            Vec3 var6 = var3.getPosition(var5);
            var4.place(this, new Vec3(var6.x, var6.y + var3.getEyeHeight(), var6.z), xz.k(), xz.U(), xz.v());
         }
      }
   }

   @Inject(method = "update", at = @At("HEAD"))
   private void larp3dUiPerspective(DeltaTracker var1, CallbackInfo var2) {
      ow.S();
   }

   @Inject(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;calculateFov(F)F"))
   private void larp3dUiCamera(DeltaTracker var1, CallbackInfo var2) {
      ow var3 = ow.J();
      if (var3 != null) {
         Camera var4 = (Camera)this;
         float var5 = var4.getCameraEntityPartialTicks(var1);
         ow.v var6 = var3.t(var4.position(), var4.yRot(), var4.xRot(), var4.entity(), var5, Mth.lerp(var5, this.eyeHeightOld, this.eyeHeight));
         if (var6 != null) {
            this.setRotation(var6.yaw(), var6.pitch());
            this.setPosition(var6.x(), var6.y(), var6.z());
         }
      }
   }

   @Inject(method = "getMaxZoom", at = @At("HEAD"), cancellable = true)
   private void removalsClip(float var1, CallbackInfoReturnable<Float> var2) {
      if (xg.q("clip")) {
         var2.setReturnValue(var1);
      }
   }

   @Inject(method = "modifyFovBasedOnDeathOrFluid", at = @At("HEAD"), cancellable = true)
   private void removalsFluidFov(float var1, float var2, CallbackInfoReturnable<Float> var3) {
      if (xg.q("fov")) {
         var3.setReturnValue(var2);
      }
   }
}
