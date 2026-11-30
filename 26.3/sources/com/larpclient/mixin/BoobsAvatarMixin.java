package com.larpclient.mixin;

import com.larpclient.gw;
import com.larpclient.loader.p8;
import com.larpclient.module.wy;
import java.util.Arrays;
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
public abstract class BoobsAvatarMixin {
   @Inject(method = "<init>(Lnet/minecraft/client/renderer/entity/EntityRendererProvider$Context;Z)V", at = @At("TAIL"))
   private void larp$boobsSkin(Context var1, boolean var2, CallbackInfo var3) {
      wy.N(((AvatarRenderer)this).getModel(), 1);
   }

   @Inject(
      method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
      at = @At("TAIL")
   )
   private void larp$extractBoobs(Avatar var1, AvatarRenderState var2, float var3, CallbackInfo var4) {
      try {
         wy.B(var1, var2, var3);
      } catch (RuntimeException var7) {
         p8.d var6 = (p8.d)var2;
         var6.larp$boobs(0.0F);
         var6.larp$butt(0.0F);
         Arrays.fill(var6.larp$motion(), 0.0F);
         gw.f("Boobs", "Boobs extraction failed; the native flat chest and back are kept", var7);
      }
   }

   @Mixin(value = AvatarRenderState.class, remap = false)
   public abstract static class State implements p8.d {
      @Unique
      private float Z;
      @Unique
      private float n;
      @Unique
      private final float[] h = new float[5];

      @Override
      public float larp$boobs() {
         return this.Z;
      }

      @Override
      public void larp$boobs(float var1) {
         this.Z = var1;
      }

      @Override
      public float larp$butt() {
         return this.n;
      }

      @Override
      public void larp$butt(float var1) {
         this.n = var1;
      }

      @Override
      public float[] larp$motion() {
         return this.h;
      }
   }
}
