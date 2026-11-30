package com.larpclient.loader.features.q9;

import com.larpclient.loader.mx;

public final class w implements mx {
   public static final mx Q = new w();
   public static int y;
   public static boolean j;

   public long transform(long var1, long var3) {
      boolean var5 = j;
      long var10000 = Math.floorDiv(var1, 24000L) * 24000L + Math.floorMod(var3, 24000L);
      if (var5) {
         int var6 = y;
         y = ++var6;
      }

      return var10000;
   }
}
