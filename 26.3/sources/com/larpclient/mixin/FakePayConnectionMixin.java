package com.larpclient.mixin;

import com.larpclient.a6;
import com.larpclient.module.vl;
import com.larpclient.module.wo;
import com.larpclient.module.wz;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Connection.class, remap = false)
public class FakePayConnectionMixin {
   @Inject(method = "send(Lnet/minecraft/network/protocol/Packet;Lio/netty/channel/ChannelFutureListener;Z)V", at = @At("HEAD"), cancellable = true)
   private void blockPayment(Packet<?> var1, ChannelFutureListener var2, boolean var3, CallbackInfo var4) {
      if (!vl.t()) {
         if (wz.j(var1)) {
            var4.cancel();
         } else if (vl.o() && vl.o((Connection)this, var1, var2, var3)) {
            var4.cancel();
         } else if (wo.G() && wo.p((Connection)this, var1, var2, var3)) {
            var4.cancel();
         } else {
            a6.l(var1);
         }
      }
   }

   @Inject(method = "genericsFtw", at = @At("HEAD"))
   private static void queueOffThreadPacket(Packet<?> var0, PacketListener var1, CallbackInfo var2) {
      vl.a(var0, var1);
   }
}
