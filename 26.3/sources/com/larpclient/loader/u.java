package com.larpclient.loader;

import com.larpclient.sy;

public interface u extends AutoCloseable {
   void tick(u.d var1);

   @Override
   void close();

   interface d {
      sy module();

      boolean legit();

      double range();

      void status(String var1);
   }
}
