package com.larpclient.loader;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public interface nw extends AutoCloseable {
   void reset();

   void tick(nw.i var1);

   boolean current(nw.i var1, LocalPlayer var2);

   boolean prepared(nw.i var1, LocalPlayer var2);

   Input assistInput(nw.i var1, LocalPlayer var2, Input var3);

   boolean usingOrbitInput();

   Vec3 movement(nw.i var1, LocalPlayer var2, Vec3 var3);

   void clear();

   boolean corrected();

   double ring(Vec3 var1, AABB var2, double var3, double var5);

   @Override
   default void close() {
      this.reset();
   }

   interface i {
      boolean active();

      boolean fast();

      double distance();

      double speed();

      double radius();

      boolean clockwise();

      String direction();

      boolean autoJump();

      boolean avoidEdges();

      LivingEntity availableTarget();

      double reach();

      void status(String var1);

      void diagnostic(String var1);
   }
}
