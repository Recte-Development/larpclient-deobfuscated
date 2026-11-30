package com.larpclient;

import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.util.function.LongConsumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ChunkTrackingView;
import net.minecraft.world.level.ChunkPos;

public final class rv {
   public static void s(LongSet var0, BlockPos var1, int var2, int var3, int var4, LongConsumer var5) {
      boolean var10000 = qe.L;
      int var7 = SectionPos.blockToSectionCoord(var1.getX());
      boolean var6 = var10000;
      int var8 = SectionPos.blockToSectionCoord(var1.getZ());
      int var9 = Math.clamp(SectionPos.blockToSectionCoord(var1.getY()), var3, var4);
      LongIterator var10 = var0.iterator();

      while (var10.hasNext()) {
         long var11 = var10.nextLong();
         int var13 = ChunkPos.getX(var11);
         int var14 = ChunkPos.getZ(var11);
         if (ChunkTrackingView.isInViewDistance(var7, var8, var2, var13, var14)) {
            var5.accept(SectionPos.asLong(var13, var9, var14));
         }

         if (var6) {
            break;
         }
      }
   }

   private rv() {
   }
}
