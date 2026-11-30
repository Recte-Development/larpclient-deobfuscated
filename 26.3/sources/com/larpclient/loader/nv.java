package com.larpclient.loader;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;

public interface nv extends AutoCloseable {
   nv.h frame(LocalPlayer var1, double var2, double var4, double var6, long var8, double var10, double var12, double var14, boolean var16);

   String status();

   void hit(Player var1, long var2);

   void bind(boolean var1, Object var2);

   void expireHit(Object var1, long var2);

   void reset();

   String nearestRejection(LocalPlayer var1, double var2, double var4);

   @Override
   default void close() {
      this.reset();
   }

   record h(double yaw, double pitch) {
      public static final nv.h STILL = new nv.h(0.0, 0.0);
   }
}
