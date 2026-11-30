package com.larpclient.loader.features.q8;

import java.io.IOException;

public interface js extends AutoCloseable {
   void render(jx var1) throws IOException;

   void reload();

   @Override
   void close();
}
