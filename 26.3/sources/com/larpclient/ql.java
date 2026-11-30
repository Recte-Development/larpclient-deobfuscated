package com.larpclient;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Quaternionf;

public final class ql {
   public static final String z = "vape";
   public static final double U = -1.0;
   public static final double j = 10.2;
   public static final double d = -0.4;
   public static final float Z = 4.7F;
   public static final float k = 1.0F;
   public static final int v = 8;
   public static final int P = 0;
   public static final int R = 1;
   public static final int A = 2;
   public static final int W = 3;
   public static final int T = 4;
   public static final int c = 5;
   public static final int O = 6;
   public static final int I = 7;
   public static final int B = 8;
   public static final int q = 9;
   public static final int H = 16;
   public static final float[] w = S();
   public static final float[] u = F();
   public static final float[] M = v();

   private ql() {
   }

   public static void F(PoseStack var0, double var1, double var3, double var5, double var7) {
      var0.translate(-0.0625, 0.6375, -0.025);
      rc.q(var0, new Quaternionf().rotationZYX((float)var5, (float)var3, (float)var1));
      var0.scale((float)var7, (float)var7, (float)var7);
   }

   private static float[] S() {
      return new rk(16)
         .F(-0.65F, -0.6F, -1.0F, 1.35F, 0.6F, 2.2F, 0)
         .F(0.35F, -0.68F, -0.7F, 1.2F, -0.6F, 1.9F, 1)
         .F(-0.4F, 0.6F, -0.65F, 0.55F, 0.64F, 1.0F, 2)
         .F(0.78F, 0.6F, 1.2F, 1.18F, 0.72F, 1.75F, 4)
         .F(-0.5F, -0.5F, 2.2F, 0.5F, 0.5F, 2.35F, 5)
         .F(0.78F, -0.32F, 2.2F, 1.2F, 0.32F, 2.42F, 5)
         .F(-0.2F, -0.2F, 2.35F, 0.2F, 0.2F, 3.75F, 7)
         .F(-0.48F, -0.48F, 2.36F, 0.48F, 0.48F, 3.0F, 8)
         .F(-0.56F, -0.56F, 3.75F, 0.56F, 0.56F, 4.05F, 5)
         .F(-0.26F, -0.26F, 4.05F, 0.26F, 0.26F, 4.7F, 9)
         .A();
   }

   private static float[] F() {
      return new rk(16).F(-0.53F, -0.53F, 2.35F, 0.53F, 0.53F, 3.75F, 6).A();
   }

   private static float[] v() {
      return new rk(16).a(-0.4F, 0.55F, 0.66F, -0.65F, 1.0F, 3).a(0.78F, 1.18F, 0.74F, 1.2F, 1.75F, 3).A();
   }

   private static float C(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   public static float D(float var0) {
      float var1 = C(3.0F, 6.0F, var0) * (1.0F - C(50.0F, 55.0F, var0));
      float var2 = C(10.0F, 11.5F, var0) * (1.0F - C(25.5F, 27.0F, var0));
      return Math.clamp(var1 * (0.25F + 0.75F * var2), 0.0F, 1.0F);
   }
}
