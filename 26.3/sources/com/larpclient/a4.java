package com.larpclient;

import java.io.IOException;
import java.util.Locale;

public interface a4 extends AutoCloseable {
   my read() throws IOException, InterruptedException;

   @Override
   default void close() {
   }

   static a4 J() {
      return a(mt.W());
   }

   static a4 a(mt var0) {
      int var1;
      String var2;
      String var3;
      label36: {
         int var10000 = m0.u;
         var2 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
         var1 = var10000;
         var3 = var2;
         String var10001 = "linux";
         if (var1 == 0) {
            if (var2.contains("linux")) {
               return new k4(var0);
            }

            var3 = var2;
            if (var1 != 0) {
               break label36;
            }

            var10001 = "windows";
         }

         if (var3.contains(var10001)) {
            return new ka(var0);
         }

         var3 = var2;
      }

      if (var1 == 0) {
         if (var3.contains("mac")) {
            return new z(var0);
         }

         var3 = var2;
      }

      return !var3.contains("darwin") ? () -> {
         throw new IOException("Desktop lyrics support Windows, Linux and macOS media players");
      } : new z(var0);
   }
}
