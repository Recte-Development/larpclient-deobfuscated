package com.larpclient.loader;

import com.larpclient.q6;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;

public interface ft extends AutoCloseable {
   void start(ClientLevel var1);

   void stop();

   void chunkLoaded(ClientLevel var1, LevelChunk var2);

   void chunkUnloaded(ClientLevel var1, LevelChunk var2, boolean var3);

   void blockUpdate(ClientLevel var1, BlockPos var2, BlockState var3);

   void tick(ft.v var1);

   boolean scanned(Object var1);

   void draw(ft.v var1);

   void renderLabels(ft.v var1, GuiGraphicsExtractor var2);

   int found();

   boolean complete();

   @Override
   default void close() {
      this.stop();
   }

   interface v {
      Map<Block, Integer> targets();

      long selectionRevision();

      double range();

      int maxBlocks();

      String mode();

      boolean blockColors();

      boolean labels();

      double labelRange();

      int labelLimit();

      float labelScale();

      boolean labelIcons();

      boolean labelOverlap();

      boolean tracers();

      String tracerOrigin();

      double tracerRange();

      int tracerLimit();

      q6 style();
   }
}
