package com.larpclient.mixin;

import com.larpclient.loader.p8;
import com.larpclient.module.wy;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PlayerModel.class, remap = false)
public abstract class BoobsPlayerModelMixin implements p8.v {
   @Unique
   private int t;
   @Unique
   private Object X;

   @Override
   public void larp$boobsKind(int var1) {
      this.t = var1;
   }

   @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V", at = @At("TAIL"))
   private void larp$boobs(AvatarRenderState var1, CallbackInfo var2) {
      if (this.t != 0) {
         p8.d var3 = (p8.d)var1;
         this.X = wy.f((PlayerModel)this, this.X, this.t, var3.larp$boobs(), var3.larp$butt(), var3.larp$motion());
      }
   }
}
