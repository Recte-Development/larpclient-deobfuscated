package com.larpclient.loader;

import net.minecraft.client.player.LocalPlayer;

public interface pe extends AutoCloseable {
   boolean placing(LocalPlayer var1);

   @Override
   default void close() {
   }
}
