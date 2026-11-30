package com.larpclient.loader;

import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.larp.updater.StrictJson;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.StringReader;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodySubscriber;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.time.Duration;
import java.time.InstantSource;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.Flow.Subscription;

public final class fq {
   private static final int t = 4096;
   private static final int i = 699052;
   private static final int z = 703404;
   private static final int o = 1280329522;
   private static final int N = 104;
   private static  String r;
   private static  Duration G;
   private static  HttpClient f;
   private static  SecureRandom K;
   private static final long Z = 30L;
   private final URI l;
   private final Map<String, PublicKey> X;
   private final InstantSource b;
   private static  String[] a;
   private static  String[] c;

   public fq(URI var1, Map<String, PublicKey> var2) {
      this(var1, var2, InstantSource.system());
   }

   fq(URI var1, Map<String, PublicKey> var2, InstantSource var3) {
      java.net.URI var10 = null;
      java.lang.String var11 = null;
      int var4;
      String var5;
      int var8;
      label89: {
         label92: {
            var8 = fw.x;

            var4 = var8;
            var5 = var1.getHost();
            String var7 = var5;
            if (var4 == 0) {
               if (var5 == null) {
                  break label92;
               }

               var7 = "127.0.0.1";
            }

            var8 = (List.of(var7, "localhost", "[::1]").contains(var5) ? 1 : 0);
            if (var4 != 0) {
               break label89;
            }

            if (var8 != 0) {
               var8 = 1;
               break label89;
            }
         }

         var8 = 0;
      }

      boolean var6;
      label94: {
         var6 = (boolean)(var8 != 0);
         String var9 = var5;
         if (var4 == 0) {
            if (var5 == null) {
               throw new IllegalArgumentException("Feature downloads require HTTPS");
            }

            var10 = var1;
            if (var4 != 0) {
               break label94;
            }

            var9 = var1.getUserInfo();
         }

         if (var9 != null) {
            throw new IllegalArgumentException("Feature downloads require HTTPS");
         }

         var10 = var1;
      }

      label96: {
         if (var4 == 0) {
            if (var10.getQuery() != null) {
               throw new IllegalArgumentException("Feature downloads require HTTPS");
            }

            var10 = var1;
            if (var4 != 0) {
               break label96;
            }
         }

         if (var10.getFragment() != null) {
            throw new IllegalArgumentException("Feature downloads require HTTPS");
         }

         var10 = var1;
      }

      String var10001;
      label64: {
         var11 = var10.getPath();
         if (var4 == 0) {
            if (!var11.isEmpty()) {
               var11 = var1.getPath();
               var10001 = "/";
               if (var4 != 0) {
                  break label64;
               }

               if (!var11.equals("/")) {
                  throw new IllegalArgumentException("Feature downloads require HTTPS");
               }
            }

            var11 = "https";
         }

         var10001 = var1.getScheme();
      }

      label97: {
         boolean var12 = var11.equals(var10001);
         if (var4 == 0) {
            if (var12) {
               break label97;
            }

            var12 = var6;
         }

         if (var4 == 0) {
            if (!var12) {
               throw new IllegalArgumentException("Feature downloads require HTTPS");
            }

            var12 = "http".equals(var1.getScheme());
         }

         if (!var12) {
            throw new IllegalArgumentException("Feature downloads require HTTPS");
         }
      }

      this.l = var1;
      this.X = Map.copyOf(var2);
      this.b = var3;
   }

