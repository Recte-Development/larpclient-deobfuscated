package com.larpclient.mixin;

import com.larpclient.c;
import com.larpclient.mk;
import com.larpclient.qo;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSelectionList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = AbstractSelectionList.class, remap = false)
public abstract class MenuListBackgroundMixin {
   @Inject(method = "extractListBackground", at = @At("HEAD"), cancellable = true)
   private void larpListBackground(GuiGraphicsExtractor var1, CallbackInfo var2) {
      if (Minecraft.getInstance().level == null && c.j()) {
         AbstractSelectionList var3 = (AbstractSelectionList)this;
         qo.M(var1, var3.getX(), var3.getY(), var3.getWidth(), var3.getHeight(), mk.xv);
         var2.cancel();
      }
   }

   @Inject(method = "extractListSeparators", at = @At("HEAD"), cancellable = true)
   private void larpListEdges(GuiGraphicsExtractor var1, CallbackInfo var2) {
      if (Minecraft.getInstance().level == null && c.j()) {
         AbstractSelectionList var3 = (AbstractSelectionList)this;
         int var4 = mk.j;
         qo.M(var1, var3.getX(), var3.getY() - 1, var3.getWidth(), 1, var4);
         qo.M(var1, var3.getX(), var3.getBottom(), var3.getWidth(), 1, var4);
         var2.cancel();
      }
   }
}
