package com.larpclient.module;

import java.security.SecureRandom;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public final class s implements b {
   private final SecureRandom V = new SecureRandom();
   private float m;
   private float D;
   private float e = 0.0F;
   private float B = 0.0F;

   @Override
   public e rotate(e var1, e var2, LivingEntity var3, boolean var4, boolean var5) {
      boolean var6;
      e var10000;
      var6 = v6.q;
      var10000 = var1;
      label45:
      if (!var6) {
         if (var1 != null) {
            var10000 = var2;
            if (var6) {
               break label45;
            }

            if (var2 != null) {
               this.m += 0.065F;
               this.D += 0.045F;
               float var7 = (float)(Math.sin(this.m) * 0.8F + Math.cos(this.m * 0.5) * 0.4F);
               float var8 = (float)(Math.cos(this.D) * 0.5);
               float var9 = j.M(var1.N, var2.N + var7);
               float var10 = Mth.clamp(var2.X + var8, -90.0F, 90.0F);
               float var11 = var9 - var1.N;
               float var12 = var10 - var1.X;
               float var13 = (float)Math.hypot(var11, var12);
               float var14 = var5 ? this.T(40.0F, 60.0F) : this.T(55.0F, 85.0F);
               float var15 = var5 ? this.T(25.0F, 40.0F) : this.T(35.0F, 55.0F);
               this.e = Mth.lerp(0.3F, this.e, var14);
               this.B = Mth.lerp(0.3F, this.B, var15);
               float var16 = Mth.clamp(var11, -this.e, this.e);
               float var17 = Mth.clamp(var12, -this.B, this.B);
               float var19 = var13;
               if (!var6) {
                  if (!(var13 < 6.0F)) {
                     return new e(var1.N + var16, Mth.clamp(var1.X + var17, -90.0F, 90.0F));
                  }

                  var19 = Math.max(0.4F, var13 / 6.0F);
               }

               float var18 = var19;
               var16 *= var18;
               var17 *= var18;
               return new e(var1.N + var16, Mth.clamp(var1.X + var17, -90.0F, 90.0F));
            }
         }

         var10000 = var1;
      }

      if (!var6) {
         var10000 = var10000 != null ? var1 : var2;
      }

      return var10000;
   }

   private float T(float var1, float var2) {
      return var1 + this.V.nextFloat() * (var2 - var1);
   }

   @Override
   public void reset() {
      this.m = this.D = this.e = this.B = 0.0F;
   }
}
