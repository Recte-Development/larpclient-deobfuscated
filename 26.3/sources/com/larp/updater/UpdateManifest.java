package com.larp.updater;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.larpclient.module.Module;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import net.fabricmc.loader.api.Version;
import net.fabricmc.loader.api.VersionParsingException;

public final class UpdateManifest {
   public static final int MAX_DOCUMENT_BYTES = 131072;
   public static final long MAX_ARTIFACT_BYTES = 134217728L;
   private static final long MAX_INTEGER = 9007199254740991L;
   private static  String AUTHORITY_DOMAIN;
   private static  String RELEASE_DOMAIN;
   private static  String[] a;
   private static  String[] b;

   private UpdateManifest() {
   }

   public static UpdateManifest.Verified verify(byte[] var0, byte[] var1, Identity var2, Host var3, Instant var4, long var5, long var7) throws IOException {
      UpdateManifest.Release var28 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(StrictJson.x));
      Objects.requireNonNull(var2);
      Objects.requireNonNull(var3);
      boolean var9 = com.larpclient.DecompiledValues.bool(var10000);
      Objects.requireNonNull(var4);
      long var23 = var5;
      long var10001 = 0L;
      if (!var9) {
         if (var5 < 0L) {
            throw StrictJson.fail("Invalid rollback floor");
         }

         var23 = var7;
         var10001 = 0L;
      }

