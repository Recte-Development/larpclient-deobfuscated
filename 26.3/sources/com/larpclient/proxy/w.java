package com.larpclient.proxy;

import com.larpclient.gw;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.minecraft.SessionService;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.util.AttributeKey;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Objects;
import java.util.UUID;

public final class w {
   public static  AttributeKey<i.o> E;
   public static  AttributeKey<InetSocketAddress> a;
   private static volatile w.k t;
   private static  String[] b;
   private static  String[] c;

   private w() {
   }

   public static i.o K() {
      return t.active();
   }

   public static String v() {
      return t.blocked();
   }

   public static void m(i.o var0) {
      boolean var10001 = i.u;
      t = new w.k(Objects.requireNonNull(var0), null);
      boolean var1 = var10001;
      String var10000 = "Proxy";
      String var2 = "Server traffic now uses {} ({})";
      Object[] var10002 = new Object[2];
      Object[] var10003 = var10002;
      byte var10004 = 0;
      String var10005 = var0.settings().label();
      if (!var1) {
         var10002[0] = var10005;
         var10003 = var10002;
         var10004 = 1;
         var10005 = var0.settings().authenticated() ? "with login" : "no login";
      }

      var10003[var10004] = var10005;
      gw.C(var10000, var2, var10002);
   }

   public static void V() {
      w.k var10000;
      label23: {
         label22: {
            label25: {
               boolean var0 = i.u;
               var10000 = t;
               if (!var0) {
                  if (t.active() != null) {
                     break label25;
                  }

                  var10000 = t;
               }

               if (var0) {
                  break label23;
               }

               if (var10000.blocked() == null) {
                  break label22;
               }
            }

            gw.C("Proxy", "Proxy off; server traffic connects directly");
         }

         var10000 = new w.k(null, null);
      }

      t = var10000;
   }

   public static void H(String var0) {
      t = new w.k(null, Objects.requireNonNull(var0));
      gw.b("Proxy", "Server connections paused: {}", var0);
   }

   public static ChannelFuture l(Bootstrap var0, InetAddress var1, int var2) {
      w.k var4 = t;
      boolean var3 = i.u;
      if (!j(var1)) {
         w.k var6 = var4;
         if (!var3) {
            if (var4.blocked() != null) {
               throw new UncheckedIOException(new a.z(var4.blocked()));
            }

            var6 = var4;
         }

         if (var6.active() == null) {
            return var0.connect(var1, var2);
         }

         var0.handler(new w.l(var4.active(), var0.config().handler()));
         var0.attr(a, new InetSocketAddress(var1, var2));
         gw.a("Proxy", "Opening a server connection through {}", var4.active().settings().label());
         return var0.connect(var1, var2);
      } else {
         String var5;
         label37: {
            label43: {
               w.k var10000 = var4;
               if (!var3) {
                  if (var4.active() != null) {
                     break label43;
                  }

                  var10000 = var4;
               }

               var5 = var10000.blocked();
               if (var3) {
                  break label37;
               }

               if (var5 == null) {
                  return var0.connect(var1, var2);
               }
            }

            var5 = "Proxy";
         }

         gw.a(var5, "Local server address; connecting directly");
         return var0.connect(var1, var2);
      }
   }

   public static void F(SessionService var0, Channel var1, UUID var2, String var3, String var4) throws AuthenticationException {
      boolean var14 = false;
      java.lang.String var16 = null;
      boolean var5;
      i.o var10;
      label84: {
         var5 = i.u;
         var10 = var1;
         if (!var5) {
            if (var1 == null) {
               var10 = null;
               break label84;
            }

            var10 = (i.o)var1.attr(E).get();
         }

         var10 = var10;
      }

      i.o var6 = var10;
      if (!var5) {
         if (var6 == null) {
            label74: {
               label88: {
                  Channel var11 = var1;
                  if (!var5) {
                     if (var1 == null) {
                        break label88;
                     }

                     var11 = var1;
                  }

                  SocketAddress var9 = var11.remoteAddress();
                  SocketAddress var12 = var9;
                  if (!var5) {
                     if (!(var9 instanceof InetSocketAddress)) {
                        break label88;
                     }

                     var12 = var9;
                  }

                  InetSocketAddress var8 = (InetSocketAddress)var12;
                  InetSocketAddress var13 = var8;
                  if (!var5) {
                     if (var8.getAddress() == null) {
                        break label88;
                     }

                     var13 = var8;
                  }

                  var14 = j(var13.getAddress());
                  if (var5) {
                     break label74;
                  }

                  if (var14) {
                     var14 = true;
                     break label74;
                  }
               }

               var14 = false;
            }

            boolean var7 = var14;
            if (!var5) {
               label40:
               if (!var7) {
                  label49: {
                     label90: {
                        w.k var15 = t;
                        if (!var5) {
                           if (t.active() != null) {
                              break label90;
                           }

                           var15 = t;
                        }

                        var16 = var15.blocked();
                        if (var5) {
                           break label49;
                        }

                        if (var16 == null) {
                           break label40;
                        }
                     }

                     var16 = "Proxy";
                  }

                  gw.b(var16, "A direct server connection is logging in while the proxy is on; it was opened before the proxy changed");
               }

               var0.joinServer(var2, var3, var4);
            }

            return;
         }

         com.larpclient.proxy.t.B(var6, var2, var3, var4);
      }
   }

   public static boolean j(InetAddress var0) {
      boolean var1 = i.u;
      byte var10000 = (byte)(var0.isLoopbackAddress() ? 1 : 0);
      if (!var1) {
         if (var10000 == 0) {
            var10000 = (byte)(var0.isAnyLocalAddress() ? 1 : 0);
            if (var1) {
               return (boolean)(var10000 != 0);
            }

            if (var10000 == 0) {
               var10000 = (byte)(var0.isLinkLocalAddress() ? 1 : 0);
               if (var1) {
                  return (boolean)(var10000 != 0);
               }

               if (var10000 == 0) {
                  var10000 = (byte)(var0.isSiteLocalAddress() ? 1 : 0);
                  if (var1) {
                     return (boolean)(var10000 != 0);
                  }

                  if (var10000 == 0) {
                     InetAddress var2 = var0;
                     if (!var1) {
                        if (!(var0 instanceof Inet6Address)) {
                           return false;
                        }

                        var2 = var0;
                     }

                     var10000 = var2.getAddress()[0];
                     if (var1) {
                        return (boolean)(var10000 != 0);
                     }

                     if ((var10000 & 254) != 252) {
                        return false;
                     }
                  }
               }
            }
         }

         var10000 = 1;
      }

      return (boolean)(var10000 != 0);
   }

   public static long b(i.o var0) throws IOException, InterruptedException {
      return com.larpclient.proxy.t.n(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record k(i.o active, String blocked) {
   }

   static final class l extends ChannelInitializer<Channel> {
      private final i.o L;
      private final ChannelHandler z;
      private static  String a;

      l(i.o var1, ChannelHandler var2) {
         this.L = var1;
         this.z = Objects.requireNonNull(var2);
      }

      protected void initChannel(Channel var1) {
         var1.attr(w.E).set(this.L);
         var1.pipeline().addLast(new ChannelHandler[]{this.z}).addFirst(a, new a(this.L));
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
