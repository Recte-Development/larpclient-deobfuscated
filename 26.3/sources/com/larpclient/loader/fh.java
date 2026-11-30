package com.larpclient.loader;

@FunctionalInterface
public interface fh extends AutoCloseable {
   float factor(float var1);

   @Override
   default void close() {
   }
}
