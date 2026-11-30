package com.larpclient.mixin;

import com.larpclient.gw;
import com.larpclient.r6;
import com.larpclient.module.w1;
import com.larpclient.module.x1;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ItemInHandLayer.class, remap = false)
public abstract class EmoteHandPropMixin {
   @Inject(
      method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/ArmedEntityRenderState;FF)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void larp$handProp(PoseStack var1, SubmitNodeCollector var2, int var3, ArmedEntityRenderState var4, float var5, float var6, CallbackInfo var7) {
      if (var4 instanceof AvatarRenderState var8 && ((RenderLayer)this).getParentModel() instanceof PlayerModel var9) {
         try {
            w1.D(var8, var1, var2, var3);
         } catch (RuntimeException var11) {
            gw.f("FakeGirlfriend", "Scene prop submission failed", var11);
         }

         if (x1.s(var9, var8, var1, var2, var3)) {
            var7.cancel();
         }
      }
   }

   @Inject(method = "submitArmWithItem", at = @At("HEAD"), cancellable = true)
   private void larp$hitProp(
      ArmedEntityRenderState var1,
      ItemStackRenderState var2,
      ItemStack var3,
      HumanoidArm var4,
      PoseStack var5,
      SubmitNodeCollector var6,
      int var7,
      CallbackInfo var8
   ) {
      if (var1 instanceof AvatarRenderState var9 && ((RenderLayer)this).getParentModel() instanceof PlayerModel var10) {
         try {
            if (r6.N(var10, var9, var4, var5, var6, var7)) {
               var8.cancel();
            }
         } catch (RuntimeException var12) {
            gw.f("Yart", "Hit prop submission failed; held items stay visible", var12);
         }
      }
   }
}
