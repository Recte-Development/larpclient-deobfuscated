package com.larpclient.loader;

import com.larpclient.q6;

public interface ur extends AutoCloseable {
   void draw(ur.k var1);

   @Override
   default void close() {
   }

   record k(
      com.larpclient.module.z range,
      com.larpclient.module.z limit,
      com.larpclient.module.i mode,
      com.larpclient.module.q orbs,
      com.larpclient.module.q labels,
      q6 style
   ) {
   }
}
