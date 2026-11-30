package com.larpclient.mixin.rig;

import com.larpclient.k2;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LocalPlayer.class, remap = false)
public class ArrowLocalPlayerMixin {
   @Inject(method = "closeContainer", at = @At("HEAD"))
   private void arrow$cursor(CallbackInfo var1) {
      k2.z();
   }
}
