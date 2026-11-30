package com.larpclient.loader;

import com.larpclient.gr;
import com.larpclient.module.ow;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public interface fo extends AutoCloseable {
   ow.v cameraPose(Vec3 var1, float var2, float var3, Entity var4, float var5, float var6, double var7, double var9, double var11, float var13, boolean var14);

   fo.k lookAt(Vec3 var1, Vec3 var2, float var3);

   void face(fo.k var1, LivingEntityRenderState var2);

   float bodyYaw(fo.k var1, float var2);

   gr.p layout(Screen var1, double[] var2, double var3, boolean var5, double var6, double var8);

   @Override
   default void close() {
   }

   record k(float yaw, float pitch, float weight) {
   }
}
