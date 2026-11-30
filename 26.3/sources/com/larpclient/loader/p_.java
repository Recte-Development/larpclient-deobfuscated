package com.larpclient.loader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.larp.updater.StrictJson;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.Signature;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;

public final class p_ {
   static final String n = "Larp feature manifest v1\n";
   static final int O = 32;
   static final int r = 12;
   static final int i = 16;
   static final int P = 16777216;
   static final int w = 524288;
   static final int G = 512;
   private static  String X;
   private static  Pattern S;
   private static  Pattern d;
   private final p_.h E;
   private final Map<String, p_.n> A;
   private static  String[] a;
   private static  String[] b;

   private p_(p_.h var1, Map<String, p_.n> var2) {
      this.E = var1;
      this.A = Map.copyOf(var2);
   }

   public static p_ D(byte[] var0, byte[] var1, PublicKey var2, p_.h var3) throws IOException {
      byte[] var16 = null;
      int var10000 = fw.x;
      Objects.requireNonNull(var3);
      int var4 = var10000;
      byte[] var14 = var0;
      if (var4 == 0) {
         if (var0.length == 0) {
            throw new IOException("Feature manifest envelope size");
         }

         var14 = var0;
      }

      label72: {
         var10000 = var14.length;
         if (var4 == 0) {
            if (var10000 > 524288) {
               throw new IOException("Feature manifest envelope size");
            }

            var16 = var1;
            if (var4 != 0) {
               break label72;
            }

            var10000 = var1.length;
         }

         if (var10000 != 64) {
            throw new IOException("Feature manifest envelope size");
         }

         var16 = (byte[])var0.clone();
      }

      byte[] var5 = var16;

      try {
         Signature var6 = Signature.getInstance("Ed25519");
         var6.initVerify(var2);
         var6.update("Larp feature manifest v1\n".getBytes(StandardCharsets.US_ASCII));
         var6.update(var5);
         if (!var6.verify(var1)) {
            throw new IOException("Feature manifest signature rejected");
         }
      } catch (GeneralSecurityException var12) {
         throw new IOException("Feature manifest signature could not be verified", var12);
      }

      JsonObject var13 = StrictJson.object(var5, 524288);
      StrictJson.fields(var13, "schema", "release", "measuredBuild", "artifactSha256", "target", "bootstrapAbi", "groups");
      StrictJson.number(var13, "schema", 1L, 1L);
      p_.h var7 = H(var13);
      if (!var3.equals(var7)) {
         throw new IOException("Feature manifest does not match the installed release");
      }

      LinkedHashMap var8 = new LinkedHashMap();

      for (JsonElement var10 : d(var13, "groups", 64)) {
         JsonElement var17 = var10;
         if (var4 == 0) {
            if (!var10.isJsonObject()) {
               throw new IOException("Expected feature group descriptor");
            }

            var17 = var10;
         }

         p_.n var11 = l(var17.getAsJsonObject());
         if (var8.putIfAbsent(var11.id(), var11) != null) {
            throw new IOException("Duplicate feature group");
         }

         if (var4 != 0) {
            break;
         }
      }

      return new p_(var7, var8);
   }

   private static p_.h H(JsonObject var0) throws IOException {
      JsonObject var1 = StrictJson.child(var0, "target");
      StrictJson.fields(var1, "edition", "minecraft", "loader", "channel", "flavor");
      return new p_.h(
         W(var0, "release", 32),
         W(var0, "measuredBuild", 128),
         W(var0, "artifactSha256", 64),
         new p_.z(
            StrictJson.identifier(var1, "edition"),
            StrictJson.identifier(var1, "minecraft"),
            StrictJson.identifier(var1, "loader"),
            StrictJson.identifier(var1, "channel"),
            StrictJson.identifier(var1, "flavor")
         ),
         (int)StrictJson.number(var0, "bootstrapAbi", 1L, 2147483647L)
      );
   }

