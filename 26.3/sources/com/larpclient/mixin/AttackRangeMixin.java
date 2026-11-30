package com.larpclient.mixin;

import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.module.v6;
import com.larpclient.module.wp;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = MultiPlayerGameMode.class, remap = false)
public class AttackRangeMixin {
   @Shadow
   private void ensureHasSentCarriedItem() {
      throw new AssertionError();
   }

   @Inject(method = "attack", at = @At("HEAD"), cancellable = true)
   private void validateAttack(Player var1, Entity var2, CallbackInfo var3) {
      if (!q7.m(var2)) {
         var3.cancel();
      }
   }

   @Inject(method = {"useItemOn", "useItem", "interact"}, at = @At("HEAD"), cancellable = true)
   private void blockDetachedUse(CallbackInfoReturnable<InteractionResult> var1) {
      if (v6.Q() || !q7.y()) {
         var1.setReturnValue(InteractionResult.PASS);
      }
   }

   @Inject(method = "piercingAttack", at = @At("HEAD"), cancellable = true)
   private void validatePiercingAttack(CallbackInfo var1) {
      if (!q7.y()) {
         var1.cancel();
      }
   }

   @Inject(method = {"startDestroyBlock", "continueDestroyBlock"}, at = @At("HEAD"), cancellable = true)
   private void blockDetachedMining(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      if (qe.q()) {
         var3.setReturnValue(false);
      } else if (wp.t(var1)) {
         this.ensureHasSentCarriedItem();
      }
   }
}
