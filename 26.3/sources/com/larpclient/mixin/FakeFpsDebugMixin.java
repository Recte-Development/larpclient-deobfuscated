package com.larpclient.mixin;

import com.larpclient.module.wi;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.components.debug.DebugEntryFps;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = DebugEntryFps.class, remap = false)
public class FakeFpsDebugMixin {
   @ModifyExpressionValue(method = "display", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;getFps()I"))
   private int fakeFpsLine(int var1) {
      return wi.x(var1);
   }
}