   private static p_.n l(JsonObject var0) throws IOException {
      int var10000 = fw.x;
      StrictJson.fields(var0, "id", "factoryClass", "namespace", "sealedBytes", "items");
      String var2 = StrictJson.identifier(var0, "id");
      int var1 = var10000;
      String var3 = StrictJson.string(var0, "namespace", 128);
      String var4 = StrictJson.string(var0, "factoryClass", 255);
      var10000 = (com.larpclient.DecompiledValues.integer(var3.startsWith("com.larpclient.loader.features.")));
      if (var1 == 0) {
         if (var10000 == 0) {
            throw new IOException("Invalid feature implementation namespace");
         }

         var10000 = (com.larpclient.DecompiledValues.integer(S.matcher(var3).matches()));
      }

      if (var1 == 0) {
         if (var10000 == 0) {
            throw new IOException("Invalid feature implementation namespace");
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var4.startsWith(var3 + ".")));
      }

      if (var1 == 0) {
         if (var10000 == 0) {
            throw new IOException("Invalid feature implementation namespace");
         }

         var10000 = (int)StrictJson.number(var0, "sealedBytes", 1L, 16777216L);
      }

      int var5 = var10000;
      ArrayList var6 = new ArrayList();
      HashSet var7 = new HashSet();
      HashSet var8 = new HashSet();
      long var9 = 0L;
      Iterator var11 = d(var0, "items", 512).iterator();

      while (true) {
         if (var11.hasNext()) {
            JsonElement var12 = (JsonElement)var11.next();
            if (var1 != 0) {
               break;
            }

            JsonElement var15 = var12;
            if (var1 == 0) {
               if (!var12.isJsonObject()) {
                  throw new IOException("Expected feature item descriptor");
               }

               var15 = var12;
            }

            p_.e var13 = X(var15.getAsJsonObject(), var3, var7, var8);
            var9 += var13.sealedBytes();
            var6.add(var13);
            if (var1 == 0) {
               continue;
            }
         }

         long var17;
         var10000 = (var17 = var9 - var5) == 0L ? 0 : (var17 < 0L ? -1 : 1);
         if (var1 == 0) {
            if (com.larpclient.DecompiledValues.bool(var10000)) {
               break;
            }

            var10000 = (com.larpclient.DecompiledValues.integer(var7.contains(var4)));
         }

         if (com.larpclient.DecompiledValues.bool(var10000)) {
            return new p_.n(var2, var4, List.copyOf(var6));
         }
         break;
      }

