package com.larpclient.loader;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;

public interface po extends AutoCloseable {
   void apply(LocalPlayer var1, ClientLevel var2, double var3, double var5, boolean var7, MinecraftServer var8);

   void release();

   void serverAttribute(AttributeInstance var1);

   @Override
   default void close() {
      this.release();
   }
}
