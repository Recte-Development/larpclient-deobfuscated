package com.larpclient;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;

public final class r9 {
   private r9() {
   }

   public static void R(HumanoidModel<?> var0, float[] var1, float var2) {
      N(var0.head, var1, k9.l.i, var2);
      N(var0.body, var1, k9.l.c, var2);
      N(var0.rightArm, var1, k9.l.p, var2);
      N(var0.leftArm, var1, k9.l.S, var2);
      N(var0.rightLeg, var1, k9.l.I, var2);
      N(var0.leftLeg, var1, k9.l.F, var2);
   }

   public static float[] E(float[] var0, float var1) {
      float[] var7 = null;
      boolean var10000 = k9.p;
      k9.l[] var3 = new k9.l[]{k9.l.p, k9.l.S, k9.l.I, k9.l.F};
      boolean var2 = var10000;
      float[] var4 = null;
      int var5 = 0;

      while (true) {
         if (var5 < var3.length) {
            var7 = var0;
            if (var2) {
               break;
            }

            float var6 = var0[var3[var5].ordinal() * 10 + 6];
            if (!Float.isNaN(var6)) {
               float[] var8 = var4;
               if (!var2) {
                  if (var4 == null) {
                     var4 = new float[4];
                  }

                  var8 = var4;
               }

               var8[var5] = var6 * var1;
            }

            var5++;
            if (!var2) {
               continue;
            }
         }

         var7 = var4;
         break;
      }

      return var7;
   }

   public static void t(PoseStack var0, float[] var1, float var2) {
      int var3 = k9.l.Q.ordinal() * 10;
      var0.translate(E(var1[var3], var2), E(var1[var3 + 1], var2) + 0.7F, E(var1[var3 + 2], var2));
      rc.q(var0, Axis.ZP.rotation(E(var1[var3 + 5], var2)));
      rc.q(var0, Axis.YP.rotation(E(var1[var3 + 4], var2)));
      rc.q(var0, Axis.XP.rotation(E(var1[var3 + 3], var2)));
      var0.translate(0.0F, -0.7F, 0.0F);
   }

   private static void N(ModelPart var0, float[] var1, k9.l var2, float var3) {
      int var4 = var2.ordinal() * 10;
      var0.x = R(var0.x, var1[var4], var3);
      var0.y = R(var0.y, var1[var4 + 1], var3);
      var0.z = R(var0.z, var1[var4 + 2], var3);
      var0.xRot = R(var0.xRot, var1[var4 + 3], var3);
      var0.yRot = R(var0.yRot, var1[var4 + 4], var3);
      var0.zRot = R(var0.zRot, var1[var4 + 5], var3);
   }

   static float R(float var0, float var1, float var2) {
      boolean var3 = k9.p;
      float var10000 = var1;
      if (!var3) {
         if (Float.isNaN(var1)) {
            return var0;
         }

         var10000 = var0;
      }

      return var10000 + (var1 - var0) * var2;
   }

   private static float E(float var0, float var1) {
      boolean var2 = k9.p;
      float var10000 = var0;
      if (!var2) {
         if (Float.isNaN(var0)) {
            return 0.0F;
         }

         var10000 = var0;
      }

      return var10000 * var1;
   }
}
