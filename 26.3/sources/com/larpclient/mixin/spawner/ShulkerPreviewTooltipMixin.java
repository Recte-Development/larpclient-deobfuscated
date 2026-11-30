package com.larpclient.mixin.spawner;

import com.larpclient.ku;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@org.spongepowered.asm.mixin.Pseudo
@Mixin(targets = "com.misterpemodder.shulkerboxtooltip.impl.renderer.BasePreviewRenderer", remap = false)
public abstract class ShulkerPreviewTooltipMixin {
   @Inject(method = "drawInnerTooltip", at = @At("HEAD"), require = 0)
   private void fakeElytra$beginPreviewTooltip(CallbackInfo var1) {
      ku.D(true);
   }

   @Inject(method = "drawInnerTooltip", at = @At("RETURN"), require = 0)
   private void fakeElytra$endPreviewTooltip(CallbackInfo var1) {
      ku.D(false);
   }
}
