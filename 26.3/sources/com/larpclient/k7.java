package com.larpclient;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;

public interface k7 {
   float S = 0.15F;

   float[] step(float var1, float var2, float var3, float var4, double var5, boolean var7, float var8);

   void mark();

   String summary();

   static boolean R(float var0, float var1, float var2, float var3, float var4) {
      int var10000 = (com.larpclient.DecompiledValues.integer(qe.L));
      float var6 = Math.max(0.15F, var4);
      boolean var5 = com.larpclient.DecompiledValues.bool(var10000);
      float var7 = var2;
      if (!var5) {
         if (!(Math.abs(Mth.wrapDegrees(var2 - var0)) <= var6)) {
            return false;
         }

         var7 = Math.abs(var3 - var1);
      }

      float var9;
      var10000 = (var9 = var7 - var6) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      return (boolean)(var5 ? (var10000 != 0) : var10000 <= 0);
   }

   static float Q() {
      boolean var10000 = qe.L;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      Object var6 = var1;
      if (!var0) {
         if (var1 == null) {
            return 0.00405F;
         }

         var6 = var1;
      }

      if (!var0) {
         if (((Minecraft)var6).options == null) {
            return 0.00405F;
         }

         var6 = var1;
      }

      if (!var0) {
         if (((Minecraft)var6).options.sensitivity() == null) {
            return 0.00405F;
         }

         var6 = var1.options.sensitivity().get();
      }

      double var2 = (Double)var6;
      double var4 = var2 * 0.6F + 0.2F;
      return (float)(var4 * var4 * var4 * 1.2F);
   }
}
