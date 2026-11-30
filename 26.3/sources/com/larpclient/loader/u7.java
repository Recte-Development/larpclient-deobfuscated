package com.larpclient.loader;

import java.util.function.Predicate;

public interface u7 extends AutoCloseable {
   boolean removesStatusFog(Predicate<String> var1);

   boolean removesNauseaWarp(Predicate<String> var1);

   boolean blocksSound(String var1, Predicate<String> var2);

   @Override
   default void close() {
   }
}
