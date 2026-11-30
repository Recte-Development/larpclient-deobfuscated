package com.larpclient.mixin.rig;

import com.larpclient.module.a;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = AbstractContainerScreen.class, priority = 500, remap = false)
public abstract class PickerSlotMixin {
   @Shadow
   protected Slot hoveredSlot;
   @Shadow
   @Final
   protected AbstractContainerMenu menu;

   @Inject(method = "slotClicked(Lnet/minecraft/world/inventory/Slot;IILnet/minecraft/world/inventory/ContainerInput;)V", at = @At("HEAD"), cancellable = true)
   private void larpRig$pickSlot(Slot var1, int var2, int var3, ContainerInput var4, CallbackInfo var5) {
      if (a.X(var1, this.menu)) {
         var5.cancel();
      }
   }

   @Inject(method = "extractSlot", at = @At("TAIL"))
   private void larpRig$highlightSlot(GuiGraphicsExtractor var1, Slot var2, int var3, int var4, CallbackInfo var5) {
      int var6 = a.p(var2, var2 == this.hoveredSlot, this.menu);
      if (var6 != 0) {
         var1.fill(var2.x, var2.y, var2.x + 16, var2.y + 16, var6);
      }
   }
}
