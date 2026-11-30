package com.larpclient.auth;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.UnknownHostException;
import java.net.http.HttpClient;
import java.net.http.HttpConnectTimeoutException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodySubscriber;
import java.nio.ByteBuffer;
import java.nio.channels.UnresolvedAddressException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.Flow.Subscription;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipException;
import javax.net.ssl.SSLException;

public final class h {
   static Duration E;
   private static  HttpClient f;
   static Duration I;
   static Duration A;
   private static  String[] a;
   private static  String[] b;

   private h() {
   }

   public static JsonObject L(String var0, String var1, String var2, String var3) {
      boolean var4 = l.v;
      JsonObject var5 = new JsonObject();
      if (!var4) {
         if (!var1.isEmpty()) {
            var5.addProperty(var0, var1);
         }

         var5.addProperty("hwid", var2);
         var5.addProperty("mcUsername", var3);
      }

      return var5;
   }

   public static h.u J(URI var0, JsonObject var1, boolean var2) throws IOException {
      return E(var0, var1, var2, x(var1) ? A : I);
   }

   static boolean x(JsonObject var0) {
      boolean var1 = l.v;
      Object var10000 = var0;
      if (!var1) {
         if (!var0.has("protectionVersion")) {
            return false;
         }

         var10000 = var0.get("protectionVersion");
      }

      int var2 = var10000.getAsInt();
      int var3 = var2;
      if (!var1) {
         if (var2 != 3) {
            if (var1) {
               return com.larpclient.DecompiledValues.bool(var2);
            }

            if (var2 != 4) {
               return false;
            }
         }

         var3 = 1;
      }

      return com.larpclient.DecompiledValues.bool(var3);
   }

   static h.u E(URI var0, JsonObject var1, boolean var2, Duration var3) throws IOException {
      Throwable var23 = null;
      boolean var4 = l.v;
      Duration var10000 = var3;
      if (!var4) {
         if (var3.isNegative()) {
            throw new IllegalArgumentException("Positive auth deadline required");
         }

         var10000 = var3;
      }

      if (!var10000.isZero()) {
         long var5 = System.nanoTime();
         HttpRequest var7 = HttpRequest.newBuilder(var0)
            .timeout(var3)
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .header("Accept-Encoding", "gzip")
            .POST(BodyPublishers.ofString(var1.toString(), StandardCharsets.UTF_8))
            .build();
         h.m var8 = new h.m(x(var1) ? 50331648 : 65536);
         CompletableFuture var9 = f.sendAsync(var7, var1x -> {
            var8.x = var1x.headers().firstValue("Content-Encoding").orElse("");
            var8.B = true;
            return var8;
         });

         try {
            long var10 = var3.toNanos() - (System.nanoTime() - var5);
            if (var10 <= 0L) {
               throw new TimeoutException();
            }

            HttpResponse var19 = (HttpResponse)var9.get(var10, TimeUnit.NANOSECONDS);
            return D(var19.statusCode(), (String)var19.body(), var2);
         } catch (TimeoutException var14) {
            String var17 = Y(var3, var8);
            var8.H(new SocketTimeoutException(var17));
            var9.cancel(true);
            throw new SocketTimeoutException(var17);
         } catch (InterruptedException var15) {
            var8.H(new InterruptedIOException("Authentication exchange interrupted"));
            var9.cancel(true);
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("Authentication exchange interrupted");
         } catch (ExecutionException var16) {
            Throwable var11 = var16.getCause();
            Throwable var22 = var11;
            if (!var4) {
               if (var11 instanceof HttpConnectTimeoutException) {
                  throw new HttpConnectTimeoutException("No connection to the auth server within " + E.toSeconds() + " s");
               }

               var22 = var11;
            }

            if (!var4) {
               if (var22 instanceof HttpTimeoutException) {
                  throw new SocketTimeoutException(Y(var3, var8));
               }

               var22 = var11;
            }

            Throwable var12 = var22;

            while (true) {
               if (var12 != null) {
                  var23 = var12;
                  if (var4) {
                     break;
                  }

                  if (!var4) {
                     if (var12 instanceof UnknownHostException var21) {
                        throw var21;
                     }

                     var23 = var12;
                  }

                  if (!var4) {
                     if (var23 instanceof UnresolvedAddressException) {
                        UnknownHostException var20 = new UnknownHostException(var0.getHost());
                        var20.initCause(var11);
                        throw var20;
                     }

                     var23 = var12;
                  }

                  if (!var4) {
                     if (var23 instanceof SSLException) {
                        SSLException var13 = (SSLException)var12;
                        throw var13;
                     }

                     var23 = var12.getCause();
                  }

                  var12 = var23;
                  if (!var4) {
                     continue;
                  }
               }

               var23 = var11;
               break;
            }

            if (!var4) {
               if (!(var23 instanceof IOException)) {
                  throw new IOException("Authentication transport failed", var11);
               }

               var23 = var11;
            }

            IOException var18 = (IOException)var23;
            throw var18;
         }
      } else {
         throw new IllegalArgumentException("Positive auth deadline required");
      }
   }

