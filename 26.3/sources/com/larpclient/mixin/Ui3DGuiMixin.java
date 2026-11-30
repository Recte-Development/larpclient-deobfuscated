package com.larpclient.mixin;

import com.larpclient.module.ow;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = Gui.class, remap = false)
public abstract class Ui3DGuiMixin {
   @WrapOperation(
      method = "extractRenderState(Lnet/minecraft/client/DeltaTracker;ZZ)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Hud;extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V"
      )
   )
   private void larp$hideHud(Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation<Void> var4) {
      if (!ow.y()) {
         var4.call(new Object[]{var1, var2, var3});
      }
   }
}
