package com.larpclient.loader;

import io.netty.channel.ChannelFutureListener;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;

public interface fj extends AutoCloseable {
   void enable(fj.d var1);

   void disable(fj.d var1);

   void tick(fj.d var1);

   boolean intercept(fj.d var1, Connection var2, Packet<?> var3, ChannelFutureListener var4, boolean var5);

   void corrected(fj.d var1, LocalPlayer var2);

   String status();

   @Override
   void close();

   interface d {
      Minecraft client();

      int delay();

      boolean compatibility();

      boolean resendMatches(LocalPlayer var1, ClientLevel var2, ClientPacketListener var3);

      boolean resendPending();

      void requestResend(LocalPlayer var1, ClientLevel var2, ClientPacketListener var3);

      void clearResendFor(LocalPlayer var1);
   }
}
