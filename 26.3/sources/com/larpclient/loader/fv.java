package com.larpclient.loader;

public interface fv extends AutoCloseable {
   void reset(boolean var1);

   void input(boolean var1, boolean var2, boolean var3, double var4, boolean var6);

   boolean scroll(double var1);

   double sample(long var1, double var3, boolean var5);

   boolean active();

   double factor();

   double magnification();

   float fieldOfView(float var1);

   @Override
   default void close() {
   }
}
