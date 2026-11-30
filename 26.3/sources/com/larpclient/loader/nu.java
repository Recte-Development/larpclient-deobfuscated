package com.larpclient.loader;

public interface nu extends AutoCloseable {
   void start(float var1);

   void tick(float var1, boolean var2);

   float bodyYaw(float var1);

   @Override
   default void close() {
   }
}