      if (var23 >= var10001) {
         JsonObject var10 = StrictJson.object(var1);
         StrictJson.fields(var10, "schema", "keys");
         schema(var10);
         Map var11 = keys(StrictJson.child(var10, "keys"));
         JsonObject var12 = StrictJson.object(var0);
         StrictJson.fields(var12, "authority", "release");
         JsonObject var13 = signed(StrictJson.child(var12, "authority"), var11, "Larp update keys v1\n");
         StrictJson.fields(var13, "schema", "type", "version", "issuedAt", "expiresAt", "keys");
         schema(var13);
         JsonObject var24 = var13;
         if (!var9) {
            if (!StrictJson.string(var13, "type", 32).equals("release-keys")) {
               throw StrictJson.fail("Wrong authority type");
            }

            var24 = var13;
         }

         long var14 = StrictJson.number(var24, "version", 1L, 9007199254740991L);
         long var25 = var14;
         if (!var9) {
            if (var14 < var5) {
               throw StrictJson.fail("Release authority rollback");
            }

            var25 = StrictJson.number(var13, "issuedAt", 1L, 9007199254740991L);
         }

         long var16 = var25;
         long var18 = StrictJson.number(var13, "expiresAt", 1L, 9007199254740991L);
         time(var16, var18, var4.getEpochSecond(), 31622400L);
         Map var20 = keys(StrictJson.child(var13, "keys"));
         JsonObject var21 = signed(StrictJson.child(var12, "release"), var20, "Larp release v1\n");
         UpdateManifest.Release var22 = release(var21);
         time(var22.issuedAt(), var22.expiresAt(), var4.getEpochSecond(), 2678400L);
         UpdateManifest.Release var26 = var22;
         if (!var9) {
            if (var22.issuedAt() < var16) {
               throw StrictJson.fail("Release outside authority validity");
            }

            var26 = var22;
         }

         long var30;
         var10000 = (var30 = var26.expiresAt() - var18) == 0L ? 0 : (var30 < 0L ? -1 : 1);
         if (!var9) {
            if (var10000 > 0) {
               throw StrictJson.fail("Release outside authority validity");
            }

            var10000 = (com.larpclient.DecompiledValues.integer(var2.sameStream(var22.identity())));
         }

         label84: {
            if (!var9) {
               if (var10000 == 0) {
                  throw StrictJson.fail("Update stream mismatch");
               }

               var28 = var22;
               if (var9) {
                  break label84;
               }

               var10000 = (com.larpclient.DecompiledValues.integer(var22.supports(var3)));
            }

            if (var10000 == 0) {
               throw StrictJson.fail("Unsupported update host");
            }

            var28 = var22;
         }

         if (var28.sequence() < var7) {
            throw StrictJson.fail("Release sequence rollback");
         }

         UpdateManifest.Verified var29 = new UpdateManifest.Verified(var22, var14);
         if (var9) {
            Module.Z = !Module.Z;
         }

         return var29;
      } else {
         throw StrictJson.fail("Invalid rollback floor");
      }
   }

   private static UpdateManifest.Release release(JsonObject var0) throws IOException {
      java.lang.String var12 = null;
      java.util.Set<String> var9 = null;
      StrictJson.fields(
         var0,
         "schema",
         "releaseId",
         "buildId",
         "sequence",
         "product",
         "edition",
         "minecraft",
         "loader",
         "channel",
         "flavor",
         "version",
         "minimumLoader",
         "minimumJava",
         "platforms",
         "artifactId",
         "sha256",
         "size",
         "issuedAt",
         "expiresAt",
         "sourceRevision",
         "title",
         "summary",
         "notes"
      );
      schema(var0);
      int var10000 = (com.larpclient.DecompiledValues.integer(StrictJson.x));
      Identity var2 = Identity.checked(
         StrictJson.identifier(var0, "product"),
         StrictJson.identifier(var0, "edition"),
         StrictJson.identifier(var0, "minecraft"),
         StrictJson.identifier(var0, "loader"),
         StrictJson.identifier(var0, "channel"),
         StrictJson.identifier(var0, "flavor"),
         StrictJson.string(var0, "version", 128),
         StrictJson.identifier(var0, "buildId")
      );
      String var3 = StrictJson.string(var0, "minimumLoader", 128);
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);

      try {
         Version.parse(var3);
      } catch (VersionParsingException var6) {
         throw StrictJson.fail("Invalid minimum loader");
      }

      String var7 = var3;
      if (!var1) {
         if (var3.matches("[0-9]+(?:\\.[0-9]+){1,3}(?:[-+][A-Za-z0-9.-]+)?")) {
            List var4;
            label98: {
               label86: {
                  var4 = strings(var0, "platforms", 2, 32, true);
                  var10000 = (com.larpclient.DecompiledValues.integer(var4.isEmpty()));
                  if (!var1) {
                     if (var10000 != 0) {
                        throw StrictJson.fail("Invalid release platforms");
                     }

                     var9 = new HashSet(var4);
                     if (var1) {
                        break label86;
                     }

                     var10000 = var9.size();
                  }

                  if (var10000 != var4.size()) {
                     throw StrictJson.fail("Invalid release platforms");
                  }

                  String var10 = "any";
                  if (var1) {
                     throw StrictJson.fail(var10);
                  }

                  var9 = Set.of(var10, "linux-x64", "windows-x64");
               }

               if (var9.containsAll(var4)) {
                  var10000 = (com.larpclient.DecompiledValues.integer(var4.contains("any")));
                  label65:
                  if (!var1) {
                     if (var10000 != 0) {
                        var10000 = var4.size();
                        if (var1) {
                           break label65;
                        }

                        if (var10000 != 1) {
                           throw StrictJson.fail("Invalid release platforms");
                        }
                     }

                     var12 = var2.flavor();
                     if (var1) {
                        break label98;
                     }

                     var10000 = (var12.equals("protected") ? 1 : 0);
                  }

                  if (var10000 == 0 || !var4.contains("any")) {
                     var12 = StrictJson.string(var0, "sha256", 64);
                     break label98;
                  }
               }

               throw StrictJson.fail("Invalid release platforms");
            }

            String var5 = var12;
            String var13 = var5;
            if (!var1) {
               if (var5.matches("[0-9a-f]{64}")) {
                  return new UpdateManifest.Release(
                     StrictJson.identifier(var0, "releaseId"),
                     var2.buildId(),
                     StrictJson.number(var0, "sequence", 1L, 9007199254740991L),
                     var2.product(),
                     var2.edition(),
                     var2.minecraft(),
                     var2.loader(),
                     var2.channel(),
                     var2.flavor(),
                     var2.version(),
                     var3,
                     (int)StrictJson.number(var0, "minimumJava", 21L, 99L),
                     var4,
                     StrictJson.identifier(var0, "artifactId"),
                     var5,
                     StrictJson.number(var0, "size", 1L, 134217728L),
                     StrictJson.number(var0, "issuedAt", 1L, 9007199254740991L),
                     StrictJson.number(var0, "expiresAt", 1L, 9007199254740991L),
                     StrictJson.identifier(var0, "sourceRevision"),
                     text(var0, "title", 120, true),
                     text(var0, "summary", 1000, false),
                     strings(var0, "notes", 32, 2000, false)
                  );
               }

               var13 = "Invalid artifact digest";
            }

            throw StrictJson.fail(var13);
         }

         var7 = "Invalid minimum loader";
      }

      throw StrictJson.fail(var7);
   }

   private static List<String> strings(JsonObject var0, String var1, int var2, int var3, boolean var4) throws IOException {
      java.util.List<String> var12 = null;
      boolean var10000 = StrictJson.x;
      JsonElement var6 = var0.get(var1);
      boolean var5 = var10000;
      JsonElement var11 = var6;
      if (!var5) {
         if (var6 == null) {
            throw StrictJson.fail("Invalid list: " + var1);
         }

         var11 = var6;
      }

      if (!var5) {
         if (!var11.isJsonArray()) {
            throw StrictJson.fail("Invalid list: " + var1);
         }

         var11 = var6;
      }

      if (var11.getAsJsonArray().size() <= var2) {
         ArrayList var7 = new ArrayList();
         Iterator var8 = var6.getAsJsonArray().iterator();

         while (true) {
            if (var8.hasNext()) {
               JsonElement var9 = (JsonElement)var8.next();
               JsonObject var10 = new JsonObject();
               var10.add(var1, var9);
               var12 = var7;
               if (var5) {
                  break;
               }

               var7.add(text(var10, var1, var3, var4));
               if (!var5) {
                  continue;
               }
            }

            var12 = List.copyOf(var7);
            break;
         }

         return var12;
      } else {
         throw StrictJson.fail("Invalid list: " + var1);
      }
   }

   private static String text(JsonObject var0, String var1, int var2, boolean var3) throws IOException {
      int var10000 = StrictJson.x ? 1 : 0;
      String var5 = StrictJson.string(var0, var1, var2);
      boolean var4 = (boolean)(var10000 != 0);
      int var6 = 0;

      while (true) {
         if (var6 < var5.length()) {
            char var7 = var5.charAt(var6);
            if (var4) {
               break;
            }

            var10000 = var7;
            label85:
            if (!var4) {
               if (var7 < ' ') {
                  var10000 = (char)(char)(var3 ? 1 : 0);
                  if (!var4) {
                     if (var3 != false) {
                        throw StrictJson.fail("Unsafe display text");
                     }

                     var10000 = var7;
                  }

                  if (var4) {
                     break label85;
                  }

                  if (var10000 != '\n') {
                     var10000 = var7;
                     if (var4) {
                        break label85;
                     }

                     if (var7 != '\t') {
                        throw StrictJson.fail("Unsafe display text");
                     }
                  }
               }

               var10000 = var7;
            }

            if (!var4) {
               if (var10000 == 127) {
                  throw StrictJson.fail("Unsafe display text");
               }

               var10000 = var7;
            }

            label62:
            if (!var4) {
               if (var10000 >= 8234) {
                  var10000 = var7;
                  if (var4) {
                     break label62;
                  }

                  if (var7 <= 8238) {
                     throw StrictJson.fail("Unsafe display text");
                  }
               }

               var10000 = var7;
            }

            label56: {
               if (!var4) {
                  if (var10000 < 8294) {
                     break label56;
                  }

                  var10000 = var7;
               }

               if (var10000 <= 8297) {
                  throw StrictJson.fail("Unsafe display text");
               }
            }

            var6++;
            if (!var4) {
               continue;
            }
         }

         byte var9 = (byte)(com.larpclient.DecompiledValues.byteValue(var3));
         if (!var4) {
            if (var3 == false) {
               break;
            }

            if (var4) {
               return var5;
            }

            var9 = (byte)(com.larpclient.DecompiledValues.byteValue(var5.isBlank()));
         }

         if (var9 != 0) {
            throw StrictJson.fail("Empty display text");
         }
         break;
      }

      return var5;
   }

   private static void schema(JsonObject var0) throws IOException {
      StrictJson.number(var0, "schema", 1L, 1L);
   }

   private static void time(long var0, long var2, long var4, long var6) throws IOException {
      boolean var8;
      long var10000;
      label35: {
         var8 = StrictJson.x;
         var10000 = var0;
         long var10001 = var4 + 300L;
         if (!var8) {
            if (var0 > var10001) {
               throw StrictJson.fail("Invalid metadata validity period");
            }

            var10000 = var2;
            if (var8) {
               break label35;
            }

            var10001 = var4;
         }

         if (var10000 <= var10001) {
            throw StrictJson.fail("Invalid metadata validity period");
         }

         var10000 = var2;
      }

      long var9 = var0;
      if (!var8) {
         if (var10000 <= var0) {
            throw StrictJson.fail("Invalid metadata validity period");
         }

         var10000 = var2 - var0;
         var9 = var6;
      }

      if (var10000 > var9) {
         throw StrictJson.fail("Invalid metadata validity period");
      }
   }

   private static JsonObject signed(JsonObject var0, Map<String, PublicKey> var1, String var2) throws IOException {
      StrictJson.fields(var0, "payload", "keyId", "signature");
      String var3 = StrictJson.identifier(var0, "keyId");
      PublicKey var4 = (PublicKey)var1.get(var3);
      if (var4 == null) {
         throw StrictJson.fail("Untrusted signing key");
      }

      byte[] var5 = decode(StrictJson.string(var0, "payload", 131072), 131072);
      byte[] var6 = decode(StrictJson.string(var0, "signature", 86), 64);
      if (var6.length != 64) {
         throw StrictJson.fail("Invalid signature length");
      }

      try {
         Signature var7 = Signature.getInstance("Ed25519");
         var7.initVerify(var4);
         var7.update(var2.getBytes(StandardCharsets.UTF_8));
         var7.update(var5);
         if (!var7.verify(var6)) {
            throw StrictJson.fail("Invalid update signature");
         }
      } catch (GeneralSecurityException var8) {
         throw new IOException("Unable to verify update signature", var8);
      }

      return StrictJson.object(var5);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static Map<String, PublicKey> keys(JsonObject var0) throws IOException {
      String var12 = null;
      boolean var1 = StrictJson.x;
      JsonObject var10000 = var0;
      if (!var1) {
         if (var0.size() < 1) {
            throw StrictJson.fail("Invalid key count");
         }

         var10000 = var0;
      }

      if (var10000.size() <= 8) {
         LinkedHashMap var2 = new LinkedHashMap();
         HashSet var3 = new HashSet();

         for (String var5 : var0.keySet()) {
            if (!StrictJson.IDENTIFIER.matcher(var5).matches()) {
               throw StrictJson.fail("Invalid signing key identifier");
            }

            String var6 = StrictJson.string(var0, var5, 128);
            if (!var3.add(var6)) {
               throw StrictJson.fail("Repeated signing key");
            }

            byte[] var7;
            label79: {
               var7 = decode(var6, 64);
               int var11 = var7.length;
               if (!var1) {
                  if (var11 != 44) {
                     throw StrictJson.fail("Invalid Ed25519 key encoding");
                  }

                  var12 = HexFormat.of().formatHex(Arrays.copyOf(var7, 12));
                  if (var1) {
                     break label79;
                  }

                  var11 = (var12.equals("302a300506032b6570032100") ? 1 : 0);
               }

               if (var11 == 0) {
                  throw StrictJson.fail("Invalid Ed25519 key encoding");
               }

               try {
                  var12 = "Ed25519";
               } catch (GeneralSecurityException var9) {
                  throw new IOException("Invalid signing key", var9);
               }
            }

            try {
               PublicKey var8 = KeyFactory.getInstance(var12).generatePublic(new X509EncodedKeySpec(var7));
               if (!var1) {
                  if (!Arrays.equals(var8.getEncoded(), var7)) {
                     throw StrictJson.fail("Noncanonical public key");
                  }

                  var2.put(var5, var8);
               }
            } catch (GeneralSecurityException var10) {
               throw new IOException("Invalid signing key", var10);
            }

            if (var1) {
               break;
            }
         }

         return Map.copyOf(var2);
      } else {
         throw StrictJson.fail("Invalid key count");
      }
   }

   private static byte[] decode(String var0, int var1) throws IOException {
      boolean var2 = StrictJson.x;
      String var10000 = var0;
      if (!var2) {
         if (!var0.isEmpty()) {
            if (var2) {
               throw StrictJson.fail(var0);
            }

            if (var0.matches("[A-Za-z0-9_-]+")) {
               try {
                  byte[] var3 = Base64.getUrlDecoder().decode(var0);
                  int var5 = var3.length;
                  if (!var2) {
                     if (var5 > var1) {
                        throw StrictJson.fail("Noncanonical base64url encoding");
                     }

                     var10000 = Base64.getUrlEncoder().withoutPadding().encodeToString(var3);
                     if (var2) {
                        throw StrictJson.fail(var10000);
                     }

                     var5 = (com.larpclient.DecompiledValues.integer(var10000.equals(var0)));
                  }

                  if (var5 != 0) {
                     return var3;
                  }

                  throw StrictJson.fail("Noncanonical base64url encoding");
               } catch (IllegalArgumentException var4) {
                  throw StrictJson.fail("Invalid base64url encoding");
               }
            }
         }

         var10000 = "Invalid base64url encoding";
      }

      throw StrictJson.fail(var10000);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record Release(
      String releaseId,
      String buildId,
      long sequence,
      String product,
      String edition,
      String minecraft,
      String loader,
      String channel,
      String flavor,
      String version,
      String minimumLoader,
      int minimumJava,
      List<String> platforms,
      String artifactId,
      String sha256,
      long size,
      long issuedAt,
      long expiresAt,
      String sourceRevision,
      String title,
      String summary,
      List<String> notes
   ) {
      private static  String[] a;
      private static  String[] b;

      public Release(
         String releaseId,
         String buildId,
         long sequence,
         String product,
         String edition,
         String minecraft,
         String loader,
         String channel,
         String flavor,
         String version,
         String minimumLoader,
         int minimumJava,
         List<String> platforms,
         String artifactId,
         String sha256,
         long size,
         long issuedAt,
         long expiresAt,
         String sourceRevision,
         String title,
         String summary,
         List<String> notes
      ) {
         platforms = List.copyOf(platforms);
         notes = List.copyOf(notes);
         this.releaseId = releaseId;
         this.buildId = buildId;
         this.sequence = sequence;
         this.product = product;
         this.edition = edition;
         this.minecraft = minecraft;
         this.loader = loader;
         this.channel = channel;
         this.flavor = flavor;
         this.version = version;
         this.minimumLoader = minimumLoader;
         this.minimumJava = minimumJava;
         this.platforms = platforms;
         this.artifactId = artifactId;
         this.sha256 = sha256;
         this.size = size;
         this.issuedAt = issuedAt;
         this.expiresAt = expiresAt;
         this.sourceRevision = sourceRevision;
         this.title = title;
         this.summary = summary;
         this.notes = notes;
      }

      public Identity identity() {
         return new Identity(this.product, this.edition, this.minecraft, this.loader, this.channel, this.flavor, this.version, this.buildId);
      }

      public boolean loaderRelease() {
         boolean var1 = StrictJson.x;
         UpdateManifest.Release var10000 = this;
         if (!var1) {
            if (!this.releaseId.matches("loader-[0-9a-f]{32}")) {
               return false;
            }

            var10000 = this;
         }

         String var2 = var10000.buildId;
         if (!var1) {
            if (!var10000.buildId.equals("build-" + this.releaseId.substring(7))) {
               return false;
            }

            var2 = this.channel;
         }

         String var10001 = "beta";
         if (!var1) {
            if (!var2.equals(var10001)) {
               return false;
            }

            var2 = this.flavor;
            var10001 = "plain";
         }

         boolean var3 = var2.equals(var10001);
         return var1 ? var3 : var3;
      }

      // $VF: Handled exception range with multiple entry points by splitting it
      // $VF: Duplicated exception handlers to handle obfuscated exceptions
      public boolean supports(Host var1) {
         boolean var2 = StrictJson.x;
         int var10000 = var1.javaVersion();
         if (!var2) {
            label33:
            if (var10000 >= this.minimumJava) {
               var10000 = (com.larpclient.DecompiledValues.integer(this.platforms.contains("any")));
               label39:
               if (!var2) {
                  if (var10000 == 0) {
                     var10000 = (com.larpclient.DecompiledValues.integer(this.platforms.contains(var1.platform())));
                     if (var2) {
                        break label39;
                     }

                     if (var10000 == 0) {
                        break label33;
                     }
                  }

                  try {
                     var10000 = Version.parse(var1.loaderVersion()).compareTo(Version.parse(this.minimumLoader));
                  } catch (VersionParsingException var5) {
                     return false;
                  }
               }

               try {
                  if (!var2) {
                     var10000 = var10000 >= 0 ? 1 : 0;
                  }

                  return com.larpclient.DecompiledValues.bool(var10000);
               } catch (VersionParsingException var4) {
                  return false;
               }
            }

            var10000 = 0;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   public record Verified(UpdateManifest.Release release, long authorityVersion) {
   }
}
