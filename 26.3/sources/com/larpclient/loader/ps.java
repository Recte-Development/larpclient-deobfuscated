package com.larpclient.loader;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

public interface ps extends AutoCloseable {
   void beforeAttack(Minecraft var1, Entity var2, String var3, String var4, String var5, double var6, double var8, float var10);

   @Override
   default void close() {
   }
}
