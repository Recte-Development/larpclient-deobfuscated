package com.larpclient.loader;

import com.larpclient.g6;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.Entity;

public interface fx extends AutoCloseable {
   void clear();

   void tick(Entity var1, Object var2, int var3, boolean var4, double var5);

   boolean glowing(Object var1, double var2, boolean var4, String var5);

   void render(PoseStack var1, g6 var2, CameraRenderState var3, Object var4, double var5, boolean var7, boolean var8, String var9);

   @Override
   default void close() {
      this.clear();
   }
}