   private static String Y(Duration var0, h.m var1) {
      boolean var2 = l.v;
      long var10000 = var0.toSeconds();
      h.m var10001 = var1;
      if (!var2) {
         if (!var1.B) {
            return "Authentication exchange deadline exceeded after " + var10000 + " s, " + "no response headers";
         }

         var10001 = var1;
      }

      return "Authentication exchange deadline exceeded after " + var10000 + " s, " + "body " + var10001.p / 1024L + " KiB received";
   }

   static String D(byte[] var0, String var1, int var2) throws IOException {
      boolean var10000 = l.v;
      String var4 = var1.trim();
      boolean var3 = var10000;
      String var12 = var4;
      if (!var3) {
         label50:
         if (!var4.isEmpty()) {
            String var13 = var4;
            String var10001 = "identity";
            if (!var3) {
               if (var4.equalsIgnoreCase(var10001)) {
                  break label50;
               }

               var13 = var4;
               var10001 = "gzip";
            }

            if (!var13.equalsIgnoreCase(var10001)) {
               throw new IOException("Unsupported authentication response encoding");
            }

            byte[] var5;
            try (GZIPInputStream var6 = new GZIPInputStream(new ByteArrayInputStream(var0))) {
               var5 = var6.readNBytes(var2 + 1);
            } catch (EOFException | ZipException var11) {
               throw new IOException("Invalid compressed authentication response", var11);
            }

            if (var5.length > var2) {
               throw new IOException("Authentication response exceeds size limit");
            }

            return new String(var5, StandardCharsets.UTF_8);
         }

         var12 = new String(var0, StandardCharsets.UTF_8);
      }

      return var12;
   }

   public static h.u D(int var0, String var1, boolean var2) {
      JsonObject var10 = null;
      JsonObject var11 = null;
      boolean var12 = false;
      boolean var3 = l.v;
      int var10000 = var0;
      if (!var3) {
         if (var0 >= 500) {
            return new h.u(false, "", "", d.u(var0), false, "", var0 >= 500 || var0 == 429);
         }

         var10000 = var0;
      }

      if (!var3) {
         if (var10000 == 429) {
            return new h.u(false, "", "", d.u(var0), false, "", var0 >= 500 || var0 == 429);
         }

         var10000 = var0;
      }

      label127: {
         if (!var3) {
            if (var10000 < 300) {
               break label127;
            }

            var10000 = var0;
         }

         if (var10000 < 400) {
            return new h.u(false, "", "", d.u(var0), false, "", var0 >= 500 || var0 == 429);
         }
      }

      try {
         JsonObject var4;
         label113: {
            label136: {
               label137: {
                  label138: {
                     var4 = JsonParser.parseString(var1).getAsJsonObject();
                     var10000 = var0;
                     if (!var3) {
                        if (var0 != 200) {
                           break label136;
                        }

                        var10 = var4;
                        if (var3) {
                           break label138;
                        }

                        var10000 = (com.larpclient.DecompiledValues.integer(var4.has("valid")));
                     }

                     if (var10000 == 0) {
                        break label136;
                     }

                     var11 = var4;
                     if (var3) {
                        break label137;
                     }

                     var10 = var4.get("valid");
                  }

                  if (!var10.isJsonPrimitive()) {
                     break label136;
                  }

                  var11 = var4;
               }

               String var10001 = "valid";
               if (!var3) {
                  if (!var11.getAsJsonPrimitive(var10001).isBoolean()) {
                     break label136;
                  }

                  var11 = var4;
                  var10001 = "valid";
               }

               var12 = var11.get(var10001).getAsBoolean();
               if (var3) {
                  break label113;
               }

               if (var12) {
                  var12 = true;
                  break label113;
               }
            }

            var12 = false;
         }

         boolean var5 = var12;
         if (!var5) {
            String var8 = C(var4, "error");
            return new h.u(false, "", "", var8.isBlank() ? d.u(var0) : var8, var4.has("expired") && var4.get("expired").getAsBoolean());
         }

         String var6 = C(var4, "token");
         boolean var13 = var2;
         if (!var3) {
            if (!var2) {
               return new h.u(true, C(var4, "user"), var6, "", false, C(var4, "grant"), false, C(var4, "bodies"));
            }

            var13 = var6.matches("[a-f0-9]{64}");
         }

         return !var13
            ? new h.u(false, "", "", "Invalid activation response; missing install token", false)
            : new h.u(true, C(var4, "user"), var6, "", false, C(var4, "grant"), false, C(var4, "bodies"));
      } catch (RuntimeException var7) {
         return new h.u(false, "", "", var0 == 200 ? "Invalid auth server response" : d.u(var0), false);
      }
   }

