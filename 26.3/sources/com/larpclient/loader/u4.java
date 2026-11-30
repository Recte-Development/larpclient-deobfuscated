package com.larpclient.loader;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public interface u4 extends AutoCloseable {
   VoxelShape surface(BlockState var1, CollisionGetter var2, BlockPos var3, EntityCollisionContext var4);

   @Override
   default void close() {
   }
}
