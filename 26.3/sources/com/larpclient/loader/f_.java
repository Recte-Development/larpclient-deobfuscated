package com.larpclient.loader;

public interface f_ extends AutoCloseable {
   void invalidate();

   void render(String var1, float var2, String var3, float var4);

   @Override
   void close();
}
