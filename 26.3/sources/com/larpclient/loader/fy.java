package com.larpclient.loader;

import com.larpclient.module.Module;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;

public interface fy extends AutoCloseable {
   void tick(fy.u var1);

   void clear(fy.u var1, String var2);

   void forget();

   @Override
   default void close() {
      this.forget();
   }

   interface u {
      Module module();

      double range();

      int delay();

      boolean autoSwitch();

      boolean safeAnchor();

      boolean obsidianShield();

      boolean players();

      boolean mobs();

      double targetRange();

      double minDamage();

      boolean antiSelf();

      double maxSelf();

      boolean visible();

      String pauseReason();

      void highlight(BlockPos var1, BlockPos var2);

      void engage(LivingEntity var1);

      void status(String var1);
   }
}
