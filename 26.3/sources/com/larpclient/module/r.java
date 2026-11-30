package com.larpclient.module;

import java.security.SecureRandom;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public final class r implements b {
   private final SecureRandom l = new SecureRandom();
   private float Y = 0.0F;
   private float t = 0.0F;

   @Override
   public e rotate(e var1, e var2, LivingEntity var3, boolean var4, boolean var5) {
      boolean var6 = v6.q;
      e var10000 = var1;
      if (!var6) {
         label56:
         if (var1 != null) {
            var10000 = var2;
            if (!var6) {
               if (var2 == null) {
                  break label56;
               }

               var10000 = var1;
            }

            float var7;
            float var8;
            float var9;
            float var10;
            label64: {
               var7 = j.b(var10000.N, var2.N);
               var8 = var2.X - var1.X;
               var9 = (float)Math.hypot(var7, var8);
               boolean var15 = var5;
               if (!var6) {
                  if (!var5) {
                     var10 = this.T(45.0F, 65.0F);
                     if (!var6) {
                        break label64;
                     }
                  }

                  var15 = var4;
               }

               if (var15) {
                  var10 = this.T(35.0F, 50.0F);
                  if (!var6) {
                     break label64;
                  }
               }

               var10 = this.T(28.0F, 42.0F);
            }

            this.Y = Mth.lerp(0.35F, this.Y, var10);
            this.t = Mth.lerp(0.3F, this.t, var10 * 0.75F);
            float var11 = Mth.clamp(var7, -this.Y, this.Y);
            float var12 = Mth.clamp(var8, -this.t, this.t);
            float var16 = var9;
            if (!var6) {
               if (!(var9 < 8.0F)) {
                  return new e(var1.N + var11, Mth.clamp(var1.X + var12, -90.0F, 90.0F));
               }

               var16 = Math.max(0.45F, var9 / 8.0F);
            }

            float var13 = var16;
            var11 *= var13;
            var12 *= var13;
            return new e(var1.N + var11, Mth.clamp(var1.X + var12, -90.0F, 90.0F));
         }

         var10000 = var1;
      }

      if (!var6) {
         var10000 = var10000 != null ? var1 : var2;
      }

      return var10000;
   }

   private float T(float var1, float var2) {
      return var1 + this.l.nextFloat() * (var2 - var1);
   }

   @Override
   public void reset() {
      this.Y = 0.0F;
      this.t = 0.0F;
   }
}
