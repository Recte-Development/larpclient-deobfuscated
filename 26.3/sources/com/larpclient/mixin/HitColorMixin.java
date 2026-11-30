package com.larpclient.mixin;

import com.larpclient.module.x8;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LivingEntityRenderer.class, remap = false)
public class HitColorMixin {
   @Inject(method = "getModelTint", at = @At("RETURN"), cancellable = true)
   private void larpTint(LivingEntityRenderState var1, CallbackInfoReturnable<Integer> var2) {
      x8 var3 = x8.j();
      if (var1.hasRedOverlay && var3 != null && var3.E()) {
         var2.setReturnValue(var3.F());
      }
   }
}
