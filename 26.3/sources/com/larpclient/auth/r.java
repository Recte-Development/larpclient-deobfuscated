package com.larpclient.auth;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;

final class r {
   private static  String[] a;
   private static  String[] b;

   private r() {
   }

   static <T> T B(Path var0, r.w<T> var1) throws IOException {
      boolean var10000 = l.v;
      Files.createDirectories(var0.getParent());
      boolean var2 = var10000;
      l.Z(var0.getParent(), true);
      FileChannel var3 = FileChannel.open(var0, StandardOpenOption.CREATE, StandardOpenOption.WRITE);

      Object var5;
      try {
         label62: {
            FileLock var4 = var3.lock();

            try {
               var5 = var1.W();
            } catch (Throwable var9) {
               if (!var2 && var4 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }
               }

               throw var9;
            }

            FileLock var11 = var4;
            if (!var2) {
               if (var4 == null) {
                  break label62;
               }

               var11 = var4;
            }

            var11.close();
         }
      } catch (Throwable var10) {
         if (!var2 && var3 != null) {
            try {
               var3.close();
            } catch (Throwable var7) {
               var10.addSuppressed(var7);
            }
         }

         throw var10;
      }

      Object var12 = var3;
      if (!var2) {
         if (var3 != null) {
            var3.close();
         }

         var12 = var5;
      }

      return (T)var12;
   }

   static JsonObject M(Path var0) throws IOException {
      boolean var1 = l.v;
      Path var10000 = var0;
      if (!var1) {
         if (Files.size(var0) > 4096L) {
            throw new b(b.e.y, "Invalid credential file size", "oversize", null);
         }

         l.Z(var0, false);
         var10000 = var0;
      }

      return JsonParser.parseString(Files.readString(var10000)).getAsJsonObject();
   }

   static void t(Path var0, JsonObject var1) throws IOException {
      Path var2 = Files.createTempFile(var0.getParent(), "credential-", ".tmp");

      try {
         l.Z(var2, false);
         Files.writeString(var2, var1.toString());

         try {
            Files.move(var2, var0, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var7) {
            Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(var2);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   @FunctionalInterface
   interface w<T> {
      T W() throws IOException;
   }
}
