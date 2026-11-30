package com.larpclient.mixin.bot;

import com.larpclient.sg;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = AbstractContainerScreen.class, remap = false)
public abstract class BotDrillPickMixin {
   @Shadow
   protected Slot hoveredSlot;

   @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
   private void larp$pickDrill(MouseButtonEvent var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      if (sg.O() && this instanceof InventoryScreen) {
         var3.setReturnValue(true);
         if (this.hoveredSlot != null && this.hoveredSlot.hasItem()) {
            sg.D(this.hoveredSlot.getItem());
         }
      }
   }
}
