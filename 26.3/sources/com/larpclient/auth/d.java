package com.larpclient.auth;

import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.http.HttpConnectTimeoutException;
import java.nio.file.FileSystemException;
import java.util.Locale;
import javax.net.ssl.SSLException;

public final class d {
   private static  String[] a;
   private static  String[] b;

   private d() {
   }

   public static String N(Exception var0) {
      boolean var1 = l.v;
      Exception var10000 = var0;
      if (!var1) {
         if (var0 instanceof FileSystemException) {
            return "Cannot access local license files; check .config/larp-client permissions and retry";
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 instanceof UnknownHostException) {
            return "Auth server address not found (DNS)";
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 instanceof HttpConnectTimeoutException) {
            return "Cannot connect to auth server; check VPN, firewall or network";
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 instanceof SocketTimeoutException) {
            return "Auth server timed out; retry shortly";
         }

         var10000 = var0;
      }

      return var10000 instanceof SSLException ? "Secure auth connection failed (TLS)" : "Cannot reach auth server; check connection";
   }

   public static String F(Throwable var0) {
      return v(var0, System.getProperty("os.name", ""));
   }

   static String v(Throwable var0, String var1) {
      boolean var10000 = l.v;
      b.e var3 = com.larpclient.auth.b.u(var0);
      boolean var2 = var10000;
      b.e var5 = var3;
      if (!var2) {
         if (var3 == b.e.B) {
            return "Cannot open the license files in .config/larp-client. Allow access for your OS account and security software, then retry.";
         }

         var5 = var3;
      }

      if (!var2) {
         if (var5 == b.e.f) {
            return "This OS account cannot unlock the saved device key. Rename identity.json in .config/larp-client, then activate again.";
         }

         var5 = var3;
      }

      if (!var2) {
         if (var5 == b.e.y) {
            return "The saved device key file is damaged. Rename identity.json in .config/larp-client, then activate again.";
         }

         var5 = var3;
      }

      if (var5 == b.e.F) {
         String var4 = var1.toLowerCase(Locale.ROOT);
         String var6 = var4;
         if (!var2) {
            if (var4.startsWith("windows")) {
               return "Windows could not protect or unlock the device key. Restart Windows and retry. If it continues, send logs/latest.log.";
            }

            var6 = var4;
         }

         if (!var2) {
            if (var6.contains("mac")) {
               return "macOS Keychain did not open the Larp key. Unlock the login keychain and allow Java access, then retry.";
            }

            var6 = "Your desktop keyring did not open the Larp key. Unlock it or start a Secret Service keyring, then retry.";
         }

         return var6;
      } else {
         return "Cannot read the local device identity. Check OS credential storage and file access.";
      }
   }

   public static String u(int var0) {
      boolean var1 = l.v;
      int var10000 = var0;
      if (!var1) {
         switch (var0) {
            case 401:
            case 403:
               return "Auth server rejected client credentials";
            case 404:
               return "Auth endpoint not found; check server setup";
            case 429:
               return "Too many auth requests; retry shortly";
            default:
               var10000 = var0;
         }
      }

      if (!var1) {
         if (var10000 >= 500) {
            return "Auth service unavailable (HTTP " + var0 + ")";
         }

         var10000 = var0;
      }

      return "Auth request rejected (HTTP " + var10000 + ")";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
