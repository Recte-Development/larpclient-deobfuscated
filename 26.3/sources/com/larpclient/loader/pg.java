package com.larpclient.loader;

import net.minecraft.client.player.LocalPlayer;

public interface pg extends AutoCloseable {
   int sword(LocalPlayer var1);

   boolean due(long var1, long var3, double var5);

   @Override
   default void close() {
   }
}
