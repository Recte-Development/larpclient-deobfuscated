package com.larpclient.loader;

import net.minecraft.world.phys.Vec3;

public interface pu extends AutoCloseable {
   Vec3 velocity(float var1, double var2, double var4, double var6, Vec3 var8);

   @Override
   default void close() {
   }
}
