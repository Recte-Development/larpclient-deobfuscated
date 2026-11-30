package com.larpclient.loader;

import net.minecraft.world.phys.Vec3;

public interface pp extends AutoCloseable {
   Vec3 advance(Vec3 var1, double var2, boolean var4, double var5, double var7, double var9, double var11);

   void clear();

   @Override
   default void close() {
   }
}
