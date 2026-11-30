package com.larpclient.loader;

import com.larpclient.gf;
import com.larpclient.module.Module;

public interface pq extends AutoCloseable {
   void attach(pq.o var1);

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

   interface o {
      Module module();

      com.larpclient.module.h bind();

      com.larpclient.module.i direction();

      com.larpclient.module.i jump();

      com.larpclient.module.q swapBack();

      com.larpclient.module.z turnSpeed();

      com.larpclient.module.z returnSpeed();

      com.larpclient.module.q humanize();

      gf aim();
   }
}
