package com.larpclient.loader;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public interface pr extends AutoCloseable {
   double k = 1.0;
   double w = 40.0;

   void start(pr.w var1);

   void stop(pr.w var1);

   void tick(pr.w var1);

   boolean sessionChanged(Minecraft var1);

   Vec3 step(float var1, Input var2, double var3, double var5, boolean var7);

   Input bodyInput(Input var1, boolean var2);

   Input previewBodyInput(Input var1, boolean var2);

   Vec2 moveVector(Input var1);

   boolean scroll(double var1, double var3, boolean var5);

   double speed(double var1, boolean var3);

   double guidedScroll(double var1, double var3);

   void resetScroll();

   void clearWalking();

   void serverAbilities();

   @Override
   void close();

   interface w {
      Minecraft client();

      double speed();

      double vertical();

      boolean smooth();

      boolean keysMoveBody();

      boolean keepWalking();

      boolean resetScroll();

      int chunks();

      double guidedSpeed();

      String activation();
   }
}