   public u6 p(p_.h var1, PublicKey var2, ClassLoader var3, fq.r var4, String var5) throws IOException, InterruptedException {
      java.lang.String var49 = null;
      int var6 = fw.x;
      if (!var5.matches("[A-Za-z0-9][A-Za-z0-9._-]{0,127}")) {
         throw new IOException("Invalid feature group ID");
      }

      fq.o var7 = this.Y(var4, var1, "manifest", "-", "-");
      fq.s var8 = this.D(var7, 703404, "application/json");
      Map var9 = T(var8.body());
      byte[] var10 = h((String)var9.get("manifest"), 524288);
      String var11 = o(var10);

      try {
         this.e((String)var9.get("proof"), var4, var1, var7, var11, "-");
      } catch (IOException var42) {
         throw N(var42, var8.skew());
      }

      p_ var12 = p_.D(var10, h((String)var9.get("signature"), 64), var2, var1);
      var12.W(var5);
      fq.o var13 = this.Y(var4, var1, "group", var11, var5);
      fq.s var14 = this.D(var13, 16781424, "application/octet-stream");
      byte[] var15 = var14.body();

      try (DataInputStream var16 = new DataInputStream(new ByteArrayInputStream(var15))) {
         DataInputStream var10000 = var16;
         if (var6 == 0) {
            if (var16.readInt() != 1280329522) {
               throw new IOException("Invalid feature download response format");
            }

            var10000 = var16;
         }

         int var17 = var10000.readInt();
         int var46 = var17;
         if (var6 == 0) {
            if (var17 < 1) {
               throw new IOException("Invalid feature download proof size");
            }

            var46 = var17;
         }

         if (var46 <= 4096) {
            byte[] var18 = var16.readNBytes(var17);
            byte[] var19 = var16.readNBytes(104);
            int var47 = var18.length;
            if (var6 == 0) {
               if (var47 != var17) {
                  throw new IOException("Truncated feature download proof or key envelope");
               }

               var47 = var19.length;
            }

            if (var47 == 104) {
               String var20 = new String(var18, StandardCharsets.US_ASCII);

               String var21;
               try {
                  var21 = this.e(var20, var4, var1, var13, var11, null);
               } catch (IOException var41) {
                  throw N(var41, var14.skew());
               }

               byte[] var22 = String.join("\n", "larp-loader-key-wrap-v1", var4.wrappingKey(), var20).getBytes(StandardCharsets.US_ASCII);
               byte[] var23 = var4.unwrapper().s(var19, var22);

               try {
                  label263: {
                     int var48 = var23.length;
                     if (var6 == 0) {
                        if (var48 != 32) {
                           throw new IOException("Feature download proof does not match the authorized key");
                        }

                        var49 = var21;
                        if (var6 != 0) {
                           break label263;
                        }

                        var48 = (var21.equals(o(var23)) ? 1 : 0);
                     }

                     if (var48 == 0) {
                        throw new IOException("Feature download proof does not match the authorized key");
                     }

                     var49 = var5;
                  }

                  u6.l var24 = u6.u(var49)
                     ? new u6.l(
                        var20,
                        this.X.get(var20.substring(0, var20.indexOf(46))),
                        Map.of(
                           "sub",
                           var4.subject(),
                           "device",
                           var4.fingerprint(),
                           "challenge",
                           var13.challenge(),
                           "release",
                           var1.release(),
                           "artifactSha256",
                           var1.artifactSha256(),
                           "manifestSha256",
                           var11,
                           "keySha256",
                           var21
                        )
                     )
                     : null;
                  return u6.h(var12, var5, var3, var23, var16, var24);
               } finally {
                  Arrays.fill(var23, (byte)0);
               }
            } else {
               throw new IOException("Truncated feature download proof or key envelope");
            }
         } else {
            throw new IOException("Invalid feature download proof size");
         }
      } finally {
         Arrays.fill(var15, (byte)0);
      }
   }

