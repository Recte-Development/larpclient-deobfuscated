package com.larpclient.mixin;

import com.larpclient.h4;
import com.larpclient.module.xb;
import com.larpclient.module.xf;
import com.larpclient.module.xp;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.AtmosphericFogEnvironment;
import net.minecraft.util.ARGB;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = AtmosphericFogEnvironment.class, remap = false)
public class FogRendererMixin {
   @Inject(method = "setupFog", at = @At("RETURN"))
   private void onApplyFogDistances(FogData var1, Camera var2, ClientLevel var3, float var4, DeltaTracker var5, CallbackInfo var6) {
      if (!h4.S()) {
         xp var7 = xp.h$xp();
         if (xp.U$Z()) {
            float var8 = var7.O();
            var1.environmentalStart *= var8;
            var1.environmentalEnd *= var8;
            var1.renderDistanceStart *= var8;
            var1.renderDistanceEnd *= var8;
            var1.skyEnd *= var8;
            var1.cloudEnd *= var8;
         }

         if (xb.j()) {
            var1.skyEnd = Math.max(var1.skyEnd, 512.0F);
         }
      }
   }

   @Inject(method = "getBaseColor", at = @At("RETURN"), cancellable = true)
   private void onGetFogColor(ClientLevel var1, Camera var2, int var3, float var4, CallbackInfoReturnable<Vector3fc> var5) {
      if (!h4.S()) {
         xp var6 = xp.h$xp();
         xf var7 = xf.H();
         int var8;
         if (xp.U$Z()) {
            if (!var6.m$Z()) {
               return;
            }

            var8 = var6.q().horizon();
         } else {
            if (var7 == null || !var7.P()) {
               return;
            }

            var8 = var7.c();
         }

         var5.setReturnValue(new Vector3f(ARGB.redFloat(var8), ARGB.greenFloat(var8), ARGB.blueFloat(var8)));
      }
   }
}
