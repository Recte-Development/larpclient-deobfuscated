package com.larpclient.mixin.spawner;

import com.larpclient.pq;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = LevelChunk.class, remap = false)
public abstract class LevelChunkMixin {
   @Shadow
   @Final
   private Level level;

   @Redirect(
      method = {"createBlockEntity", "promotePendingBlockEntity", "setBlockEntity"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/chunk/LevelChunk;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"
      )
   )
   private BlockState fakeSpawner$blockEntityStorageState(LevelChunk var1, BlockPos var2) {
      if (this.level instanceof ClientLevel && pq.J(var2)) {
         int var3 = var1.getSectionIndex(var2.getY());
         return var3 >= 0 && var3 < var1.getSections().length
            ? var1.getSection(var3).getBlockState(var2.getX() & 15, var2.getY() & 15, var2.getZ() & 15)
            : Blocks.AIR.defaultBlockState();
      } else {
         return var1.getBlockState(var2);
      }
   }
}
