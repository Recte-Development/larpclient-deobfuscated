package com.larpclient.loader;

@FunctionalInterface
public interface mx extends AutoCloseable {
   long transform(long var1, long var3);

   @Override
   default void close() {
   }
}
