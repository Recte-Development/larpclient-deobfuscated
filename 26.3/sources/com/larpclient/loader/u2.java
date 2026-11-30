package com.larpclient.loader;

@FunctionalInterface
public interface u2 extends AutoCloseable {
   <T extends AutoCloseable> T create(Class<T> var1);

   @Override
   default void close() {
   }
}
