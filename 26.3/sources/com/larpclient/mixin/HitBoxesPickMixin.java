package com.larpclient.mixin;

import com.larpclient.module.vn;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Entity.class, remap = false)
public class HitBoxesPickMixin {
   @Inject(method = "getPickRadius", at = @At("RETURN"), cancellable = true)
   private void larpExpandPick(CallbackInfoReturnable<Float> var1) {
      float var2 = vn.Y((Entity)this);
      if (var2 > 0.0F) {
         var1.setReturnValue(var1.getReturnValueF() + var2);
      }
   }
}
