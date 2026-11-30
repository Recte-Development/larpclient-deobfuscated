package com.larpclient.loader;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public interface ni extends AutoCloseable {
   void clear();

   boolean drew(int var1);

   void render(ni.d var1, GuiGraphicsExtractor var2, float var3);

   @Override
   default void close() {
      this.clear();
   }

   record d(
      com.larpclient.module.q players,
      com.larpclient.module.q self,
      com.larpclient.module.q mobs,
      com.larpclient.module.q animals,
      com.larpclient.module.q health,
      com.larpclient.module.q distance,
      com.larpclient.module.q items,
      com.larpclient.module.z range,
      com.larpclient.module.z scale,
      com.larpclient.module.z height,
      com.larpclient.module.z opacity,
      com.larpclient.module.q background
   ) {
   }
}
