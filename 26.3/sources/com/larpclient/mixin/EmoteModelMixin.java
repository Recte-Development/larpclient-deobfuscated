package com.larpclient.mixin;

import com.larpclient.hp;
import com.larpclient.p8;
import com.larpclient.r9;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HumanoidModel.class, remap = false)
public abstract class EmoteModelMixin {
   @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V", at = @At("TAIL"))
   private void larp$emotePose(HumanoidRenderState var1, CallbackInfo var2) {
      if (var1 instanceof hp var3) {
         float var4 = var3.larp$emoteWeight();
         if (!(var4 <= 0.0F)) {
            r9.R((HumanoidModel<?>)this, var3.larp$emoteSample(), var4);
            if (this instanceof PlayerModel && var1 instanceof AvatarRenderState var5) {
               float[] var6 = r9.E(var3.larp$emoteSample(), var4);
               if (var6 != null) {
                  ((p8)this).larpApplyJoints(var6, var5);
               }
            }
         }
      }
   }
}
