package com.larpclient.module;

import java.security.SecureRandom;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public final class u implements b {
   public static final float K = 12.0F;
   public static final float Y = 8.0F;
   public static final float V = 0.6F;
   public static final float d = 18.0F;
   public static final float b = 12.0F;
   private final SecureRandom A = new SecureRandom();
   private final boolean W;
   private int E;
   private int x;
   private float a;
   private float g;
   private float v;
   private float Z;

   public u() {
      this(false);
   }

   private u(boolean var1) {
      this.W = var1;
   }

   public static u h() {
      return new u(true);
   }

   @Override
   public e rotate(e var1, e var2, LivingEntity var3, boolean var4, boolean var5) {
      int var10000 = (v6.q ? 1 : 0);
      this.E++;
      this.x++;
      boolean var6 = (var10000 != 0);
      float var7 = j.b(var1.N, var2.N);
      float var8 = var2.X - var1.X;
      u var18 = this;
      if (!var6) {
         if (this.E % 5 == 0) {
            float var9;
            float var10;
            var9 = var5 ? this.H(-1.0F, 1.0F) : this.H(-3.0F, 3.0F);
            var10 = var5 ? this.H(-0.5F, 0.5F) : this.H(-1.5F, 1.5F);
            float var22;
            var10000 = (var22 = Math.abs(var7) - 8.0F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
            label75:
            if (!var6) {
               if (var10000 < 0) {
                  float var23;
                  var10000 = (var23 = Math.abs(var8) - 6.0F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
                  if (var6) {
                     break label75;
                  }

                  if (var10000 < 0) {
                     var9 *= 0.2F;
                     var10 *= 0.2F;
                  }
               }

               var10000 = this.x;
            }

            float var11 = var10000 > 20 ? 0.45F : 0.25F;
            this.a = Mth.lerp(var11, this.a, var9);
            this.g = Mth.lerp(var11, this.g, var10);
         }

         var18 = this;
      }

      boolean var20 = var18.W;
      if (!var6) {
         if (var18.W) {
            float var14 = s(var7 + this.a, this.v, 12.0F, 18.0F, var4 ? this.H(40.0F, 50.0F) : this.H(28.0F, 36.0F));
            float var16 = s(var8 + this.g, this.Z, 8.0F, 12.0F, var4 ? this.H(25.0F, 32.0F) : this.H(18.0F, 24.0F));
            this.v = var14;
            this.Z = var16;
            return new e(var1.N + var14, Mth.clamp(var1.X + var16, -90.0F, 90.0F));
         }

         var20 = var4;
      }

      float var13 = var20 ? this.H(80.0F, 130.0F) : this.H(50.0F, 80.0F);
      float var15 = var4 ? this.H(50.0F, 80.0F) : this.H(30.0F, 50.0F);
      float var17 = Mth.clamp(var7 + this.a, -var13, var13);
      float var12 = Mth.clamp(var8 + this.g, -var15, var15);
      e var21 = new e(var1.N + var17, Mth.clamp(var1.X + var12, -90.0F, 90.0F));
      if (Module.Z) {
         v6.q = !var6;
      }

      return var21;
   }

   public static float s(float var0, float var1, float var2, float var3, float var4) {
      float var11 = 0;
      boolean var10000 = v6.q;
      float var6 = Math.abs(var0);
      boolean var5 = var10000;
      float var10 = var6;
      if (!var5) {
         if (var6 <= 1.0E-4F) {
            return 0.0F;
         }

         var10 = var6;
      }

      label29: {
         if (!var5) {
            if (var10 <= var2) {
               var11 = var6;
               break label29;
            }

            var10 = var4;
         }

         var11 = Math.min(var10, var2 + (var6 - var2) * 0.6F);
      }

      float var7 = var11;
      float var12 = var1;
      if (!var5) {
         var12 = Math.signum(var1) == Math.signum(var0) ? Math.abs(var1) : 0.0F;
      }

      float var8 = var12;
      float var9 = Math.min(var7, Math.max(var2, var8 + var3));
      return Math.copySign(Math.min(var9, var6), var0);
   }

   private float H(float var1, float var2) {
      return var1 + this.A.nextFloat() * (var2 - var1);
   }

   @Override
   public void reset() {
      this.E = 0;
      this.x = 0;
      this.a = 0.0F;
      this.g = 0.0F;
      this.v = 0.0F;
      this.Z = 0.0F;
   }

   @Override
   public void targetChanged(LivingEntity var1) {
      this.x = 0;
   }
}
