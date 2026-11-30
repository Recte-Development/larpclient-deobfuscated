package com.larpclient.mixin;

import com.larpclient.module.x2;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = EntityRenderDispatcher.class, remap = false)
public final class KillFxCorpseMixin {
   @Inject(method = "extractEntity", at = @At("RETURN"))
   private void larpTagCorpse(Entity var1, float var2, CallbackInfoReturnable<EntityRenderState> var3) {
      x2 var4 = x2.S();
      if (var4 != null && var4.Z()) {
         var4.X(var1, (EntityRenderState)var3.getReturnValue());
      }
   }

   @Inject(
      method = "submit(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lnet/minecraft/client/renderer/state/level/CameraRenderState;DDDLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void larpReplaceCorpse(
      EntityRenderState var1, CameraRenderState var2, double var3, double var5, double var7, PoseStack var9, SubmitNodeCollector var10, CallbackInfo var11
   ) {
      x2 var12 = x2.S();
      if (var12 != null && var12.Z() && var12.g(var1)) {
         var11.cancel();
      }
   }
}
