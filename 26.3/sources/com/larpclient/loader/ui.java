package com.larpclient.loader;

import net.minecraft.client.player.LocalPlayer;

public interface ui extends AutoCloseable {
   void tick(LocalPlayer var1, boolean var2, double var3, double var5);

   void release();

   void serverAbilities();

   @Override
   default void close() {
      this.release();
   }
}
