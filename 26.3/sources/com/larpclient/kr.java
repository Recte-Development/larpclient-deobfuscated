package com.larpclient;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodySubscriber;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Flow.Subscription;

public final class kr {
   private static  HttpClient l;
   private static  String[] a;
   private static  String[] b;

   public static byte[] I(String var0, int var1) throws Exception {
      return P(var0, var1, "application/json");
   }

   public static byte[] P(String var0, int var1, String var2) throws Exception {
      boolean var10000 = h2.B;
      URI var4 = URI.create(var0);
      boolean var3 = var10000;
      URI var7 = var4;
      if (!var3) {
         if (!var4.getScheme().equals("https")) {
            throw new IllegalArgumentException("HTTPS required");
         }

         var7 = var4;
      }

      HttpRequest var5 = HttpRequest.newBuilder(var7).timeout(Duration.ofSeconds(8L)).header("Accept", var2).GET().build();
      HttpResponse var6 = l.send(var5, var1x -> new kr.u(var1));
      Object var8 = var6;
      if (!var3) {
         if (var6.statusCode() != 200) {
            if (var3) {
               return (byte[])var6;
            }

            if (var6.statusCode() != 204) {
               throw new IOException("HTTP " + var6.statusCode());
            }
         }

         var8 = var6.body();
      }

      return (byte[])var8;
   }

   public static JsonObject Q(String var0, int var1) throws Exception {
      return JsonParser.parseString(new String(I(var0, var1), StandardCharsets.UTF_8)).getAsJsonObject();
   }

   private kr() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class u implements BodySubscriber<byte[]> {
      private final int n;
      private final ByteArrayOutputStream P = new ByteArrayOutputStream();
      private final CompletableFuture<byte[]> e = new CompletableFuture<>();
      private Subscription z;
      private static  String a;

      u(int var1) {
         this.n = var1;
      }

      @Override
      public CompletionStage<byte[]> getBody() {
         return this.e;
      }

      @Override
      public void onSubscribe(Subscription var1) {
         this.z = var1;
         var1.request(1L);
      }

      public void n(List<ByteBuffer> var1) {
         boolean var10000 = h2.B;
         Iterator var3 = var1.iterator();
         boolean var2 = var10000;

         while (true) {
            if (var3.hasNext()) {
               ByteBuffer var4 = (ByteBuffer)var3.next();
               if (var2) {
                  break;
               }

               ByteBuffer var6 = var4;
               if (!var2) {
                  if (var4.remaining() > this.n - this.P.size()) {
                     this.z.cancel();
                     this.e.completeExceptionally(new IOException(a));
                     return;
                  }

                  var6 = var4;
               }

               byte[] var5 = new byte[var6.remaining()];
               var4.get(var5);
               this.P.writeBytes(var5);
               if (!var2) {
                  continue;
               }
            }

            this.z.request(1L);
            break;
         }
      }

      @Override
      public void onError(Throwable var1) {
         this.e.completeExceptionally(var1);
      }

      @Override
      public void onComplete() {
         this.e.complete(this.P.toByteArray());
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
