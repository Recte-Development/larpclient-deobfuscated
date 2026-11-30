package com.larpclient.loader;

import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;

public interface g extends AutoCloseable {
   List<BlockPos> feet(Player var1, ClientLevel var2, double var3);

   List<BlockPos> trapFeet(List<BlockPos> var1, List<BlockPos> var2);

   g.t cells(List<BlockPos> var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6);

   Item sign(LocalPlayer var1);

   @Override
   default void close() {
   }

   record t(List<BlockPos> webs, List<BlockPos> signs) {
   }
}
