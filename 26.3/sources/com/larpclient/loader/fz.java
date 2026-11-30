package com.larpclient.loader;

import com.larpclient.module.xf;
import com.mojang.blaze3d.pipeline.RenderTarget;

public interface fz extends AutoCloseable {
   void clear();

   void suspend();

   boolean available(String var1);

   boolean render(RenderTarget var1, String var2, xf var3);

   int horizon(String var1, int var2, float var3);

   @Override
   default void close() {
      this.clear();
   }
}
