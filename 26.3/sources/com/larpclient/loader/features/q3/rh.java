package com.larpclient.loader.features.q3;

import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

public final class rh {
   public static final String A = "larp.casino.root";
   private static  String[] a;
   private static  String[] b;

   private rh() {
   }

   public static void A(Path var0) {
      boolean var1 = iq.Mk;
      if (var0 == null) {
         System.clearProperty("larp.casino.root");
         if (!var1) {
            return;
         }
      }

      System.setProperty("larp.casino.root", var0.toAbsolutePath().toString());
   }

   public static Path z() {
      String var0 = System.getProperty("larp.casino.root");
      return var0 != null && !var0.isBlank() ? Path.of(var0) : FabricLoader.getInstance().getConfigDir().resolve("larp-client").resolve("casino");
   }

   public static Path D(String var0) {
      return z().resolve(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
