package com.larpclient.mixin.larp.cosmetic;

import com.larpclient.p8;
import com.larpclient.qn;
import com.larpclient.s_;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PlayerModel.class, remap = false)
public abstract class WalkPlayerModelMixin implements p8 {
   @Unique
   private qn Q;

   @Unique
   @Override
   public void larpRestoreWalkRig() {
      if (this.Q != null) {
         this.Q.w();
      }
   }

   @Unique
   @Override
   public void larpApplyJoints(float[] var1, AvatarRenderState var2) {
      if (this.Q == null) {
         this.Q = new qn((PlayerModel)this);
      }

      this.Q.L(var1, var2);
   }

   @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V", at = @At("HEAD"))
   private void larpRestoreWalk(AvatarRenderState var1, CallbackInfo var2) {
      if (this.Q != null) {
         this.Q.w();
      }
   }

   @Inject(
      method = "translateToHand(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lnet/minecraft/world/entity/HumanoidArm;Lcom/mojang/blaze3d/vertex/PoseStack;)V",
      at = @At("RETURN")
   )
   private void larpWalkHand(AvatarRenderState var1, HumanoidArm var2, PoseStack var3, CallbackInfo var4) {
      if (this.Q != null) {
         this.Q.H(var2, var3);
      }
   }

   @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V", at = @At("TAIL"))
   private void larpWalkPose(AvatarRenderState var1, CallbackInfo var2) {
      s_ var3 = s_.N();
      if (var3 != null) {
         PlayerModel var4 = (PlayerModel)this;
         float[] var5 = var3.H(var4, var1);
         if (var5 != null) {
            if (this.Q == null) {
               this.Q = new qn(var4);
            }

            this.Q.L(var5, var1);
         }
      }
   }
}
