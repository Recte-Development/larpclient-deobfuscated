package com.larpclient.mixin.spawner;

import com.larpclient.b_;
import com.larpclient.pq;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = MultiPlayerGameMode.class, remap = false)
public abstract class MultiPlayerGameModeMixin {
   @Unique
   private int v;

   @Inject(method = "handleCreativeModeItemAdd", at = @At("HEAD"), cancellable = true)
   private void fakeSpawner$noPreviewCreativeAdd(ItemStack var1, int var2, CallbackInfo var3) {
      if (b_.v(var1)) {
         var3.cancel();
      }
   }

   @Inject(method = "handleCreativeModeItemDrop", at = @At("HEAD"), cancellable = true)
   private void fakeSpawner$noPreviewCreativeDrop(ItemStack var1, CallbackInfo var2) {
      if (b_.v(var1)) {
         var2.cancel();
      }
   }

   @Inject(method = "useItem", at = @At("HEAD"), cancellable = true)
   private void fakeSpawner$reservedUse(Player var1, InteractionHand var2, CallbackInfoReturnable<InteractionResult> var3) {
      if (var1 == Minecraft.getInstance().player) {
         if (pq.f(var2 == InteractionHand.MAIN_HAND ? var1.getInventory().getSelectedSlot() : 40) || pq.d()) {
            var3.setReturnValue(InteractionResult.PASS);
         }
      }
   }

   @WrapMethod(method = "handleContainerInput")
   private void fakeSpawner$realInventoryPrediction(int var1, int var2, int var3, ContainerInput var4, Player var5, Operation<Void> var6) {
      if (var1 < 0 || var5 != Minecraft.getInstance().player) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      } else if (pq.z(var1, var2, var3, var4)) {
         pq.x(() -> var6.call(new Object[]{var1, var2, var3, var4, var5}));
      }
   }

   @Inject(method = "useItemOn", at = @At("HEAD"))
   private void fakeSpawner$captureItemCount(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      this.v = var1.getItemInHand(var2).getCount();
   }

   @Inject(method = "startDestroyBlock", at = @At("HEAD"), cancellable = true)
   private void fakeElytra$fakeBreakStart(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      if (!pq.v(var1) && (!pq.J(var1) || !pq.L(var1))) {
         if (pq.p() && pq.H(var1)) {
            var3.setReturnValue(true);
         }
      } else {
         var3.setReturnValue(true);
      }
   }

   @Inject(method = "continueDestroyBlock", at = @At("HEAD"), cancellable = true)
   private void fakeElytra$fakeBreakContinue(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      boolean var4 = pq.J(var1);
      if (!pq.v(var1) && (!var4 || !pq.L(var1))) {
         if (pq.p() && pq.Z(var1, var2)) {
            if (var4 && !pq.J(var1)) {
               Minecraft.getInstance().levelExtractor.setSectionDirtyWithNeighbors(var1.getX() >> 4, var1.getY() >> 4, var1.getZ() >> 4);
            }

            var3.setReturnValue(true);
         }
      } else {
         var3.setReturnValue(true);
      }
   }

   @Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
   private void fakeElytra$fakePlace(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      if (pq.p() && var1 != null && var3 != null) {
         if (pq.d() || pq.f(var2 == InteractionHand.MAIN_HAND ? var1.getInventory().getSelectedSlot() : 40)) {
            var4.setReturnValue(InteractionResult.PASS);
            return;
         }

         BlockPos var5 = var3.getBlockPos().immutable();
         int var6 = var2 == InteractionHand.MAIN_HAND ? var1.getInventory().getSelectedSlot() : 40;
         if (pq.J(var5)) {
            if (pq.L(var5)) {
               var4.setReturnValue(InteractionResult.SUCCESS);
               return;
            }

            if (!pq.H(var5, var1.getItemInHand(var2), var6, var1.isShiftKeyDown() || Minecraft.getInstance().options.keyShift.isDown())) {
               Minecraft.getInstance().execute(() -> pq.C(var5));
            } else if (var1.isShiftKeyDown() || Minecraft.getInstance().options.keyShift.isDown()) {
               pq.t(var5.relative(var3.getDirection()));
            }

            var4.setReturnValue(InteractionResult.SUCCESS);
            return;
         }

         if (!pq.v(var1.getItemInHand(var2)) && pq.q(var1.getItemInHand(var2).getItem()) != null) {
            BlockPlaceContext var8 = new BlockPlaceContext(var1, var2, var1.getItemInHand(var2), var3);
            if (var8.canPlace()) {
               pq.F(var8.getClickedPos().immutable());
            }

            return;
         }

         if (pq.v(var1.getItemInHand(var2))) {
            BlockPlaceContext var7 = new BlockPlaceContext(var1, var2, var1.getItemInHand(var2), var3);
            if (var7.canPlace()) {
               pq.n(
                  var7.getClickedPos().immutable(), var1.getItemInHand(var2), var6, var1.isShiftKeyDown() || Minecraft.getInstance().options.keyShift.isDown()
               );
            }

            return;
         }
      }
   }

   @Inject(method = "useItemOn", at = @At("RETURN"))
   private void fakeSpawner$finishPlacement(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      if (((InteractionResult)var4.getReturnValue()).consumesAction()) {
         pq.D();
      }

      boolean var5 = pq.v(var1.getItemInHand(var2));
      if (var5
         && ((InteractionResult)var4.getReturnValue()).consumesAction()
         && this.v > 1
         && var1.getItemInHand(var2).getCount() == this.v - 1
         && pq.v(var1.getItemInHand(var2))) {
         pq.J(var2);
      }
   }

   @Inject(method = "destroyBlock", at = @At("RETURN"))
   private void fakeSpawner$returnOnBreak(BlockPos var1, CallbackInfoReturnable<Boolean> var2) {
      if (pq.p() && (Boolean)var2.getReturnValue()) {
         pq.y(var1);
      }
   }

   @WrapOperation(
      method = {"startDestroyBlock", "continueDestroyBlock"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"
      )
   )
   private BlockState fakeSpawner$nativeMiningState(ClientLevel var1, BlockPos var2, Operation<BlockState> var3) {
      return pq.P(var1, var2, (BlockState)var3.call(new Object[]{var1, var2}));
   }

   @WrapOperation(
      method = "destroyBlock",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/Level;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"
      )
   )
   private BlockState fakeSpawner$nativeDestroyState(Level var1, BlockPos var2, Operation<BlockState> var3) {
      return pq.P(var1, var2, (BlockState)var3.call(new Object[]{var1, var2}));
   }

   @Inject(method = "handleContainerInput", at = @At("HEAD"), cancellable = true)
   private void fakeElytra$fakeMenuClick(int var1, int var2, int var3, ContainerInput var4, Player var5, CallbackInfo var6) {
      if (pq.P(Minecraft.getInstance().gui.screen())) {
         var6.cancel();
      } else if (var1 < 0 && var5 != null) {
         var5.containerMenu.clicked(var2, var3, var4, var5);
         var6.cancel();
      }
   }
}
