package com.larpclient.mixin;

import com.larpclient.h4;
import com.larpclient.hk;
import com.larpclient.module.xd;
import com.larpclient.module.xw;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = GameRenderer.class, remap = false)
public abstract class EchoHandMixin {
   @WrapOperation(
      method = "render3dHud",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lnet/minecraft/client/renderer/state/level/PlayerRenderState;Lcom/mojang/renderpearl/api/textures/GpuTextureView;)V"
      )
   )
   private void larp$echoHands(GameRenderer var1, CameraRenderState var2, PlayerRenderState var3, GpuTextureView var4, Operation<Void> var5) {
      if (var2.isPanoramicMode) {
         xd.u();
         xw.P();
         hk.T();
      }

      boolean var6 = !var2.isPanoramicMode && h4.Z();
      if (var6) {
         h4.I();

         try {
            var5.call(new Object[]{var1, var2, var3, var4});
         } finally {
            h4.N();
         }
      }

      boolean var7 = !var2.isPanoramicMode && xw.l();
      boolean var8 = !var2.isPanoramicMode && xd.v();
      boolean var9 = !var2.isPanoramicMode && hk.q();
      boolean var10 = false;

      try {
         if (var6) {
            h4.W(() -> var5.call(new Object[]{var1, var2, var3, var4}));
         } else {
            var5.call(new Object[]{var1, var2, var3, var4});
         }

         var10 = true;
      } finally {
         if (var7) {
            if (var10) {
               xw.H();
            } else {
               xw.P();
            }
         }

         if (var8) {
            if (var10) {
               xd.l();
            } else {
               xd.D();
            }
         }

         if (var9) {
            if (var10) {
               hk.Q();
            } else {
               hk.T();
            }
         }

         if (var6) {
            h4.b();
         }
      }
   }
}
