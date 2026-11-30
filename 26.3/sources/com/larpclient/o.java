package com.larpclient;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Quaternionf;

public final class o {
   public static final String I = "yart";
   public static final double h = -1.0;
   public static final double U = 10.3;
   public static final double D = -1.2;
   public static final float g = 2.2F;
   public static final float a = 3.3F;
   public static final int G = 6;
   public static final int u = 8;
   public static final int Q = 0;
   public static final int Y = 1;
   public static final int H = 2;
   public static final int q = 3;
   public static final int Z = 4;
   public static final int T = 8;
   public static final float[] C = S();
   public static final float[] b = z();

   private o() {
   }

   public static void p(PoseStack var0, double var1, double var3, double var5, double var7) {
      var0.translate(-0.0625, 0.64375, -0.075);
      rc.q(var0, new Quaternionf().rotationZYX((float)var5, (float)var3, (float)var1));
      var0.scale((float)var7, (float)var7, (float)var7);
   }

   private static float[] S() {
      return new rk(8).p(2.2F, 0.3F, 1.4F, 0.33F, 1, true, false).p(1.4F, 0.33F, -2.8F, 0.5F, 0, false, false).p(-2.8F, 0.5F, -3.3F, 0.46F, 2, false, true).A();
   }

   private static float[] z() {
      float var0 = 0.06F;
      return new rk(8).p(-2.85F, 0.48F + var0, -3.3F - var0, 0.46F + var0, 4, false, true).A();
   }

   private static float x(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   public static float H(float var0) {
      float var1 = 0.05F * (float)Math.sin((Math.PI * 14) * var0 / 64.0) + 0.03F * (float)Math.sin(81.68140899333463 * var0 / 64.0 + 1.0);
      float var2 = x(5.0F, 9.0F, var0) * (1.0F - x(52.0F, 57.0F, var0));
      float var3 = x(10.0F, 12.5F, var0) * (1.0F - x(24.5F, 27.0F, var0));
      return Math.clamp(var2 * (0.45F + 0.55F * var3 + var1), 0.0F, 1.0F);
   }
}
