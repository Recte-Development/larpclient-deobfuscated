package com.larpclient.loader;

import com.larpclient.module.xp;
import com.mojang.blaze3d.pipeline.RenderTarget;

public interface p9 extends AutoCloseable {
   boolean available(String var1);

   void requestRetry();

   void beginFrame(boolean var1);

   boolean render(RenderTarget var1, xp var2);

   @Override
   void close();
}
