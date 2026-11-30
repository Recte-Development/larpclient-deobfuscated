package com.larpclient.loader;

@FunctionalInterface
public interface n0 extends AutoCloseable {
   float transform(float var1, float var2);

   @Override
   default void close() {
   }
}
