package com.larpclient.mixin;

import com.larpclient.r2;
import com.larpclient.module.wg;
import com.larpclient.module.xa;
import com.larpclient.module.xl;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = MultiPlayerGameMode.class, remap = false)
public class AttackVisualMixin {
   @Inject(method = "attack", at = @At("HEAD"))
   private void larpHitSound(Player var1, Entity var2, CallbackInfo var3) {
      xa var4 = xa.N();
      if (var4 != null && var1 == Minecraft.getInstance().player) {
         var4.s(var2);
      }

      xl var5 = xl.H();
      if (var5 != null && var1 == Minecraft.getInstance().player) {
         var5.A(var2);
      }

      wg var6 = wg.v();
      if (var6 != null && var1 == Minecraft.getInstance().player) {
         var6.i(var2);
      }
   }

   @Inject(method = "attack", at = @At("TAIL"))
   private void larpAttack(Player var1, Entity var2, CallbackInfo var3) {
      if (var2 instanceof LivingEntity var4) {
         r2.s(var4);
      }
   }
}
