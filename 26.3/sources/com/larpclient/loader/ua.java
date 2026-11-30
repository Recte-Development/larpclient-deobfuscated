package com.larpclient.loader;

import com.larpclient.module.xd;

public interface ua extends AutoCloseable {
   void validateContext();

   boolean beforeHand(xd var1);

   void afterHand(xd var1);

   void abortHand();

   @Override
   void close();
}
