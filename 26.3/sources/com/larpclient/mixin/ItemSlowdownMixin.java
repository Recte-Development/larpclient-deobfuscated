package com.larpclient.mixin;

import com.larpclient.module.d4;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LocalPlayer.class, remap = false)
public class ItemSlowdownMixin {
   @Inject(method = "itemUseSpeedMultiplier", at = @At("HEAD"), cancellable = true)
   private void itemSpeed(CallbackInfoReturnable<Float> var1) {
      d4 var2 = d4.P();
      if (var2 != null && var2.C()) {
         var1.setReturnValue(1.0F);
      }
   }
}
