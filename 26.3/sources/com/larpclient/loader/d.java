package com.larpclient.loader;

import com.larpclient.module.Module;

public interface d extends AutoCloseable {
   boolean active();

   void tick(d.f var1, boolean var2);

   void clear(d.f var1, String var2);

   void forget();

   @Override
   default void close() {
      this.forget();
   }

   interface f {
      Module module();

      int delay();

      boolean safeAnchor();

      boolean airReplace();

      double range();

      boolean visible();

      boolean autoSwitch();

      void status(String var1);
   }
}
