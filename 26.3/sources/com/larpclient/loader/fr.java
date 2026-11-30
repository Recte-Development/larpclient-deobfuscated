package com.larpclient.loader;

import net.minecraft.client.player.LocalPlayer;

public interface fr extends AutoCloseable {
   void eat(LocalPlayer var1);

   void release();

   @Override
   default void close() {
      this.release();
   }
}
