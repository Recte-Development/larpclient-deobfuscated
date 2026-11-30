package com.larpclient.loader;

import com.larpclient.sd;
import net.minecraft.client.renderer.state.level.CameraRenderState;

public interface f2 extends AutoCloseable {
   void clear();

   boolean prepare(f2.y var1, float var2, CameraRenderState var3);

   boolean glowing();

   void render(sd var1, boolean var2);

   com.larpclient.m5.t label();

   long visibleAt();

   void react(double var1, boolean var3);

   @Override
   default void close() {
      this.clear();
   }

   record y(
      String style,
      boolean realism,
      boolean still,
      double scale,
      String position,
      boolean trail,
      boolean firstPerson,
      String finish,
      int body,
      int glow,
      double glowStrength
   ) {
   }
}
