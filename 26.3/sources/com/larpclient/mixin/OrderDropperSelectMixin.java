package com.larpclient.mixin;

import com.larpclient.module.dz;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Minecraft.class, remap = false)
public abstract class OrderDropperSelectMixin {
   @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
   private void larp$selectShulkerUse(CallbackInfo var1) {
      if (dz.a()) {
         var1.cancel();
      }
   }

   @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
   private void larp$selectShulkerAttack(CallbackInfoReturnable<Boolean> var1) {
      if (dz.a()) {
         var1.setReturnValue(false);
      }
   }

   @Inject(method = "continueAttack", at = @At("HEAD"), cancellable = true)
   private void larp$selectShulkerMining(boolean var1, CallbackInfo var2) {
      if (dz.a()) {
         var2.cancel();
      }
   }
}
