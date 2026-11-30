package com.larpclient.loader;

import net.minecraft.client.player.LocalPlayer;

public interface fb extends AutoCloseable {
   boolean steady(LocalPlayer var1);

   boolean rising(LocalPlayer var1);

   boolean jump(LocalPlayer var1, boolean var2);

   boolean falling(LocalPlayer var1);

   @Override
   default void close() {
   }
}
