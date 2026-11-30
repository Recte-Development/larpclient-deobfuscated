package com.larpclient.loader.features.q5;

import com.larpclient.loader.uf;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;

public final class g implements uf {
   public static final uf u = new g();
   private static final int T = 4;

   public int interval(ItemStack var1, ItemStack var2, boolean var3, boolean var4, boolean var5, double var6) {
      boolean var8 = e.d;
      int var10000 = (((W(var1, var3, var4, var5) ? 1 : 0) != 0) ? 1 : 0);
      if (!var8) {
         if (var10000 == 0) {
            byte var9 = (byte)((byte)(W(var2, var3, var4, var5) ? 1 : 0) ? 1 : 0);
            if (var8) {
               return var9;
            }

            if (var9 == 0) {
               return -1;
            }
         }

         var10000 = Q((int)var6);
      }

      return var10000;
   }

   public static int Q(int var0) {
      return Math.clamp(var0, 1, 4);
   }

   public static boolean W(ItemStack var0, boolean var1, boolean var2, boolean var3) {
      boolean var4 = e.d;
      ItemStack var10000 = var0;
      if (!var4) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (!var4) {
         if (var10000.isEmpty()) {
            return false;
         }

         var10000 = var0;
      }

      Item var5 = var10000.getItem();
      Item var6 = var5;
      if (!var4) {
         if (var5 instanceof BlockItem) {
            return var1;
         }

         var6 = var5;
      }

      boolean var7 = var6 instanceof ProjectileItem;
      if (!var4) {
         label35:
         if (!var7) {
            boolean var8 = var5 instanceof EnderpearlItem;
            if (!var4) {
               if (var8) {
                  break label35;
               }

               var8 = var3;
            }

            return var8;
         }

         var7 = var2;
      }

      return var7;
   }
}
