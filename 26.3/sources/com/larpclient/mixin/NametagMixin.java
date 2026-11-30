package com.larpclient.mixin;

import com.larpclient.h2;
import com.larpclient.rm;
import com.larpclient.module.xe;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = EntityRenderer.class, remap = false)
public class NametagMixin {
   @Inject(
      method = "extractRenderState(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;F)V",
      at = @At("TAIL")
   )
   private void larpLabel(Entity var1, EntityRenderState var2, float var3, CallbackInfo var4) {
      if (var1 instanceof Player && var2.nameTag != null) {
         var2.nameTag = h2.k(var1.getUUID(), ((Player)var1).getGameProfile().name(), var2.nameTag);
      }

      xe var5 = rm.O(xe.class);
      if (var5 != null && var5.isEnabled() && var5.h(var1)) {
         var2.nameTag = null;
         var2.scoreText = null;
      }
   }
}
