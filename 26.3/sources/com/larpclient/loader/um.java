package com.larpclient.loader;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.chunk.LevelChunk;

public interface um extends AutoCloseable {
   void reset();

   void start(ClientLevel var1);

   void stop();

   void unload(ClientLevel var1, LevelChunk var2);

   void tick(um.i var1);

   void draw(um.i var1);

   int litChunks();

   int trackedChunks();

   @Override
   default void close() {
      this.stop();
   }

   interface i {
      int maximumY();

      int radius();

      double alpha();

      int renderLimit();
   }
}
