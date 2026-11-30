package com.larpclient.mixin;

import com.larpclient.s9;
import com.larpclient.module.wv;
import com.larpclient.module.x3;
import java.util.UUID;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.player.PlayerSkin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = AbstractClientPlayer.class, remap = false)
public class LarpPlayerSkinMixin {
   @Inject(method = "getSkin", at = @At("RETURN"), cancellable = true)
   private void larpSkin(CallbackInfoReturnable<PlayerSkin> var1) {
      UUID var2 = ((AbstractClientPlayer)this).getUUID();
      PlayerSkin var3 = s9.i(var2, (PlayerSkin)var1.getReturnValue());
      x3 var4 = x3.O();
      if (var4 != null) {
         var3 = var4.h(var2, var3);
      }

      wv var5 = wv.v();
      var1.setReturnValue(var5 == null ? var3 : var5.M(var2, var3));
   }
}
