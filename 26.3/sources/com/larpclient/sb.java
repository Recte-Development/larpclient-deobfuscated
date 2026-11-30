package com.larpclient;

import com.larpclient.module.o_;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Quaternionf;

public final class sb {
   private static final float v = 0.75F;
   private static final float m = 3.0F;
   private static final float H = 4.0F;
   private static final float J = 0.06F;
   private static final float C = -0.03F;
   private static final int B = 0;
   private static final int W = 1;
   private static final int a = 2;
   private static final int x = 3;
   private static final int w = 4;
   private static final int T = 5;
   private static final float[][] p = new float[][]{
      {0.42F, -1.05F, -0.62F, -90.0F, 12.0F, 0.0F}, {0.38F, -0.37F, -0.68F, -86.0F, 14.0F, 6.0F}, {0.04F, -0.26F, -0.5F, -45.0F, 4.0F, 0.0F}
   };
   private static final float[][] l = new float[][]{
      {0.42F, -1.0F, -0.6F, 20.0F, -14.0F, 0.0F}, {0.36F, -0.33F, -0.62F, 22.0F, -16.0F, -8.0F}, {0.04F, -0.2F, -0.38F, 4.0F, -6.0F, 0.0F}
   };
   private static final float e = 1.0F;

   private sb() {
   }

   private static float V(o_.i var0) {
      float var1 = h(0.0F, 3.0F, var0.age());
      float var2 = h(59.0F, 63.0F, var0.age());
      return Math.max(0.0F, var1 - var2 - h(0.5F, 1.0F, var0.exit()));
   }

   private static boolean A(o_.i var0) {
      boolean var1 = k9.p;
      o_.i var10000 = var0;
      if (!var1) {
         if (!(var0.age() >= 3.0F)) {
            return false;
         }

         var10000 = var0;
      }

      float var2 = var10000.age();
      if (!var1) {
         if (!(var2 < 59.0F)) {
            return false;
         }

         var2 = var0.exit();
      }

      float var4;
      int var3 = (var4 = var2 - 0.5F) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1);
      return (boolean)(var1 ? (var3 != 0) : var3 < 0);
   }

   public static boolean R(AbstractClientPlayer var0, InteractionHand var1, float var2, PoseStack var3, SubmitNodeCollector var4, int var5) {
      boolean var6 = k9.p;
      if (var1 == InteractionHand.MAIN_HAND && var0 == Minecraft.getInstance().player) {
         o_.i var7 = o_.K(var2);
         o_.i var10000 = var7;
         if (!var6) {
            if (var7 == null) {
               return false;
            }

            var10000 = var7;
         }

         if (!var6) {
            if (var10000.prop() == null) {
               return false;
            }

            var10000 = var7;
         }

         boolean var19 = A(var10000);
         if (var6) {
            return var19;
         }

         if (var19) {
            boolean var20 = r6.m(var7.prop());
            if (var6) {
               return var20;
            }

            if (var20) {
               int var8 = var0.getMainArm() == HumanoidArm.RIGHT ? 1 : -1;
               float[][] var9 = var7.prop() == ml.F ? p : l;
               float var10 = var7.age();
               float[] var11 = k(var9[0], var9[2], h(3.0F, 10.0F, var10));
               var11 = k(var11, var9[1], h(27.0F, 35.0F, var10));
               var11 = k(var11, var9[0], Math.max(h(50.0F, 58.0F, var10), h(0.0F, 0.5F, var7.exit())));
               float var12 = h(10.0F, 13.0F, var10) * (1.0F - h(24.0F, 27.0F, var10));
               float var13 = var12 * 0.012F * (float)(1.0 - Math.cos((var10 - 10.0F) * 0.35));
               var3.pushPose();

               try {
                  var3.translate(var8 * var11[0], var11[1] - 0.06F * var7.cough(), var11[2] + var13 + -0.03F * var7.cough());
                  rc.q(
                     var3,
                     new Quaternionf()
                        .rotationY((float)Math.toRadians(var8 * var11[4]))
                        .rotateX((float)Math.toRadians(var11[3]))
                        .rotateZ((float)Math.toRadians(var8 * var11[5] + 180.0F))
                  );
                  var3.scale(1.0F, 1.0F, 1.0F);
                  r6.v(var7.prop(), var3, var4, var5, var7.prop().r(var10));
               } finally {
                  var3.popPose();
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static void P(AbstractClientPlayer var0, InteractionHand var1, float var2, PoseStack var3) {
      float var7 = 0;
      boolean var4 = k9.p;
      if (var1 == InteractionHand.MAIN_HAND && var0 == Minecraft.getInstance().player) {
         o_.i var5 = o_.K(var2);
         o_.i var10000 = var5;
         if (!var4) {
            if (var5 == null) {
               return;
            }

            var10000 = var5;
         }

         label38: {
            if (!var4) {
               if (var10000.prop() == null) {
                  var7 = 0.0F;
                  break label38;
               }

               var10000 = var5;
            }

            var7 = V(var10000);
         }

         float var6;
         label31: {
            var6 = var7;
            float var8 = var6;
            float var10001 = 0.0F;
            if (!var4) {
               if (var6 > 0.0F) {
                  break label31;
               }

               var8 = var5.cough();
               var10001 = 0.0F;
            }

            if (!(var8 > var10001)) {
               return;
            }
         }

         var3.translate(0.0F, -0.75F * var6 - 0.06F * var5.cough(), -0.03F * var5.cough());
      }
   }

   private static float[] k(float[] var0, float[] var1, float var2) {
      float[] var4 = new float[var0.length];
      int var5 = 0;
      boolean var3 = k9.p;

      float[] var10000;
      while (true) {
         if (var5 < var0.length) {
            var10000 = var4;
            if (var3) {
               break;
            }

            var4[var5] = var0[var5] + (var1[var5] - var0[var5]) * var2;
            var5++;
            if (!var3) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      return var10000;
   }

   private static float h(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }
}
