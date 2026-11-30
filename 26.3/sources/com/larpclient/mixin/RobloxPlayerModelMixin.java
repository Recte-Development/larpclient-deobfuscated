package com.larpclient.mixin;

import com.larpclient.k6;
import com.larpclient.kl;
import com.larpclient.qg;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PlayerModel.class, remap = false)
public abstract class RobloxPlayerModelMixin implements qg {
   private static final String q = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V";
   @Unique
   private boolean j;
   @Unique
   private boolean B;

   @Override
   public void larp$markSkin() {
      this.j = true;
   }

   @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V", at = @At("HEAD"))
   private void larp$restoreHead(AvatarRenderState var1, CallbackInfo var2) {
      if (this.B) {
         ((PlayerModel)this).head.visible = true;
         this.B = false;
      }
   }

   @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V", at = @At("TAIL"))
   private void larp$roblox(AvatarRenderState var1, CallbackInfo var2) {
      k6 var3 = (k6)var1;
      if (kl.Q((PlayerModel)this, this.j, var3.larp$headless(), var3.larp$korblox())) {
         this.B = true;
      }
   }
}
