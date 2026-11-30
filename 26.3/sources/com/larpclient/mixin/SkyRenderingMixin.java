package com.larpclient.mixin;

import com.larpclient.h4;
import com.larpclient.module.xf;
import com.larpclient.module.xp;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = SkyRenderer.class, remap = false)
public class SkyRenderingMixin {
   @Shadow
   @Final
   private RenderTarget renderTarget;
   @Unique
   private boolean I;

   @Inject(method = "render", at = @At("HEAD"))
   private void renderCustomSky(GpuBufferSlice var1, SkyRenderState var2, CallbackInfo var3) {
      this.I = this.Q();
   }

   @Inject(method = "renderSkyDisc", at = @At("HEAD"), cancellable = true)
   private void skipVanillaDisc(CallbackInfo var1) {
      if (this.I) {
         var1.cancel();
      }
   }

   @Inject(method = "renderEndSky", at = @At("HEAD"), cancellable = true)
   private void skipVanillaEndSky(CallbackInfo var1) {
      if (this.I) {
         var1.cancel();
      }
   }

   @Unique
   private boolean Q() {
      RenderTarget var1 = h4.E(this.renderTarget);
      boolean var2 = var1 != this.renderTarget;
      if (xp.U$Z()) {
         return xp.h$xp().w(var1) && !var2;
      }

      xf var3 = xf.H();
      return var3 != null && var3.P() && var3.e(var1) && !var2;
   }

   @Unique
   private static boolean K() {
      xf var0 = xf.H();
      return var0 != null && var0.g();
   }

   @Inject(method = "renderSunMoonAndStars", at = @At("HEAD"), cancellable = true)
   private void hidePresetCelestials(CallbackInfo var1) {
      if (!h4.S()) {
         if (K()) {
            var1.cancel();
         }
      }
   }

   @Inject(method = "extractRenderState", at = @At("RETURN"))
   private void extractCustomSky(ClientLevel var1, float var2, Camera var3, SkyRenderState var4, CallbackInfo var5) {
      if (!h4.S()) {
         if (xp.U$Z()) {
            var4.starBrightness = xp.h().L() ? 0.0F : xp.h().m() * var4.rainBrightness;
         }
      }
   }

   @Inject(method = "renderSun", at = @At("HEAD"), cancellable = true)
   private void hideSun(CallbackInfo var1) {
      if (!h4.S()) {
         if (xp.U() && (float)(!xp.h$xp().K() ? 1 : 0)) {
            var1.cancel();
         }
      }
   }

   @Inject(method = "renderMoon", at = @At("HEAD"), cancellable = true)
   private void hideMoon(CallbackInfo var1) {
      if (!h4.S()) {
         if (xp.U() && (float)(!xp.h$xp().E() ? 1 : 0)) {
            var1.cancel();
         }
      }
   }

   @Inject(method = "renderDarkDisc", at = @At("HEAD"), cancellable = true)
   private void hideDarkDisc(CallbackInfo var1) {
      if (!h4.S()) {
         if (xp.U() || (float)(K() ? 1 : 0)) {
            var1.cancel();
         }
      }
   }

   @Inject(method = "renderSunriseAndSunset", at = @At("HEAD"), cancellable = true)
   private void hideVanillaSunset(CallbackInfo var1) {
      if (!h4.S()) {
         if (xp.U() || (float)(K() ? 1 : 0)) {
            var1.cancel();
         }
      }
   }

   @Inject(method = "close", at = @At("HEAD"))
   private void closeCustomSky(CallbackInfo var1) {
      xp.I();
   }
}
