package com.larpclient.mixin;

import com.larpclient.module.xg;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Entity.class, remap = false)
public class RemovalsEntityMixin {
   @Inject(method = "isCurrentlyGlowing", at = @At("RETURN"), cancellable = true)
   private void glowing(CallbackInfoReturnable<Boolean> var1) {
      if (((Entity)this).level().isClientSide() && xg.q("glowing")) {
         var1.setReturnValue(false);
      }
   }
}
