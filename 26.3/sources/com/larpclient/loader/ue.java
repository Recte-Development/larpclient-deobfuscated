package com.larpclient.loader;

public interface ue extends AutoCloseable {
   int shown(int var1, String var2, double var3, double var5, double var7, double var9);

   @Override
   default void close() {
   }
}
