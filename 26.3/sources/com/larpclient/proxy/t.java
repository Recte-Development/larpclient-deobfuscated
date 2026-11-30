package com.larpclient.proxy;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.larpclient.gw;
import com.larpclient.module.Module;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.exceptions.MinecraftClientHttpException;
import com.mojang.authlib.services.response.ErrorResponse;
import com.mojang.util.UndashedUuid;
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpClientCodec;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.ssl.SslHandler;
import io.netty.resolver.NoopAddressResolverGroup;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.SNIHostName;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;
import net.minecraft.server.network.EventLoopGroupHolder;

final class t {
   static URI H;
   static final int F = 10000;
   static final int I = 15;
   static final int C = 65536;
   private static  String[] a;
   private static  String[] b;

   private t() {
   }

   static void B(i.o var0, UUID var1, String var2, String var3) throws AuthenticationException {
      int var10000 = (i.u ? 1 : 0);
      JsonObject var5 = new JsonObject();
      var5.addProperty(a(-28002, -12637), var2);
      boolean var4 = (boolean)(var10000 != 0);
      var5.addProperty(a(-28019, -5897), UndashedUuid.toString(var1));
      var5.addProperty(a(-28013, 31083), var3);

      t.k var6;
      try {
         var6 = L(var0, H, var5.toString());
      } catch (IOException var8) {
         gw.b(a(-28011, 30253), a(-28009, -2985), var0.settings().label(), var8.getClass().getSimpleName());
         throw new AuthenticationException(var8.getMessage());
      } catch (InterruptedException var9) {
         Thread.currentThread().interrupt();
         throw new AuthenticationException("Proxy " + var0.settings().label() + ": the join check was interrupted");
      }

      var10000 = var6.status();
      if (!var4) {
         if (var10000 / 100 == 2) {
            gw.C(a(-28016, 6528), a(-28020, -3521), var0.settings().label());
            return;
         }

         gw.b(a(-28016, 6528), a(-28006, 27219), var0.settings().label(), var6.status());
         var10000 = var6.status();
      }

      throw q(var10000, var6.body());
   }

   static AuthenticationException q(int var0, String var1) {
      ErrorResponse var2 = k(var1);
      return (var2 == null ? new MinecraftClientHttpException(var0) : new MinecraftClientHttpException(var0, var2)).toAuthenticationException();
   }

   static long n(i.o var0) throws IOException, InterruptedException {
      long var1 = System.nanoTime();
      CompletableFuture var3 = new CompletableFuture();
      ChannelFuture var4 = E(var0, new t.g(var0, var3)).connect(U(var0, H.getHost()));
      var4.addListener(var1x -> {
         boolean var2 = i.u;
         if (!var2 && !var1x.isSuccess()) {
            var3.completeExceptionally(var1x.cause());
         }
      });

      try {
         Z(var0, var3);
         return (System.nanoTime() - var1) / 1000000L;
      } finally {
         var4.channel().close();
      }
   }

