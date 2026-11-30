package com.larpclient.proxy;

import com.larpclient.gw;
import com.larpclient.mixin.ProxyConnectionAccessor;
import de.maxhenkel.voicechat.api.ClientVoicechatSocket;
import de.maxhenkel.voicechat.api.RawUdpPacket;
import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.events.ClientVoicechatInitializationEvent;
import de.maxhenkel.voicechat.api.events.EventRegistration;
import io.netty.channel.Channel;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;

public final class VoiceChatPlugin implements VoicechatPlugin {
   private static  Set<Channel> k;
   private static  String[] a;
   private static  String[] b;

   public String getPluginId() {
      return "larp-client";
   }

   public void registerEvents(EventRegistration var1) {
      var1.registerEvent(ClientVoicechatInitializationEvent.class, VoiceChatPlugin::F);
   }

   private static void F(ClientVoicechatInitializationEvent var0) {
      com.larpclient.proxy.i.o var11 = null;
      boolean var10000 = i.u;
      ClientPacketListener var2 = Minecraft.getInstance().getConnection();
      boolean var1 = var10000;
      ClientPacketListener var9 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var9 = var2;
      }

      Channel var3;
      label56: {
         var3 = ((ProxyConnectionAccessor)var9.getConnection()).larpProxyChannel();
         Object var10 = var3;
         if (!var1) {
            if (var3 == null) {
               var11 = null;
               break label56;
            }

            var10 = var3.attr(w.E).get();
         }

         var11 = (i.o)var10;
      }

      i.o var4 = var11;
      Object var12 = var4;
      if (!var1) {
         if (var4 == null) {
            gw.a("Proxy", "Voice chat connects directly; this server connection does not use the proxy");
            return;
         }

         var12 = var3.attr(w.a).get();
      }

      InetSocketAddress var5 = (InetSocketAddress)var12;
      if (!var1) {
         if (var5 != null) {
            SocketAddress var7 = var3.remoteAddress();
            if (var1) {
               return;
            }

            if (var7 instanceof InetSocketAddress var6) {
               if (var1) {
                  return;
               }

               if (var6.getAddress() != null) {
                  ClientVoicechatSocket var8 = var0.getSocketImplementation();
                  if (!var1) {
                     if (var8 != null) {
                        gw.C("Proxy", "Voice chat socket {} replaced so voice stays inside the proxy", var8.getClass().getName());
                     }

                     var0.setSocketImplementation(
                        new com.larpclient.proxy.s(
                           var4,
                           var6.getAddress(),
                           var5,
                           var2x -> O(var3, var4, var2x),
                           var1x -> gw.C("Proxy", "Voice chat relays through {} (UDP relay port {})", var4.settings().label(), var1x.a().getPort())
                        )
                     );
                     gw.C("Proxy", "Voice chat opening a UDP relay through {}", var4.settings().label());
                  }

                  return;
               }
            }
         }

         gw.b("Proxy", "Voice chat stays off: the proxied server connection has no recorded destination");
         var0.setSocketImplementation(new VoiceChatPlugin.s());
      }
   }

   private static void O(Channel var0, i.o var1, Throwable var2) {
      boolean var3;
      String var10;
      label51: {
         label50: {
            label54: {
               var3 = i.u;
               Throwable var10000 = var2;
               if (!var3) {
                  if (!(var2 instanceof a.z)) {
                     break label54;
                  }

                  var10000 = var2;
               }

               a.z var5 = (a.z)var10000;
               var10 = var5.getMessage();
               if (var3) {
                  break label50;
               }

               if (var10 != null) {
                  var10 = var5.getMessage();
                  break label51;
               }
            }

            var10 = var1.settings().label();
         }

         var10 = "Proxy " + var10 + ": the voice relay failed";
      }

      String var4 = var10;
      if (!var3) {
         if (!k.add(var0)) {
            gw.a("Proxy", "Voice relay retry failed: {}", var4);
            return;
         }

         gw.b("Proxy", "Voice chat stays off instead of connecting directly: {}", var4);
      }

      String var8 = "Proxy " + var1.settings().label() + ": ";
      var10 = var4;
      if (!var3) {
         var10 = var4.startsWith(var8) ? var4.substring(var8.length()) : var4;
      }

      label35: {
         String var6 = var10;
         var10 = var6;
         if (!var3) {
            if (var6.isEmpty()) {
               var10 = var6;
               break label35;
            }

            var10 = var6;
         }

         var10 = Character.toUpperCase(var10.charAt(0)) + var6.substring(1);
      }

      String var7 = var10;
      Minecraft.getInstance().execute(() -> com.larpclient.t.i().p("Voice chat off", var7, com.larpclient.t.c.m, 8000L));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class s implements ClientVoicechatSocket {
      private static  String[] a;
      private static  String[] b;

      public void open() throws Exception {
         throw new a.z("Voice chat cannot find the server behind the proxy");
      }

      public RawUdpPacket read() throws Exception {
         throw new SocketException("Voice chat is off");
      }

      public void send(byte[] var1, SocketAddress var2) {
      }

      public void close() {
      }

      public boolean isClosed() {
         return true;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
