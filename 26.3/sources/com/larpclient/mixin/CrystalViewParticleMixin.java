package com.larpclient.mixin;

import com.larpclient.module.w6;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = ParticleEngine.class, remap = false)
public abstract class CrystalViewParticleMixin {
   @WrapWithCondition(
      method = "createParticle",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/ParticleEngine;add(Lnet/minecraft/client/particle/Particle;)V")
   )
   private boolean larp(
      ParticleEngine var1,
      Particle var2,
      @Local(argsOnly = true) ParticleOptions var3,
      @Local(argsOnly = true, ordinal = 0) double var4,
      @Local(argsOnly = true, ordinal = 1) double var6,
      @Local(argsOnly = true, ordinal = 2) double var8
   ) {
      if (var3 == null) {
         return true;
      }

      Identifier var10 = BuiltInRegistries.PARTICLE_TYPE.getKey(var3.getType());
      return var10 == null || !var10.getNamespace().equals("minecraft") || !w6.g(var10.getPath(), var4, var6, var8);
   }
}
