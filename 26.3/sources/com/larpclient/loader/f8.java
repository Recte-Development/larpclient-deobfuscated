package com.larpclient.loader;

import com.larpclient.g6;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public interface f8 extends AutoCloseable {
   void tick(Minecraft var1, f8.j var2);

   void prepareGhosts(Vec3 var1);

   void tickGhosts();

   boolean ghostsGlowing();

   void renderGhosts(PoseStack var1, g6 var2, boolean var3);

   void clearGhosts();

   @Override
   default void close() {
      this.clearGhosts();
   }

   record j(
      String style,
      String alpha,
      String taper,
      double interval,
      double ghostLife,
      int ghostCount,
      double ghostOpacity,
      String ghostStyle,
      String ghostFade,
      boolean player,
      boolean entities,
      boolean projectiles,
      boolean fullBody,
      double width,
      double life,
      boolean bloom,
      boolean smooth,
      int from,
      int to,
      boolean sparks,
      double density
   ) {
   }
}
