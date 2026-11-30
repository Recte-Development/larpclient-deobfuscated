package com.larpclient.loader;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public interface uy extends AutoCloseable {
   List<BlockPos> positions(Player var1, Vec3 var2, String var3, double var4, boolean var6);

   boolean openRoof(List<BlockPos> var1, String var2);

   List<BlockPos> roofSupports(List<BlockPos> var1, Vec3 var2);

   BlockPos selection();

   void select(BlockPos var1, Object var2, Object var3, int var4);

   boolean ready(int var1, int var2, boolean var3);

   float[] turn(int var1, float var2, float var3, float var4, float var5, double var6);

   void clearPreview();

   void clear();

   @Override
   default void close() {
      this.clear();
   }
}
