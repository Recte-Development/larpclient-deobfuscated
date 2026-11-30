package com.larpclient.mixin;

import com.larpclient.bk;
import com.larpclient.bn;
import com.larpclient.h4;
import com.larpclient.hd;
import com.larpclient.pt;
import com.larpclient.q2;
import com.larpclient.qu;
import com.larpclient.module.o8;
import com.larpclient.module.x7;
import com.larpclient.module.xf;
import com.larpclient.module.xp;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = GameRenderer.class, remap = false)
public class VisualFrameMixin {
   @Inject(method = "render", at = @At("HEAD"))
   private void larpFrame(CallbackInfo var1) {
      h4.G();
      qu.g();
      bk.a();
      xp.W();
      xf var2 = xf.H();
      if (var2 != null) {
         var2.u();
      }
   }

   @Inject(method = "extract", at = @At("HEAD"))
   private void larpExtract(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      h4.D();
      pt.t(var1.getGameTimeDeltaPartialTick(false));
      bk.Q();
      q2.F();
      hd.W();
   }

   @ModifyArg(
      method = "renderLevel",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ProjectionMatrixBuffer;getBuffer(Lorg/joml/Matrix4f;)Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;"
      )
   )
   private Matrix4f larpWorldProjection(Matrix4f var1) {
      bn.Y(var1);
      return var1;
   }

   @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;render()V"))
   private void larpBeforeGui(CallbackInfo var1) {
      x7.b();
      o8.c();
      bk.n();
   }

   @Inject(
      method = "render3dHud",
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/commands/CommandEncoder;clearDepthTexture(Lcom/mojang/renderpearl/api/textures/GpuTexture;D)V"
      )
   )
   private void larpBeforeHand(CallbackInfo var1) {
      h4.l();
   }

   @Inject(method = "render", at = @At(value = "INVOKE", shift = Shift.AFTER, target = "Lnet/minecraft/client/gui/render/GuiRenderer;render()V"))
   private void larpAfterGui(CallbackInfo var1) {
      h4.J();
   }
}
