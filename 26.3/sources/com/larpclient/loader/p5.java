package com.larpclient.loader;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.chunk.LevelChunk;

public interface p5 extends AutoCloseable {
   void start(ClientLevel var1);

   void stop();

   void chunkLoaded(ClientLevel var1, LevelChunk var2);

   void chunkUnloaded(p5.h var1, ClientLevel var2, LevelChunk var3, boolean var4);

   void blockUpdate(ClientLevel var1, BlockPos var2);

   void markersChanged(p5.h var1);

   void tick(p5.h var1);

   void draw(p5.h var1);

   int passages();

   @Override
   default void close() {
      this.stop();
   }

   interface h {
      int opacity();

      int singleColor();

      int wideColor();

      long markerLimit();
   }
}
