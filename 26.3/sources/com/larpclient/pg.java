package com.larpclient;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest.Builder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Locale;

public final class pg {
   private final String F;
   private final String s;
   private final String w;
   private static  String[] a;
   private static  String[] b;

   public pg(String var1, String var2, String var3) {
      int var10000 = rd.E;
      super();
      int var4 = var10000;
      String var5 = var1;
      if (var4 == 0) {
         if (var1 == null) {
            throw new h9(401, "UNAUTHENTICATED");
         }

         var5 = var1;
      }

      if (var4 == 0) {
         if (!var5.matches("[a-fA-F0-9]{64}")) {
            throw new h9(401, "UNAUTHENTICATED");
         }

         var5 = var2;
      }

      if (var4 == 0) {
         if (var5 == null) {
            throw new h9(401, "UNAUTHENTICATED");
         }

         var5 = var2;
      }

      if (var4 == 0) {
         if (!var5.matches("[A-Za-z0-9_-]{8,128}")) {
            throw new h9(401, "UNAUTHENTICATED");
         }

         var5 = var3;
      }

      if (var4 == 0) {
         if (var5 == null) {
            throw new h9(401, "UNAUTHENTICATED");
         }

         var5 = var3;
      }

      if (var5.matches("[A-Za-z0-9_]{3,16}")) {
         this.F = var1;
         this.s = var2;
         this.w = var3;
      } else {
         throw new h9(401, "UNAUTHENTICATED");
      }
   }

   void h(Builder var1) {
      var1.header("Authorization", "Bearer " + this.F).header("x-larp-hwid", this.s).header("x-minecraft-username", this.w);
   }

   void N(Builder var1, String var2, URI var3, byte[] var4) {
      int var10000 = rd.E;
      this.h(var1);
      int var5 = var10000;

      try {
         String var6;
         String var7;
         String var10;
         CharSequence[] var10001;
         String var10004;
         label20: {
            var6 = Long.toString(System.currentTimeMillis() / 1000L);
            var7 = com.larpclient.auth.l.y();
            var10001 = new CharSequence[]{"larp-api-v1", var2.toUpperCase(Locale.ROOT), null, null, null, null, null, null, null};
            var10004 = var3.getRawPath();
            URI var10005 = var3;
            if (var5 == 0) {
               if (var3.getRawQuery() == null) {
                  var10 = "";
                  break label20;
               }

               var10005 = var3;
            }

            var10 = "?" + var10005.getRawQuery();
         }

         var10001[2] = var10004 + var10;
         var10001[3] = com.larpclient.auth.l.N(this.F);
         var10001[4] = this.s;
         var10001[5] = this.w.toLowerCase(Locale.ROOT);
         var10001[6] = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var4));
         var10001[7] = var6;
         var10001[8] = var7;
         String var8 = String.join("\n", var10001);
         var1.header("x-larp-timestamp", var6).header("x-larp-nonce", var7).header("x-larp-signature", com.larpclient.auth.l.U().G(var8));
      } catch (IOException | GeneralSecurityException var9) {
         throw new h9(401, "UNAUTHENTICATED");
      }
   }

   @Override
   public String toString() {
      return "PlatformAuth[redacted]";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
