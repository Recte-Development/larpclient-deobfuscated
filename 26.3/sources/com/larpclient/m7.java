package com.larpclient;

import com.larpclient.module.x9;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public final class m7 extends RenderLayer<AvatarRenderState, PlayerModel> {
   public m7(RenderLayerParent<AvatarRenderState, PlayerModel> var1) {
      super(var1);
   }

   public void w(PoseStack var1, SubmitNodeCollector var2, int var3, AvatarRenderState var4, float var5, float var6) {
      int var10000 = pb.z;
      pb var8 = ((k6)var4).larp$korblox();
      int var7 = var10000;
      if (var8 != null) {
         AvatarRenderState var11 = var4;
         if (var7 == 0) {
            if (var4.isInvisible) {
               return;
            }

            var11 = var4;
         }

         if (var7 == 0) {
            if (var11.isSpectator) {
               return;
            }

            var11 = var4;
         }

         int var9 = LivingEntityRenderer.getOverlayCoords(var11, 0.0F);
         PlayerModel var10 = (PlayerModel)this.getParentModel();
         pb var12 = var8;
         if (var7 == 0) {
            if (var8.right()) {
               x9.D(var1, var2, var10.rightLeg, var8, var3, var9, false);
            }

            var12 = var8;
         }

         if (var12.left()) {
            x9.D(var1, var2, var10.leftLeg, var8, var3, var9, true);
         }
      }
   }
}
