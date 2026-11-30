package com.larpclient.mixin;

import com.larpclient.module.d0;
import com.larpclient.module.ds;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Entity.class, remap = false)
public class LarpMovementFreezeMixin {
   @Inject(method = "move", at = @At("HEAD"), cancellable = true)
   private void holdMovement(MoverType var1, Vec3 var2, CallbackInfo var3) {
      if (this == Minecraft.getInstance().player) {
         ds var4 = ds.e();
         d0 var5 = d0.Z();
         if (var4 != null && var4.H() || var5 != null && var5.T()) {
            ((Entity)this).setDeltaMovement(Vec3.ZERO);
            var3.cancel();
         }
      }
   }
}
