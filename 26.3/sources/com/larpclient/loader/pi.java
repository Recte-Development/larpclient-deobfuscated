package com.larpclient.loader;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;

public interface pi extends AutoCloseable {
   boolean removeHit(Player var1, EndCrystal var2, ClientLevel var3);

   @Override
   default void close() {
   }
}
