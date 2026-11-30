package com.larpclient.mixin.rig;

import com.larpclient.k2;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.MouseHandler;
import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = MouseHandler.class, remap = false)
public class MouseMixin {
   @WrapOperation(method = "onScroll", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Inventory;getSelectedSlot()I"))
   private int larpRig$scrollFromDisplaySlot(Inventory var1, Operation<Integer> var2) {
      Integer var3 = k2.K();
      return var3 == null ? (Integer)var2.call(new Object[]{var1}) : var3;
   }
}
