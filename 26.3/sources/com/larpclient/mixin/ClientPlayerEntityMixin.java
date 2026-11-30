package com.larpclient.mixin;

import com.larpclient.m_;
import com.larpclient.p7;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.module.d7;
import com.larpclient.module.dq;
import com.larpclient.module.dt;
import com.larpclient.module.dy;
import com.larpclient.module.n;
import com.larpclient.module.v4;
import com.larpclient.module.v6;
import com.larpclient.module.vg;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LocalPlayer.class, remap = false)
public class ClientPlayerEntityMixin {
   @Inject(method = "aiStep()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/ClientInput;tick()V", shift = Shift.AFTER))
   private void grimSpeedInput(CallbackInfo var1) {
      LocalPlayer var2 = (LocalPlayer)this;
      var2.input.keyPresses = dq.y(var2, var2.input.keyPresses);
      var2.input.keyPresses = v6.V(var2, var2.input.keyPresses);
      var2.input.keyPresses = dy.i(var2, var2.input.keyPresses);
      var2.input.keyPresses = dt.L(var2, var2.input.keyPresses);
      var2.input.keyPresses = vg.v(var2, var2.input.keyPresses);
      var2.input.keyPresses = v4.g(var2, var2.input.keyPresses);
      var2.input.keyPresses = p7.J(var2, var2.input.keyPresses);
      var2.input.keyPresses = d7.l(var2, var2.input.keyPresses);
      if (v4.T() || v6.y()) {
         var2.input.keyPresses = m_.w(var2.input.keyPresses);
      }

      v6.o(var2, "input-final");
   }

   @WrapOperation(method = "applyInput", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getYRot()F"), require = 1, allow = 1)
   private float larpHandSwayYaw(LocalPlayer var1, Operation<Float> var2) {
      float var3 = qe.Q(var1.yBob);
      return Float.isNaN(var3) ? (Float)var2.call(new Object[]{var1}) : var3;
   }

   @WrapOperation(method = "applyInput", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getXRot()F"), require = 1, allow = 1)
   private float larpHandSwayPitch(LocalPlayer var1, Operation<Float> var2) {
      float var3 = qe.W();
      return Float.isNaN(var3) ? (Float)var2.call(new Object[]{var1}) : var3;
   }

   @Inject(method = "canStartSprinting", at = @At("HEAD"), cancellable = true)
   private void criticalSprintWindow(CallbackInfoReturnable<Boolean> var1) {
      if (vg.i() || v4.T() || v6.y()) {
         var1.setReturnValue(false);
      }
   }

   @Inject(method = "tick", at = @At("HEAD"))
   private void tickModules(CallbackInfo var1) {
      n.E((LocalPlayer)this);
   }

   @Inject(method = "tick", at = @At("RETURN"))
   private void auraMovementReport(CallbackInfo var1) {
      v6.o((LocalPlayer)this, "tick-end");
   }

   @Inject(method = "modifyInput", at = @At("RETURN"), cancellable = true)
   private void cameraMovement(Vec2 var1, CallbackInfoReturnable<Vec2> var2) {
      var2.setReturnValue(p7.S((Vec2)var2.getReturnValue()));
   }

   @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/AbstractClientPlayer;tick()V"))
   private void interactionsBeforeMovement(CallbackInfo var1) {
      q7.h();
      q7.k();
   }
}
