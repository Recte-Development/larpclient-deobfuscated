package com.larpclient.mixin;

import com.larpclient.qe;
import com.larpclient.module.w8;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Entity.class, remap = false)
public abstract class FreecamEntityMixin {
   @Inject(method = "isInvisibleTo", at = @At("HEAD"), cancellable = true)
   private void larpFreecamBody(Player var1, CallbackInfoReturnable<Boolean> var2) {
      if (qe.q() && w8.P() && this == Minecraft.getInstance().player && var1 == this) {
         var2.setReturnValue(false);
      }
   }
}