   private static Map<String, String> T(byte[] var0) throws IOException {
      com.google.gson.stream.JsonReader var15 = null;
      int var10000 = fw.x;
      HashMap var2 = new HashMap(3);
      int var1 = var10000;

      try {
         JsonReader var3 = new JsonReader(new StringReader(new String(var0, StandardCharsets.UTF_8)));

         label122: {
            try {
               var3.setLenient(false);
               var3.beginObject();

               label130: {
                  while (true) {
                     if (var3.hasNext()) {
                        String var4 = var3.nextName();
                        String var6 = var4;
                        byte var7 = -1;
                        if (var1 != 0) {
                           break;
                        }

                        var10000 = var6.hashCode();
                        label102:
                        if (var1 == 0) {
                           switch (var10000) {
                              case 106940740:
                                 var10000 = (var6.equals("proof") ? 1 : 0);
                                 if (var1 != 0) {
                                    break label102;
                                 }

                                 if (var10000 == 0) {
                                    break;
                                 }

                                 var7 = 0;
                                 if (var1 == 0) {
                                    break;
                                 }
                              case 130625071:
                                 var10000 = (var6.equals("manifest") ? 1 : 0);
                                 if (var1 != 0) {
                                    break label102;
                                 }

                                 if (var10000 == 0) {
                                    break;
                                 }

                                 var7 = 1;
                                 if (var1 == 0) {
                                    break;
                                 }
                              case 1073584312:
                                 var10000 = (var6.equals("signature") ? 1 : 0);
                                 if (var1 != 0) {
                                    break label102;
                                 }

                                 if (var10000 != 0) {
                                    var7 = 2;
                                 }
                           }

                           var10000 = var7;
                        }

                        if (var1 == 0) {
                           switch (var10000) {
                              case 0:
                                 var10000 = 4096;
                                 break;
                              case 1:
                                 var10000 = 699052;
                                 break;
                              case 2:
                                 var10000 = 86;
                                 break;
                              default:
                                 throw new IOException("Unexpected feature manifest response field");
                           }
                        }

                        int var5 = var10000;
                        if (var2.containsKey(var4)) {
                           throw new IOException("Invalid feature manifest response field");
                        }

                        JsonReader var13 = var3;
                        if (var1 == 0) {
                           if (var3.peek() != JsonToken.STRING) {
                              throw new IOException("Invalid feature manifest response field");
                           }

                           var13 = var3;
                        }

                        String var14 = var13.nextString();
                        if (var1 == 0) {
                           var6 = var14;
                           if (var6.length() > var5) {
                              throw new IOException("Feature manifest response field exceeds its size limit");
                           }

                           var2.put(var4, var6);
                        }

                        if (var1 == 0) {
                           continue;
                        }
                     }

                     var15 = var3;
                     if (var1 != 0) {
                        break label130;
                     }

                     var3.endObject();
                     break;
                  }

                  if (var2.size() != 3) {
                     throw new IOException("Incomplete feature manifest response");
                  }

                  var15 = var3;
               }

               if (var1 != 0) {
                  break label122;
               }

               if (var15.peek() != JsonToken.END_DOCUMENT) {
                  throw new IOException("Incomplete feature manifest response");
               }
            } catch (Throwable var9) {
               try {
                  var3.close();
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }

               throw var9;
            }

            var15 = var3;
         }

         var15.close();
         return var2;
      } catch (IllegalStateException var10) {
         throw new IOException("Invalid feature manifest response", var10);
      }
   }

   private fq.o Y(fq.r var1, p_.h var2, String var3, String var4, String var5) throws IOException {
      int var6;
      String var8;
      long var9;
      JsonObject var11;
      String var14;
      label32: {
         byte[] var7 = new byte[32];
         var6 = fw.x;
         K.nextBytes(var7);
         var8 = HexFormat.of().formatHex(var7);
         var9 = this.b.instant().getEpochSecond();
         var11 = new JsonObject();
         var11.addProperty("token", var1.token());
         var11.addProperty("grant", var1.grant());
         var11.addProperty("deviceKey", var1.deviceKey());
         var11.addProperty("wrappingKey", var1.wrappingKey());
         var11.addProperty("challenge", var8);
         var11.addProperty("timestamp", var9);
         var11.addProperty("release", var2.release());
         var11.addProperty("artifactSha256", var2.artifactSha256());
         var11.addProperty("manifestSha256", var4);
         var11.addProperty("groupId", var5);
         fq.r var10000 = var1;
         if (var6 == 0) {
            if (var1.sessionProof() == null) {
               var14 = "";
               break label32;
            }

            var10000 = var1;
         }

         var14 = var10000.sessionProof().l();
      }

      String var12 = var14;
      var14 = var12;
      if (var6 == 0) {
         if (var12 == null) {
            throw new IOException("Invalid account session proof");
         }

         var14 = var12;
      }

      if (var6 == 0) {
         if (var14.length() > 2048) {
            throw new IOException("Invalid account session proof");
         }

         var11.addProperty("sessionProof", var12);
         var14 = String.join(
            "\n",
            "larp-loader-request-v1-wrap",
            var3,
            o(var1.token().getBytes(StandardCharsets.UTF_8)),
            o(var1.grant().getBytes(StandardCharsets.UTF_8)),
            var1.deviceKey(),
            var8,
            Long.toString(var9),
            var2.release(),
            var2.artifactSha256(),
            var4,
            var5,
            o(var12.getBytes(StandardCharsets.UTF_8)),
            var1.wrappingKey()
         );
      }

      String var13 = var14;
      var11.addProperty("deviceSignature", var1.signer().o(var13));
      return new fq.o(var11, var3, var8, var5);
   }

