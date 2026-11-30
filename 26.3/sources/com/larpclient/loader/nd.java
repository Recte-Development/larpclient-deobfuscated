package com.larpclient.loader;

import com.larpclient.module.Module;

public interface nd extends AutoCloseable {
   void attach(nd.c var1);

   void enable();

   void disable();

   void tick();

   boolean holds();

   String status();

   @Override
   default void close() {
      this.disable();
   }

   interface c {
      Module module();

      double distance();

      boolean swapChestplate();

      boolean useFirework();

      boolean shouldFreeze();
   }
}
