package com.larpclient.mixin;

import com.larpclient.module.d4;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Entity.class, remap = false)
public abstract class SlowdownMixin {
   @Inject(method = "makeStuckInBlock", at = @At("HEAD"), cancellable = true)
   private void web(BlockState var1, Vec3 var2, CallbackInfo var3) {
      if (this == Minecraft.getInstance().player && d4.U(var1)) {
         ((Entity)this).resetFallDistance();
         var3.cancel();
      }
   }

   @Inject(method = "getBlockSpeedFactor", at = @At("RETURN"), cancellable = true)
   private void soulSand(CallbackInfoReturnable<Float> var1) {
      Entity var2 = (Entity)this;
      if (var2 == Minecraft.getInstance().player && d4.U(var2)) {
         var1.setReturnValue(1.0F);
      }
   }
}
