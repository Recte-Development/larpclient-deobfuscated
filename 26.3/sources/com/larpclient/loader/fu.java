package com.larpclient.loader;

import com.larpclient.g6;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.phys.Vec3;

public interface fu extends AutoCloseable {
   String z = "Banana";

   boolean ready(boolean var1);

   boolean loaded(boolean var1);

   void load(boolean var1, double var2);

   long pose(boolean var1, LocalPlayer var2, LivingEntityRenderState var3, float var4, Vec3 var5, float var6);

   void render(PoseStack var1, g6 var2, boolean var3);

   void attach(boolean var1, LivingEntityRenderState var2, HumanoidArm var3, PoseStack var4);

   @Override
   default void close() {
   }
}
