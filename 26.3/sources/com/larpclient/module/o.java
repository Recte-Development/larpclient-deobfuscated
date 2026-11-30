package com.larpclient.module;

import java.util.Arrays;
import net.minecraft.util.Mth;

public final class o {
   private static final float[] p = new float[20];
   private static int V;
   private static long P = -1L;

   private o() {
   }

   public static void z() {
      boolean var0 = v6.q;
      long var1 = System.nanoTime();
      if (!var0) {
         if (P != -1L) {
            float var3 = (float)(var1 - P) / 1.0E9F;
            p[V % p.length] = Mth.clamp(20.0F / var3, 0.0F, 20.0F);
            V++;
         }

         P = var1;
      }
   }

   public static void L() {
      Arrays.fill(p, 0.0F);
      V = 0;
      P = -1L;
   }

   public static float U() {
      float var1 = 0.0F;
      boolean var0 = v6.q;
      float var2 = 0.0F;
      float[] var3 = p;
      int var4 = var3.length;
      int var5 = 0;

      float var10000;
      while (true) {
         if (var5 < var4) {
            float var6 = var3[var5];
            if (!var0) {
               var10000 = var6;
               if (var0) {
                  break;
               }

               if (var6 > 0.0F) {
                  var1 += var6;
                  var2++;
               }

               var5++;
            }

            if (!var0) {
               continue;
            }
         }

         var10000 = Mth.clamp(var1 / var2, 0.0F, 20.0F);
         break;
      }

      return var10000;
   }

   public static float m() {
      boolean var10000 = v6.q;
      float var1 = U();
      boolean var0 = var10000;
      float var2 = var1;
      if (!var0) {
         if (!Float.isFinite(var1)) {
            return 20.0F;
         }

         var2 = var1;
      }

      if (var0) {
         return var2;
      } else {
         return var2 > 0.0F ? var1 : 20.0F;
      }
   }
}
