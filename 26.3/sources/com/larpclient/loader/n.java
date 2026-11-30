package com.larpclient.loader;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;

public interface n extends AutoCloseable {
   float margin(Entity var1, LocalPlayer var2, ClientLevel var3, boolean var4, boolean var5, float var6);

   @Override
   default void close() {
   }
}
