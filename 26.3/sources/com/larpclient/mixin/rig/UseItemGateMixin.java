package com.larpclient.mixin.rig;

import com.larpclient.k2;
import com.larpclient.module.a;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Minecraft.class, remap = false)
public abstract class UseItemGateMixin {
   @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
   private void larpRig$waitForSwapBeforeUseCooldown(CallbackInfo var1) {
      if (a.u(Minecraft.getInstance())) {
         var1.cancel();
      } else {
         if (k2.d()) {
            var1.cancel();
         }
      }
   }
}
