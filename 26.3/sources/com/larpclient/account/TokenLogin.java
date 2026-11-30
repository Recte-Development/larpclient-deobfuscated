package com.larpclient.account;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.larpclient.module.Module;
import com.mojang.util.UndashedUuid;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.UUID;

public final class TokenLogin {
   static URI PROFILE;
   static final String KIND = "larpToken";
   public static final int MAX_LENGTH = 8192;
   private static  String[] a;
   private static  String[] b;

   private TokenLogin() {
   }

   public static String normalize(String var0) {
      boolean var1;
      String var3;
      label86: {
         var1 = AccountVault.j;
         var3 = var0;
         if (!var1) {
            if (var0 == null) {
               var3 = "";
               break label86;
            }

            var3 = var0;
         }

         var3 = var3.strip();
      }

      String var2;
      label89: {
         var2 = var3;
         var3 = var2;
         boolean var10001 = true;
         if (!var1) {
            if (var2.regionMatches(true, 0, "Authorization:", 0, 14)) {
               var2 = var2.substring(14).strip();
            }

            var3 = var2;
            if (var1) {
               break label89;
            }

            var10001 = true;
         }

         if (var3.regionMatches(var10001, 0, "Bearer ", 0, 7)) {
            var2 = var2.substring(7).strip();
         }

         var3 = var2;
      }

      label73:
      if (!var1) {
         if (var3.length() >= 2) {
            var3 = var2;
            if (var1) {
               break label73;
            }

            if (var2.startsWith("\"")) {
               var3 = var2;
               if (var1) {
                  break label73;
               }

               if (var2.endsWith("\"")) {
                  var2 = var2.substring(1, var2.length() - 1).strip();
               }
            }
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.isEmpty()) {
            throw new IllegalArgumentException("Paste a Minecraft access token first.");
         }

         var3 = var2;
      }

      label92: {
         int var5 = var3.length();
         if (!var1) {
            if (var5 < 32) {
               throw new IllegalArgumentException("That does not look like a Minecraft access token.");
            }

            var3 = var2;
            if (var1) {
               break label92;
            }

            var5 = var2.length();
         }

         if (var5 > 8192) {
            throw new IllegalArgumentException("That does not look like a Minecraft access token.");
         }

         var3 = var2;
      }

      if (!var1) {
         if (!var3.matches("[A-Za-z0-9._~+/=-]+")) {
            throw new IllegalArgumentException("That does not look like a Minecraft access token.");
         }

         var3 = var2;
      }

      return var3;
   }

   public static Instant expiry(String var0) {
      boolean var10000 = AccountVault.j;
      String[] var2 = var0.split("\\.", -1);
      boolean var1 = var10000;
      if (var2.length != 3) {
         return null;
      }

      try {
         JsonObject var3 = JsonParser.parseString(new String(Base64.getUrlDecoder().decode(var2[1]), StandardCharsets.UTF_8)).getAsJsonObject();
         JsonObject var5 = var3;
         String var10001 = "exp";
         if (!var1) {
            if (!var3.has(var10001)) {
               return null;
            }

            var5 = var3;
            var10001 = "exp";
         }

         if (var1) {
            return Instant.ofEpochSecond(var5.get(var10001).getAsLong());
         } else {
            return var5.get(var10001).isJsonPrimitive() ? Instant.ofEpochSecond(var3.get("exp").getAsLong()) : null;
         }
      } catch (RuntimeException var4) {
         return null;
      }
   }

   static JsonObject state(String var0, Instant var1) {
      boolean var10000 = AccountVault.j;
      JsonObject var3 = new JsonObject();
      boolean var2 = var10000;
      JsonObject var5 = var3;
      if (!var2) {
         var3.addProperty("accessToken", var0);
         if (var1 != null) {
            var3.addProperty("expiresAt", var1.getEpochSecond());
         }

         var5 = new JsonObject();
      }

      JsonObject var4 = var5;
      var4.add("larpToken", var3);
      return var4;
   }

