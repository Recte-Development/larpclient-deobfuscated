package com.larpclient.mixin;

import com.larpclient.module.xk;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.minecraft.client.renderer.chunk.SectionRenderDispatcher$RenderSection", remap = false)
public class GuiChunkAnimationMixin {
   @Shadow
   private long uploadedTime;

   @ModifyReturnValue(method = "getVisibility", at = @At("RETURN"))
   private float appearance(float var1, long var2, long var4) {
      xk var6 = xk.e();
      return var6 != null && var6.isEnabled() && !var6.C.getValue() && var6.n() ? (float)var6.Y((double)(var2 - this.uploadedTime) / var6.Z()) : var1;
   }
}
