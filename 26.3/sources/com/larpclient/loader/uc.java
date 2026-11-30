package com.larpclient.loader;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;

public interface uc extends AutoCloseable {
   void placed(BlockPos var1, long var2, int var4, int var5);

   boolean isEmpty();

   uc.s next(uc.b var1, LocalPlayer var2);

   void mined(boolean var1);

   String rejection(uc.b var1, LocalPlayer var2, EndCrystal var3);

   long finish(BlockPos var1, long var2);

   void clear();

   @Override
   default void close() {
      this.clear();
   }

   interface b {
      int hitWindow();

      double range();

      boolean antiSuicide();

      void show(String var1);
   }

   record s(BlockPos base, EndCrystal crystal) {
   }
}
