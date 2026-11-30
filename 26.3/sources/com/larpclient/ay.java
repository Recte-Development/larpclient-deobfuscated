package com.larpclient;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayOutputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpTimeoutException;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodySubscriber;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Flow.Subscription;
import java.util.concurrent.ThreadPoolExecutor.AbortPolicy;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

public final class ay {
   private static  ExecutorService S;
   private final URI G;
   private final Supplier<pg> s;
   private final Duration I;
   private final HttpClient o;
   private final AtomicInteger f = new AtomicInteger();
   private static  String[] a;
   private static  String[] b;

   public ay(URI var1, Supplier<pg> var2) {
      this(var1, var2, Duration.ofSeconds(15L));
   }

   public ay(URI var1, Supplier<pg> var2, Duration var3) {
      this.G = k(var1);
      this.s = var2;
      this.I = var3;
      this.o = HttpClient.newBuilder().executor(S).connectTimeout(Duration.ofSeconds(8L)).followRedirects(Redirect.NEVER).build();
   }

   public static URI u() {
      return URI.create("https://larpclient.com");
   }

   public static URI k(URI var0) {
      boolean var1 = List.of("localhost", "127.0.0.1", "[::1]").contains(var0.getHost());
      if (var0.getHost() != null
         && var0.getUserInfo() == null
         && var0.getQuery() == null
         && var0.getFragment() == null
         && (var0.getPath().isEmpty() || var0.getPath().equals("/"))
         && ("https".equals(var0.getScheme()) || var1 && "http".equals(var0.getScheme()))) {
         return var0;
      } else {
         throw new IllegalArgumentException("API origin requires HTTPS (HTTP is allowed only on loopback).");
      }
   }

