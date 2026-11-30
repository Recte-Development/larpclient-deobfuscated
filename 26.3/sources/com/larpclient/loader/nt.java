package com.larpclient.loader;

import com.larpclient.module.Module;

public interface nt extends AutoCloseable {
   void attach(nt.w var1);

   void enable();

   void disable();

   void tick();

   String status();

   @Override
   default void close() {
      this.disable();
   }

   interface w {
      Module module();

      com.larpclient.module.z fallDistance();

      com.larpclient.module.q pickUp();
   }
}
