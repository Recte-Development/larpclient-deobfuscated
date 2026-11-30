package com.larpclient.mixin.rig;

import com.larpclient.k2;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = MultiPlayerGameMode.class, remap = false)
public class ClientPlayerInteractionManagerMixin {
   @WrapOperation(method = "handleContainerInput", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/AbstractContainerMenu;getStateId()I"))
   private int larpRig$higherLowerAuthoritativeClick(AbstractContainerMenu var1, Operation<Integer> var2) {
      Integer var3 = k2.m(var1);
      return var3 == null ? (Integer)var2.call(new Object[]{var1}) : var3;
   }

   @Inject(method = "handleContainerInput", at = @At("HEAD"), cancellable = true)
   private void larpRig$trackContainerInteraction(int var1, int var2, int var3, ContainerInput var4, Player var5, CallbackInfo var6) {
      if (k2.u(var1, var2, var3, var4, var5)) {
         var6.cancel();
      }
   }

   @Inject(method = "handleContainerInput", at = @At("TAIL"))
   private void larpRig$visualCardTransfer(int var1, int var2, int var3, ContainerInput var4, Player var5, CallbackInfo var6) {
      k2.s();
   }

   @ModifyVariable(method = "interact", at = @At("HEAD"), argsOnly = true)
   private EntityHitResult larpRig$armorHit(EntityHitResult var1) {
      return k2.k(var1);
   }

   @Inject(method = "interact", at = @At("HEAD"), cancellable = true)
   private void larpRig$denyItemFrameRightClickDuringSwap(
      Player var1, Entity var2, EntityHitResult var3, InteractionHand var4, CallbackInfoReturnable<InteractionResult> var5
   ) {
      InteractionResult var6 = k2.C(var1, var2, var4);
      if (var6 != null) {
         var5.setReturnValue(var6);
      }
   }

   @Inject(method = "interact", at = @At("RETURN"))
   private void larpRig$releaseHandOnFramePlacement(
      Player var1, Entity var2, EntityHitResult var3, InteractionHand var4, CallbackInfoReturnable<InteractionResult> var5
   ) {
      k2.i(var2, var4, (InteractionResult)var5.getReturnValue());
   }

   @Inject(method = "attack", at = @At("HEAD"), cancellable = true)
   private void larpRig$denyItemFrameAttackDuringSwap(Player var1, Entity var2, CallbackInfo var3) {
      if (k2.B(var1, var2)) {
         var3.cancel();
      }
   }

   @Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
   private void larpRig$arrowLeverTrigger(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      InteractionResult var5 = k2.B(var1, var2, var3);
      if (var5 != null) {
         var4.setReturnValue(var5);
      }
   }

   @Inject(method = "useItem", at = @At("HEAD"), cancellable = true)
   private void larpRig$silentFishingCast(Player var1, InteractionHand var2, CallbackInfoReturnable<InteractionResult> var3) {
      InteractionResult var4 = k2.W(var1, var2);
      if (var4 != null) {
         var3.setReturnValue(var4);
      }
   }
}