   static t.k L(i.o var0, URI var1, String var2) throws IOException, InterruptedException {
      boolean var3 = i.u;
      int var10000 = (a(-28004, 31389).equals(var1.getScheme()) ? 1 : 0);
      if (!var3) {
         if (var10000 == 0) {
            throw new IllegalArgumentException(a(-28012, 16282));
         }

         var10000 = var1.getPort();
      }

      if (var10000 == -1) {
         byte[] var4 = var2.getBytes(StandardCharsets.UTF_8);
         DefaultFullHttpRequest var5 = new DefaultFullHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.POST, var1.getRawPath(), Unpooled.wrappedBuffer(var4));
         var5.headers()
            .set(HttpHeaderNames.HOST, var1.getHost())
            .set(HttpHeaderNames.CONTENT_TYPE, a(-28008, -9635))
            .set(HttpHeaderNames.CONTENT_LENGTH, var4.length)
            .set(HttpHeaderNames.ACCEPT, a(-28010, 23957))
            .set(HttpHeaderNames.USER_AGENT, "Java/" + System.getProperty(a(-28003, -30619)))
            .set(HttpHeaderNames.CONNECTION, HttpHeaderValues.CLOSE);
         CompletableFuture var6 = new CompletableFuture();

         ChannelFuture var7;
         try {
            var7 = E(var0, new t.p(var0, var1.getHost(), var5, var6)).connect(U(var0, var1.getHost()));
         } catch (RuntimeException var13) {
            var5.release();
            throw var13;
         }

         var7.addListener(var1x -> {
            boolean var2x = i.u;
            if (!var2x && !var1x.isSuccess()) {
               var6.completeExceptionally(var1x.cause());
            }
         });

         t.k var8;
         try {
            var8 = Z(var0, var6);
         } finally {
            var7.channel().close();
         }

         if (var3) {
            Module.Z = !Module.Z;
         }

         return var8;
      } else {
         throw new IllegalArgumentException(a(-28012, 16282));
      }
   }

   static Bootstrap E(i.o var0, ChannelHandler var1) {
      EventLoopGroupHolder var2 = EventLoopGroupHolder.remote(false);
      return (Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group(var2.eventLoopGroup())).channel(var2.channelCls()))
            .resolver(NoopAddressResolverGroup.INSTANCE)
            .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 10000))
         .handler(var1);
   }

   private static InetSocketAddress U(i.o var0, String var1) throws IOException {
      return var0.settings().type() == i.l.W ? new InetSocketAddress(InetAddress.getByName(var1), 443) : InetSocketAddress.createUnresolved(var1, 443);
   }

   private static <T> T Z(i.o var0, CompletableFuture<T> var1) throws IOException, InterruptedException {
      boolean var2 = i.u;

      try {
         return (T)var1.get(15L, TimeUnit.SECONDS);
      } catch (TimeoutException var6) {
         var1.cancel(false);
         throw new a.z("Proxy " + var0.settings().label() + ": the request did not finish in time");
      } catch (ExecutionException var7) {
         Throwable var4 = var7.getCause();
         Throwable var10000 = var4;
         if (!var2) {
            if (var4 instanceof a.z var5) {
               throw var5;
            }

            var10000 = var4;
         }

         if (var10000 instanceof SSLException) {
            throw new a.z("Proxy " + var0.settings().label() + ": the secure connection through the proxy failed", var4);
         } else {
            throw new a.z("Proxy " + var0.settings().label() + ": the request failed", var4);
         }
      }
   }

   private static ErrorResponse k(String var0) {
      try {
         JsonObject var1 = JsonParser.parseString(var0).getAsJsonObject();
         return new ErrorResponse(B(var1, a(-28001, 15331)), B(var1, a(-28005, 31656)), B(var1, a(-28015, -1072)), null);
      } catch (RuntimeException var2) {
         return null;
      }
   }

   private static String B(JsonObject var0, String var1) {
      boolean var2 = i.u;
      JsonObject var10000 = var0;
      String var10001 = var1;
      if (!var2) {
         if (!var0.has(var1)) {
            return null;
         }

         var10000 = var0;
         var10001 = var1;
      }

      if (var2) {
         return var10000.get(var10001).getAsString();
      } else {
         return var10000.get(var10001).isJsonPrimitive() ? var0.get(var1).getAsString() : null;
      }
   }

   private static SslHandler a(String var0) throws NoSuchAlgorithmException {
      SSLEngine var1 = SSLContext.getDefault().createSSLEngine(var0, 443);
      var1.setUseClientMode(true);
      SSLParameters var2 = var1.getSSLParameters();
      var2.setEndpointIdentificationAlgorithm(a(-28014, -25208));
      var2.setServerNames(List.of(new SNIHostName(var0)));
      var1.setSSLParameters(var2);
      return new SslHandler(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   static final class g extends ChannelInitializer<Channel> {
      private final i.o r;
      private final CompletableFuture<Void> v;
      private static  String[] a;
      private static  String[] b;

      g(i.o var1, CompletableFuture<Void> var2) {
         this.r = var1;
         this.v = var2;
      }

      protected void initChannel(Channel var1) {
         var1.pipeline().addLast("larp_proxy", new a(this.r)).addLast("larp_probe", new t.q(this.v));
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   static final class h extends SimpleChannelInboundHandler<FullHttpResponse> {
      private final FullHttpRequest j;
      private final CompletableFuture<t.k> P;
      private static  String a;

      h(FullHttpRequest var1, CompletableFuture<t.k> var2) {
         this.j = var1;
         this.P = var2;
      }

      public void channelActive(ChannelHandlerContext var1) {
         var1.writeAndFlush(this.j.retain());
      }

      protected void Q(ChannelHandlerContext var1, FullHttpResponse var2) {
         this.P.complete(new t.k(var2.status().code(), var2.content().toString(StandardCharsets.UTF_8)));
         var1.close();
      }

      public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
         this.P.completeExceptionally(var2);
         var1.close();
      }

      public void channelInactive(ChannelHandlerContext var1) {
         this.P.completeExceptionally(new IOException(a));
      }

      public void handlerRemoved(ChannelHandlerContext var1) {
         boolean var2 = i.u;
         t.h var10000 = this;
         if (!var2) {
            if (this.j.refCnt() <= 0) {
               return;
            }

            var10000 = this;
         }

         var10000.j.release();
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   record k(int status, String body) {
   }

   static final class p extends ChannelInitializer<Channel> {
      private final i.o k;
      private final String t;
      private final FullHttpRequest S;
      private final CompletableFuture<t.k> A;
      private static  String[] a;
      private static  String[] b;

      p(i.o var1, String var2, FullHttpRequest var3, CompletableFuture<t.k> var4) {
         this.k = var1;
         this.t = var2;
         this.S = var3;
         this.A = var4;
      }

      protected void initChannel(Channel var1) throws Exception {
         var1.pipeline()
            .addLast("larp_proxy", new a(this.k))
            .addLast("tls", t.a(this.t))
            .addLast("http", new HttpClientCodec())
            .addLast("aggregate", new HttpObjectAggregator(65536))
            .addLast("larp_response", new t.h(this.S, this.A));
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   static final class q extends ChannelInboundHandlerAdapter {
      private final CompletableFuture<Void> y;

      q(CompletableFuture<Void> var1) {
         this.y = var1;
      }

      public void channelActive(ChannelHandlerContext var1) {
         this.y.complete(null);
         var1.close();
      }
   }
}
