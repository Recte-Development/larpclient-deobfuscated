package com.larpclient.loader;

import java.util.List;
import net.minecraft.network.chat.Component;

@FunctionalInterface
public interface pb extends AutoCloseable {
   List<Component> lines(pb.e var1);

   @Override
   default void close() {
   }

   record e(
      boolean money,
      String moneyAmount,
      boolean shards,
      String shardsAmount,
      boolean kills,
      String killsAmount,
      boolean deaths,
      String deathsAmount,
      boolean playtime,
      String playtimeAmount
   ) {
   }
}
