package com.larpclient.loader;

import com.larpclient.module.x5;
import java.util.List;
import java.util.Set;

public interface uq extends AutoCloseable {
   List<x5.x> snapshot(Set<String> var1);

   uq.s tick(List<x5.x> var1, Set<String> var2);

   void reset();

   @Override
   default void close() {
      this.reset();
   }

   record s(List<String> online, List<String> joined, List<String> left, List<String> vanished) {
   }
}
