package com.larpclient.mixin;

import com.larpclient.module.xg;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ParticleEngine.class, remap = false)
public class RemovalsParticleMixin {
   @Inject(method = "createParticle", at = @At("HEAD"), cancellable = true)
   private void weather(
      ParticleOptions var1, double var2, double var4, double var6, double var8, double var10, double var12, CallbackInfoReturnable<Particle> var14
   ) {
      if (var1.getType() == ParticleTypes.RAIN && xg.q("weather")) {
         var14.setReturnValue(null);
      }
   }
}
