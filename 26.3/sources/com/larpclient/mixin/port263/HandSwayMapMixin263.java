package com.larpclient.mixin.port263;

import com.larpclient.qe;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = FirstPersonHandsAndItemsRenderer.class, remap = false)
public abstract class HandSwayMapMixin263 {
   @ModifyExpressionValue(
      method = "submitHandsWithItems",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;xRot:F"),
      require = 1,
      allow = 1
   )
   private float larpHandMapPitch(float var1) {
      float var2 = qe.W();
      return Float.isNaN(var2) ? var1 : var2;
   }
}
