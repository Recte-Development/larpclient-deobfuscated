package com.larpclient.mixin;

import com.larpclient.h4;
import com.larpclient.module.xf;
import com.larpclient.module.xp;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.renderer.CloudRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = CloudRenderer.class, remap = false)
public class LarpCloudRendererMixin {
   @Inject(
      method = "render(Lcom/mojang/renderpearl/api/commands/RenderPass;Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void clouds(RenderPass var1, RenderPipeline var2, CallbackInfo var3) {
      if (!h4.S()) {
         xf var4 = xf.H();
         xp var5 = xp.h$xp();
         if (xp.U() && (float)(var5 != null ? 1 : 0) && !var5.l$Z() || var4 != null && var4.g()) {
            var3.cancel();
         }
      }
   }
}
