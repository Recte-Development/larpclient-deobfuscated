package com.larpclient.loader;

import com.larpclient.mv;
import java.util.List;
import java.util.function.Function;
import net.minecraft.ChatFormatting;

public interface f7 extends AutoCloseable {
   mv build(f7.z var1);

   boolean onServer(String var1, String var2);

   <T> List<T> placeInTab(List<T> var1, int var2, mv var3, Function<T, String> var4);

   void clear();

   @Override
   default void close() {
      this.clear();
   }

   record z(
      String server,
      String hypixelRank,
      ChatFormatting plusColor,
      boolean goldTag,
      String donutRank,
      ChatFormatting symbolColor,
      String prefix,
      ChatFormatting nameColor
   ) {
   }
}
