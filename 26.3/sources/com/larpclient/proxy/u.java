package com.larpclient.proxy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelInitializer;
import io.netty.util.ReferenceCountUtil;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;

public final class u implements AutoCloseable {
   public static final int d = 262;
   private static  InetSocketAddress r;
   private final i.o A;
   private final Channel F;
   private final InetSocketAddress a;
   private static  String[] b;
   private static  String[] c;

   private u(i.o var1, Channel var2, InetSocketAddress var3) {
      this.A = var1;
      this.F = var2;
      this.a = var3;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static CompletableFuture<u> b(i.o var0) {
      boolean var10000 = i.u;
      CompletableFuture var2 = new CompletableFuture();
      boolean var1 = var10000;
      i.o var7 = var0;
      label20:
      if (var1) {
         ChannelFuture var3;
         try {
            var3 = t.E(var7, new u.l(var0, var2)).connect(r);
         } catch (RuntimeException var5) {
            var2.completeExceptionally(var5);
            return var2;
         }

         var3.addListener(var1x -> {
            boolean var2x = i.u;
            if (!var2x && !var1x.isSuccess()) {
               var2.completeExceptionally(var1x.cause());
            }
         });
         var2.whenComplete((var1x, var2x) -> {
            if (var2x != null) {
               var3.channel().close();
            }
         });
         return var2;
      } else {
         if (var0.settings().type() != i.l.i) {
            var2.completeExceptionally(
               new a.z(
                  "Proxy "
                     + var0.settings().label()
                     + ": voice chat needs a SOCKS5 proxy; "
                     + var0.settings().type().f
                     + " proxies carry only the game connection"
               )
            );
            return var2;
         }

         try {
            var7 = var0;
            break label20;
         } catch (RuntimeException var6) {
            var2.completeExceptionally(var6);
            return var2;
         }
      }
   }

   public i.o r() {
      return this.A;
   }

   public InetSocketAddress a() {
      return this.a;
   }

   public boolean T() {
      return this.F.isOpen();
   }

   public void V(Runnable var1) {
      this.F.closeFuture().addListener(var1x -> var1.run());
   }

   @Override
   public void close() {
      this.F.close();
   }

   public static byte[] Z(InetSocketAddress var0, byte[] var1) throws a.z {
      ByteBuf var3;
      label37: {
         boolean var10000 = i.u;
         var3 = Unpooled.buffer(262 + var1.length);
         var3.writeBytes(new byte[]{0, 0, 0});
         boolean var2 = var10000;
         InetSocketAddress var8 = var0;
         if (!var2) {
            if (var0.isUnresolved()) {
               String var5 = var0.getHostString();
               if (!var2) {
                  if (!var5.matches("[A-Za-z0-9.-]{1,253}")) {
                     throw new a.z("Voice chat server names must be ASCII host names");
                  }

                  var3.writeByte(3).writeByte(var5.length()).writeBytes(var5.getBytes(StandardCharsets.US_ASCII));
               }

               if (!var2) {
                  break label37;
               }
            }

            var8 = var0;
         }

         label27: {
            InetAddress var7 = var8.getAddress();
            InetAddress var9 = var7;
            if (!var2) {
               if (!(var7 instanceof Inet6Address)) {
                  break label27;
               }

               var9 = var7;
            }

            Inet6Address var4 = (Inet6Address)var9;
            var3.writeByte(4).writeBytes(var4.getAddress());
            if (!var2) {
               break label37;
            }
         }

         var3.writeByte(1).writeBytes(var0.getAddress().getAddress());
      }

      var3.writeShort(var0.getPort()).writeBytes(var1);
      byte[] var6 = new byte[var3.readableBytes()];
      var3.readBytes(var6);
      return var6;
   }

   public static u.v P(byte[] var0, int var1) {
      byte[] var7 = null;
      boolean var2 = i.u;
      int var10000 = var1;
      if (!var2) {
         if (var1 < 4) {
            return null;
         }

         var10000 = var1;
      }

      label39: {
         if (!var2) {
            if (var10000 > var0.length) {
               return null;
            }

            var7 = var0;
            if (var2) {
               break label39;
            }

            var10000 = var0[2];
         }

         if (var10000 != 0) {
            return null;
         }

         var7 = var0;
      }

      ByteBuf var3 = Unpooled.wrappedBuffer(var7, 0, var1).skipBytes(3);

      try {
         InetSocketAddress var4 = com.larpclient.proxy.a.P(var3);
         byte[] var5 = new byte[var3.readableBytes()];
         var3.readBytes(var5);
         return new u.v(var4, var5);
      } catch (a.z var6) {
         return null;
      }
   }

   private static InetAddress k() {
      try {
         return InetAddress.getByAddress(new byte[4]);
      } catch (UnknownHostException var1) {
         throw new IllegalStateException(var1);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class l extends ChannelInitializer<Channel> {
      private final i.o g;
      private final CompletableFuture<u> x;
      private static  String[] a;
      private static  String[] b;

      l(i.o var1, CompletableFuture<u> var2) {
         this.g = var1;
         this.x = var2;
      }

      protected void initChannel(Channel var1) {
         AtomicReference var2 = new AtomicReference();
         var1.pipeline().addLast("larp_proxy", com.larpclient.proxy.a.u(this.g, var2::set)).addLast("larp_udp_control", new u.o(this.g, var2, this.x));
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   private static final class o extends ChannelInboundHandlerAdapter {
      private final i.o l;
      private final AtomicReference<InetSocketAddress> Z;
      private final CompletableFuture<u> e;

      o(i.o var1, AtomicReference<InetSocketAddress> var2, CompletableFuture<u> var3) {
         this.l = var1;
         this.Z = var2;
         this.e = var3;
      }

      public void channelActive(ChannelHandlerContext var1) {
         boolean var4;
         var4 = i.u;
         InetSocketAddress var3 = this.Z.get();
         boolean var2 = var4;
         var4 = var3.isUnresolved();
         label21:
         if (!var2) {
            if (!var4) {
               var4 = var3.getAddress().isAnyLocalAddress();
               if (var2) {
                  break label21;
               }

               if (var4) {
                  var3 = new InetSocketAddress(this.l.address().getAddress(), var3.getPort());
               }
            }

            var4 = this.e.complete(new u(this.l, var1.channel(), var3));
         }

         if (!var4) {
            var1.close();
         }
      }

      public void channelRead(ChannelHandlerContext var1, Object var2) {
         ReferenceCountUtil.release(var2);
      }

      public void channelInactive(ChannelHandlerContext var1) {
         this.e.completeExceptionally(new a.z("Proxy " + this.l.settings().label() + ": the proxy closed the voice relay"));
      }

      public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
         this.e.completeExceptionally(new a.z("Proxy " + this.l.settings().label() + ": the voice relay failed", var2));
         var1.close();
      }
   }

   public record v(InetSocketAddress address, byte[] data) {
      public v(InetSocketAddress address, byte[] data) {
         Objects.requireNonNull(address);
         Objects.requireNonNull(data);
         this.address = address;
         this.data = data;
      }
   }
}
