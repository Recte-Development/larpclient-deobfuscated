package com.larpclient.mixin;

import com.larpclient.gw;
import com.larpclient.module.ow;
import com.larpclient.module.v4;
import com.larpclient.module.v6;
import com.larpclient.module.vh;
import com.larpclient.module.wx;
import com.larpclient.module.xi;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LivingEntityRenderer.class, remap = false)
public class LivingEntityRendererMixin<T extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel<? super S>> {
   @Inject(
      method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
      at = @At("RETURN")
   )
   private void onUpdateRenderState(T var1, S var2, float var3, CallbackInfo var4) {
      try {
         wx var5 = wx.l();
         int var6 = var5 != null && var5.isEnabled() ? var5.r(var1) : 0;
         if (var6 == 0 && xi.j()) {
            var6 = xi.H(var1);
         }

         if (var6 != 0) {
            var2.outlineColor = var6;
         }

         v6 var7 = v6.t();
         v4 var8 = v4.N();
         if ((var7 != null || var8 != null) && var1 == Minecraft.getInstance().player) {
            float var9 = var2.bodyRot + var2.yRot;
            if (var8 != null && var8.A()) {
               var2.bodyRot = var8.L(var2.bodyRot, var9);
            } else if (var7 != null) {
               var2.bodyRot = var7.P(var2.bodyRot, var9);
            }

            var2.yRot = Mth.wrapDegrees(var9 - var2.bodyRot);
         }

         vh var11 = vh.m();
         if (var11 != null && var1 == Minecraft.getInstance().player) {
            var2.bodyRot = var11.Q(var2.bodyRot, var3);
            var2.yRot = var11.f(var2.yRot);
         }

         if (var1 == Minecraft.getInstance().player) {
            ow.R(var1, var2, var3);
         }
      } catch (Exception var10) {
         gw.f("Render", "LivingEntityRendererMixin callback failed", var10);
      }
   }
}
