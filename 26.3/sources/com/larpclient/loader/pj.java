package com.larpclient.loader;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;

public interface pj extends AutoCloseable {
   Entity target(LocalPlayer var1, ClientLevel var2, boolean var3);

   boolean valid(Entity var1, LocalPlayer var2, ClientLevel var3, boolean var4);

   boolean ready(Entity var1, long var2, int var4);

   void completed(Entity var1, long var2);

   void clear();

   @Override
   default void close() {
   }
}
