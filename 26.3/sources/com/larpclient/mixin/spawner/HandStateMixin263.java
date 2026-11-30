package com.larpclient.mixin.spawner;

import com.larpclient.pq;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.FirstPersonHandsAndItems;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = FirstPersonHandsAndItems.class, remap = false)
public abstract class HandStateMixin263 {
   @Shadow
   private ItemStack mainHandItem;
   @Shadow
   private ItemStack offHandItem;

   @Inject(method = "itemUsed", at = @At("HEAD"), cancellable = true)
   private void fakeSpawner$keepPlacementModel(InteractionHand var1, CallbackInfo var2) {
      if (pq.b(var1)) {
         LocalPlayer var3 = Minecraft.getInstance().player;
         if (var1 == InteractionHand.MAIN_HAND) {
            this.mainHandItem = var3.getMainHandItem();
         } else {
            this.offHandItem = var3.getOffhandItem();
         }

         var2.cancel();
      }
   }

   @Inject(method = "tick", at = @At("HEAD"))
   private void fakeSpawner$keepAcknowledgedPlacementModel(LocalPlayer var1, CallbackInfo var2) {
      if (pq.b(InteractionHand.MAIN_HAND)) {
         this.mainHandItem = var1.getMainHandItem();
      }

      if (pq.b(InteractionHand.OFF_HAND)) {
         this.offHandItem = var1.getOffhandItem();
      }
   }
}