   private static String C(JsonObject var0, String var1) {
      boolean var2 = l.v;
      JsonObject var10000 = var0;
      String var10001 = var1;
      if (!var2) {
         if (!var0.has(var1)) {
            return "";
         }

         var10000 = var0;
         var10001 = var1;
      }

      if (var2) {
         return var10000.get(var10001).getAsString();
      } else {
         return !var10000.get(var10001).isJsonNull() ? var0.get(var1).getAsString() : "";
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class m implements BodySubscriber<String> {
      private final CompletableFuture<String> s = new CompletableFuture<>();
      private final ByteArrayOutputStream a = new ByteArrayOutputStream();
      private volatile Subscription h;
      private volatile boolean e;
      volatile boolean B;
      volatile long p;
      volatile String x = "";
      private final int j;
      private static  String b;

      m(int var1) {
         this.j = var1;
      }

      @Override
      public CompletionStage<String> getBody() {
         return this.s;
      }

      @Override
      public void onSubscribe(Subscription var1) {
         label16: {
            boolean var2 = l.v;
            this.h = var1;
            if (!var2) {
               if (!this.e) {
                  break label16;
               }

               var1.cancel();
            }

            if (!var2) {
               return;
            }
         }

         var1.request(1L);
      }

      private void H(IOException var1) {
         boolean var10000 = l.v;
         this.e = true;
         boolean var2 = var10000;
         Subscription var3 = this.h;
         if (!var2) {
            if (var3 != null) {
               var3.cancel();
            }

            this.s.completeExceptionally(var1);
         }
      }

      public void z(List<ByteBuffer> var1) {
         boolean var2 = l.v;
         if (!this.e) {
            Iterator var3 = var1.iterator();

            h.m var10000;
            while (true) {
               if (var3.hasNext()) {
                  ByteBuffer var4 = (ByteBuffer)var3.next();
                  var10000 = this;
                  if (var2) {
                     break;
                  }

                  int var6 = this.a.size();
                  if (!var2) {
                     if (var6 + var4.remaining() > this.j) {
                        this.H(new IOException(b));
                        return;
                     }

                     var6 = var4.remaining();
                  }

                  byte[] var5 = new byte[var6];
                  var4.get(var5);
                  this.a.writeBytes(var5);
                  this.p = this.a.size();
                  if (!var2) {
                     continue;
                  }
               }

               var10000 = this;
               break;
            }

            if (!var2) {
               if (var10000.e) {
                  return;
               }

               var10000 = this;
            }

            var10000.h.request(1L);
         }
      }

      @Override
      public void onError(Throwable var1) {
         this.s.completeExceptionally(var1);
      }

      @Override
      public void onComplete() {
         try {
            this.s.complete(h.D(this.a.toByteArray(), this.x, this.j));
         } catch (IOException var2) {
            this.s.completeExceptionally(var2);
         }
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   public record u(boolean valid, String user, String token, String error, boolean expired, String grant, boolean transientFailure, String bodies) {
      public u(boolean var1, String var2, String var3, String var4, boolean var5, String var6, boolean var7) {
         this(var1, var2, var3, var4, var5, var6, var7, "");
      }

      public u(boolean var1, String var2, String var3, String var4, boolean var5) {
         this(var1, var2, var3, var4, var5, "", false);
      }
   }
}
