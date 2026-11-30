package com.larpclient.loader;

import net.minecraft.world.phys.Vec3;

public interface nz extends AutoCloseable {
   Vec3 apply(Vec3 var1, boolean var2, double var3, double var5);

   void localDamage();

   Vec3 localMotion(Vec3 var1, Vec3 var2, boolean var3, double var4, double var6);

   @Override
   default void close() {
   }
}
