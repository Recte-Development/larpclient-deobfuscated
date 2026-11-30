package com.larpclient.loader;

import com.larpclient.module.Module;

public interface fl extends AutoCloseable {
   void attach(fl.f var1);

   void enable();

   void tick();

   void disable();

   int pendingSlot();

   @Override
   default void close() {
      this.disable();
   }

   interface f {
      Module module();

      boolean inGame();

      int homeSlot();

      boolean feedback();
   }
}
