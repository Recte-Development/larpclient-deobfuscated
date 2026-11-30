package com.larpclient.loader;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;

public interface ug extends a {
   void observeChunk(ug.c var1, ClientLevel var2, LevelChunk var3);

   void observeServerUpdate(ug.c var1, ClientLevel var2, BlockPos var3, BlockState var4);

   void diagnosticChanged(ug.c var1);

   boolean diagnosticPaused();

   int diagnosticObservations();

   interface c extends a.b {
      String detection();

      int minimumStorage();

      int minimumUtilities();

      int minimumEnderChests();

      int minimumScanY();

      int maximumScanY();

      boolean terrainClues();

      boolean honeyClues();

      boolean baseBoxes();

      String baseStyle();

      boolean visibilityDiagnostic();
   }
}
