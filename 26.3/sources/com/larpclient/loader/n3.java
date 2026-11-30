package com.larpclient.loader;

import com.larpclient.q6;

public interface n3 extends AutoCloseable {
   void draw(n3.r var1);

   @Override
   default void close() {
   }

   record r(
      com.larpclient.module.q players,
      com.larpclient.module.q mobs,
      com.larpclient.module.q animals,
      com.larpclient.module.z range,
      com.larpclient.module.z limit,
      q6 style
   ) {
   }
}
