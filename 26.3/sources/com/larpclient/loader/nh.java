package com.larpclient.loader;

import com.larpclient.sd;

public interface nh extends AutoCloseable {
   void clear();

   void prepare(nh.q var1, float var2);

   boolean glowing();

   void render(sd var1, boolean var2);

   @Override
   default void close() {
      this.clear();
   }

   record q(double size, double speed, double radius, double trail, double glow, boolean bloom, int head, int tail) {
   }
}
