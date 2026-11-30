package com.larpclient.mixin.larp.material;

import com.larpclient.sx;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ScreenEffectRenderer.class, remap = false)
public abstract class WaterOverlayMixin {
   @Inject(method = "submitWater", at = @At("HEAD"), cancellable = true)
   private static void larp$clearWater(CallbackInfo var0) {
      if (sx.g()) {
         var0.cancel();
      }
   }
}
