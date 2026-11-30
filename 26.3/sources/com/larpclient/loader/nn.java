package com.larpclient.loader;

import net.minecraft.client.player.LocalPlayer;

public interface nn extends AutoCloseable {
   boolean holds(LocalPlayer var1);

   @Override
   default void close() {
   }
}
