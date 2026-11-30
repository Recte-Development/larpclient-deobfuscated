package com.larpclient.mixin;

import net.minecraft.client.multiplayer.ClientPacketListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = ClientPacketListener.class, remap = false)
public interface FreecamConnectionAccessor {
   @Accessor("serverChunkRadius")
   int larpServerChunkRadius();
}