   public static boolean saved(JsonObject var0) {
      boolean var1 = AccountVault.j;
      JsonObject var10000 = var0;
      String var10001 = "larpToken";
      if (!var1) {
         if (!var0.has(var10001)) {
            return false;
         }

         var10000 = var0;
         var10001 = "larpToken";
      }

      boolean var2 = var10000.get(var10001).isJsonObject();
      return var1 ? var2 : var2;
   }

   static String token(JsonObject var0) {
      return var0.getAsJsonObject("larpToken").get("accessToken").getAsString();
   }

   public static Instant expiresAt(JsonObject var0) {
      boolean var1 = AccountVault.j;
      JsonObject var10000 = var0;
      if (!var1) {
         if (!saved(var0)) {
            return null;
         }

         var10000 = var0.getAsJsonObject("larpToken");
      }

      JsonObject var2 = var10000;
      var10000 = var2;
      if (!var1) {
         if (!var2.has("expiresAt")) {
            return null;
         }

         var10000 = var2.get("expiresAt");
      }

      return Instant.ofEpochSecond(var10000.getAsLong());
   }

   static TokenLogin.Profile profile(String var0, Proxy var1) throws IOException {
      HttpURLConnection var3 = (HttpURLConnection)PROFILE.toURL().openConnection(var1);
      var3.setConnectTimeout(10000);
      var3.setReadTimeout(15000);
      var3.setInstanceFollowRedirects(false);
      var3.setUseCaches(false);
      int var10000 = (com.larpclient.DecompiledValues.integer(AccountVault.j));
      var3.setRequestProperty("Authorization", "Bearer " + var0);
      var3.setRequestProperty("Accept", "application/json");
      boolean var2 = com.larpclient.DecompiledValues.bool(var10000);

      TokenLogin.Profile var9;
      try {
         int var4 = var3.getResponseCode();
         var10000 = var4;
         if (!var2) {
            if (var4 == 401) {
               throw new AccountVault.Failure("Minecraft rejected this token. It may have expired; get a new one and try again.");
            }

            var10000 = var4;
         }

         if (!var2) {
            if (var10000 == 403) {
               throw new AccountVault.Failure("Minecraft rejected this token. It may have expired; get a new one and try again.");
            }

            var10000 = var4;
         }

         if (!var2) {
            if (var10000 == 404) {
               throw new AccountVault.Failure("This token's account does not own Minecraft: Java Edition or has no profile yet.");
            }

            var10000 = var4;
         }

         if (!var2) {
            if (var10000 == 429) {
               throw new AccountVault.Failure("Minecraft is limiting token checks. Wait a minute and retry.");
            }

            var10000 = var4;
         }

         if (var10000 != 200) {
            throw new AccountVault.Failure("Minecraft could not check this token right now (HTTP " + var4 + "). Retry later.");
         }

         InputStream var6 = var3.getInputStream();

         byte[] var5;
         label148: {
            try {
               var5 = var6.readNBytes(262144);
               if (var2) {
                  break label148;
               }
            } catch (Throwable var17) {
               if (!var2 && var6 != null) {
                  try {
                     var6.close();
                  } catch (Throwable var16) {
                     var17.addSuppressed(var16);
                  }
               }

               throw var17;
            }

            if (var6 != null) {
               var6.close();
            }
         }

         JsonObject var21 = JsonParser.parseString(new String(var5, StandardCharsets.UTF_8)).getAsJsonObject();
         UUID var7 = UndashedUuid.fromStringLenient(var21.get("id").getAsString());
         String var8 = var21.get("name").getAsString();
         if (!var8.matches("[A-Za-z0-9_]{1,16}")) {
            throw new AccountVault.Failure("Minecraft returned an unexpected account name for this token.");
         }

         var9 = new TokenLogin.Profile(var7, var8);
      } catch (AccountVault.Failure var18) {
         throw var18;
      } catch (IOException | RuntimeException var19) {
         throw new AccountVault.Failure("Could not reach Minecraft to check the token. Check your connection and retry.");
      } finally {
         var3.disconnect();
      }

      if (var2) {
         Module.Z = !Module.Z;
      }

      return var9;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record Profile(UUID id, String name) {
   }
}
