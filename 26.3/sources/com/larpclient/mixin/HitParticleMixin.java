package com.larpclient.mixin;

import com.larpclient.module.x8;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LocalPlayer.class, remap = false)
public class HitParticleMixin {
   @Inject(method = {"crit", "magicCrit"}, at = @At("HEAD"), cancellable = true)
   private void suppressDefaultHitEmitter(Entity var1, CallbackInfo var2) {
      x8 var3 = x8.j();
      if (var3 != null && var3.l()) {
         var2.cancel();
      }
   }
}
