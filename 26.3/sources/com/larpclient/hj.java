package com.larpclient;

import net.minecraft.util.Mth;

public final class hj {
   private long y = Long.MIN_VALUE;
   private int z;

   public static float[] i(float var0, float var1, float var2, float var3, double var4) {
      float var7;
      float var8;
      double var14;
      label14: {
         boolean var10000 = qe.L;
         var7 = Mth.wrapDegrees(var2 - var0);
         var8 = Mth.clamp(var3, -90.0F, 90.0F) - var1;
         boolean var6 = var10000;
         double var9 = Math.hypot(var7, var8);
         var14 = var9;
         if (!var6) {
            if (var9 == 0.0) {
               var14 = 1.0;
               break label14;
            }

            var14 = 1.0;
         }

         var14 = Math.min(var14, Math.max(1.0, var4) / var9);
      }

      double var11 = var14;
      return new float[]{var0 + (float)(var7 * var11), Mth.clamp(var1 + (float)(var8 * var11), -90.0F, 90.0F)};
   }

   public void R(long var1, boolean var3) {
      boolean var4 = qe.L;
      if (var1 != this.y) {
         byte var10001;
         label23: {
            var10001 = (byte)(com.larpclient.DecompiledValues.byteValue(var3));
            if (!var4) {
               if (var3 == false) {
                  var10001 = 0;
                  break label23;
               }

               long var5;
               var10001 = (byte)((var5 = this.y - (var1 - 1L)) == 0L ? 0 : (var5 < 0L ? -1 : 1));
            }

            if (!var4) {
               var10001 = (byte)(var10001 == 0 ? Math.min(5, this.z + 1) : 1);
            }
         }

         this.z = var10001;
         this.y = var1;
      }
   }

   public boolean Y(long var1, int var3) {
      boolean var4 = qe.L;
      long var5;
      int var10000 = (var5 = var1 - this.y) == 0L ? 0 : (var5 < 0L ? -1 : 1);
      if (!var4) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = this.z;
      }

      return (boolean)(var4 ? (var10000 != 0) : var10000 >= Math.max(1, var3));
   }

   public void g() {
      this.y = Long.MIN_VALUE;
      this.z = 0;
   }
}
