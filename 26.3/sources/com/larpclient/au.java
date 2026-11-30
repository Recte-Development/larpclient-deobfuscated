package com.larpclient;

import com.mojang.blaze3d.platform.Window;
import org.joml.Matrix3x2f;

record au(int width, int height, float scale) {
   static final int MIN_WIDTH = 640;
   static final int MIN_HEIGHT = 360;
   static final int PAIRED_WIDTH = 766;
   static final double MIN_PAIRED_UNIT = 1.5;

   static au from(Window var0) {
      return from(var0, 1.0);
   }

   static au from(Window var0, double var1) {
      return calculate(var0.getWidth(), var0.getHeight(), var0.getGuiScale(), var0.calculateScale(2, false), var1);
   }

   static au calculate(int var0, int var1, int var2, int var3) {
      return new au(Math.max(1, Math.ceilDiv(var0, var3)), Math.max(1, Math.ceilDiv(var1, var3)), (float)var3 / var2);
   }

   static au calculate(int var0, int var1, int var2, int var3, double var4) {
      boolean var6 = mz.Y;
      double var12;
      int var10000 = (var12 = var4 - 1.0) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
      if (!var6) {
         label20:
         if (var10000 != 0) {
            double var11 = var4;
            if (!var6) {
               if (!Double.isFinite(var4)) {
                  break label20;
               }

               var11 = Math.max(var3, Math.min(var0 / 640.0, var1 / 360.0));
            }

            double var7 = var11;
            double var9 = Math.min(var3 * var4, var7);
            return new au(Math.max(1, (int)Math.ceil(var0 / var9)), Math.max(1, (int)Math.ceil(var1 / var9)), (float)(var9 / var2));
         }

         var10000 = var0;
      }

      return calculate(var10000, var1, var2, var3);
   }

   static au paired(Window var0, double var1) {
      return paired(from(var0, var1), var0.getWidth(), var0.getHeight(), var0.getGuiScale());
   }

   static au paired(au var0, int var1, int var2, int var3) {
      boolean var4 = mz.Y;
      int var10000 = var0.width();
      if (!var4) {
         if (var10000 >= 766) {
            return var0;
         }

         var10000 = var1;
      }

      double var5 = var10000 / 766.0;
      double var7 = var5;
      double var10001 = 1.5;
      if (!var4) {
         if (var5 < 1.5) {
            return var0;
         }

         var7 = var5;
         var10001 = var0.scale() * var3;
      }

      return !(var7 >= var10001) ? new au(766, Math.max(1, (int)Math.ceil(var2 / var5)), (float)(var5 / var3)) : var0;
   }

   Matrix3x2f transform() {
      return new Matrix3x2f().scaling(this.scale);
   }
}