   public CompletableFuture<JsonObject> E(String var1, String var2, JsonObject var3, boolean var4, String var5) {
      return this.F(var1, var2, var3, var4, var5, null);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public CompletableFuture<JsonObject> F(String var1, String var2, JsonObject var3, boolean var4, String var5, pg var6) {
      byte[] var20 = null;
      int var7;
      label104: {
         String var18;
         String var10001;
         label103: {
            var7 = rd.E;
            int var10000 = this.f.incrementAndGet();
            if (var7 == 0) {
               if (var10000 > 8) {
                  this.f.decrementAndGet();
                  return CompletableFuture.failedFuture(new h9(429, "RATE_LIMITED"));
               }

               try {
                  var18 = var2;
                  var10001 = "/api/";
                  if (var7 != 0) {
                     break label103;
                  }

                  var10000 = (com.larpclient.DecompiledValues.integer(var2.startsWith(var10001)));
               } catch (RuntimeException var15) {
                  this.f.decrementAndGet();
                  if (var7 != 0) {
                     return CompletableFuture.failedFuture(var15);
                  }

                  return CompletableFuture.failedFuture(var15 instanceof h9 ? var15 : h9.m());
               }
            }

            try {
               if (var10000 == 0) {
                  break label104;
               }

               var18 = var2;
               var10001 = "..";
            } catch (RuntimeException var14) {
               this.f.decrementAndGet();
               if (var7 != 0) {
                  return CompletableFuture.failedFuture(var14);
               }

               return CompletableFuture.failedFuture(var14 instanceof h9 ? var14 : h9.m());
            }
         }

         try {
            label92: {
               if (var7 == 0) {
                  if (var18.contains(var10001)) {
                     break label92;
                  }

                  var18 = var2;
                  var10001 = "#";
               }

               if (!var18.contains(var10001)) {
                  label77: {
                     JsonObject var19 = var3;
                     if (var7 == 0) {
                        if (var3 == null) {
                           var20 = new byte[0];
                           break label77;
                        }

                        var19 = var3;
                     }

                     var20 = var19.toString().getBytes(StandardCharsets.UTF_8);
                  }

                  byte[] var16 = var20;
                  int var21 = var16.length;
                  byte var23 = (byte)(com.larpclient.DecompiledValues.byteValue(var2.equals("/api/reports")));
                  if (var7 == 0) {
                     var23 = (byte)(var23 != 0 ? 32768 : 131072);
                  }

                  if (var21 > var23) {
                     throw new h9(413, "REQUEST_TOO_LARGE");
                  }

                  Builder var9 = HttpRequest.newBuilder(this.G.resolve(var2)).timeout(this.I).header("Accept", "application/json");
                  if (var4) {
                     pg var22 = var6;
                     if (var7 == 0) {
                        var22 = var6 == null ? this.s.get() : var6;
                     }

                     var22.N(var9, var1, this.G.resolve(var2), var16);
                  }

                  if (var5 != null) {
                     var9.header("If-Match", var5);
                  }

                  if (var3 != null) {
                     var9.header("Content-Type", "application/json");
                  }

                  var9.method(var1, var3 == null ? BodyPublishers.noBody() : BodyPublishers.ofByteArray(var16));
                  CompletableFuture var10 = this.o.sendAsync(var9.build(), var0 -> new ay.r(8388608));
                  CompletableFuture var11 = new CompletableFuture();
                  CompletableFuture.delayedExecutor(this.I.toMillis(), TimeUnit.MILLISECONDS).execute(() -> {
                     int var2x = rd.E;
                     CompletableFuture var10000x = var11;
                     if (var2x == 0) {
                        if (!var11.completeExceptionally(new h9(0, "TIMEOUT"))) {
                           return;
                        }

                        var10000x = var10;
                     }

                     var10000x.cancel(true);
                  });
                  var10.whenComplete((var1x, var2x) -> {
                     int var3x = rd.E;
                     if (var2x != null) {
                        var11.completeExceptionally(q(var2x));
                        if (var3x == 0) {
                           return;
                        }
                     }

                     try {
                        var11.complete(H(var1x.statusCode(), (String)var1x.body()));
                     } catch (RuntimeException var5x) {
                        var11.completeExceptionally(var5x);
                     }
                  });
                  var11.whenComplete((var3x, var4x) -> {
                     int var5x = rd.E;
                     this.f.decrementAndGet();
                     if (var5x == 0 && var11.isCancelled()) {
                        var10.cancel(true);
                     }
                  });
                  return var11;
               }
            }
         } catch (RuntimeException var13) {
            this.f.decrementAndGet();
            if (var7 != 0) {
               return CompletableFuture.failedFuture(var13);
            }

            return CompletableFuture.failedFuture(var13 instanceof h9 ? var13 : h9.m());
         }
      }

      try {
         throw h9.m();
      } catch (RuntimeException var12) {
         this.f.decrementAndGet();
         return var7 != 0 ? CompletableFuture.failedFuture(var12) : CompletableFuture.failedFuture(var12 instanceof h9 ? var12 : h9.m());
      }
   }

   public CompletableFuture<JsonObject> y(String var1, boolean var2) {
      return this.E("GET", var1, null, var2, null);
   }

   public static h9 q(Throwable var0) {
      int var1 = rd.E;

      Throwable var10000;
      while (true) {
         if (var0.getCause() != null) {
            var10000 = var0;
            if (var1 != 0 || var1 != 0) {
               break;
            }

            if (var0 instanceof CompletionException) {
               var0 = var0.getCause();
               if (var1 == 0) {
                  continue;
               }
            }
         }

         var10000 = var0;
         break;
      }

      if (var1 == 0) {
         if (!(var10000 instanceof h9)) {
            return new h9(0, var0 instanceof HttpTimeoutException ? "TIMEOUT" : "NETWORK");
         }

         var10000 = var0;
      }

      return (h9)var10000;
   }

   public static JsonObject H(int var0, String var1) {
      JsonObject var10 = null;
      JsonObject var11 = null;
      JsonObject var13 = null;

      int var2 = rd.E;

      JsonObject var3;
      try {
         var3 = JsonParser.parseString(var1).getAsJsonObject();
      } catch (RuntimeException var6) {
         int var10000 = var0;
         if (var2 == 0) {
            if (var0 < 200) {
               throw new h9(var0, "HTTP_ERROR");
            }

            var10000 = var0;
         }

         if (var10000 < 300) {
            throw h9.m();
         }

         throw new h9(var0, "HTTP_ERROR");
      }

      label138: {
         int var9 = var0;
         if (var2 == 0) {
            if (var0 < 200) {
               break label138;
            }

            var9 = var0;
         }

         String var10001;
         label119: {
            label120: {
               if (var2 == 0) {
                  if (var9 >= 300) {
                     break label138;
                  }

                  var10 = var3;
                  if (var2 != 0) {
                     break label120;
                  }

                  var9 = (com.larpclient.DecompiledValues.integer(var3.has("ok")));
               }

               if (var9 == 0) {
                  throw h9.m();
               }

               var11 = var3;
               var10001 = "ok";
               if (var2 != 0) {
                  break label119;
               }

               var10 = var3.get(var10001);
            }

            if (!var10.isJsonPrimitive()) {
               throw h9.m();
            }

            var11 = var3;
            var10001 = "ok";
         }

         label122: {
            Object var12 = var11.getAsJsonPrimitive(var10001);
            if (var2 == 0) {
               if (!var12.isBoolean()) {
                  throw h9.m();
               }

               var13 = var3;
               if (var2 != 0) {
                  break label122;
               }

               var12 = var3.get("ok");
            }

            if (!var12.getAsBoolean()) {
               throw h9.m();
            }

            var13 = var3;
         }

         if (var2 == 0) {
            if (!var13.has("data")) {
               throw h9.m();
            }

            if (var2 != 0) {
               return var3;
            }

            var13 = var3.get("data");
         }

         if (!var13.isJsonObject()) {
            throw h9.m();
         }

         return var3.getAsJsonObject("data");
      }

      String var4 = "HTTP_ERROR";

      try {
         String var5 = var3.getAsJsonObject("error").get("code").getAsString();
         String var15 = "REVISION_CONFLICT";
         if (var2 == 0) {
            if (!List.of(var15, "QUOTA_EXCEEDED", "INVALID_INPUT", "UNAUTHENTICATED", "FORBIDDEN", "RATE_LIMITED", "DISCORD_LIMIT").contains(var5)) {
               throw new h9(var0, var4);
            }

            var15 = var5;
         }

         var4 = var15;
      } catch (RuntimeException var7) {
      }

      throw new h9(var0, var4);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class r implements BodySubscriber<String> {
      private final CompletableFuture<String> V = new CompletableFuture<>();
      private final ByteArrayOutputStream L = new ByteArrayOutputStream();
      private final int R;
      private Subscription y;

      r(int var1) {
         this.R = var1;
      }

      @Override
      public CompletionStage<String> getBody() {
         return this.V;
      }

      @Override
      public void onSubscribe(Subscription var1) {
         this.y = var1;
         var1.request(1L);
      }

      public void i(List<ByteBuffer> var1) {
         int var10000 = rd.E;
         Iterator var3 = var1.iterator();
         int var2 = var10000;

         while (true) {
            if (var3.hasNext()) {
               ByteBuffer var4 = (ByteBuffer)var3.next();
               if (var2 != 0) {
                  break;
               }

               var10000 = this.L.size();
               if (var2 == 0) {
                  if (var10000 + var4.remaining() > this.R) {
                     this.y.cancel();
                     this.V.completeExceptionally(h9.m());
                     return;
                  }

                  var10000 = var4.remaining();
               }

               byte[] var5 = new byte[var10000];
               var4.get(var5);
               this.L.writeBytes(var5);
               if (var2 == 0) {
                  continue;
               }
            }

            this.y.request(1L);
            break;
         }
      }

      @Override
      public void onError(Throwable var1) {
         this.V.completeExceptionally(var1);
      }

      @Override
      public void onComplete() {
         this.V.complete(this.L.toString(StandardCharsets.UTF_8));
      }
   }
}
