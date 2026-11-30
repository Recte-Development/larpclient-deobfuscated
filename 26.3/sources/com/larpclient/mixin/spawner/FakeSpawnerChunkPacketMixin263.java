package com.larpclient.mixin.spawner;

import com.larpclient.pq;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ClientPacketListener.class, remap = false)
public abstract class FakeSpawnerChunkPacketMixin263 {
   @Shadow
   private ClientLevel level;

   @Inject(
      method = "handleLevelChunkWithLight",
      at = @At(
         value = "INVOKE",
         shift = Shift.AFTER,
         target = "Lnet/minecraft/client/multiplayer/ClientChunkCache;replaceWithPacketData(IILnet/minecraft/network/protocol/game/ClientboundLevelChunkPacketData;)Lnet/minecraft/world/level/chunk/LevelChunk;"
      )
   )
   private void fakeSpawner$chunkLoaded(ClientboundLevelChunkWithLightPacket var1, CallbackInfo var2) {
      if (this.level != null && pq.p()) {
         LevelChunk var3 = this.level.getChunk(var1.x(), var1.z());
         pq.h(var3, var3.getBlockEntities().keySet());
      }
   }
}
