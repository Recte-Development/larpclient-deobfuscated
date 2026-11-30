package com.larpclient.loader;

import com.larpclient.module.Module;

public interface m extends AutoCloseable {
   void attach(m.b var1);

   void enable();

   void disable();

   void tick();

   String phaseStatus();

   @Override
   default void close() {
      this.disable();
   }

   interface b {
      Module module();

      boolean active();

      double swapRange();

      boolean startGliding();

      boolean swapOnLanding();

      boolean hotbarOnly();

      boolean claimedByOther();

      void status(String var1);
   }
}
