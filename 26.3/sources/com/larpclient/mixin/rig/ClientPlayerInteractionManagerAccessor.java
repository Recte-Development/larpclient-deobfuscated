package com.larpclient.mixin.rig;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.prediction.PredictiveAction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = MultiPlayerGameMode.class, remap = false)
public interface ClientPlayerInteractionManagerAccessor {
   @Invoker("ensureHasSentCarriedItem")
   void larpRig();

   @Invoker("startPrediction")
   void larpRig(ClientLevel var1, PredictiveAction var2);
}
