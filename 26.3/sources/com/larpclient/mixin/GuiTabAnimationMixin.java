package com.larpclient.mixin;

import com.larpclient.module.xk;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = Hud.class, remap = false)
public class GuiTabAnimationMixin {
   @ModifyExpressionValue(method = "extractTabList", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;isDown()Z"))
   private boolean closingList(boolean var1) {
      xk var2 = xk.e();
      return var2 != null && var2.j() ? var1 || var2.Q$F() > 0.001 : var1;
   }
}
