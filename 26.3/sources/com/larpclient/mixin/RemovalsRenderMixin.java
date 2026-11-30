package com.larpclient.mixin;

import com.larpclient.module.xg;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = GameRenderer.class, remap = false)
public class RemovalsRenderMixin {
   @Inject(method = "bobHurt", at = @At("HEAD"), cancellable = true)
   private void hurt(CameraRenderState var1, PoseStack var2, CallbackInfo var3) {
      if (xg.q("hurtCam")) {
         var3.cancel();
      }
   }

   @ModifyExpressionValue(
      method = "renderLevel",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/state/level/PlayerRenderState;portalEffectIntensity:F"),
      require = 1,
      allow = 1
   )
   private float warp(float var1) {
      return xg.B() ? 0.0F : var1;
   }

   @ModifyExpressionValue(
      method = "renderLevel",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/state/level/PlayerRenderState;nauseaEffectIntensity:F"),
      require = 1,
      allow = 1
   )
   private float nausea(float var1) {
      return xg.B() ? 0.0F : var1;
   }
}
