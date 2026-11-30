package com.larpclient.proxy;

import de.maxhenkel.voicechat.api.ClientVoicechatSocket;
import de.maxhenkel.voicechat.api.RawUdpPacket;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;

final class s implements ClientVoicechatSocket {
   static final int k = 4096;
   private final i.o U;
   private final InetAddress B;
   private final InetSocketAddress r;
   private final Consumer<Throwable> R;
   private final Consumer<u> z;
   private volatile DatagramSocket e;
   private volatile CompletableFuture<u> n;
   private volatile InetSocketAddress j;
   private volatile boolean O;
   private static  String[] a;
   private static  String[] b;

   s(i.o var1, InetAddress var2, InetSocketAddress var3, Consumer<Throwable> var4, Consumer<u> var5) {
      this.U = Objects.requireNonNull(var1);
      this.B = Objects.requireNonNull(var2);
      this.r = Objects.requireNonNull(var3);
      this.R = Objects.requireNonNull(var4);
      this.z = Objects.requireNonNull(var5);
   }

   public void open() throws Exception {
      this.e = new DatagramSocket();
      CompletableFuture var1 = u.b(this.U);
      this.n = var1;
      var1.whenComplete((var1x, var2) -> {
         boolean var3 = i.u;
         u var10000 = var1x;
         if (!var3) {
            if (var1x == null) {
               return;
            }

            var10000 = var1x;
         }

         if (!var3) {
            var10000.V(() -> {
               boolean var1xx = i.u;
               s var10000x = this;
               if (!var1xx) {
                  if (!this.O) {
                     this.R.accept(new a.z("Proxy " + this.U.settings().label() + ": the proxy ended the voice relay"));
                  }

                  var10000x = this;
               }

               var10000x.n();
            });
            if (!this.O) {
               return;
            }

            var10000 = var1x;
         }

         var10000.close();
      });
   }

   public RawUdpPacket read() throws Exception {
      InetSocketAddress var2 = this.C();
      byte[] var3 = new byte[4358];
      DatagramPacket var4 = new DatagramPacket(var3, var3.length);
      boolean var10000 = i.u;
      this.e.receive(var4);
      boolean var1 = var10000;
      if (!var2.equals(var4.getSocketAddress())) {
         throw new ProtocolException("Voice packet did not come from the proxy relay");
      }

      u.v var5 = u.P(var3, var4.getLength());
      u.v var6 = var5;
      if (!var1) {
         if (var5 == null) {
            throw new ProtocolException("The proxy relay sent an invalid or fragmented voice packet");
         }

         var6 = var5;
      }

      if (var6.data().length > 4096) {
         throw new ProtocolException("Voice packet is too large");
      } else {
         return new s.t(var5.data(), System.currentTimeMillis(), this.p(var5.address()));
      }
   }

   public void send(byte[] var1, SocketAddress var2) throws Exception {
      InetSocketAddress var4 = this.j;
      DatagramSocket var5 = this.e;
      boolean var3 = i.u;
      if (var4 != null && var5 != null) {
         SocketAddress var8;
         label36: {
            boolean var10000 = this.O;
            if (!var3) {
               if (this.O) {
                  return;
               }

               var8 = var2;
               if (var3) {
                  break label36;
               }

               var10000 = var2 instanceof InetSocketAddress;
            }

            if (!var10000) {
               throw new ProtocolException("Voice chat sent to a non-network address");
            }

            var8 = var2;
         }

         InetSocketAddress var6 = (InetSocketAddress)var8;
         if (!var3) {
            byte[] var7 = u.Z(this.Q(var6), var1);
            var5.send(new DatagramPacket(var7, var7.length, var4));
         } else {
            throw new ProtocolException("Voice chat sent to a non-network address");
         }
      }
   }

   public void close() {
      this.O = true;
      boolean var10000 = i.u;
      this.n();
      boolean var1 = var10000;
      CompletableFuture var2 = this.n;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var2.completeExceptionally(new SocketException("Voice chat closed its socket"));
      }

