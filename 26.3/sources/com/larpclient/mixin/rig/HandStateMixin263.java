package com.larpclient.mixin.rig;

import com.larpclient.k2;
import com.larpclient.k3;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.player.FirstPersonHandsAndItems;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = FirstPersonHandsAndItems.class, remap = false)
public abstract class HandStateMixin263 implements k3 {
   @Shadow
   private ItemStack mainHandItem;
   @Unique
   private Object y;

   @Override
   public Object larpRig$dealInput() {
      return this.y;
   }

   @Override
   public void larpRig$dealInput(Object var1) {
      this.y = var1;
   }

   @Inject(method = "extractRenderState", at = @At("HEAD"))
   private void larpRig$captureDealInput(LocalPlayer var1, float var2, FirstPersonHandsAndItemsRenderState var3, CallbackInfo var4) {
      k2.f(this, this.mainHandItem);
   }

   @ModifyExpressionValue(
      method = "extractRenderState",
      at = @At(
         value = "FIELD",
         target = "Lnet/minecraft/client/player/FirstPersonHandsAndItems;mainHandItem:Lnet/minecraft/world/item/ItemStack;",
         ordinal = 0
      )
   )
   private ItemStack larpRig$project(ItemStack var1) {
      return k2.z(var1);
   }
}
