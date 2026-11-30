package com.larpclient;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public interface h extends AutoCloseable {
   void render(GuiGraphicsExtractor var1, boolean var2, ho.g var3, boolean var4);

   void tick(Minecraft var1);

   @Override
   void close();
}
