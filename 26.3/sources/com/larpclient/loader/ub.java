package com.larpclient.loader;

import com.larpclient.module.Module;
import net.minecraft.core.BlockPos;

public interface ub extends AutoCloseable {
   void attach(ub.w var1);

   void enable();

   void disable();

   void tick();

   String status();

   @Override
   default void close() {
      this.disable();
   }

   interface w {
      Module module();

      com.larpclient.module.z range();

      com.larpclient.module.z delay();

      com.larpclient.module.q waterlogged();

      com.larpclient.module.q ignoreOwn();

      Long ownWater(BlockPos var1);

      void pruneOwnWater(long var1);

      void clearOwnWater();
   }
}
