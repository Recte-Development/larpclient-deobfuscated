package com.larpclient.mixin.rig;

import com.larpclient.k2;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Inventory.class, remap = false)
public class PlayerInventoryMixin {
   @Unique
   private boolean N;

   @ModifyVariable(method = "setSelectedSlot", at = @At("HEAD"), argsOnly = true)
   private int larpRig$visualCardSelection(int var1) {
      return ((Inventory)this).player == Minecraft.getInstance().player ? k2.z(var1) : var1;
   }

   @Inject(method = "removeFromSelected", at = @At("HEAD"))
   private void larpRig$preferDroppedIdentity(boolean var1, CallbackInfoReturnable<ItemStack> var2) {
      if (((Inventory)this).player == Minecraft.getInstance().player) {
         k2.a();
      }
   }

   @Inject(method = "removeFromSelected", at = @At("RETURN"))
   private void larpRig$releaseDroppedCard(boolean var1, CallbackInfoReturnable<ItemStack> var2) {
      Inventory var3 = (Inventory)this;
      if (var3.player == Minecraft.getInstance().player && !((ItemStack)var2.getReturnValue()).isEmpty()) {
         k2.X$V(var3.getSelectedSlot());
      }
   }

   @Inject(method = "setSelectedSlot", at = @At("HEAD"), cancellable = true)
   private void larpRig$protectRigRodSlot(int var1, CallbackInfo var2) {
      if (!this.N) {
         int var3 = k2.X(var1);
         if (var3 >= 0) {
            var2.cancel();
            this.N = true;

            try {
               ((Inventory)this).setSelectedSlot(var3);
            } finally {
               this.N = false;
            }
         }
      }
   }
}
