package com.larpclient.loader;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

public interface na extends AutoCloseable {
   void swap(Minecraft var1, AbstractContainerScreen<?> var2, boolean var3, int var4);

   @Override
   default void close() {
   }
}
