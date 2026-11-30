package com.larpclient.mixin;

import com.larpclient.qe;
import com.larpclient.module.w8;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = KeyboardInput.class, remap = false)
public abstract class CameraInputMixin extends ClientInput {
   @Inject(method = "tick", at = @At("TAIL"))
   private void consumeCameraInput(CallbackInfo var1) {
      if (qe.q()) {
         this.keyPresses = w8.G(this.keyPresses);
         this.moveVector = w8.F(this.keyPresses);
      }
   }
}
