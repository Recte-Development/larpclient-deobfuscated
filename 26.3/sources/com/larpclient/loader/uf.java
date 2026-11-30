package com.larpclient.loader;

import net.minecraft.world.item.ItemStack;

public interface uf extends AutoCloseable {
   int interval(ItemStack var1, ItemStack var2, boolean var3, boolean var4, boolean var5, double var6);

   @Override
   default void close() {
   }
}
