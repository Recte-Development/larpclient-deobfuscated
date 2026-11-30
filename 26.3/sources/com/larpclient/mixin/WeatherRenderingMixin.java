package com.larpclient.mixin;

import com.larpclient.so;
import com.larpclient.module.xg;
import com.larpclient.module.xv;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = WeatherEffectRenderer.class, remap = false)
public class WeatherRenderingMixin {
   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   private void onRenderPrecipitation(CallbackInfo var1) {
      if (so.B() || xv.b() || xg.q("weather")) {
         var1.cancel();
      }
   }
}
