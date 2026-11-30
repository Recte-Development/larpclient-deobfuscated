package com.larpclient.mixin.spawner;

import com.larpclient.pq;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.MouseHandler;
import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = MouseHandler.class, remap = false)
public abstract class VisualHotbarScrollMixin {
   @WrapOperation(method = "onScroll", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Inventory;setSelectedSlot(I)V"))
   private void fakeSpawner$selectVisual(Inventory var1, int var2, Operation<Void> var3) {
      if (pq.E()) {
         pq.L(var2);
      } else {
         var3.call(new Object[]{var1, var2});
      }
   }

   @WrapOperation(method = "onScroll", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Inventory;getSelectedSlot()I"))
   private int fakeSpawner$scrollOrigin(Inventory var1, Operation<Integer> var2) {
      return pq.k((Integer)var2.call(new Object[]{var1}));
   }
}
