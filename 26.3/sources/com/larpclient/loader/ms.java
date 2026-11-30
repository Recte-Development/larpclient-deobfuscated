package com.larpclient.loader;

import com.larpclient.module.Module;

public interface ms extends AutoCloseable {
   void attach(ms.r var1);

   void enable();

   void disable();

   void tick();

   void press();

   boolean ownsHotbar();

   void settingChanged(boolean var1);

   String status();

   @Override
   default void close() {
      this.disable();
   }

   interface r {
      Module module();

      com.larpclient.module.i mode();

      com.larpclient.module.h key();

      com.larpclient.module.q swapBack();

      com.larpclient.module.q toSlot();

      com.larpclient.module.z slot();

      com.larpclient.module.q hold();

      com.larpclient.module.q charge();

      com.larpclient.module.i rule();

      com.larpclient.module.z jabDelay();

      com.larpclient.module.z jabDelayMax();

      com.larpclient.module.z backDelay();

      com.larpclient.module.z backDelayMax();

      com.larpclient.module.z holdInterval();

      com.larpclient.module.z holdIntervalMax();

      com.larpclient.module.q fastSlot();
   }
}
