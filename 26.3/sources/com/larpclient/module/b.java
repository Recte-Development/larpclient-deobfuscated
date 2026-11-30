package com.larpclient.module;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public interface b {
   e rotate(e var1, e var2, LivingEntity var3, boolean var4, boolean var5);

   default int ticksToReach(e var1, e var2) {
      boolean var3 = v6.q;
      e var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return 0;
         }

         var10000 = var2;
      }

      if (!var3) {
         if (var10000 == null) {
            return 0;
         }

         var10000 = var1;
      }

      float var4 = Math.abs(j.b(var10000.N, var2.N));
      float var5 = Math.abs(var2.X - var1.X);
      float var6 = Math.max(1.0F, this.yawSpeed());
      float var7 = Math.max(1.0F, this.pitchSpeed());
      return Mth.clamp((int)Math.ceil(Math.max(var4 / var6, var5 / var7)), 0, 8);
   }

   default float yawSpeed() {
      return 30.0F;
   }

   default float pitchSpeed() {
      return 18.0F;
   }

   default void reset() {
   }

   default void targetChanged(LivingEntity var1) {
   }
}