      var2.thenAccept(u::close);
   }

   public boolean isClosed() {
      DatagramSocket var2 = this.e;
      boolean var1 = i.u;
      DatagramSocket var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return true;
         }

         var10000 = var2;
      }

      boolean var3 = var10000.isClosed();
      return var1 ? var3 : var3;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private InetSocketAddress C() throws Exception {
      InetSocketAddress var2 = this.j;
      boolean var1 = i.u;
      Object var10000 = var2;
      label35:
      if (var1) {
         u var3;
         try {
            var3 = (u)var10000;
         } catch (ExecutionException var5) {
            throw this.v(var5.getCause());
         } catch (TimeoutException var6) {
            throw this.v(new a.z("Proxy " + this.U.settings().label() + ": the proxy did not open a voice relay in time"));
         }

         if (this.O) {
            throw new SocketException("Voice chat closed its socket");
         }

         InetSocketAddress var4 = var3.a();
         if (!var1) {
            if (var4.isUnresolved()) {
               var4 = new InetSocketAddress(InetAddress.getByName(var4.getHostString()), var4.getPort());
            }

            this.j = var4;
            this.z.accept(var3);
         }

         return var4;
      } else {
         if (var2 != null) {
            return var2;
         }

         try {
            var10000 = this.n.get(15L, TimeUnit.SECONDS);
            break label35;
         } catch (ExecutionException var7) {
            throw this.v(var7.getCause());
         } catch (TimeoutException var8) {
            throw this.v(new a.z("Proxy " + this.U.settings().label() + ": the proxy did not open a voice relay in time"));
         }
      }
   }

   private Exception v(Throwable var1) {
      boolean var2 = i.u;
      s var10000 = this;
      if (!var2) {
         this.n();
         if (this.O) {
            return new SocketException("Voice chat closed its socket");
         }

         var10000 = this;
      }

      var10000.R.accept(var1);
      Throwable var4 = var1;
      if (!var2) {
         if (!(var1 instanceof Exception)) {
            return new a.z("Proxy " + this.U.settings().label() + ": the voice relay failed", var1);
         }

         var4 = var1;
      }

      return (Exception)var4;
   }

   private void n() {
      DatagramSocket var2 = this.e;
      boolean var1 = i.u;
      DatagramSocket var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      var10000.close();
   }

   InetSocketAddress Q(InetSocketAddress var1) {
      boolean var2 = i.u;
      InetSocketAddress var10000 = var1;
      if (!var2) {
         label31:
         if (!var1.isUnresolved()) {
            s var3 = this;
            if (!var2) {
               if (!this.B.equals(var1.getAddress())) {
                  break label31;
               }

               var3 = this;
            }

            if (!var2) {
               if (!var3.r.isUnresolved()) {
                  return new InetSocketAddress(this.r.getAddress(), var1.getPort());
               }

               var3 = this;
            }

            return InetSocketAddress.createUnresolved(var3.r.getHostString(), var1.getPort());
         }

         var10000 = var1;
      }

      return var10000;
   }

   InetSocketAddress p(InetSocketAddress var1) {
      boolean var4;
      label52: {
         boolean var2 = i.u;
         InetSocketAddress var10000 = this.r;
         if (!var2) {
            if (this.r.isUnresolved()) {
               var4 = var1.isUnresolved();
               if (!var2) {
                  if (var4) {
                     var4 = var1.getHostString().equalsIgnoreCase(this.r.getHostString());
                     if (var2) {
                        break label52;
                     }

                     if (var4) {
                        var4 = true;
                        break label52;
                     }
                  }

                  var4 = false;
               }
               break label52;
            }

            var10000 = var1;
         }

         label53: {
            if (!var2) {
               if (var10000.isUnresolved()) {
                  break label53;
               }

               var10000 = this.r;
            }

            var4 = var10000.getAddress().equals(var1.getAddress());
            if (var2) {
               break label52;
            }

            if (var4) {
               var4 = true;
               break label52;
            }
         }

         var4 = false;
      }

      boolean var3 = var4;
      return var3 ? new InetSocketAddress(this.B, var1.getPort()) : var1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record t(byte[] data, long timestamp, SocketAddress address) implements RawUdpPacket {
      public byte[] getData() {
         return this.data;
      }

      public long getTimestamp() {
         return this.timestamp;
      }

      public SocketAddress getSocketAddress() {
         return this.address;
      }
   }
}
