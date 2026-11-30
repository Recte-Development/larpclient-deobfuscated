package com.larpclient.mixin;

import com.larpclient.m_;
import com.larpclient.module.v4;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = MultiPlayerGameMode.class, remap = false)
public abstract class MaceAttackMixin {
   @Inject(
      method = "attack",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V"),
      require = 1,
      allow = 1
   )
   private void larpSelectMace(Player var1, Entity var2, CallbackInfo var3) {
      v4 var4 = v4.N();
      if (var1 == Minecraft.getInstance().player && var1 instanceof LocalPlayer var5 && var4 != null && var4.isRuntimeActive() && !m_.Z(var5)) {
         var4.n(var5, var2);
      }
   }

   @Inject(method = "attack", at = @At("TAIL"), require = 1, allow = 1)
   private void larpStunSlamSmash(Player var1, Entity var2, CallbackInfo var3) {
      v4 var4 = v4.N();
      if (var1 == Minecraft.getInstance().player && var1 instanceof LocalPlayer var5 && var4 != null && var4.isRuntimeActive()) {
         var4.h(var5, var2);
      }
   }
}
