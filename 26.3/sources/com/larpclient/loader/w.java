package com.larpclient.loader;

import com.google.gson.JsonObject;
import com.larp.updater.StrictJson;
import com.larpclient.module.Module;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.Signature;
import java.time.Instant;
import java.util.Base64;
import java.util.Map;
import java.util.Base64.Decoder;

public final class w {
   private static  String[] a;
   private static  String[] b;

   private w() {
   }

   public static void L(String var0, String var1, PublicKey var2, Map<String, String> var3) {
      com.google.gson.JsonObject var23 = null;
      int var24 = 0;
      int var4 = fw.x;
      String var10000 = var1;
      if (var4 == 0) {
         if (var1 == null) {
            throw new SecurityException("A signed feature grant is required");
         }

         var10000 = var1;
      }

      if (var10000.length() <= 4096 && var2 != null && var3 != null) {
         try {
            JsonObject var8;
            label127: {
               String[] var5 = var1.split("\\.", -1);
               String[] var21 = var5;
               if (var4 == 0) {
                  if (var5.length != 3) {
                     throw new IOException("Invalid grant frame");
                  }

                  var21 = var5;
               }

               if (var21[0].matches("[A-Za-z0-9_-]{1,32}")) {
                  Decoder var6 = Base64.getUrlDecoder();
                  Signature var7 = Signature.getInstance("Ed25519");
                  var7.initVerify(var2);
                  var7.update((var5[0] + "." + var5[1]).getBytes(StandardCharsets.US_ASCII));
                  if (!var7.verify(var6.decode(var5[2]))) {
                     throw new IOException("Invalid grant signature");
                  }

                  label115: {
                     var8 = StrictJson.object(var6.decode(var5[1]));
                     StrictJson.fields(
                        var8,
                        "iss",
                        "aud",
                        "sub",
                        "device",
                        "challenge",
                        "operation",
                        "release",
                        "artifactSha256",
                        "manifestSha256",
                        "groupId",
                        "keySha256",
                        "iat",
                        "exp"
                     );
                     long var9 = Instant.now().getEpochSecond();
                     long var11 = StrictJson.number(var8, "iat", Math.max(1L, var9 - 60L), var9 + 30L);
                     long var13 = StrictJson.number(var8, "exp", var9 + 1L, var11 + 60L);
                     long var26;
                     int var22 = (var26 = var13 - var11) == 0L ? 0 : (var26 < 0L ? -1 : 1);
                     if (var4 == 0) {
                        if (var22 <= 0) {
                           throw new IOException("Grant is outside its feature scope");
                        }

                        var23 = var8;
                        if (var4 != 0) {
                           break label115;
                        }

                        var22 = (N(var8, "iss", "https://larpclient.com") ? 1 : 0);
                     }

                     if (var22 == 0) {
                        throw new IOException("Grant is outside its feature scope");
                     }

                     var23 = var8;
                  }

                  String var10001 = "aud";
                  if (var4 == 0) {
                     if (!N(var23, var10001, "larp-loader-v1")) {
                        throw new IOException("Grant is outside its feature scope");
                     }

                     var23 = var8;
                     var10001 = "operation";
                  }

                  String var10002 = "group";
                  if (var4 == 0) {
                     if (!N(var23, var10001, var10002)) {
                        throw new IOException("Grant is outside its feature scope");
                     }

                     var23 = var8;
                     var10001 = "groupId";
                     var10002 = var0;
                  }

                  var24 = (N(var23, var10001, var10002) ? 1 : 0);
                  if (var4 != 0) {
                     break label127;
                  }

                  if (var24 != 0) {
                     var24 = 7;
                     break label127;
                  }

                  throw new IOException("Grant is outside its feature scope");
               }

               throw new IOException("Invalid grant frame");
            }

            String[] var25 = new String[var24];
            var25[0] = "sub";
            var25[1] = "device";
            var25[2] = "challenge";
            var25[3] = "release";
            var25[4] = "artifactSha256";
            var25[5] = "manifestSha256";
            var25[6] = "keySha256";
            String[] var15 = var25;
            int var16 = var15.length;
            int var17 = 0;

            while (var17 < var16) {
               String var18 = var15[var17];
               if (var4 != 0) {
                  break;
               }

               if (var4 == 0) {
                  if (!N(var8, var18, (String)var3.get(var18))) {
                     throw new IOException("Grant does not bind this delivery");
                  }

                  var17++;
               }

               if (var4 != 0) {
                  break;
               }
            }
         } catch (IOException | GeneralSecurityException | IllegalArgumentException var19) {
            throw new SecurityException("Feature grant could not be verified", var19);
         }

         if (Module.Z) {
            fw.x = ++var4;
         }
      } else {
         throw new SecurityException("A signed feature grant is required");
      }
   }

   private static boolean N(JsonObject var0, String var1, String var2) throws IOException {
      int var3 = fw.x;
      String var10000 = var2;
      if (var3 == 0) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      if (var3 == 0) {
         if (var10000.isEmpty()) {
            return false;
         }

         var10000 = StrictJson.string(var0, var1, 128);
      }

      boolean var4 = var10000.equals(var2);
      return var3 != 0 ? var4 : var4;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