      throw new IOException("Invalid feature group size or factory");
   }

   private static p_.e X(JsonObject var0, String var1, Set<String> var2, Set<String> var3) throws IOException {
      int var4;
      String var5;
      String var6;
      int var11;
      StrictJson.fields(var0, "kind", "id", "plainBytes", "sha256");
      var11 = fw.x;
      var5 = StrictJson.string(var0, "kind", 5);
      var4 = var11;
      var6 = StrictJson.string(var0, "id", 255);
      String var8 = var5;
      byte var9 = -1;
      var11 = var8.hashCode();
      label89:
      if (var4 == 0) {
         switch (var11) {
            case 94742904:
               var11 = (com.larpclient.DecompiledValues.integer(var8.equals("class")));
               if (var4 != 0) {
                  break label89;
               }

               if (var11 == 0) {
                  break;
               }

               var9 = 0;
               if (var4 == 0) {
                  break;
               }
            case 93121264:
               var11 = (com.larpclient.DecompiledValues.integer(var8.equals("asset")));
               if (var4 != 0) {
                  break label89;
               }

               if (var11 != 0) {
                  var9 = 1;
               }
         }

         var11 = var9;
      }

      int var7;
      label93: {
         label94: {
            if (var4 == 0) {
               switch (var11) {
                  case 0:
                     var11 = (com.larpclient.DecompiledValues.integer(var6.startsWith(var1 + ".")));
                     break;
                  case 1:
                     break label94;
                  default:
                     throw new IOException("Unknown feature item kind");
               }
            }

            if (var4 == 0) {
               if (var11 == 0) {
                  throw new IOException("Invalid or duplicate feature class");
               }

               var11 = (com.larpclient.DecompiledValues.integer(S.matcher(var6).matches()));
            }

            if (var4 == 0) {
               if (var11 == 0) {
                  throw new IOException("Invalid or duplicate feature class");
               }

               var11 = (com.larpclient.DecompiledValues.integer(var2.add(var6)));
            }

            if (var4 == 0) {
               if (var11 == 0) {
                  throw new IOException("Invalid or duplicate feature class");
               }

               var11 = 1048576;
            }

            var7 = var11;
            if (var4 == 0) {
               break label93;
            }
         }

         var11 = (com.larpclient.DecompiledValues.integer(d.matcher(var6).matches()));
         if (var4 == 0) {
            if (var11 == 0) {
               throw new IOException("Invalid or duplicate feature asset");
            }

            var11 = (com.larpclient.DecompiledValues.integer(var3.add(var6)));
         }

         if (var4 == 0) {
            if (var11 == 0) {
               throw new IOException("Invalid or duplicate feature asset");
            }

            var11 = 8388608;
         }

         var7 = var11;
         if (var4 != 0) {
            throw new IOException("Unknown feature item kind");
         }
      }

      int var10 = (int)StrictJson.number(var0, "plainBytes", 1L, var7);
      return new p_.e(var5, var6, var10, W(var0, "sha256", 64));
   }

   private static JsonArray d(JsonObject var0, String var1, int var2) throws IOException {
      int var10000 = fw.x;
      JsonElement var4 = var0.get(var1);
      int var3 = var10000;
      JsonElement var6 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            throw new IOException("Expected list: " + var1);
         }

         var6 = var4;
      }

      if (var3 == 0) {
         if (!var6.isJsonArray()) {
            throw new IOException("Expected list: " + var1);
         }

         var6 = var4;
      }

      JsonArray var5 = var6.getAsJsonArray();
      JsonArray var7 = var5;
      if (var3 == 0) {
         if (var5.isEmpty()) {
            throw new IOException("Feature manifest list size: " + var1);
         }

         var7 = var5;
      }

      if (var3 == 0) {
         if (var7.size() > var2) {
            throw new IOException("Feature manifest list size: " + var1);
         }

         var7 = var5;
      }

      return var7;
   }

   private static String W(JsonObject var0, String var1, int var2) throws IOException {
      int var10000 = fw.x;
      String var4 = StrictJson.string(var0, var1, var2);
      int var3 = var10000;
      String var5 = var4;
      if (var3 == 0) {
         if (var4.length() != var2) {
            throw new IOException("Invalid feature " + var1);
         }

         var5 = var4;
      }

      if (var3 == 0) {
         if (!var5.matches("[0-9a-f]+")) {
            throw new IOException("Invalid feature " + var1);
         }

         var5 = var4;
      }

      return var5;
   }

   p_.n W(String var1) throws IOException {
      int var10000 = fw.x;
      p_.n var3 = this.A.get(var1);
      int var2 = var10000;
      p_.n var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            throw new IOException("Feature group absent from the signed manifest");
         }

         var4 = var3;
      }

      return var4;
   }

   byte[] T(p_.n var1, int var2, p_.e var3) {
      return String.join(
            "\n",
            "larp-feature-item-v1",
            this.E.release(),
            this.E.measuredBuild(),
            var1.id(),
            Integer.toString(var2),
            var3.kind(),
            var3.id(),
            Integer.toString(var3.plainBytes())
         )
         .getBytes(StandardCharsets.US_ASCII);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   record e(String kind, String id, int plainBytes, String sha256) {
      int sealedBytes() {
         return 12 + this.plainBytes + 16;
      }
   }

   public record h(String release, String measuredBuild, String artifactSha256, p_.z target, int bootstrapAbi) {
   }

   record n(String id, String factoryClass, List<p_.e> items) {
   }

   public record z(String edition, String minecraft, String loader, String channel, String flavor) {
   }
}
