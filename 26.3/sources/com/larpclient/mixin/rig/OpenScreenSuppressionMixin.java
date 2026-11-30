package com.larpclient.mixin.rig;

import com.larpclient.k2;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockChangedAckPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ClientPacketListener.class, remap = false)
public abstract class OpenScreenSuppressionMixin {
   @Inject(method = "handleOpenScreen", at = @At("TAIL"))
   private void larpRig$trackVisibleFoScreen(ClientboundOpenScreenPacket var1, CallbackInfo var2) {
      k2.X();
   }

   @Inject(method = "handleBlockChangedAck", at = @At("TAIL"))
   private void larpRig$higherLowerOpenAcknowledged(ClientboundBlockChangedAckPacket var1, CallbackInfo var2) {
      k2.O(var1.sequence());
   }

   @Inject(
      method = "handleOpenScreen",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V",
         shift = Shift.AFTER
      ),
      cancellable = true
   )
   private void larpRig$suppressBlackjackSwapScreen(ClientboundOpenScreenPacket var1, CallbackInfo var2) {
      if (k2.R(var1)) {
         var2.cancel();
      }
   }
}
