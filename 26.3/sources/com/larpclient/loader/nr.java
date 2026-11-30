package com.larpclient.loader;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public interface nr extends AutoCloseable {
   void clear();

   void forgetSwaps();

   void tick(LocalPlayer var1);

   boolean available(pt var1);

   boolean inspect(InteractionHand var1, double var2, double var4);

   boolean render(
      AbstractClientPlayer var1,
      InteractionHand var2,
      ItemStack var3,
      float var4,
      float var5,
      float var6,
      PoseStack var7,
      SubmitNodeCollector var8,
      int var9,
      nr.m var10
   );

   void reload();

   @Override
   default void close() {
      this.clear();
   }

   record m(pt kind, int finish, float scale, float x, float y, float z, boolean idle, boolean glint) {
   }
}
