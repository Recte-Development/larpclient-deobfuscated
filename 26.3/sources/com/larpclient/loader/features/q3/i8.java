package com.larpclient.loader.features.q3;

import com.larpclient.b_;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;

public final class i8 {
   private static Object h;
   private static final Map<BlockPos, Long> r = new HashMap<>();

   private static void X() {
      label13: {
         boolean var0 = iq.Mk;
         ClientLevel var1 = Minecraft.getInstance().level;
         if (!var0) {
            if (var1 == h) {
               break label13;
            }

            h = var1;
         }

         r.clear();
      }

      long var2 = System.currentTimeMillis();
      r.values().removeIf(var2x -> {
         boolean var3 = iq.Mk;
         long var4;
         int var10000 = (var4 = var2x - var2) == 0L ? 0 : (var4 < 0L ? -1 : 1);
         if (!var3) {
            var10000 = var10000 < 0 ? 1 : 0;
         }

         return (var10000 != 0);
      });
   }

   public static void k(BlockPos var0) {
      X();
      r.put(var0.immutable(), System.currentTimeMillis() + 10000L);
   }

   public static void j() {
      boolean var10000 = iq.Mk;
      X();
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      if (var1.level != null && !r.isEmpty()) {
         for (Entity var3 : var1.level.entitiesForRendering()) {
            label22: {
               Entity var5 = var3;
               if (!var0) {
                  if (!(var3 instanceof ItemEntity)) {
                     break label22;
                  }

                  var5 = var3;
               }

               ItemEntity var4 = (ItemEntity)var5;
               d(var4);
            }

            if (var0) {
               break;
            }
         }
      }
   }

   public static void d(ItemEntity var0) {
      boolean var10000 = iq.Mk;
      X();
      boolean var1 = var10000;
      if (var0 != null && iq.N().k(var0.getItem().getItem()) != null) {
         Iterator var2 = r.keySet().iterator();

         while (true) {
            if (var2.hasNext()) {
               BlockPos var3 = (BlockPos)var2.next();
               if (var1) {
                  break;
               }

               if (var0.distanceToSqr(var3.getX() + 0.5, var3.getY() + 0.5, var3.getZ() + 0.5) < 4.0) {
                  b_.a(var0.getItem(), true);
                  break;
               }

               if (!var1) {
                  continue;
               }
            }

            return;
         }
      }
   }
}
