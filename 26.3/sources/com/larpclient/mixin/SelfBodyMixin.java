package com.larpclient.mixin;

import com.larpclient.module.x6;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LivingEntityRenderer.class, remap = false)
public class SelfBodyMixin {
   @Inject(method = "getRenderType", at = @At("HEAD"), cancellable = true)
   private void material(LivingEntityRenderState var1, boolean var2, boolean var3, boolean var4, CallbackInfoReturnable<RenderType> var5) {
      x6 var6 = x6.D();
      if (var6 != null && var6.isEnabled() && x6.c(var1)) {
         var5.setReturnValue(null);
      }
   }
}
