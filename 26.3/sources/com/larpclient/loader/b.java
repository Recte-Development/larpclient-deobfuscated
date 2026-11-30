package com.larpclient.loader;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;

public interface b extends AutoCloseable {
   boolean blocks(LocalPlayer var1, Player var2);

   int axe(LocalPlayer var1);

   void hit(Player var1);

   boolean retry(ClientLevel var1);

   void clear();

   @Override
   default void close() {
      this.clear();
   }
}
