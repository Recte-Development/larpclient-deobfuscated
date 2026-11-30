package com.larpclient.loader.features.q8;

import com.larpclient.rc;
import com.larpclient.loader.pt;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class jj {
   public static final float B = 0.72F;
   public static final float N = (float)Math.toRadians(70.0);

   public static float X(pt var0) {
      return var0 == pt.G ? Float.NaN : N;
   }

   public static float o(pt var0) {
      return switch (var0) {
         case N, l, q, G -> 7.5F;
         default -> 8.0F;
      };
   }

   public static float U(pt var0) {
      return 0.0F;
   }

   public static Quaternionf X(bh var0, pt var1) {
      int var2;
      Quaternionf var6;
      Vector3f var9;
      Vector3f var10;
      Quaternionf var12;
      Vector3f var15;
      label29: {
         float var3 = X(var1);
         int var10000 = __$h.e;
         float[] var4 = var0.root().idle()[0];
         float[] var5 = var0.arm().idle()[0];
         var2 = var10000;
         var6 = new Quaternionf(var5[3], var5[4], var5[5], var5[6]);
         Quaternionf var7 = new Quaternionf().rotateZ(0.1F);
         Vector3f var8 = new Quaternionf(var4[3], var4[4], var4[5], var4[6]).transform(new Vector3f(0.0F, 1.0F, 0.0F));
         var9 = var6.transform(var7.transform(new Vector3f(0.0F, 1.0F, 0.0F)));
         var10 = var6.transform(var7.transform(new Vector3f(1.0F, 0.0F, 0.0F)));
         Vector3f var11 = new Vector3f(var9).cross(var8);
         var12 = new Quaternionf();
         if (var2 == 0) {
            if (!Float.isNaN(var3)) {
               var15 = var11;
               if (var2 != 0) {
                  break label29;
               }

               if (var11.lengthSquared() > 1.0E-8F) {
                  var12.fromAxisAngleRad(var11.normalize(), (float)Math.acos(Math.clamp(var9.dot(var8), -1.0F, 1.0F)) - var3);
               }
            }

            var12.transform(var9);
            var12.transform(var10);
         }

         var15 = new Vector3f(var8).fma(-var8.dot(var9), var9).normalize();
      }

      Vector3f var13 = var15;
      if (var2 == 0 && var10.dot(var13) < 0.0F) {
         var10.negate();
      }

      Quaternionf var14 = new Quaternionf().fromAxisAngleRad(var9, (float)Math.atan2(new Vector3f(var10).cross(var13).dot(var9), var10.dot(var13)));
      return new Quaternionf(var6).conjugate().mul(var14).mul(var12).mul(var6).normalize();
   }

   public static float r(pt var0) {
      return switch (var0) {
         case N -> -0.03F;
         case l -> -0.07F;
         case q -> -0.09F;
         default -> 0.0F;
      };
   }

   public static Vector3f N(bh var0, pt var1, Quaternionf var2, float var3) {
      float[] var4 = var0.root().idle()[0];
      float[] var5 = var0.arm().idle()[0];
      Vector3f var6 = new Quaternionf(var4[3], var4[4], var4[5], var4[6]).transform(new Vector3f(0.0F, r(var1) * var0.scale() * var3, 0.0F));
      return new Quaternionf(var5[3], var5[4], var5[5], var5[6]).mul(var2).conjugate().transform(var6);
   }

   public static void w(PoseStack var0, pt var1, int var2, boolean var3) {
      double var4 = var3 ? -0.5 : -1.0;
      double var6 = o(var1);
      var0.translate(
         var2 * (5.0 - var4 * Math.cos(0.1) + var6 * Math.sin(0.1)) / 16.0, -(2.0 + var4 * Math.sin(0.1) + var6 * Math.cos(0.1)) / 16.0, -U(var1) / 16.0F
      );
   }

   public static Matrix4f I(Matrix4f var0, pt var1, int var2, boolean var3) {
      PoseStack var4 = new PoseStack();
      rc.a(var4, var0);
      var4.scale(0.72F, 0.72F, 0.72F);
      w(var4, var1, var2, var3);
      var4.translate(var2 * -5 / 16.0F, 0.125F, 0.0F);
      rc.q(var4, Axis.ZP.rotation(var2 * 0.1F));
      return new Matrix4f(var4.last().pose());
   }

   private jj() {
   }
}
