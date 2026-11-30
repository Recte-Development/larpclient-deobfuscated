package com.larpclient.mixin;

import com.larpclient.module.v_;
import com.larpclient.module.vq;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = MultiPlayerGameMode.class, remap = false)
public abstract class CrystalInteractionMixin {
   @Inject(method = "attack", at = @At("TAIL"))
   private void larpCrystalAttacked(Player var1, Entity var2, CallbackInfo var3) {
      v_.N(var1, var2);
      vq.i(var1, var2);
   }
}
