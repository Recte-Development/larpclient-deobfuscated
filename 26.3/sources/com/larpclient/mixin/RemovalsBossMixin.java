package com.larpclient.mixin;

import com.larpclient.module.xg;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.BossHealthOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = BossHealthOverlay.class, remap = false)
public class RemovalsBossMixin {
   @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
   private void bosses(GuiGraphicsExtractor var1, CallbackInfo var2) {
      if (xg.q("bossBar")) {
         var2.cancel();
      }
   }
}
