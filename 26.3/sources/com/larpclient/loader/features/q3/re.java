package com.larpclient.loader.features.q3;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public final class re {
   private static final List<com.larpclient.loader.features.q3.re.b> e = new ArrayList<>();

   private re() {
   }

   public static long d() {
      return 250L + ThreadLocalRandom.current().nextLong(500L);
   }

   public static void f(long var0, Runnable var2) {
      e.add(new com.larpclient.loader.features.q3.re.b(System.currentTimeMillis() + Math.max(0L, var0), var2));
   }

   public static void p() {
      e.clear();
   }

   public static void B() {
      boolean var0 = iq.Mk;
      if (!e.isEmpty()) {
         long var1 = System.currentTimeMillis();
         ArrayList var3 = new ArrayList();
         e.removeIf(var3x -> {
            boolean var4 = iq.Mk;
            long var5x;
            int var10000 = (var5x = var3x.at - var1) == 0L ? 0 : (var5x < 0L ? -1 : 1);
            if (!var4) {
               if (var10000 <= 0) {
                  var3.add(var3x);
                  return true;
               }

               var10000 = 0;
            }

            return (var10000 != 0);
         });

         for (com.larpclient.loader.features.q3.re.b var5 : var3) {
            var5.action.run();
            if (var0) {
               break;
            }
         }
      }
   }

   public static class b { public b(Object... args) {} 
    public static int at = 0;
}
}
