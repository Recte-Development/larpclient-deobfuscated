package com.larpclient.loader;

import net.minecraft.world.level.block.state.BlockState;

public interface m9 extends AutoCloseable {
   boolean skipsStuck(BlockState var1);

   boolean skipsBlockSpeed(BlockState var1, BlockState var2);

   @Override
   default void close() {
   }
}
