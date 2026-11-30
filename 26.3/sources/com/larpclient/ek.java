package com.larpclient;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.LivingEntity.SwingDescription;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.PiercingWeapon;
import net.minecraft.world.item.component.SwingAnimation;
import org.jspecify.annotations.Nullable;

public final class ek {
   public static void T(LivingEntity var0, InteractionHand var1) {
      var0.swing(var1, var0.getItemInHand(var1).getAttackAnimation(), false);
   }

   public static void m(LivingEntity var0, InteractionHand var1) {
      var0.swing(var1, var0.getItemInHand(var1).getInteractAnimation(), false);
   }

   public static boolean K(LivingEntity var0) {
      return var0.isSwinging();
   }

   public static @Nullable InteractionHand I(LivingEntity var0) {
      boolean var10000 = qe.L;
      SwingDescription var2 = var0.getCurrentSwing();
      boolean var1 = var10000;
      SwingDescription var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.hand();
   }

   public static int U(LivingEntity var0) {
      return Math.round(var0.getSwingAnimation(0.0F) * 1000.0F);
   }

   public static boolean R(LivingEntity var0) {
      boolean var1 = qe.L;
      LivingEntity var10000 = var0;
      if (!var1) {
         if (!var0.isSwinging()) {
            return false;
         }

         var10000 = var0;
      }

      float var3;
      int var2 = (var3 = var10000.getSwingAnimation(0.0F) - 0.0F) == 0.0F ? 0 : (var3 < 0.0F ? -1 : 1);
      return com.larpclient.DecompiledValues.bool((var1 ? (var2 != 0) : (var2 == 0)));
   }

   public static SwingAnimation r(ItemStack var0) {
      return var0.getAttackAnimation();
   }

   public static void O(MultiPlayerGameMode var0, ItemStack var1) {
      var0.piercingAttack(var1.getAttackAnimation(), (PiercingWeapon)var1.get(DataComponents.PIERCING_WEAPON));
   }

   private ek() {
   }
}
