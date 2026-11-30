package com.larpclient;

import com.larpclient.module.Module;
import org.joml.Matrix4d;
import org.joml.Matrix4fc;
import org.joml.Vector3d;

public final class sa {
   public static final double h = 70.0;

   private sa() {
   }

   public static sa.m T(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = Math.clamp(var8, -70.0, 70.0);
      double[] var14 = new sa.m(0.0, 0.0, 0.0, var6, var12).forward();
      return new sa.m(var0 + var14[0] * var10, var2 + var14[1] * var10, var4 + var14[2] * var10, var6, var12);
   }

   public static sa.m L(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = var0 - var6;
      double var14 = var2 - var8;
      double var16 = var4 - var10;
      double var18 = Math.toDegrees(Math.atan2(-var12, var16));
      double var20 = Math.toDegrees(Math.atan2(-var14, Math.hypot(var12, var16)));
      return new sa.m(var0, var2, var4, var18, Math.clamp(var20, -70.0, 70.0));
   }

   public static sa.m A(double var0, double var2, double var4, double[] var6, double var7, double var9, double var11) {
      double var14 = var0 + var6[0] * var7;
      double var16 = var2 + var6[1] * var7;
      double var18 = var4 + var6[2] * var7;
      int var13 = gw.v;
      sa.m var20 = L(var14, var16, var18, var0, var2, var4);
      int var21 = 0;

      double[] var10000;
      while (true) {
         if (var21 < 5) {
            var10000 = var20.point(var9, var11);
            if (var13 != 0) {
               break;
            }

            double[] var22 = var10000;
            var20 = L(var14 - (var22[0] - var20.x), var16 - (var22[1] - var20.y), var18 - (var22[2] - var20.z), var0, var2, var4);
            var21++;
            if (var13 == 0) {
               continue;
            }
         }

         var10000 = var20.point(var9, var11);
         break;
      }

      double[] var23 = var10000;
      return new sa.m(var14 - (var23[0] - var20.x), var16 - (var23[1] - var20.y), var18 - (var23[2] - var20.z), var20.yaw, var20.pitch);
   }

   public static gr.j c(sa.m var0, double var1, double var3, double var5, double var7, double var9, double var11, Matrix4fc var13, double var14, double var16) {
      double[] var19 = var0.right();
      double[] var20 = var0.up();
      double var21 = var19[0] * var1;
      double var23 = var19[1] * var1;
      double var25 = var19[2] * var1;
      int var18 = gw.v;
      double var27 = -var20[0] * var1;
      double var29 = -var20[1] * var1;
      double var31 = -var20[2] * var1;
      double var33 = var0.x - var7 - var21 * var3 - var27 * var5;
      double var35 = var0.y - var9 - var23 * var3 - var29 * var5;
      double var37 = var0.z - var11 - var25 * var3 - var31 * var5;
      double[] var39 = F(var13, var21, var23, var25, 0.0);
      double[] var40 = F(var13, var27, var29, var31, 0.0);
      double[] var41 = F(var13, var33, var35, var37, 1.0);
      double var42 = var14 / 2.0;
      double var44 = var16 / 2.0;
      gr.j var10000 = new gr.j(
         var42 * (var39[0] + var39[2]),
         var42 * (var40[0] + var40[2]),
         var42 * (var41[0] + var41[2]),
         var44 * (var39[2] - var39[1]),
         var44 * (var40[2] - var40[1]),
         var44 * (var41[2] - var41[1]),
         var39[2],
         var40[2],
         var41[2]
      );
      if (Module.Z) {
         gw.v = ++var18;
      }

      return var10000;
   }

   private static double[] F(Matrix4fc var0, double var1, double var3, double var5, double var7) {
      return new double[]{
         var0.m00() * var1 + var0.m10() * var3 + var0.m20() * var5 + var0.m30() * var7,
         var0.m01() * var1 + var0.m11() * var3 + var0.m21() * var5 + var0.m31() * var7,
         var0.m03() * var1 + var0.m13() * var3 + var0.m23() * var5 + var0.m33() * var7
      };
   }

   public static double[] H(Matrix4fc var0, double var1, double var3, double var5, double var7) {
      int var9 = gw.v;
      Matrix4d var10 = new Matrix4d(var0);
      if (var9 == 0) {
         if (Math.abs(var10.determinant()) < 1.0E-18) {
            return null;
         }

         var10.invert();
      }

      Vector3d var11 = var10.transformProject(var1 / var5 * 2.0 - 1.0, 1.0 - var3 / var7 * 2.0, 0.5, new Vector3d());
      double var12 = var11.length();
      double var10000 = var12;
      if (var9 == 0) {
         if (!(var12 > 1.0E-9)) {
            return null;
         }

         var10000 = var12;
      }

      byte var14 = (byte)(Double.isFinite(var10000) ? 1 : 0);
      if (var9 == 0) {
         if (var14 == 0) {
            return null;
         }

         var14 = 3;
      }

      double[] var15 = new double[var14];
      var15[0] = var11.x / var12;
      var15[1] = var11.y / var12;
      var15[2] = var11.z / var12;
      return var15;
   }

   public record m(double x, double y, double z, double yaw, double pitch) {
      public double[] forward() {
         double var1 = Math.toRadians(this.yaw);
         double var3 = Math.toRadians(this.pitch);
         return new double[]{-Math.sin(var1) * Math.cos(var3), -Math.sin(var3), Math.cos(var1) * Math.cos(var3)};
      }

      public double[] right() {
         double var1 = Math.toRadians(this.yaw);
         return new double[]{-Math.cos(var1), 0.0, -Math.sin(var1)};
      }

      public double[] up() {
         double[] var1 = this.right();
         double[] var2 = this.forward();
         return new double[]{var1[1] * var2[2] - var1[2] * var2[1], var1[2] * var2[0] - var1[0] * var2[2], var1[0] * var2[1] - var1[1] * var2[0]};
      }

      public double[] point(double var1, double var3) {
         double[] var5 = this.right();
         double[] var6 = this.up();
         return new double[]{this.x + var5[0] * var1 + var6[0] * var3, this.y + var5[1] * var1 + var6[1] * var3, this.z + var5[2] * var1 + var6[2] * var3};
      }

      public boolean faces(double var1, double var3, double var5) {
         int var10000 = gw.v;
         double[] var8 = this.forward();
         int var7 = var10000;
         double var10;
         var10000 = (var10 = var8[0] * (this.x - var1) + var8[1] * (this.y - var3) + var8[2] * (this.z - var5) - 0.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
         if (var7 == 0) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return (boolean)(var10000 != 0);
      }

      public double distance(double var1, double var3, double var5) {
         return Math.sqrt((this.x - var1) * (this.x - var1) + (this.y - var3) * (this.y - var3) + (this.z - var5) * (this.z - var5));
      }
   }
}
