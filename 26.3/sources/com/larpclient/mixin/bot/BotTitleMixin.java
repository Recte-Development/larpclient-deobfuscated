package com.larpclient.mixin.bot;

import com.larpclient.si;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ClientPacketListener.class, remap = false)
public abstract class BotTitleMixin {
   @Inject(method = "setTitleText", at = @At("HEAD"))
   private void larp$botTitle(ClientboundSetTitleTextPacket var1, CallbackInfo var2) {
      if (var1.text() != null) {
         si.K(var1.text().getString());
      }
   }

   @Inject(method = "setSubtitleText", at = @At("HEAD"))
   private void larp$botSubtitle(ClientboundSetSubtitleTextPacket var1, CallbackInfo var2) {
      if (var1.text() != null) {
         si.K(var1.text().getString());
      }
   }
}
