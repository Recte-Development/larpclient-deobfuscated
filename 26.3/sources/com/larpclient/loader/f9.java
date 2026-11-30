package com.larpclient.loader;

public interface f9 extends AutoCloseable {
   boolean ready(boolean var1, long var2);

   void completed(boolean var1, long var2, double var4, double var6);

   boolean preferRight();

   void clear(boolean var1);

   void clear();

   void reset();

   @Override
   default void close() {
      this.clear();
   }
}
