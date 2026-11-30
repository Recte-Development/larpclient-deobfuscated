package com.larpclient.loader;

import com.larpclient.module.xo;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.entity.HumanoidArm;

public interface py extends AutoCloseable {
   void clear();

   void checkContext();

   void capture(xo var1, HumanoidArm var2, PoseStack var3, SubmitNodeCollector var4, boolean var5);

   @Override
   default void close() {
      this.clear();
   }

   record r(float size, float density, float lifetime, float buoyancy, float turbulence, float inertia, int primary, int secondary, String colorMode) {
   }
}
