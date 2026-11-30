package com.larpclient.mixin;

import com.larpclient.module.v1;
import com.larpclient.module.vg;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Player.class, remap = false)
public class CombatAssistAttackMixin {
   @Inject(method = "attack(Lnet/minecraft/world/entity/Entity;)V", at = @At("HEAD"))
   private void larp$captureAttack(Entity var1, CallbackInfo var2) {
      vg.z((Player)this, var1);
   }

   @Inject(
      method = "attack(Lnet/minecraft/world/entity/Entity;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;onAttack()V"),
      require = 1,
      allow = 1
   )
   private void larp$observeNativeAttack(Entity var1, CallbackInfo var2) {
      vg.U((Player)this, var1);
      v1.v((Player)this, var1);
   }

   @Inject(method = "attack(Lnet/minecraft/world/entity/Entity;)V", at = @At("RETURN"))
   private void larp$finishAttack(Entity var1, CallbackInfo var2) {
      vg.o((Player)this, var1);
   }
}
