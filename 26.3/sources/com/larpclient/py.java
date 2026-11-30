package com.larpclient;

import net.minecraft.world.item.ItemStack;

public final class py {
   private py() {
   }

   public static boolean J(ItemStack var0) {
      int var1 = pq.t;
      ItemStack var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      ItemStack var3 = var10000;
      var10000 = var3;
      if (var1 == 0) {
         if (!(var3 instanceof py.j)) {
            return false;
         }

         var10000 = var3;
      }

      py.j var2 = (py.j)var10000;
      boolean var5 = var2.fakeSpawner$isWithdrawnBone();
      return var1 != 0 ? var5 : var5;
   }

   public static void f(ItemStack var0, boolean var1) {
      int var2 = pq.t;
      ItemStack var10000 = var0;
      if (var2 == 0) {
         if (var0 == null) {
            return;
         }

         var10000 = var0;
      }

      if (var2 == 0) {
         if (var10000.isEmpty()) {
            return;
         }

         var10000 = var0;
      }

      ItemStack var4 = var10000;
      var10000 = var4;
      if (var2 == 0) {
         if (!(var4 instanceof py.j)) {
            return;
         }

         var10000 = var4;
      }

      py.j var3 = (py.j)var10000;
      var3.fakeSpawner$setWithdrawnBone(var1);
   }

   public interface j {
      boolean fakeSpawner$isWithdrawnBone();

      void fakeSpawner$setWithdrawnBone(boolean var1);
   }
}
