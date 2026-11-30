package com.larpclient.module;

import com.larpclient.k7;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class j {
   private j() {
   }

   public static float A() {
      return k7.Q();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static float b(float var0, float var1) {
      float var3 = var1 - var0;
      boolean var2 = v6.q;

      while (true) {
         float var10000;
         if (var3 > 180.0F) {
            var10000 = var3;
            if (!var2) {
               var3 -= 360.0F;
               if (!var2) {
                  continue;
               }

               var10000 = var3;
            }
         } else {
            var10000 = var3;
         }

         while (var10000 < -180.0F) {
            if (var2) {
               return var3;
            }

            var3 += 360.0F;
            if (var2) {
               return var3;
            }

            var10000 = var3;
         }

         return var3;
      }
   }

   public static float M(float var0, float var1) {
      return var0 + b(var0, var1);
   }

   public static e D(Vec3 var0) {
      LocalPlayer var1 = Minecraft.getInstance().player;
      double var2 = var0.x - var1.getX();
      double var4 = var0.y - (var1.getY() + var1.getEyeHeight(var1.getPose()));
      double var6 = var0.z - var1.getZ();
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)Math.toDegrees(Math.atan2(var6, var2)) - 90.0F;
      float var11 = (float)(-Math.toDegrees(Math.atan2(var4, var8)));
      return new e(var10, var11);
   }

   public static e D(e var0, e var1) {
      float var10 = 0;
      float var11 = 0;
      int var10000 = (v6.q ? 1 : 0);
      float var3 = A();
      boolean var2 = (boolean)(var10000 != 0);
      float var8 = var3;
      if (!var2) {
         if (var3 <= 1.0E-6F) {
            return var1;
         }

         var8 = var3;
      }

      if (!var2) {
         if (!Float.isFinite(var8)) {
            return var1;
         }

         var8 = b(var0.N, var1.N);
      }

      float var5;
      int var6;
      int var7;
      float var4 = var8;
      var5 = var1.X - var0.X;
      var6 = Math.round(var4 / var3);
      var7 = Math.round(var5 / var3);
      var10000 = var6;
      label57:
      if (!var2) {
         if (var6 == 0) {
            float var12;
            var10000 = (var12 = Math.abs(var4) - var3 * 0.25F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
            if (var2) {
               break label57;
            }

            if (var10000 >= 0) {
               float var13;
               var10000 = (var13 = Math.abs(var4) - 0.001F) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
               if (var2) {
                  break label57;
               }

               if (var10000 > 0) {
                  var6 = (int)Math.signum(var4);
               }
            }
         }

         var10000 = var7;
      }

      label70: {
         label71: {
            if (!var2) {
               if (var10000 != 0) {
                  return new e(var0.N + var6 * var3, Mth.clamp(var0.X + var7 * var3, -90.0F, 90.0F));
               }

               var10 = Math.abs(var5);
               if (var2) {
                  break label71;
               }

               float var14;
               var10000 = (var14 = var10 - var3 * 0.25F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
            }

            if (var10000 < 0) {
               return new e(var0.N + var6 * var3, Mth.clamp(var0.X + var7 * var3, -90.0F, 90.0F));
            }

            var11 = var5;
            if (var2) {
               break label70;
            }

            var10 = Math.abs(var5);
         }

         if (!(var10 > 0.001F)) {
            return new e(var0.N + var6 * var3, Mth.clamp(var0.X + var7 * var3, -90.0F, 90.0F));
         }

         var11 = Math.signum(var5);
      }

      var7 = (int)var11;
      return new e(var0.N + var6 * var3, Mth.clamp(var0.X + var7 * var3, -90.0F, 90.0F));
   }

   public static float F(float var0, float var1) {
      boolean var10000 = v6.q;
      float var3 = A();
      boolean var2 = var10000;
      float var4 = var3;
      if (!var2) {
         label20:
         if (!(var3 <= 1.0E-6F)) {
            float var5 = var3;
            if (!var2) {
               if (!Float.isFinite(var3)) {
                  break label20;
               }

               var5 = var0 + Math.round((var1 - var0) / var3) * var3;
            }

            return var5;
         }

         var4 = var1;
      }

      return var4;
   }

   public static Vec3 A(float var0, float var1) {
      float var2 = var1 * (float) (Math.PI / 180.0);
      float var3 = -var0 * (float) (Math.PI / 180.0);
      float var4 = Mth.cos(var3);
      float var5 = Mth.sin(var3);
      float var6 = Mth.cos(var2);
      float var7 = Mth.sin(var2);
      return new Vec3(var5 * var6, -var7, var4 * var6);
   }
}