   private String e(String var1, fq.r var2, p_.h var3, fq.o var4, String var5, String var6) throws IOException {
      com.google.gson.JsonObject var22 = null;
      int var10000 = fw.x;
      String[] var8 = var1.split("\\.", -1);
      int var7 = var10000;
      Object var20 = var8;
      if (var7 == 0) {
         if (var8.length != 3) {
            throw new IOException("Invalid feature download proof");
         }

         var20 = var8;
      }

      if (var7 == 0) {
         if (!((Object[])var20)[0].matches("[A-Za-z0-9_-]{1,32}")) {
            throw new IOException("Invalid feature download proof");
         }

         var20 = this.X.get(var8[0]);
      }

      PublicKey var9 = (PublicKey)var20;
      if (var9 == null) {
         throw new IOException("Untrusted feature download issuer");
      }

      try {
         Signature var10 = Signature.getInstance("Ed25519");
         var10.initVerify(var9);
         var10.update((var8[0] + "." + var8[1]).getBytes(StandardCharsets.US_ASCII));
         if (!var10.verify(h(var8[2], 64))) {
            throw new IOException("Feature download signature rejected");
         }
      } catch (GeneralSecurityException var18) {
         throw new IOException("Feature download proof verification failed", var18);
      }

      String var17;
      JsonObject var19;
      String var10001;
      label144: {
         String var10002;
         label145: {
            var19 = StrictJson.object(h(var8[1], 4096));
            StrictJson.fields(
               var19,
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
            long var11 = this.b.instant().getEpochSecond();
            long var13 = StrictJson.number(var19, "iat", Math.max(1L, var11 - 60L), var11 + 30L);
            long var15 = StrictJson.number(var19, "exp", var11 + 1L, var13 + 60L);
            var17 = StrictJson.string(var19, "keySha256", 64);
            long var28;
            int var21 = (var28 = var15 - var13) == 0L ? 0 : (var28 < 0L ? -1 : 1);
            if (var7 == 0) {
               if (var21 <= 0) {
                  throw new IOException("Feature download proof does not match the authorized request");
               }

               var22 = var19;
               var10001 = "iss";
               var10002 = "https://larpclient.com";
               if (var7 != 0) {
                  break label145;
               }

               var21 = (Q(var19, var10001, var10002) ? 1 : 0);
            }

            if (var21 == 0) {
               throw new IOException("Feature download proof does not match the authorized request");
            }

            var22 = var19;
            var10001 = "aud";
            if (var7 != 0) {
               break label144;
            }

            var10002 = "larp-loader-v1";
         }

         if (!Q(var22, var10001, var10002)) {
            throw new IOException("Feature download proof does not match the authorized request");
         }

         var22 = var19;
         var10001 = "sub";
      }

      if (var7 == 0) {
         if (!Q(var22, var10001, var2.subject())) {
            throw new IOException("Feature download proof does not match the authorized request");
         }

         var22 = var19;
         var10001 = "device";
      }

      label147: {
         fq.o var26;
         label148: {
            String var25 = var2.fingerprint();
            if (var7 == 0) {
               if (!Q(var22, var10001, var25)) {
                  throw new IOException("Feature download proof does not match the authorized request");
               }

               var22 = var19;
               var10001 = "operation";
               var26 = var4;
               if (var7 != 0) {
                  break label148;
               }

               var25 = var4.operation();
            }

            if (!Q(var22, var10001, var25)) {
               throw new IOException("Feature download proof does not match the authorized request");
            }

            var22 = var19;
            if (var7 != 0) {
               break label147;
            }

            var10001 = "challenge";
            var26 = var4;
         }

         if (!Q(var22, var10001, var26.challenge())) {
            throw new IOException("Feature download proof does not match the authorized request");
         }

         var22 = var19;
      }

      label150: {
         var10001 = "release";
         String var27 = var3.release();
         if (var7 == 0) {
            if (!Q(var22, var10001, var27)) {
               throw new IOException("Feature download proof does not match the authorized request");
            }

            var22 = var19;
            if (var7 != 0) {
               break label150;
            }

            var10001 = "artifactSha256";
            var27 = var3.artifactSha256();
         }

         if (!Q(var22, var10001, var27)) {
            throw new IOException("Feature download proof does not match the authorized request");
         }

         var22 = var19;
      }

      if (var7 == 0) {
         if (!Q(var22, "manifestSha256", var5)) {
            throw new IOException("Feature download proof does not match the authorized request");
         }

         var22 = var19;
      }

      if (Q(var22, "groupId", var4.groupId())) {
         String var23 = var6;
         if (var7 == 0) {
            if (var6 == null) {
               if (!var17.matches("[0-9a-f]{64}")) {
                  throw new IOException("Feature download proof does not match the authorized request");
               }

               return var17;
            }

            var23 = var17;
         }

         if (var7 != 0) {
            return var23;
         } else if (!var23.equals(var6)) {
            throw new IOException("Feature download proof does not match the authorized request");
         } else {
            return var17;
         }
      } else {
         throw new IOException("Feature download proof does not match the authorized request");
      }
   }

   private fq.s D(fq.o var1, int var2, String var3) throws IOException, InterruptedException {

      int var10000 = fw.x;
      HttpRequest var5 = HttpRequest.newBuilder(this.l.resolve("/api/client/loader/v1/" + var1.operation()))
         .timeout(G)
         .header("Content-Type", "application/json")
         .header("Accept", var3)
         .POST(BodyPublishers.ofString(var1.body().toString()))
         .build();
      int var4 = var10000;
      CompletableFuture var6 = f.sendAsync(var5, var2x -> {
         boolean var5x;
         label27: {
            label30: {
               int var3x = fw.x;
               Object var10000x = var2x;
               if (var3x == 0) {
                  if (var2x.statusCode() != 200) {
                     break label30;
                  }

                  var10000x = var2x.headers().firstValue("Content-Type").map(var1xx -> var1xx.split(";", 2)[0].strip().equalsIgnoreCase(var3)).orElse(false);
               }

               var5x = (Boolean)var10000x;
               if (var3x != 0) {
                  break label27;
               }

               if (var5x) {
                  var5x = true;
                  break label27;
               }
            }

            var5x = false;
         }

         boolean var4x = var5x;
         return new fq.l(var4x ? var2 : 8192);
      });

      try {
         HttpResponse var7;
         long var14;
         label54: {
            var7 = (HttpResponse)var6.get(G.toMillis(), TimeUnit.MILLISECONDS);
            var14 = this.U(var7);
            var10000 = var7.statusCode();
            if (var4 == 0) {
               if (var10000 == 410) {
                  throw new fq.w();
               }

               var17 = var7;
               if (var4 != 0) {
                  break label54;
               }

               var10000 = var7.statusCode();
            }

            if (var10000 != 200) {
               IOException var10 = new IOException("Feature download request refused (HTTP " + var7.statusCode() + ")");
               throw var7.statusCode() == 401 ? N(var10, var14) : var10;
            }

            var17 = var7.headers().firstValue("Content-Type").map(var1x -> var1x.split(";", 2)[0].strip().equalsIgnoreCase(var3)).orElse(false);
         }

         if (!(Boolean)var17) {
            throw new IOException("Invalid feature download response media type");
         } else {
            return new fq.s((byte[])var7.body(), var14);
         }
      } catch (InterruptedException var11) {
         var6.cancel(true);
         throw var11;
      } catch (TimeoutException var12) {
         var6.cancel(true);
         throw new IOException("Feature download timed out", var12);
      } catch (ExecutionException var13) {
         Throwable var9 = var13.getCause();
         Throwable var15 = var9;
         if (var4 == 0) {
            if (!(var9 instanceof IOException)) {
               throw new IOException("Feature download request failed", var13.getCause());
            }

            var15 = var9;
         }

         IOException var8 = (IOException)var15;
         throw var8;
      }
   }

   private long U(HttpResponse<?> var1) {
      long var2 = this.b.instant().getEpochSecond();
      return var1.headers().firstValue("Date").map(var2x -> {
         try {
            return var2 - ZonedDateTime.parse(var2x, DateTimeFormatter.RFC_1123_DATE_TIME).toEpochSecond();
         } catch (DateTimeParseException var4) {
            return 0L;
         }
      }).orElse(0L);
   }

   private static IOException N(IOException var0, long var1) {
      return Math.abs(var1) > 30L ? new fq.z(var1, var0) : var0;
   }

   private static boolean Q(JsonObject var0, String var1, String var2) throws IOException {
      return StrictJson.string(var0, var1, 128).equals(var2);
   }

   private static byte[] h(String var0, int var1) throws IOException {
      int var2 = fw.x;

      try {
         byte[] var3 = Base64.getUrlDecoder().decode(var0);
         byte[] var10000 = var3;
         if (var2 == 0) {
            if (var3.length == 0) {
               throw new IOException("Invalid base64url field in the feature download response");
            }

            var10000 = var3;
         }

         int var5 = var10000.length;
         if (var2 == 0) {
            if (var5 > var1) {
               throw new IOException("Invalid base64url field in the feature download response");
            }

            var5 = (Base64.getUrlEncoder().withoutPadding().encodeToString(var3).equals(var0) ? 1 : 0);
         }

         if (var5 != 0) {
            return var3;
         } else {
            throw new IOException("Invalid base64url field in the feature download response");
         }
      } catch (IllegalArgumentException var4) {
         throw new IOException("Invalid base64url field in the feature download response", var4);
      }
   }

   private static String o(byte[] var0) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0));
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalStateException("JVM is missing SHA-256", var2);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   @FunctionalInterface
   public interface f {
      String o(String var1) throws IOException;
   }

   @FunctionalInterface
   public interface h {
      byte[] s(byte[] var1, byte[] var2) throws IOException;
   }

   @FunctionalInterface
   public interface k {
      String l() throws IOException;
   }

   private static final class l implements BodySubscriber<byte[]> {
      private final CompletableFuture<byte[]> r = new CompletableFuture<>();
      private final ByteArrayOutputStream z = new ByteArrayOutputStream();
      private final int x;
      private Subscription u;
      private static  String a;

      l(int var1) {
         this.x = var1;
      }

      @Override
      public CompletionStage<byte[]> getBody() {
         return this.r;
      }

      @Override
      public void onSubscribe(Subscription var1) {
         this.u = var1;
         var1.request(1L);
      }

      public void D(List<ByteBuffer> var1) {
         int var10000 = fw.x;
         Iterator var3 = var1.iterator();
         int var2 = var10000;

         while (true) {
            if (var3.hasNext()) {
               ByteBuffer var4 = (ByteBuffer)var3.next();
               if (var2 != 0) {
                  break;
               }

               ByteBuffer var6 = var4;
               if (var2 == 0) {
                  if (var4.remaining() > this.x - this.z.size()) {
                     this.u.cancel();
                     this.r.completeExceptionally(new IOException(a));
                     return;
                  }

                  var6 = var4;
               }

               byte[] var5 = new byte[var6.remaining()];
               var4.get(var5);
               this.z.writeBytes(var5);
               if (var2 == 0) {
                  continue;
               }
            }

            this.u.request(1L);
            break;
         }
      }

      @Override
      public void onError(Throwable var1) {
         this.r.completeExceptionally(var1);
      }

      @Override
      public void onComplete() {
         this.r.complete(this.z.toByteArray());
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   private record o(JsonObject body, String operation, String challenge, String groupId) {
      @Override
      public String toString() {
         return "Feature " + this.operation + " request";
      }
   }

   public record r(
      String token, String grant, String deviceKey, String fingerprint, String subject, fq.f signer, fq.k sessionProof, String wrappingKey, fq.h unwrapper
   ) {
      private static  String a;

      @Override
      public String toString() {
         return a;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   private record s(byte[] body, long skew) {
   }

   public static final class w extends IOException {
      private static final long serialVersionUID = 1L;
      private static  String a;

      private w() {
         super(a);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   public static final class z extends IOException {
      private static final long serialVersionUID = 1L;
      private final long S;
      private static  String[] a;
      private static  String[] b;

      private z(long var1, IOException var3) {
         super(var3.getMessage() + "; this computer's clock is " + i(var1) + (var1 > 0L ? " ahead of" : " behind") + " larpclient.com", var3);
         this.S = var1;
      }

      public long m() {
         return this.S;
      }

      public String L() {
         return i(this.S);
      }

      private static String i(long var0) {
         int var10000 = fw.x;
         long var3 = Math.abs(var0);
         int var2 = var10000;
         long var5 = var3;
         if (var2 == 0) {
            if (var3 < 120L) {
               return var3 + " seconds";
            }

            var5 = var3;
         }

         if (var2 == 0) {
            if (var5 < 7200L) {
               return (var3 + 30L) / 60L + " minutes";
            }

            var5 = (var3 + 1800L) / 3600L;
         }

         return var5 + " hours";
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
