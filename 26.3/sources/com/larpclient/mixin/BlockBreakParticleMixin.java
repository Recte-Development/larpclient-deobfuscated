package com.larpclient.mixin;

import com.larpclient.module.xg;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ClientLevel.class, remap = false)
public class BlockBreakParticleMixin {
   @Inject(method = "addDestroyBlockEffect", at = @At("HEAD"), cancellable = true)
   private void onAddBlockBreakParticles(BlockPos var1, BlockState var2, CallbackInfo var3) {
      if (xg.q("breakParticles")) {
         var3.cancel();
      }
   }

   @Inject(method = "addBreakingParticles", at = @At("HEAD"), cancellable = true)
   private void breaking(BlockPos var1, Direction var2, BlockState var3, CallbackInfo var4) {
      if (xg.q("breakParticles")) {
         var4.cancel();
      }
   }
}
