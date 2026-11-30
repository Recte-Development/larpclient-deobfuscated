package com.larpclient.loader;

public interface pk extends AutoCloseable {
   void update(pk.v var1, String var2);

   @Override
   void close();

   interface v {
      boolean inWorld();

      double gamma();

      void gamma(double var1);

      void nightVision(boolean var1);
   }
}
