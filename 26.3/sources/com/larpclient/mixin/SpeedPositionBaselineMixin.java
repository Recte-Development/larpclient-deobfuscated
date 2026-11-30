package com.larpclient.mixin;

import com.larpclient.module.de;
import com.larpclient.module.dt;
import com.larpclient.module.dy;
import com.larpclient.module.v1;
import com.larpclient.module.vg;
import com.larpclient.module.x6;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Entity.class, remap = false)
public class SpeedPositionBaselineMixin {
   @Inject(
      method = {
            "absSnapTo(DDD)V",
            "snapTo(DDDFF)V",
            "teleportSetPosition(Lnet/minecraft/world/entity/PositionMoveRotation;Lnet/minecraft/world/entity/PositionMoveRotation;Ljava/util/Set;)V"
      },
      at = @At("RETURN")
   )
   private void rebaseAfterTeleport(CallbackInfo var1) {
      if (this instanceof LocalPlayer var2) {
         de.L(var2);
         dy.S(var2);
         dt.k(var2);
         v1.J(var2);
         vg.O(var2);
         x6.z();
      }
   }
}
