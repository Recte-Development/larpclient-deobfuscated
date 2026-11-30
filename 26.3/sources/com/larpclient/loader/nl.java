package com.larpclient.loader;

import net.minecraft.core.BlockPos;

public interface nl extends AutoCloseable {
   void enable(nl.l var1);

   void tick(nl.l var1);

   void release(nl.l var1);

   boolean beforeMine(nl.l var1, BlockPos var2);

   @Override
   void close();

   interface l {
      boolean restore();

      boolean protect();

      boolean mining();
   }
}
