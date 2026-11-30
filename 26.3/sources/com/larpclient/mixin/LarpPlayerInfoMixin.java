package com.larpclient.mixin;

import com.larpclient.s9;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.player.PlayerSkin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = PlayerInfo.class, remap = false)
public class LarpPlayerInfoMixin {
   @Inject(method = "getSkin", at = @At("RETURN"), cancellable = true)
   private void larpSkin(CallbackInfoReturnable<PlayerSkin> var1) {
      var1.setReturnValue(s9.i(((PlayerInfo)this).getProfile().id(), (PlayerSkin)var1.getReturnValue()));
   }
}
