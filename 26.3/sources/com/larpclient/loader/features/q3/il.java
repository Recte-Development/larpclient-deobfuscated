package com.larpclient.loader.features.q3;

import com.larpclient.k3;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;

final class il {
   private il() {
   }

   private static ig<ItemStack> Y(k3 var0) {
      boolean var10000 = iq.Mk;
      Object var3 = var0.larpRig$dealInput();
      boolean var1 = var10000;
      Object var4 = var3;
      if (!var1) {
         if (!(var3 instanceof ig)) {
            ig var2 = new ig();
            var0.larpRig$dealInput(var2);
            return var2;
         }

         var4 = var3;
      }

      return (ig<ItemStack>)var4;
   }

   static void k(k3 var0, in var1, ItemStack var2, int var3) {
      boolean var4 = iq.Mk;
      in var10000 = var1;
      if (!var4) {
         if (!var1.D()) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.isDealtHandLocked()) {
         Y(var0).L(var1, var1.getDealtHandSequence(), var3, var2.copy());
      }
   }

   static void w(k3 var0, in var1, ItemStack var2) {
      label27: {
         boolean var3 = iq.Mk;
         in var10000 = var1;
         if (!var3) {
            if (!var1.D()) {
               break label27;
            }

            var10000 = var1;
         }

         if (!var3) {
            if (!var10000.isDealtHandLocked()) {
               break label27;
            }

            var10000 = var1;
         }

         if (var10000.isDealtHandSettled()) {
            return;
         }
      }

      Y(var0).u();
   }

   static void K(k3 var0, ItemStack var1) {
      boolean var10000 = iq.Mk;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      Minecraft var6 = var3;
      if (!var2) {
         if (var3.player == null) {
            return;
         }

         var6 = var3;
      }

      if (var6.level != null) {
         in var4 = in.L();
         if (!var2) {
            if (!var4.D()) {
               return;
            }

            var4.getDealtHandVisual(var3.player.getMainHandItem());
         }

         ig var5 = Y(var0);
         var5.o(var4, var4.getDealtHandSequence(), var3.player.getInventory().getSelectedSlot(), var4.isDealtHandLocked());
         var5.x(var1);
      }
   }
}
