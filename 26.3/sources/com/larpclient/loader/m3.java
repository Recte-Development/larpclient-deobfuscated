package com.larpclient.loader;

import com.larpclient.sy;

public interface m3 extends AutoCloseable {
   void reset();

   void tick(m3.v var1);

   @Override
   void close();

   interface v {
      sy module();

      boolean ready();

      boolean legit();

      double range();

      int delay();

      void status(String var1);
   }
}
