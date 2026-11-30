package com.larpclient.loader;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public interface n2 extends AutoCloseable {
   void queue(long var1, int var3);

   void clear();

   boolean idle();

   void draw(GuiGraphicsExtractor var1, double var2, double var4, long var6, double var8, int var10, double var11, int var13, double var14);

   @Override
   default void close() {
   }
}
