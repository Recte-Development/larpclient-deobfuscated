package com.larpclient.loader;

import com.larpclient.module.Module;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Input;

public interface t extends AutoCloseable {
   void attach(t.w var1, Object var2);

   void enable();

   void disable();

   void tick();

   void reset();

   Object progress();

   boolean running();

   Input walkKeys();

   void ordersMenuContent(int var1);

   String visitLabel(BlockPos var1);

   @Override
   default void close() {
      this.disable();
   }

   interface w {
      Module module();

      boolean inGame();

      boolean fill();

      String mode();

      String item();

      int clickDelay();

      int fillDelay();

      boolean stopWhenHurt();

      boolean afk();

      List<BlockPos> shulkers();

      Set<BlockPos> full();

      Map<BlockPos, Integer> room();

      Set<BlockPos> unavailable();

      Map<BlockPos, Object> scannedBoxes();

      boolean resumable();

      void resumable(boolean var1);

      void status(String var1);

      void say(String var1);

      void sayAlways(String var1);
   }
}
