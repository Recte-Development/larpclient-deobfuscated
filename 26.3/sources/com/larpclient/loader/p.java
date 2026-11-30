package com.larpclient.loader;

import com.larpclient.go;

public interface p extends AutoCloseable {
   void activate();

   void deactivate();

   void importUser(String var1);

   boolean importing();

   void reset(String var1);

   void slim(boolean var1);

   void select(String var1, boolean var2);

   go local();

   String status();

   void report(String var1);

   @Override
   default void close() {
      this.deactivate();
   }
}
