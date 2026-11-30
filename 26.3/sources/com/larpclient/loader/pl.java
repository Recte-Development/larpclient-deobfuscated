package com.larpclient.loader;

import java.util.List;
import net.minecraft.resources.Identifier;

public interface pl extends AutoCloseable {
   void sync(pl.f var1);

   void reloadAll(pl.f var1, String var2);

   void forget(int var1);

   void remove(int var1);

   void releaseAll();

   Identifier texture(int var1);

   int shownCount();

   boolean shown(int var1);

   boolean loading(int var1);

   String problem(int var1);

   @Override
   default void close() {
      this.releaseAll();
   }

   interface f {
      boolean runtimeActive();

      String world();

      List<com.larpclient.pw> stored(String var1);

      String style();

      boolean dither();

      void background(Runnable var1);
   }
}
