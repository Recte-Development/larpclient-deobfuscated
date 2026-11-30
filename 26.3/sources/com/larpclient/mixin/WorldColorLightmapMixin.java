package com.larpclient.mixin;

import com.larpclient.gj;
import com.larpclient.module.o8;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LightmapRenderStateExtractor.class, remap = false)
public abstract class WorldColorLightmapMixin {
   @Shadow
   private boolean needsUpdate;
   @Unique
   private int n = -1;
   @Unique
   private float A;
   @Unique
   private Object F;

   @Inject(method = "extract", at = @At("HEAD"))
   private void refreshTint(LightmapRenderState var1, float var2, CallbackInfo var3) {
      o8 var4 = o8.F();
      boolean var5 = var4 != null && var4.T();
      int var6 = var5 ? var4.q.getValue() : -1;
      float var7 = var5 ? var4.p.getValue().floatValue() : 0.0F;
      ClientLevel var8 = Minecraft.getInstance().level;
      if (var8 != this.F || var6 != this.n || var7 != this.A) {
         this.needsUpdate = true;
         this.F = var8;
         this.n = var6;
         this.A = var7;
      }
   }

   @Inject(method = "extract", at = @At("TAIL"))
   private void tintLighting(LightmapRenderState var1, float var2, CallbackInfo var3) {
      Minecraft var4 = Minecraft.getInstance();
      if (var4.level != null && var4.player != null) {
         gj.p(var1, this.n, this.A);
      }
   }
}
