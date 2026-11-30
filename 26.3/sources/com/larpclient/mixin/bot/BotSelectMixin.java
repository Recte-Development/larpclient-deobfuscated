package com.larpclient.mixin.bot;

import com.larpclient.sg;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Minecraft.class, remap = false)
public abstract class BotSelectMixin {
   @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
   private void larp$pickCornerOne(CallbackInfoReturnable<Boolean> var1) {
      if (sg.Z()) {
         sg.C(0);
         var1.setReturnValue(false);
      }
   }

   @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
   private void larp$pickCornerTwo(CallbackInfo var1) {
      if (sg.Z()) {
         sg.C(1);
         var1.cancel();
      }
   }

   @Inject(method = "continueAttack", at = @At("HEAD"), cancellable = true)
   private void larp$noMiningWhilePicking(boolean var1, CallbackInfo var2) {
      if (sg.Z()) {
         var2.cancel();
      }
   }
}
