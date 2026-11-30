package com.larpclient.mixin;

import com.larpclient.module.wt;
import net.minecraft.client.renderer.extract.LevelExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value = LevelExtractor.class, remap = false)
public abstract class PerformanceEntityDistanceMixin {
   @ModifyArg(method = "extractVisibleEntities", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;setViewScale(D)V"))
   private double larp$entityDistance(double var1) {
      return wt.f(var1);
   }
}
