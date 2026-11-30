package com.larpclient.module;

import net.minecraft.util.Mth;

public final class k {
   private float b;
   private float q;
   private float H = Float.NaN;

   public e r(e var1, e var2) {
      return this.b(var1, var2, j.A());
   }

   public e b(e var1, e var2, float var3) {
      k var13 = null;
      k var14 = null;
      boolean var4 = v6.q;
      e var10000 = var1;
      if (!var4) {
         label73:
         if (var1 != null) {
            var10000 = var2;
            if (!var4) {
               if (var2 == null) {
                  break label73;
               }

               var10000 = var1;
            }

            float var5 = j.M(var10000.N, var2.N) - var1.N;
            float var6 = var2.X - var1.X;
            if (!var4) {
               label44:
               if (Float.isFinite(var3)) {
                  label59: {
                     label58: {
                        label83: {
                           float var12 = var3;
                           if (!var4) {
                              if (var3 <= 1.0E-5F) {
                                 break label44;
                              }

                              var13 = this;
                              if (var4) {
                                 break label83;
                              }

                              var12 = this.H;
                           }

                           if (Float.isFinite(var12)) {
                              var14 = this;
                              if (var4) {
                                 break label59;
                              }

                              if (!(Math.abs(this.H - var3) > 1.0E-5F)) {
                                 break label58;
                              }
                           }

                           this.b = 0.0F;
                           this.q = 0.0F;
                           var13 = this;
                        }

                        var13.H = var3;
                     }

                     var14 = this;
                  }

                  float var7 = var14.Z(var5, var3);
                  float var8 = this.E(var6, var3);
                  float var9 = var1.X + var8;
                  float var10 = Mth.clamp(var9, -90.0F, 90.0F);
                  if (var10 != var9) {
                     this.q = 0.0F;
                  }

                  return new e(var1.N + var7, var10);
               }

               this.R();
            }

            return new e(var1.N + h(var5), Mth.clamp(var1.X + h(var6), -90.0F, 90.0F));
         }

         var10000 = var2;
      }

      if (!var4) {
         var10000 = var10000 != null ? var2 : var1;
      }

      return var10000;
   }

   private float Z(float var1, float var2) {
      boolean var3 = v6.q;
      float var10000 = var1;
      if (!var3) {
         if (!Float.isFinite(var1)) {
            this.b = 0.0F;
            return 0.0F;
         }

         var10000 = var1 + this.b;
      }

      float var4 = var10000;
      float var5 = Math.round(var4 / var2) * var2;
      this.b = var4 - var5;
      return var5;
   }

   private float E(float var1, float var2) {
      boolean var3 = v6.q;
      float var10000 = var1;
      if (!var3) {
         if (!Float.isFinite(var1)) {
            this.q = 0.0F;
            return 0.0F;
         }

         var10000 = var1 + this.q;
      }

      float var4 = var10000;
      float var5 = Math.round(var4 / var2) * var2;
      this.q = var4 - var5;
      return var5;
   }

   private static float h(float var0) {
      boolean var1 = v6.q;
      float var10000 = var0;
      if (!var1) {
         var10000 = Float.isFinite(var0) ? var0 : 0.0F;
      }

      return var10000;
   }

   public void R() {
      this.b = 0.0F;
      this.q = 0.0F;
      this.H = Float.NaN;
   }
}
