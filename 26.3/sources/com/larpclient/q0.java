package com.larpclient;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.larpclient.module.Module;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class q0 {
   private static  String[] a;
   private static  String[] b;

   private q0() {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static JsonObject k(Path var0) throws IOException {
      int var1 = pq.t;
      Path var10000 = var0;
      label18:
      if (var1 != 0) {
         try {
            return JsonParser.parseString(Files.readString(var10000)).getAsJsonObject();
         } catch (RuntimeException var4) {
            Path var6 = var0.resolveSibling(var0.getFileName() + ".invalid-" + System.currentTimeMillis());
            Files.copy(var0, var6);
            gw.F(a(24340, 23062), "Malformed JSON preserved at " + var6 + "; recovering empty state", var4);
            return new JsonObject();
         }
      } else {
         if (!Files.exists(var0)) {
            return new JsonObject();
         }

         try {
            var10000 = var0;
            break label18;
         } catch (RuntimeException var5) {
            Path var3 = var0.resolveSibling(var0.getFileName() + ".invalid-" + System.currentTimeMillis());
            Files.copy(var0, var3);
            gw.F(a(24340, 23062), "Malformed JSON preserved at " + var3 + "; recovering empty state", var5);
            return new JsonObject();
         }
      }
   }

   public static void k(Path var0, String var1) throws IOException {
      int var10000 = pq.t;
      Files.createDirectories(var0.getParent());
      Path var3 = Files.createTempFile(var0.getParent(), "spawner-", ".tmp");
      int var2 = var10000;

      try {
         Files.writeString(var3, var1);

         try {
            Files.move(var3, var0, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var8) {
            Files.move(var3, var0, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(var3);
      }

      if (Module.Z) {
         pq.t = ++var2;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
