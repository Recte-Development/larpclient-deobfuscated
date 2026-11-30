package com.larpclient;

import com.sun.jna.Platform;
import java.nio.ByteBuffer;

interface md {
   boolean excludedFromDisplayCapture();

   String failure();

   long presentedSequence();

   void place(boolean var1, long var2, int var4, int var5);

   void submit(long var1, int var3, int var4, ByteBuffer var5);

   void close();

   String describe();

   String limitedNotice();

   static md D(long var0) {
      int var2 = md.n.n;
      boolean var10000 = Platform.isWindows();
      if (var2 == 0) {
         if (var10000) {
            return gp.M(var0);
         }

         var10000 = Platform.isLinux();
      }

      if (var2 == 0) {
         if (var10000) {
            return b2.t(var0);
         }

         var10000 = Platform.isMac();
      }

      if (var10000) {
         return qh.A(var0);
      } else {
         throw new md.n("Stream Proof works on Windows, Linux and macOS");
      }
   }

   final class n extends RuntimeException {
      public static int n;

      n(String var1) {
         super(var1);
      }
   }
}
