package com.larpclient.mixin;

import com.larpclient.gq;
import com.larpclient.sj;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ItemEntityRenderer;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ItemEntityRenderer.class, remap = false)
public abstract class ItemPhysicMixin {
   @Inject(
      method = "extractRenderState(Lnet/minecraft/world/entity/item/ItemEntity;Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;F)V",
      at = @At("TAIL")
   )
   private void larp$extractGround(ItemEntity var1, ItemEntityRenderState var2, float var3, CallbackInfo var4) {
      ((gq)var2).larp$setGrounded(var1.onGround());
      ((gq)var2).larp$setFloating(!var1.onGround() && var1.isInWater());
   }

   @Inject(
      method = "submit(Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/ItemEntityRenderer;submitMultipleFromCount(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/ItemClusterRenderState;Lnet/minecraft/util/RandomSource;Lnet/minecraft/world/phys/AABB;)V"
      )
   )
   private void larp$applyPose(ItemEntityRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      sj.l(var1, var2, var4);
   }

   @Mixin(value = ItemEntityRenderState.class, remap = false)
   public abstract static class State implements gq {
      @Unique
      private boolean c;
      @Unique
      private boolean j;

      @Override
      public void larp$setGrounded(boolean var1) {
         this.c = var1;
      }

      @Override
      public boolean larp$isGrounded() {
         return this.c;
      }

      @Override
      public void larp$setFloating(boolean var1) {
         this.j = var1;
      }

      @Override
      public boolean larp$isFloating() {
         return this.j;
      }
   }
}
