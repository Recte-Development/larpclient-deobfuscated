package com.larpclient.mixin;

import com.larpclient.module.xl;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.SoundEngine.PlayResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = SoundEngine.class, remap = false)
public class HitSoundMixin {
   @Inject(method = "play", at = @At("HEAD"), cancellable = true)
   private void larpMuteVanillaHit(SoundInstance var1, CallbackInfoReturnable<PlayResult> var2) {
      xl var3 = xl.H();
      if (var3 != null && var3.C(var1)) {
         var2.setReturnValue(PlayResult.NOT_STARTED);
      }
   }
}
