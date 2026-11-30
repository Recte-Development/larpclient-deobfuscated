package com.larpclient.loader;

@FunctionalInterface
public interface nx extends AutoCloseable {
   boolean hidden();

   @Override
   default void close() {
   }
}
