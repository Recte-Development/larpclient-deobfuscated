package com.larpclient.mixin;

import com.larpclient.module.wt;
import com.mojang.blaze3d.platform.FramerateLimitTracker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = FramerateLimitTracker.class, remap = false)
public abstract class PerformanceFramerateMixin {
   @Inject(method = "getFramerateLimit()I", at = @At("RETURN"), cancellable = true)
   private void larpStreamingLimit(CallbackInfoReturnable<Integer> var1) {
      var1.setReturnValue(wt.V(var1.getReturnValueI()));
   }
}
