package com.larpclient.mixin.audio;

import com.larpclient.f;
import com.mojang.blaze3d.audio.Library;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Library.class, remap = false)
public abstract class BassBoostLibraryMixin {
   @Shadow
   private long currentDevice;

   @Inject(method = "init", at = @At("TAIL"))
   private void larp$createBassBoost(CallbackInfo var1) {
      f.J(this.currentDevice);
   }

   @Inject(method = "cleanup", at = @At(value = "INVOKE", target = "Lorg/lwjgl/openal/ALC10;alcDestroyContext(J)V"))
   private void larp$releaseBassBoost(CallbackInfo var1) {
      f.L();
   }
}
