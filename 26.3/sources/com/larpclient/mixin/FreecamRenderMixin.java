package com.larpclient.mixin;

import com.larpclient.qe;
import com.larpclient.module.w8;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = GameRenderer.class, remap = false)
public abstract class FreecamRenderMixin {
   @ModifyExpressionValue(method = "renderItemInHand", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/CameraType;isFirstPerson()Z"))
   private boolean larpFreecamHands(boolean var1) {
      return qe.q() ? w8.m() : var1;
   }
}
