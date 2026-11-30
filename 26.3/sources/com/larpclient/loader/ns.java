package com.larpclient.loader;

import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public interface ns extends AutoCloseable {
   List<BlockPos> feet(Player var1);

   List<BlockPos> trapCells(List<BlockPos> var1);

   List<BlockPos> bases(List<BlockPos> var1);

   List<BlockPos> covered(BlockPos var1, List<BlockPos> var2);

   boolean crystalSpot(ClientLevel var1, BlockPos var2);

   boolean open(ClientLevel var1, BlockPos var2);

   List<BlockPos> candidates(ClientLevel var1, List<BlockPos> var2, List<BlockPos> var3, Vec3 var4);

   @Override
   default void close() {
   }
}
