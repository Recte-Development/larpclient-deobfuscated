package com.larp.updater;

import java.util.Locale;
import java.util.Set;

public record Host(String platform, int javaVersion, String loaderVersion) {
   private static  String[] a;
   private static  String[] b;

   public Host(String platform, int javaVersion, String loaderVersion) {
      java.lang.String var7 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(StrictJson.x));
      
      boolean var4 = com.larpclient.DecompiledValues.bool(var10000);
      String var5 = platform;
      if (!var4) {
         if (platform == null) {
            throw new IllegalArgumentException("Invalid update host");
         }

         var5 = "linux-x64";
      }

      var10000 = (com.larpclient.DecompiledValues.integer(Set.of(var5, "windows-x64", "other").contains(platform)));
      if (!var4) {
         if (var10000 == 0) {
            throw new IllegalArgumentException("Invalid update host");
         }

         var10000 = javaVersion;
      }

      if (!var4) {
         if (var10000 < 21) {
            throw new IllegalArgumentException("Invalid update host");
         }

         var10000 = javaVersion;
      }

      if (var10000 <= 99) {
         label51: {
            var7 = loaderVersion;
            if (!var4) {
               if (loaderVersion == null) {
                  throw new IllegalArgumentException("Invalid update host");
               }

               var7 = loaderVersion;
               if (var4) {
                  break label51;
               }
            }

            if (var7.length() > 128) {
               throw new IllegalArgumentException("Invalid update host");
            }

            var7 = loaderVersion;
         }

         if (var7.matches("[0-9]+(?:\\.[0-9]+){1,3}(?:[-+][A-Za-z0-9.-]+)?")) {
            this.platform = platform;
            this.javaVersion = javaVersion;
            this.loaderVersion = loaderVersion;
            return;
         }
      }

      throw new IllegalArgumentException("Invalid update host");
   }

   public static Host current(String var0) {
      String var8 = null;
      boolean var1;
      String var2;
      boolean var6;
      var2 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
      var6 = StrictJson.x;
      String var3 = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
      var1 = var6;
      var6 = var3.equals("amd64");
      label52:
      if (!var1) {
         if (!var6) {
            var6 = var3.equals("x86_64");
            if (var1) {
               break label52;
            }

            if (!var6) {
               var6 = false;
               break label52;
            }
         }

         var6 = true;
      }

      label55: {
         boolean var4 = var6;
         var6 = var4;
         label43:
         if (!var1) {
            if (var4) {
               var6 = var2.startsWith("windows");
               if (var1) {
                  break label43;
               }

               if (var6) {
                  var8 = "windows-x64";
                  break label55;
               }
            }

            var6 = var4;
         }

         label34: {
            if (!var1) {
               if (!var6) {
                  break label34;
               }

               var8 = var2;
               if (var1) {
                  break label55;
               }

               var6 = var2.equals("linux");
            }

            if (var6) {
               var8 = "linux-x64";
               break label55;
            }
         }

         var8 = "other";
      }

      String var5 = var8;
      return new Host(var5, Runtime.version().feature(), var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
