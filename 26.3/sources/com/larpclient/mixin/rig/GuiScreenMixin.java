package com.larpclient.mixin.rig;

import com.larpclient.k2;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Gui.class, remap = false)
public abstract class GuiScreenMixin {
   @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
   private void clumps$fiftyInventory(Screen var1, CallbackInfo var2) {
      if (var1 instanceof InventoryScreen) {
         if (k2.V()) {
            var2.cancel();
         }
      }
   }
}
