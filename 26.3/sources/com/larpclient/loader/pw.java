package com.larpclient.loader;

public interface pw extends AutoCloseable {
   void draw(pw.t var1);

   @Override
   default void close() {
   }

   record t(
      com.larpclient.module.i render,
      com.larpclient.module.f lineColor,
      com.larpclient.module.z lineOpacity,
      com.larpclient.module.z lineWidth,
      com.larpclient.module.f boxColor,
      com.larpclient.module.z boxOpacity,
      com.larpclient.module.q walls,
      com.larpclient.module.q entities
   ) {
   }
}
