package com.larpclient.mixin.rig;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = ClientLevel.class, remap = false)
public interface ClientWorldAccessor {
   @Accessor("blockStatePredictionHandler")
   BlockStatePredictionHandler LarpRig();
}
