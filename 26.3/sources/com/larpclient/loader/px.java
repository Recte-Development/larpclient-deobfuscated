package com.larpclient.loader;

import com.larpclient.module.Module;
import net.minecraft.world.phys.BlockHitResult;

public interface px extends AutoCloseable {
   boolean claimed();

   void tick(px.y var1, long var2);

   void endPress();

   void reset();

   @Override
   default void close() {
      this.reset();
   }

   interface y {
      Module module();

      long switchDelay();

      long chargeDelay();

      int totemSlot();

      boolean autoExplode();

      boolean spam();

      BlockHitResult anchorTarget();

      void status(String var1);
   }
}
