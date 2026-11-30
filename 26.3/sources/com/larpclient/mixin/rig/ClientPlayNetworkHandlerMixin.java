package com.larpclient.mixin.rig;

import com.larpclient.k2;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundContainerClosePacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSetCursorItemPacket;
import net.minecraft.network.protocol.game.ClientboundSetPlayerInventoryPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ClientPacketListener.class, remap = false)
public abstract class ClientPlayNetworkHandlerMixin {
   @Inject(method = "handleLevelEvent", at = @At("TAIL"))
   private void larpRig$blackjackFoDispensed(ClientboundLevelEventPacket var1, CallbackInfo var2) {
      k2.h(var1);
   }

   @Inject(method = "handleBlockUpdate", at = @At("TAIL"))
   private void larpRig$higherLowerBlockTrigger(ClientboundBlockUpdatePacket var1, CallbackInfo var2) {
      k2.x(var1.getPos(), var1.getBlockState());
   }

   @Inject(method = "handleChunkBlocksUpdate", at = @At("TAIL"))
   private void larpRig$higherLowerChunkTriggers(ClientboundSectionBlocksUpdatePacket var1, CallbackInfo var2) {
      k2.X(var1);
   }

   @Inject(
      method = "handleContainerClose",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V",
         shift = Shift.AFTER
      )
   )
   private void larpRig$traceServerClose(ClientboundContainerClosePacket var1, CallbackInfo var2) {
      k2.Y(var1.getContainerId());
   }

   @Inject(method = "handleContainerContent", at = @At("TAIL"))
   private void larpRig$paperInventorySynchronized(ClientboundContainerSetContentPacket var1, CallbackInfo var2) {
      k2.M(var1);
   }

   @Inject(method = "handleSetCursorItem", at = @At("TAIL"))
   private void larpRig$higherLowerCursor(ClientboundSetCursorItemPacket var1, CallbackInfo var2) {
      k2.E(var1.contents());
   }

   @Inject(method = "handleSetPlayerInventory", at = @At("TAIL"))
   private void larpRig$higherLowerInventorySlot(ClientboundSetPlayerInventoryPacket var1, CallbackInfo var2) {
      k2.e(var1);
   }

   @Inject(method = "handleContainerSetSlot", at = @At("TAIL"))
   private void larpRig$previewBlackjackDealtCard(ClientboundContainerSetSlotPacket var1, CallbackInfo var2) {
      k2.u(var1);
   }

   @WrapOperation(method = "handleContainerSetSlot", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;setPopTime(I)V"), require = 0)
   private void larpRig$suppressSwapBob(ItemStack var1, int var2, Operation<Void> var3) {
      if (k2.J$Z(var1)) {
         var3.call(new Object[]{var1, var2});
      }
   }

   @Inject(method = "handleTakeItemEntity", at = @At("TAIL"))
   private void larpRig$paperPickupConfirmed(ClientboundTakeItemEntityPacket var1, CallbackInfo var2) {
      k2.o(var1);
   }

   @Inject(method = "handleSoundEvent", at = @At("HEAD"), cancellable = true)
   private void larpRig$muteServerFramePopNearArrowGame(ClientboundSoundPacket var1, CallbackInfo var2) {
      if (k2.L(var1)) {
         var2.cancel();
      }
   }
}
