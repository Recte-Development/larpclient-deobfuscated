package com.larpclient.mixin;

import com.larpclient.pe;
import com.larpclient.module.d1;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.network.protocol.game.ClientboundLightUpdatePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ClientPacketListener.class, remap = false)
public abstract class FindingLightMixin {
   @Shadow
   private ClientLevel level;

   @Inject(method = "handleLevelChunkWithLight", at = @At("TAIL"))
   private void captureChunkLight(ClientboundLevelChunkWithLightPacket var1, CallbackInfo var2) {
      pe.y(this.level, var1.x(), var1.z(), var1.lightData());
      d1.M(this.level, var1.x(), var1.z(), var1.lightData());
   }

   @Inject(method = "handleLightUpdatePacket", at = @At("TAIL"))
   private void captureLightUpdate(ClientboundLightUpdatePacket var1, CallbackInfo var2) {
      pe.y(this.level, var1.x(), var1.z(), var1.lightData());
      d1.M(this.level, var1.x(), var1.z(), var1.lightData());
   }
}
