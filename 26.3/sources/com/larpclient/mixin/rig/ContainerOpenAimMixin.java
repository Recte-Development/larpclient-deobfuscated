package com.larpclient.mixin.rig;

import com.larpclient.k2;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LocalPlayer.class, remap = false)
public class ContainerOpenAimMixin {
   @WrapOperation(method = "sendPosition", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getYRot()F"))
   private float larpRig$openingYaw(LocalPlayer var1, Operation<Float> var2) {
      return k2.f(var1);
   }

   @WrapOperation(method = "sendPosition", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getXRot()F"))
   private float larpRig$openingPitch(LocalPlayer var1, Operation<Float> var2) {
      return k2.R(var1);
   }

   @Inject(method = "sendPosition", at = @At("RETURN"))
   private void larpRig$openAfterMovement(CallbackInfo var1) {
      k2.s((LocalPlayer)this);
   }
}
