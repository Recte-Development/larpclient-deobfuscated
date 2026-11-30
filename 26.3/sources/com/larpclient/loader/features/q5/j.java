package com.larpclient.loader.features.q5;

import com.larpclient.loader.m9;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class j implements m9 {
   public static final m9 u = new j();

   public boolean skipsStuck(BlockState var1) {
      return var1.is(Blocks.COBWEB);
   }

   public boolean skipsBlockSpeed(BlockState var1, BlockState var2) {
      boolean var3 = e.d;
      boolean var10000 = O(var1);
      if (!var3) {
         if (!var10000) {
            BlockState var4 = var1;
            if (!var3) {
               if (var1.getBlock().getSpeedFactor() != 1.0F) {
                  return false;
               }

               var4 = var2;
            }

            var10000 = O(var4);
            if (var3) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private static boolean O(BlockState var0) {
      return var0.is(Blocks.SOUL_SAND);
   }
}
