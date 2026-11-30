package com.larpclient.loader;

@FunctionalInterface
public interface us extends AutoCloseable {
   us.l sample(boolean var1, boolean var2, boolean var3, double var4, double var6, double var8, double var10, double var12);

   @Override
   default void close() {
   }

   record l(double height, double yaw, double pitch, double roll, boolean billboard) {
   }
}
