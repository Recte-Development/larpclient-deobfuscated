package com.larpclient.loader;

import com.larpclient.be;
import com.larpclient.sd;
import java.util.List;

public interface fg extends AutoCloseable {
   void clear();

   void prepare(fg.b var1, float var2);

   boolean glowing();

   void render(sd var1, boolean var2, double var3);

   @Override
   default void close() {
      this.clear();
   }

   record b(List<be.s> chosen, int count, double size, double radius, double orbit, boolean trail, boolean firstPerson) {
   }
}
