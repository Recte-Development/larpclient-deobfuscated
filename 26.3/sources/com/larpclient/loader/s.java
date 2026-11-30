package com.larpclient.loader;

import net.minecraft.world.phys.Vec3;

public interface s extends AutoCloseable {
   void place(s.w var1, Vec3 var2, float var3, float var4, float var5);

   @Override
   default void close() {
   }

   interface w {
      void orbitRotate(float var1, float var2);

      void orbitPlace(double var1, double var3, double var5);

      void orbitMove(float var1, float var2, float var3);
   }
}
