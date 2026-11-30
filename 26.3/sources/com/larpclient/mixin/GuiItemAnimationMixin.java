package com.larpclient.mixin;

import com.larpclient.module.xk;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = AbstractContainerScreen.class, remap = false)
public abstract class GuiItemAnimationMixin {
   @Shadow
   protected Slot hoveredSlot;
   @Unique
   private boolean w;

   @Inject(method = "extractSlot", at = @At("HEAD"))
   private void slot(GuiGraphicsExtractor var1, Slot var2, int var3, int var4, CallbackInfo var5) {
      xk var6 = xk.e();
      this.w = var6 != null && var6.Y();
      if (this.w) {
         float var7 = var6.h(var2, var2 == this.hoveredSlot && var2.isActive());
         var1.pose().pushMatrix();
         var1.pose().translate(var2.x + 8.0F, var2.y + 8.0F);
         var1.pose().scale(var7, var7);
         var1.pose().translate(-var2.x - 8.0F, -var2.y - 8.0F);
      }
   }

   @Inject(method = "extractSlot", at = @At("RETURN"))
   private void endSlot(GuiGraphicsExtractor var1, Slot var2, int var3, int var4, CallbackInfo var5) {
      if (this.w) {
         var1.pose().popMatrix();
         this.w = false;
      }
   }
}
