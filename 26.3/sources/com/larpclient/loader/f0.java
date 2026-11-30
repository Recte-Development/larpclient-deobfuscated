package com.larpclient.loader;

import com.larpclient.module.Module;

public interface f0 extends AutoCloseable {
   void attach(f0.p var1);

   void enable();

   void disable();

   void tick();

   String status();

   @Override
   default void close() {
      this.disable();
   }

   interface p {
      Module module();

      int fireworkKey();

      boolean autoStart();

      boolean fastStart();

      boolean combatRelaunch();

      double relaunchDelay();

      boolean relaunchFirework();

      boolean autoFirework();

      double delay();

      boolean onlyWithTarget();

      boolean onlyWhileGliding();

      boolean frozen();

      boolean claimedByOther();
   }
}
