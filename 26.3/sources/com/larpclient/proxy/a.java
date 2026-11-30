package com.larpclient.proxy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.PendingWriteQueue;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.ScheduledFuture;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public final class a extends ChannelDuplexHandler {
   public static final String C = "larp_proxy";
   static final int l = 10;
   static final int X = 8192;
   private final i.o p;
   private final Consumer<InetSocketAddress> t;
   private InetSocketAddress w;
   private ChannelPromise b;
   private PendingWriteQueue N;
   private ByteBuf f = Unpooled.EMPTY_BUFFER;
   private ScheduledFuture<?> u;
   private boolean U;
   private boolean G;
   private boolean W;
   private int d;
   private static  String[] a;
   private static  String[] c;

   public a(i.o var1) {
      this(var1, null);
   }

   static a u(i.o var0, Consumer<InetSocketAddress> var1) {
      if (var0.settings().type() != i.l.i) {
         throw new IllegalArgumentException("UDP associations need SOCKS5");
      } else {
         return new a(var0, Objects.requireNonNull(var1));
      }
   }

   private a(i.o var1, Consumer<InetSocketAddress> var2) {
      this.p = var1;
      this.t = var2;
   }

   public void handlerAdded(ChannelHandlerContext var1) {
      this.N = new PendingWriteQueue(var1);
   }

   public void connect(ChannelHandlerContext var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) {
      boolean var5 = i.u;
      SocketAddress var10000 = this.w;
      if (!var5) {
         if (this.w != null) {
            var4.setFailure(new a.z("Proxy connection was already started"));
            return;
         }

         var10000 = var2;
      }

      label22: {
         if (!var5) {
            if (!(var10000 instanceof InetSocketAddress)) {
               break label22;
            }

            var10000 = var2;
         }

         InetSocketAddress var6 = (InetSocketAddress)var10000;
         if (!var5) {
            this.w = var6;
            this.b = var4;
            var4.addListener(var1x -> {
               if (var1x.isCancelled()) {
                  var1.close();
               }
            });
            ChannelPromise var7 = var1.newPromise();
            var7.addListener(var2x -> {
               boolean var3x = i.u;
               Future var10000x = var2x;
               if (!var3x) {
                  if (var2x.isSuccess()) {
                     return;
                  }

                  var10000x = var2x;
               }

               if (!var10000x.isCancelled()) {
                  this.F(var1, new a.z(this.g() + "could not reach the proxy", var2x.cause()));
               }
            });
            var1.connect(this.p.address(), var3, var7);
            return;
         }
      }

      var4.setFailure(new a.z("Proxy destinations must be network addresses"));
   }

   public void channelActive(ChannelHandlerContext var1) {
      this.u = var1.executor().schedule(() -> this.F(var1, new a.z(this.g() + "the proxy did not answer in time")), 10L, TimeUnit.SECONDS);

      try {
         this.s(var1);
      } catch (a.z var3) {
         this.F(var1, var3);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void channelRead(ChannelHandlerContext var1, Object var2) {
      boolean var3 = i.u;
      a var10000 = this;
      if (!var3) {
         if (this.U) {
            var1.fireChannelRead(var2);
            return;
         }

         var10000 = (a)var2;
      }

      if (!var3) {
         if (var10000 instanceof ByteBuf) {
            ByteBuf var4 = (ByteBuf)var2;
            if (!var3) {
               var10000 = this;
               if (!var3) {
                  if (this.G) {
                     var4.release();
                     return;
                  }

                  var10000 = this;
               }

               label65: {
                  if (!var3) {
                     if (var10000.f.isReadable()) {
                        this.f = Unpooled.wrappedBuffer(new ByteBuf[]{this.f, var4});
                        if (!var3) {
                           break label65;
                        }
                     }

                     this.f.release();
                     var10000 = this;
                  }

                  var10000.f = var4;
               }

               try {
                  var10000 = this;
                  if (!var3) {
                     if (this.f.readableBytes() > 8192) {
                        throw new a.z(this.g() + "the proxy sent an oversized reply");
                     }

                     var10000 = this;
                  }

                  while (!var10000.U) {
                     var10000 = this;
                     if (!var3) {
                        if (this.G) {
                           break;
                        }

                        var10000 = this;
                     }

                     if (!var10000.d(var1)) {
                        break;
                     }

                     var10000 = this;
                  }
               } catch (a.z var6) {
                  this.F(var1, var6);
               }

               return;
            }
         }

         var10000 = (a)var2;
      }

      ReferenceCountUtil.release(var10000);
   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      boolean var2 = i.u;
      a var10000 = this;
      if (!var2) {
         if (this.U) {
            super.channelInactive(var1);
            return;
         }

         var10000 = this;
      }

      var10000.F(var1, new a.z(this.g() + "the proxy closed the connection"));
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      boolean var3 = i.u;
      a var10000 = this;
      if (!var3) {
         if (this.U) {
            var1.fireExceptionCaught(var2);
            if (!var3) {
               return;
            }
         }

         var10000 = this;
      }

      a.z var5;
      label19: {
         var5 = var2;
         if (!var3) {
            if (!(var2 instanceof a.z)) {
               var5 = new a.z(this.g() + "the proxy connection failed", var2);
               break label19;
            }

            var5 = var2;
         }

         a.z var4 = var5;
         var5 = var4;
      }

      var10000.F(var1, var5);
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) {
      boolean var4 = i.u;
      a var10000 = this;
      if (!var4) {
         if (this.U) {
            var1.write(var2, var3);
            if (!var4) {
               return;
            }
         }

         var10000 = this;
      }

      if (!var4) {
         if (var10000.G) {
            ReferenceCountUtil.release(var2);
            var3.setFailure(new a.z(this.g() + "the proxy connection failed"));
            if (!var4) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.N.add(var2, var3);
   }

   public void flush(ChannelHandlerContext var1) {
      boolean var2 = i.u;
      a var10000 = this;
      if (!var2) {
         if (this.U) {
            var1.flush();
            if (!var2) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.W = true;
   }

   public void handlerRemoved(ChannelHandlerContext var1) {
      boolean var2 = i.u;
      a var10000 = this;
      if (!var2) {
         if (this.u != null) {
            this.u.cancel(false);
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.U) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.N.isEmpty()) {
            this.N.removeAndFailAll(new a.z(this.g() + "the proxy connection closed"));
         }

         var10000 = this;
      }

      label35:
      if (!var2) {
         if (var10000.f.refCnt() > 0) {
            var10000 = this;
            if (var2) {
               break label35;
            }

            if (this.f != Unpooled.EMPTY_BUFFER) {
               this.f.release();
            }
         }

         var10000 = this;
      }

      var10000.f = Unpooled.EMPTY_BUFFER;
   }

   private void s(ChannelHandlerContext var1) throws a.z {
      boolean var10000 = i.u;
      i var3 = this.p.settings();
      boolean var2 = var10000;
      ByteBuf var4 = var1.alloc().buffer();
      if (!var2) {
         label67: {
            switch (var3.type()) {
               case i:
                  if (var3.authenticated()) {
                     var4.writeBytes(new byte[]{5, 2, 0, 2});
                     if (!var2) {
                        break;
                     }
                  }

                  var4.writeBytes(new byte[]{5, 1, 0});
                  if (!var2) {
                     break;
                  }
               case W:
                  label57: {
                     var4.writeByte(4).writeByte(1).writeShort(this.w.getPort());
                     byte[] var5 = var3.username().getBytes(StandardCharsets.UTF_8);
                     a var11 = this;
                     if (!var2) {
                        if (this.w.isUnresolved()) {
                           byte[] var7 = I(this.w.getHostString());
                           var4.writeBytes(new byte[]{0, 0, 0, 1}).writeBytes(var5).writeByte(0).writeBytes(var7).writeByte(0);
                           if (!var2) {
                              break label57;
                           }
                        }

                        var11 = this;
                     }

                     InetAddress var10 = var11.w.getAddress();
                     if (var2) {
                        throw new a.z(this.g() + "SOCKS4 proxies cannot reach IPv6 servers");
                     }

                     if (!(var10 instanceof Inet4Address var6)) {
                        break label67;
                     }

                     var4.writeBytes(var6.getAddress()).writeBytes(var5).writeByte(0);
                     if (var2) {
                        break label67;
                     }
                  }

                  if (!var2) {
                     break;
                  }
               case d:
                  String var8 = m(this.w);
                  StringBuilder var9 = new StringBuilder("CONNECT ").append(var8).append(" HTTP/1.1\r\nHost: ").append(var8).append("\r\n");
                  if (var3.authenticated()) {
                     var9.append("Proxy-Authorization: Basic ")
                        .append(Base64.getEncoder().encodeToString((var3.username() + ":" + var3.password()).getBytes(StandardCharsets.UTF_8)))
                        .append("\r\n");
                  }

                  var4.writeBytes(var9.append("\r\n").toString().getBytes(StandardCharsets.ISO_8859_1));
            }

            var1.writeAndFlush(var4).addListener(var2x -> {
               if (!var2x.isSuccess()) {
                  this.F(var1, new a.z(this.g() + "could not talk to the proxy", var2x.cause()));
               }
            });
            return;
         }

         var4.release();
         throw new a.z(this.g() + "SOCKS4 proxies cannot reach IPv6 servers");
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private boolean d(ChannelHandlerContext var1) throws a.z {
      int var10000 = (i.u ? 1 : 0);
      i var3 = this.p.settings();
      boolean var2 = (boolean)(var10000 != 0);
      var10000 = 0;
      if (!var2) {
         switch (var3.type()) {
            case i:
               return this.L(var1, var3);
            case W:
               ByteBuf var19 = this.f;
               if (!var2) {
                  if (this.f.readableBytes() < 8) {
                     return false;
                  }

                  var19 = this.f;
               }

               short var12 = var19.readUnsignedByte();
               short var13 = this.f.readUnsignedByte();
               this.f.skipBytes(6);
               short var20 = var12;
               if (!var2) {
                  if (var12 != 0) {
                     throw new a.z(this.g() + "the proxy does not speak SOCKS4");
                  }

                  var20 = var13;
               }

               if (!var2) {
                  if (var20 != 90) {
                     throw new a.z(this.g() + (var13 != 92 && var13 != 93 ? "the proxy refused the connection" : "the proxy rejected the user ID"));
                  }

                  this.L(var1);
                  var20 = 1;
               }

               return (boolean)(var20 != 0);
            case d:
               int var4 = this.h();
               var10000 = var4;
               if (!var2) {
                  if (var4 >= 0) {
                     String var5 = this.f.readCharSequence(var4 + 4 - this.f.readerIndex(), StandardCharsets.ISO_8859_1).toString();
                     String var6 = var5.substring(0, Math.max(0, var5.indexOf("\r\n")));
                     String[] var7 = var6.split(" ", 3);
                     String[] var16 = var7;
                     if (!var2) {
                        if (var7.length < 2) {
                           throw new a.z(this.g() + "the proxy does not speak HTTP CONNECT");
                        }

                        var16 = var7;
                     }

                     byte var10001 = 0;
                     if (!var2) {
                        if (!var16[0].startsWith("HTTP/1.")) {
                           throw new a.z(this.g() + "the proxy does not speak HTTP CONNECT");
                        }

                        try {
                           var16 = var7;
                           var10001 = 1;
                        } catch (NumberFormatException var11) {
                           throw new a.z(this.g() + "the proxy sent an invalid reply");
                        }
                     }

                     int var8;
                     try {
                        var8 = Integer.parseInt(var16[var10001]);
                     } catch (NumberFormatException var10) {
                        throw new a.z(this.g() + "the proxy sent an invalid reply");
                     }

                     var10000 = var8;
                     if (!var2) {
                        if (var8 == 407) {
                           throw new a.z(this.g() + (var3.authenticated() ? "the proxy rejected the username or password" : "the proxy needs a username and password"));
                        }

                        if (var2) {
                           return (boolean)(var8 != 0);
                        }

                        var10000 = var8 / 100;
                     }

                     if (var10000 != 2) {
                        throw new a.z(this.g() + "the proxy refused the connection (HTTP " + var8 + ")");
                     }

                     this.L(var1);
                     return true;
                  }

                  var10000 = 0;
               }

               return (boolean)(var10000 != 0);
            default:
               var10000 = 0;
         }
      }

      return (boolean)(var10000 != 0);
   }

   private boolean L(ChannelHandlerContext var1, i var2) throws a.z {
      boolean var3 = i.u;
      a var10000 = this;
      if (!var3) {
         if (this.d == 0) {
            var10000 = this;
            if (!var3) {
               if (this.f.readableBytes() < 2) {
                  return false;
               }

               var10000 = this;
            }

            short var8 = var10000.f.readUnsignedByte();
            short var9 = this.f.readUnsignedByte();
            short var21 = var8;
            if (!var3) {
               if (var8 != 5) {
                  throw new a.z(this.g() + "the proxy does not speak SOCKS5");
               }

               var21 = var9;
            }

            label120:
            if (!var3) {
               if (var21 == 2) {
                  var21 = var2.authenticated();
                  if (var3) {
                     break label120;
                  }

                  if (var21 != 0) {
                     byte[] var10 = var2.username().getBytes(StandardCharsets.UTF_8);
                     byte[] var11 = var2.password().getBytes(StandardCharsets.UTF_8);
                     var1.writeAndFlush(var1.alloc().buffer().writeByte(1).writeByte(var10.length).writeBytes(var10).writeByte(var11.length).writeBytes(var11));
                     this.d = 1;
                     return true;
                  }
               }

               var21 = var9;
            }

            if (!var3) {
               if (var21 != 0) {
                  throw new a.z(this.g() + (var9 == 255 ? (var2.authenticated() ? "the proxy refused these login methods" : "the proxy needs a username and password") : "the proxy chose an unsupported login method"));
               }

               this.c(var1);
               this.d = 2;
               var21 = 1;
            }

            return (boolean)(var21 != 0);
         }

         var10000 = this;
      }

      label159: {
         int var12 = var10000.d;
         if (!var3) {
            if (var10000.d == 1) {
               label161: {
                  ByteBuf var18 = this.f;
                  if (!var3) {
                     if (this.f.readableBytes() < 2) {
                        return false;
                     }

                     var10000 = this;
                     if (var3) {
                        break label161;
                     }

                     this.f.readUnsignedByte();
                     var18 = this.f;
                  }

                  if (var18.readUnsignedByte() != 0) {
                     throw new a.z(this.g() + "the proxy rejected the username or password");
                  }

                  this.c(var1);
                  var10000 = this;
               }

               var10000.d = 2;
               return true;
            }

            var10000 = this;
            if (var3) {
               break label159;
            }

            var12 = this.f.readableBytes();
         }

         if (var12 < 5) {
            return false;
         }

         var10000 = this;
      }

      int var4 = var10000.f.readerIndex();
      short var5 = this.f.getUnsignedByte(var4 + 3);
      int var14 = var5;
      if (!var3) {
         switch (var5) {
            case 1:
               var14 = 10;
               break;
            case 2:
            default:
               var14 = -1;
               break;
            case 3:
               var14 = 7 + this.f.getUnsignedByte(var4 + 4);
               break;
            case 4:
               var14 = 22;
         }
      }

      int var6 = var14;
      var10000 = this;
      if (!var3) {
         if (this.f.getUnsignedByte(var4) != 5) {
            throw new a.z(this.g() + "the proxy does not speak SOCKS5");
         }

         var10000 = this;
      }

      short var7 = var10000.f.getUnsignedByte(var4 + 1);
      int var16 = var7;
      if (!var3) {
         if (var7 == 7 && this.t != null) {
            throw new a.z(this.g() + "the proxy does not relay UDP, which voice chat needs");
         }

         var16 = var7;
      }

      if (!var3) {
         if (var16 != 0) {
            throw new a.z(this.g() + q(var7));
         }

         var16 = var6;
      }

      label163: {
         if (!var3) {
            if (var16 < 0) {
               throw new a.z(this.g() + "the proxy sent an invalid reply");
            }

            var10000 = this;
            if (var3) {
               break label163;
            }

            var16 = this.f.readableBytes();
         }

         if (var16 < var6) {
            return false;
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.t != null) {
            this.t.accept(P(this.f.slice(var4 + 3, var6 - 3)));
         }

         this.f.skipBytes(var6);
         var10000 = this;
      }

      var10000.L(var1);
      return true;
   }

   static InetSocketAddress P(ByteBuf var0) throws a.z {
      short var10000 = i.u;
      short var2 = var0.readUnsignedByte();
      boolean var1 = (boolean)(var10000 != 0);

      try {
         var10000 = var2;
         if (!var1) {
            switch (var2) {
               case 1:
               case 4:
                  var10000 = var2;
                  break;
               case 2:
               default:
                  throw new a.z("Proxy reply has an unknown address type");
               case 3:
                  String var3 = var0.readCharSequence(var0.readUnsignedByte(), StandardCharsets.US_ASCII).toString();
                  return InetSocketAddress.createUnresolved(var3, var0.readUnsignedShort());
            }
         }

         if (!var1) {
            var10000 = (short)(var10000 == 1 ? 4 : 16);
         }

         byte[] var5 = new byte[var10000];
         var0.readBytes(var5);
         return new InetSocketAddress(InetAddress.getByAddress(var5), var0.readUnsignedShort());
      } catch (UnknownHostException | IllegalArgumentException | IndexOutOfBoundsException var4) {
         throw new a.z("Proxy reply has an invalid address", var4);
      }
   }

   private void c(ChannelHandlerContext var1) throws a.z {
      boolean var2 = i.u;
      ByteBuf var10000 = var1.alloc().buffer();
      byte[] var10001 = new byte[3];
      byte[] var10002 = var10001;
      byte var10003 = 0;
      byte var10004 = 5;
      if (!var2) {
         var10001[0] = 5;
         var10002 = var10001;
         var10003 = 1;
         var10004 = (byte)(this.t == null ? 1 : 3);
      }

      ByteBuf var3;
      label46: {
         var10002[var10003] = (byte)var10004;
         var10001[2] = 0;
         var3 = var10000.writeBytes(var10001);
         a var7 = this;
         if (!var2) {
            if (this.w.isUnresolved()) {
               byte[] var5 = I(this.w.getHostString());
               if (!var2) {
                  if (var5.length > 255) {
                     var3.release();
                     throw new a.z(this.g() + "the server name is too long for SOCKS5");
                  }

                  var3.writeByte(3).writeByte(var5.length).writeBytes(var5);
               }

               if (!var2) {
                  break label46;
               }
            }

            var7 = this;
         }

         label34: {
            InetAddress var6 = var7.w.getAddress();
            InetAddress var8 = var6;
            if (!var2) {
               if (!(var6 instanceof Inet6Address)) {
                  break label34;
               }

               var8 = var6;
            }

            Inet6Address var4 = (Inet6Address)var8;
            var3.writeByte(4).writeBytes(var4.getAddress());
            if (!var2) {
               break label46;
            }
         }

         var3.writeByte(1).writeBytes(this.w.getAddress().getAddress());
      }

      var3.writeShort(this.w.getPort());
      var1.writeAndFlush(var3);
   }

   private void L(ChannelHandlerContext var1) {
      io.netty.buffer.ByteBuf var6 = null;
      boolean var2 = i.u;
      a var10000 = this;
      if (!var2) {
         if (this.u != null) {
            this.u.cancel(false);
         }

         this.U = true;
         var10000 = this;
      }

      ByteBuf var3 = var10000.f;
      this.f = Unpooled.EMPTY_BUFFER;
      var10000 = this;
      if (!var2) {
         if (!this.b.trySuccess()) {
            var3.release();
            var1.close();
            return;
         }

         var1.fireChannelActive();
         this.N.removeAndWriteAll();
         var10000 = this;
      }

      label38: {
         label44: {
            boolean var5 = var10000.W;
            if (!var2) {
               if (var10000.W) {
                  var1.flush();
               }

               var6 = var3;
               if (var2) {
                  break label44;
               }

               var5 = var3.isReadable();
            }

            if (var5) {
               var1.fireChannelRead(var3);
               if (!var2) {
                  break label38;
               }
            }

            var6 = var3;
         }

         var6.release();
      }

      var1.pipeline().remove(this);
   }

   private void F(ChannelHandlerContext var1, Throwable var2) {
      com.larpclient.proxy.a.z var8 = null;
      boolean var3 = i.u;
      a var10000 = this;
      if (!var3) {
         if (this.U) {
            return;
         }

         var10000 = this;
      }

      label59: {
         label64: {
            if (!var3) {
               if (var10000.G) {
                  return;
               }

               var10000 = this;
               if (var3) {
                  break label64;
               }

               this.G = true;
               var10000 = this;
            }

            if (var10000.u == null) {
               break label59;
            }

            var10000 = this;
         }

         var10000.u.cancel(false);
      }

      label43: {
         Throwable var7 = var2;
         if (!var3) {
            if (!(var2 instanceof a.z)) {
               var8 = new a.z(this.g() + "the proxy connection failed", var2);
               break label43;
            }

            var7 = var2;
         }

         a.z var5 = (a.z)var7;
         var8 = var5;
      }

      a.z var4 = var8;
      var10000 = this;
      if (!var3) {
         if (this.b != null) {
            this.b.tryFailure(var4);
         }

         var10000 = this;
      }

      label36: {
         if (!var3) {
            if (var10000.N.isEmpty()) {
               break label36;
            }

            var10000 = this;
         }

         var10000.N.removeAndFailAll(var4);
      }

      var1.close();
   }

   private int h() {
      byte var10000 = (byte)(i.u ? 1 : 0);
      int var2 = this.f.readerIndex();
      int var3 = this.f.writerIndex() - 3;
      int var4 = var2;
      boolean var1 = (boolean)(var10000 != 0);

      while (true) {
         if (var4 < var3) {
            label53: {
               ByteBuf var5 = this.f;
               if (!var1) {
                  var10000 = this.f.getByte(var4);
                  if (var1) {
                     break;
                  }

                  if (var10000 != 13) {
                     break label53;
                  }

                  var5 = this.f;
               }

               int var10001 = var4;
               if (!var1) {
                  if (var5.getByte(var4 + 1) != 10) {
                     break label53;
                  }

                  var5 = this.f;
                  var10001 = var4 + 2;
               }

               var10000 = var5.getByte(var10001);
               if (!var1) {
                  if (var10000 != 13) {
                     break label53;
                  }

                  var10000 = this.f.getByte(var4 + 3);
               }

               if (var1) {
                  return var10000;
               }

               if (var10000 == 10) {
                  return var4;
               }
            }

            var4++;
            if (!var1) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   private String g() {
      return "Proxy " + this.p.settings().label() + ": ";
   }

   private static byte[] I(String var0) throws a.z {
      boolean var1 = i.u;
      String var10000 = var0;
      if (!var1) {
         if (!var0.matches("[A-Za-z0-9.-]{1,253}")) {
            throw new a.z("Proxy destinations must be ASCII host names");
         }

         var10000 = var0;
      }

      return var10000.getBytes(StandardCharsets.US_ASCII);
   }

   static String m(InetSocketAddress var0) {
      boolean var1;
      String var3;
      label22: {
         var1 = i.u;
         InetSocketAddress var10000 = var0;
         if (!var1) {
            if (var0.isUnresolved()) {
               var3 = var0.getHostString();
               break label22;
            }

            var10000 = var0;
         }

         var3 = var10000.getAddress().getHostAddress();
      }

      String var2 = var3;
      var3 = var2;
      if (!var1) {
         var3 = var2.indexOf(58) >= 0 ? "[" + var2 + "]" : var2;
      }

      return var3 + ":" + var0.getPort();
   }

   static String q(int var0) {
      boolean var1 = i.u;
      int var10000 = var0;
      if (!var1) {
         switch (var0) {
            case 1:
               return "the proxy failed";
            case 2:
               return "the proxy does not allow this connection";
            case 3:
               return "the proxy cannot reach that network";
            case 4:
               return "the proxy cannot reach that server";
            case 5:
               return "the server refused the connection through the proxy";
            case 6:
               return "the proxy connection expired";
            case 7:
               return "the proxy does not support connect requests";
            case 8:
               return "the proxy does not support this address type";
            default:
               var10000 = var0;
         }
      }

      return "the proxy refused the connection (SOCKS5 reply " + var10000 + ")";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static final class z extends IOException {
      public z(String var1) {
         super(var1);
      }

      public z(String var1, Throwable var2) {
         super(var1, var2);
      }
   }
}
