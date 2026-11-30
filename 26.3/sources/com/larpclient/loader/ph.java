package com.larpclient.loader;

import com.larpclient.b8;
import com.larpclient.ha;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public interface ph extends AutoCloseable {
   void emit(b8 var1, Vec3 var2, double var3, double var5, AABB var7, Vec3 var8, Vec3 var9, ha.s var10, ph.k var11);

   void emitImpact(b8 var1, Vec3 var2, double var3, double var5, Vec3 var7, ph.k var8);

   @Override
   default void close() {
   }

   record k(
      String preset,
      String particleType,
      double amount,
      double size,
      double life,
      int maximum,
      double distance,
      int from,
      int to,
      boolean bloom,
      boolean particles,
      boolean rings,
      double ringSize,
      double ringSpeed,
      double thickness,
      boolean hitTrails,
      double ringFade,
      int bloomCount,
      double bloomSize,
      double bloomLife,
      double bloomSpread,
      double bloomGravity,
      double bloomFade,
      boolean animatedColor
   ) {
   }
}
