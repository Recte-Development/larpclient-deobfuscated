package com.larpclient.mixin;

import com.larpclient.gw;
import com.larpclient.hp;
import com.larpclient.k9;
import com.larpclient.r9;
import com.larpclient.module.o_;
import com.larpclient.module.w1;
import com.larpclient.module.x1;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = AvatarRenderer.class, remap = false)
public abstract class EmoteAvatarMixin {
   @Inject(
      method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
      at = @At("TAIL")
   )
   private void larp$extractEmote(Avatar var1, AvatarRenderState var2, float var3, CallbackInfo var4) {
      try {
         x1.j(var1, var2, var3);
      } catch (RuntimeException var8) {
         ((hp)var2).larp$setEmoteWeight(0.0F);
         gw.f("Emotes", "Emote sampling failed; native pose kept", var8);
      }

      if (!(((hp)var2).larp$emoteWeight() > 0.0F)) {
         try {
            o_.T(var1, var2, var3);
         } catch (RuntimeException var7) {
            ((hp)var2).larp$setEmoteWeight(0.0F);
            ((hp)var2).larp$setEmoteProp(null, 0.0F);
            gw.f("Yart", "Hit sampling failed; native pose kept", var7);
         }

         if (!(((hp)var2).larp$emoteWeight() > 0.0F)) {
            try {
               w1.o(var1, var2, var3);
            } catch (RuntimeException var6) {
               ((hp)var2).larp$setEmoteWeight(0.0F);
               ((hp)var2).larp$setEmoteProp(null, 0.0F);
               gw.f("FakeGirlfriend", "Companion pose sampling failed; native pose kept", var6);
            }
         }
      }
   }

   @Inject(
      method = "setupRotations(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;FF)V",
      at = @At("RETURN")
   )
   private void larp$emoteBody(AvatarRenderState var1, PoseStack var2, float var3, float var4, CallbackInfo var5) {
      hp var6 = (hp)var1;
      if (var6.larp$emoteWeight() > 0.0F) {
         r9.t(var2, var6.larp$emoteSample(), var6.larp$emoteWeight());
      }
   }

   @Mixin(value = AvatarRenderState.class, remap = false)
   public abstract static class State implements hp {
      @Unique
      private final float[] U = new float[k9.f];
      @Unique
      private float s;
      @Unique
      private float o;
      @Unique
      private String z;

      @Override
      public float[] larp$emoteSample() {
         return this.U;
      }

      @Override
      public float larp$emoteWeight() {
         return this.s;
      }

      @Override
      public void larp$setEmoteWeight(float var1) {
         this.s = var1;
      }

      @Override
      public String larp$emoteProp() {
         return this.z;
      }

      @Override
      public float larp$emoteCycle() {
         return this.o;
      }

      @Override
      public void larp$setEmoteProp(String var1, float var2) {
         this.z = var1;
         this.o = var2;
      }
   }
}
