package com.larpclient.mixin;

import com.larpclient.module.xy;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = BlockStateBase.class, remap = false)
public abstract class UniformBlockModelSeedMixin {
   @Inject(method = "getSeed(Lnet/minecraft/core/BlockPos;)J", at = @At("HEAD"), cancellable = true)
   private void larp$uniformModelSeed(BlockPos var1, CallbackInfoReturnable<Long> var2) {
      if (xy.a()) {
         var2.setReturnValue(42L);
      }
   }
}
