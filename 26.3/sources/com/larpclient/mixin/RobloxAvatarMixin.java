package com.larpclient.mixin;

import com.larpclient.gw;
import com.larpclient.k6;
import com.larpclient.kl;
import com.larpclient.m7;
import com.larpclient.pb;
import com.larpclient.qg;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = AvatarRenderer.class, remap = false)
public abstract class RobloxAvatarMixin {
   @Inject(method = "<init>(Lnet/minecraft/client/renderer/entity/EntityRendererProvider$Context;Z)V", at = @At("TAIL"))
   private void larp$korbloxLayer(Context var1, boolean var2, CallbackInfo var3) {
      AvatarRenderer var4 = (AvatarRenderer)this;
      ((qg)var4.getModel()).larp$markSkin();
      ((RobloxLayerAccessor)this).larp(new m7(var4));
   }

   @Inject(
      method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
      at = @At("TAIL")
   )
   private void larp$extractRoblox(Avatar var1, AvatarRenderState var2, float var3, CallbackInfo var4) {
      try {
         kl.C(var1, var2);
      } catch (RuntimeException var6) {
         kl.Q(var2);
         gw.f("Roblox", "Headless/Korblox extraction failed; native head and legs kept", var6);
      }
   }

   @Mixin(value = AvatarRenderState.class, remap = false)
   public abstract static class State implements k6 {
      @Unique
      private int j;
      @Unique
      private pb g;

      @Override
      public int larp$headless() {
         return this.j;
      }

      @Override
      public pb larp$korblox() {
         return this.g;
      }

      @Override
      public void larp$roblox(int var1, pb var2) {
         this.j = var1;
         this.g = var2;
      }
   }
}
