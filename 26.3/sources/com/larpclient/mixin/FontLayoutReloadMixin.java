package com.larpclient.mixin;

import com.larpclient.ri;
import net.minecraft.client.gui.font.FontManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = FontManager.class, remap = false)
public class FontLayoutReloadMixin {
   @Inject(method = {"apply", "updateOptions"}, at = @At("TAIL"))
   private void clearLayout(CallbackInfo var1) {
      ri.g();
   }
}
