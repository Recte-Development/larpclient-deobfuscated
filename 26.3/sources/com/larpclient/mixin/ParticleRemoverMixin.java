package com.larpclient.mixin;

import com.larpclient.module.xh;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.TerrainParticle;
import net.minecraft.core.particles.ParticleOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ParticleEngine.class, remap = false)
public abstract class ParticleRemoverMixin {
   @WrapWithCondition(
      method = "createParticle",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/ParticleEngine;add(Lnet/minecraft/client/particle/Particle;)V")
   )
   private boolean larp(ParticleEngine var1, Particle var2, @Local(argsOnly = true) ParticleOptions var3) {
      return var3 == null || !xh.T(var3.getType());
   }

   @Inject(method = "add", at = @At("HEAD"), cancellable = true)
   private void larp$terrain(Particle var1, CallbackInfo var2) {
      if (var1 instanceof TerrainParticle && xh.B()) {
         var2.cancel();
      }
   }
}
