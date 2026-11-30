package com.larpclient.loader;

@FunctionalInterface
public interface pc extends AutoCloseable {
   boolean hides(boolean var1, boolean var2);

   @Override
   default void close() {
   }
}
