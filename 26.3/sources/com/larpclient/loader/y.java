package com.larpclient.loader;

import com.larpclient.gf;
import com.larpclient.module.Module;

public interface y extends AutoCloseable {
   void attach(y.q var1);

   void enable();

   void disable();

   void tick();

   void press();

   void cancel(String var1);

   boolean wantsView();

   String status();

   @Override
   default void close() {
      this.disable();
   }

   interface q {
      Module module();

      com.larpclient.module.h bind();

      com.larpclient.module.i direction();

      com.larpclient.module.i timing();

      com.larpclient.module.z delay();

      com.larpclient.module.z turnSpeed();

      com.larpclient.module.q swapBack();

      com.larpclient.module.z returnSpeed();

      com.larpclient.module.q humanize();

      gf aim();
   }
}
