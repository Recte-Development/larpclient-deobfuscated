package com.larpclient.loader;

import com.larpclient.g6;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.Entity;

public interface ny extends AutoCloseable {
   void clear();

   void tick(Entity var1, ClientLevel var2, int var3, double var4, double var6, double var8);

   boolean glowing(Object var1, double var2, double var4, double var6, boolean var8, int var9);

   void render(PoseStack var1, g6 var2, CameraRenderState var3, Object var4, double var5, double var7, double var9, double var11, boolean var13, int var14);

   @Override
   default void close() {
      this.clear();
   }
}
