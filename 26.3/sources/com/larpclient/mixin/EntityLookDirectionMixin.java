package com.larpclient.mixin;

import com.larpclient.qe;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Entity.class, remap = false)
public class EntityLookDirectionMixin {
   @Inject(method = "turn", at = @At("HEAD"), cancellable = true)
   private void larp$onChangeLookDirection(double var1, double var3, CallbackInfo var5) {
      Entity var6 = (Entity)this;
      Minecraft var7 = Minecraft.getInstance();
      if (qe.E() != qe.i.K && var6 == var7.player) {
         qe.S(var1, var3);
         var5.cancel();
      }
   }
}
