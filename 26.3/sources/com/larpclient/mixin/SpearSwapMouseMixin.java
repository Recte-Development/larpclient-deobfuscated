package com.larpclient.mixin;

import com.larpclient.gk;
import com.larpclient.sm;
import com.larpclient.module.n;
import com.larpclient.module.oj;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = MouseHandler.class, remap = false)
public abstract class SpearSwapMouseMixin {
   @Inject(method = "onButton", at = @At("HEAD"), cancellable = true)
   private void larpLungePress(long var1, MouseButtonInfo var3, int var4, CallbackInfo var5) {
      if (var1 == Minecraft.getInstance().getWindow().handle()) {
         if (var4 == 1) {
            n.f(gk.D(var3));
         }

         if (oj.g(var3, var4) || sm.F(var3, var4)) {
            var5.cancel();
         }
      }
   }
}
