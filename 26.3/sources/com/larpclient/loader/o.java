package com.larpclient.loader;

import com.larpclient.sd;
import java.util.function.IntUnaryOperator;

public interface o extends AutoCloseable {
   void clear();

   void prepare(o.m var1, IntUnaryOperator var2, float var3);

   boolean replaces(int var1);

   boolean glowing();

   void render(sd var1, boolean var2);

   @Override
   default void close() {
      this.clear();
   }

   record m(String model, boolean original, double opacity, double scale, boolean rings, boolean glow, double bounce, double spin, Boolean base) {
   }
}
