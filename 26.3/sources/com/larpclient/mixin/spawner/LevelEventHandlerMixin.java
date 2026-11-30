package com.larpclient.mixin.spawner;

import com.larpclient.pq;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.LevelEventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = LevelEventHandler.class, remap = false)
public abstract class LevelEventHandlerMixin {
   @WrapOperation(
      method = "levelEvent",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;stateById(I)Lnet/minecraft/world/level/block/state/BlockState;", ordinal = 0)
   )
   private BlockState fakeSpawner$brokenState(int var1, Operation<BlockState> var2, int var3, BlockPos var4, int var5) {
      return pq.Y(var4, (BlockState)var2.call(new Object[]{var1}));
   }
}
