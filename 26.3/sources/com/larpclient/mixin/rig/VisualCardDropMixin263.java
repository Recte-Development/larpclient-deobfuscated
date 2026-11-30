package com.larpclient.mixin.rig;

import com.larpclient.k2;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = MultiPlayerGameMode.class, remap = false)
public class VisualCardDropMixin263 {
   @Inject(method = "dropItem", at = @At("HEAD"), cancellable = true)
   private void dropVisibleCards(LocalPlayer var1, boolean var2, CallbackInfo var3) {
      if (k2.N(var2)) {
         var3.cancel();
      }
   }
}
