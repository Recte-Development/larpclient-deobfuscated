package com.larpclient.mixin;

import com.larpclient.module.dz;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = MouseHandler.class, remap = false)
public abstract class OrderDropperMouseMixin {
   @Inject(method = "grabMouse()V", at = @At("HEAD"), cancellable = true)
   private void larp$orderAfkMouse(CallbackInfo var1) {
      if (dz.D()) {
         var1.cancel();
      }
   }
}
