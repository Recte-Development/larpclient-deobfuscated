package com.larpclient.mixin;

import com.larpclient.qe;
import net.minecraft.client.player.ClientInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ClientInput.class, remap = false)
public class CameraJumpInputMixin {
   @Inject(method = "makeJump", at = @At("HEAD"), cancellable = true)
   private void consumeAutoJump(CallbackInfo var1) {
      if (qe.q()) {
         var1.cancel();
      }
   }
}
