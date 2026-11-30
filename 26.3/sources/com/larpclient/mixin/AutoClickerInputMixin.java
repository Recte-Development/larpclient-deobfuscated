package com.larpclient.mixin;

import com.larpclient.q7;
import com.larpclient.module.v9;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Minecraft.class, remap = false)
public abstract class AutoClickerInputMixin {
   @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
   private void scheduledAttack(CallbackInfoReturnable<Boolean> var1) {
      v9 var2 = v9.D();
      if (var2 != null && var2.c() && !var2.Y() && !q7.t()) {
         var1.setReturnValue(false);
      }
   }

   @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
   private void scheduledUse(CallbackInfo var1) {
      v9 var2 = v9.D();
      if (var2 != null && var2.S() && !var2.Y() && !q7.t()) {
         var1.cancel();
      }
   }

   @WrapMethod(method = "continueAttack")
   private void continuousMining(boolean var1, Operation<Void> var2) {
      v9 var3 = v9.D();
      if (var3 == null) {
         var2.call(new Object[]{var1});
      } else {
         var3.c(var1x -> var2.call(new Object[]{var1x}), var1);
      }
   }

   @WrapOperation(method = "handleKeybinds", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;isDown()Z"))
   private boolean holdAutomaticUse(KeyMapping var1, Operation<Boolean> var2) {
      v9 var3 = v9.D();
      return (Boolean)var2.call(new Object[]{var1}) || var1 == Minecraft.getInstance().options.keyUse && var3 != null && var3.B();
   }
}
