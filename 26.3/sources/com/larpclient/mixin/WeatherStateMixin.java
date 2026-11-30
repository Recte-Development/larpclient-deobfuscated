package com.larpclient.mixin;

import com.larpclient.module.xv;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Level.class, remap = false)
public class WeatherStateMixin {
   @Inject(method = {"getRainLevel", "getThunderLevel"}, at = @At("HEAD"), cancellable = true)
   private void clearWeather(float var1, CallbackInfoReturnable<Float> var2) {
      if (this instanceof ClientLevel && xv.b()) {
         var2.setReturnValue(0.0F);
      }
   }
}
