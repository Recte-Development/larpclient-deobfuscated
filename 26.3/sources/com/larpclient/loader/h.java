package com.larpclient.loader;

@FunctionalInterface
public interface h extends AutoCloseable {
   String group(String var1);

   @Override
   default void close() {
   }
}
