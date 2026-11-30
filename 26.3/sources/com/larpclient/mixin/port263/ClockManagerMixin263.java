package com.larpclient.mixin.port263;

import com.larpclient.ps;
import net.minecraft.client.ClientClockManager;
import net.minecraft.client.ClientClockManager.ClientClockInstance;
import net.minecraft.core.Holder;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ClientClockManager.class, remap = false)
public class ClockManagerMixin263 {
   @Inject(method = "getInstance", at = @At("RETURN"))
   private void larp$markOverworld(Holder<WorldClock> var1, CallbackInfoReturnable<ClientClockInstance> var2) {
      if (var1.is(WorldClocks.OVERWORLD)) {
         ((ps)var2.getReturnValue()).larp$markOverworld();
      }
   }
}
