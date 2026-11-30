package com.larpclient.loader;

import com.larpclient.m0;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.state.level.CameraRenderState;

public interface ff extends AutoCloseable {
   void clear();

   void hide();

   void prepare(CameraRenderState var1, ClientLevel var2, Object var3, boolean var4, m0.t var5, ff.s var6);

   boolean glowing();

   void render(PoseStack var1, CameraRenderState var2, Object var3, boolean var4, boolean var5);

   void endFrame();

   @Override
   default void close() {
      this.clear();
   }

   record s(
      String style, String motion, int density, double size, int color, boolean gradient, boolean glow, boolean throughWalls, boolean words, double offset
   ) {
   }
}
