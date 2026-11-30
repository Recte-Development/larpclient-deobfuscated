package com.larpclient.mixin.spawner;

import com.larpclient.pq;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = Minecraft.class, remap = false)
public abstract class VisualHotbarKeyMixin {
   @WrapOperation(method = "handleKeybinds", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;consumeClick()Z"))
   private boolean fakeSpawner$guardReservedHand(KeyMapping var1, Operation<Boolean> var2) {
      boolean var3 = (Boolean)var2.call(new Object[]{var1});
      Minecraft var4 = Minecraft.getInstance();
      if (var3 && pq.E()) {
         boolean var5 = pq.f(var4.player.getInventory().getSelectedSlot());
         if (var1 == var4.options.keyDrop && var5) {
            return false;
         } else {
            return var1 != var4.options.keySwapOffhand || !var5 && !pq.f(40) && !pq.d() ? var3 : false;
         }
      } else {
         return var3;
      }
   }

   @WrapOperation(method = "handleKeybinds", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Inventory;setSelectedSlot(I)V"))
   private void fakeSpawner$selectVisual(Inventory var1, int var2, Operation<Void> var3) {
      if (pq.E()) {
         pq.L(var2);
      } else {
         var3.call(new Object[]{var1, var2});
      }
   }
}
