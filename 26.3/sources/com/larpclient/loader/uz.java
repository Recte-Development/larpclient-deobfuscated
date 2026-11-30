package com.larpclient.loader;

import com.larpclient.module.Module;

public interface uz extends AutoCloseable {
   void attach(uz.g var1);

   void tick();

   void reset();

   @Override
   default void close() {
      this.reset();
   }

   interface g {
      Module module();

      boolean inGame();

      int delay();
   }
}
