package com.larpclient.mixin;

import com.larpclient.module.v8;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ClientCommonPacketListenerImpl.class, remap = false)
public abstract class AutoTotemSwapSendMixin {
   @Inject(method = "send(Lnet/minecraft/network/protocol/Packet;)V", at = @At("HEAD"))
   private void larpAutoTotemSwapSent(Packet<?> var1, CallbackInfo var2) {
      if (var1 instanceof ServerboundPlayerActionPacket var3 && var3.getAction() == Action.SWAP_ITEM_WITH_OFFHAND && this instanceof ClientPacketListener) {
         v8.W();
      }
   }
}
