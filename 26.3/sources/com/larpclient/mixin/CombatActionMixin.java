package com.larpclient.mixin;

import com.larpclient.m_;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Player.class, remap = false)
public abstract class CombatActionMixin {
   @Inject(method = "onAttack", at = @At("RETURN"))
   private void larpObserveAction(CallbackInfo var1) {
      m_.X((Player)this);
   }
}
