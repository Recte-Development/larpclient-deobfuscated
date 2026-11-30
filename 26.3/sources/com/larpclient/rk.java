package com.larpclient;

import java.util.ArrayList;
import java.util.List;
import org.joml.Vector3f;

final class rk {
   private final int p;
   private final List<float[]> t = new ArrayList<>();

   rk(int var1) {
      this.p = var1;
   }

   private float m(int var1) {
      return (var1 + 0.5F) / this.p;
   }

   rk p(float var1, float var2, float var3, float var4, int var5, boolean var6, boolean var7) {
      float var8 = 0.0625F;
      var1 *= var8;
      var2 *= var8;
      var3 *= var8;
      var4 *= var8;
      float var9 = this.m(var5);
      float[][] var10 = new float[][]{{1.0F, 0.0F}, {0.0F, 1.0F}, {-1.0F, 0.0F}, {0.0F, -1.0F}};

      for (float[] var14 : var10) {
         float var15 = -var14[1];
         float var16 = var14[0];
         float[][] var17 = new float[][]{
            {(var14[0] + var15) * var2, (var14[1] + var16) * var2, var1},
            {(var14[0] - var15) * var2, (var14[1] - var16) * var2, var1},
            {(var14[0] - var15) * var4, (var14[1] - var16) * var4, var3},
            {(var14[0] + var15) * var4, (var14[1] + var16) * var4, var3}
         };
         this.q(var17, new float[]{var14[0], var14[1], 0.0F}, var9);
      }

      float var22 = Math.signum(var1 - var3);
      if (var6) {
         this.q(new float[][]{{-var2, -var2, var1}, {var2, -var2, var1}, {var2, var2, var1}, {-var2, var2, var1}}, new float[]{0.0F, 0.0F, var22}, var9);
      }

      if (var7) {
         this.q(new float[][]{{-var4, -var4, var3}, {var4, -var4, var3}, {var4, var4, var3}, {-var4, var4, var3}}, new float[]{0.0F, 0.0F, -var22}, var9);
      }

      return this;
   }

   rk F(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      return this.Z(var1, var2, var3, var4, var5, var6, var7, var7);
   }

   rk Z(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      float var9 = 0.0625F;
      var1 *= var9;
      var2 *= var9;
      var3 *= var9;
      var4 *= var9;
      var5 *= var9;
      var6 *= var9;
      float var10 = this.m(var7);
      this.q(new float[][]{{var4, var2, var3}, {var4, var5, var3}, {var4, var5, var6}, {var4, var2, var6}}, new float[]{1.0F, 0.0F, 0.0F}, var10);
      this.q(new float[][]{{var1, var2, var3}, {var1, var5, var3}, {var1, var5, var6}, {var1, var2, var6}}, new float[]{-1.0F, 0.0F, 0.0F}, var10);
      this.q(new float[][]{{var1, var5, var3}, {var4, var5, var3}, {var4, var5, var6}, {var1, var5, var6}}, new float[]{0.0F, 1.0F, 0.0F}, this.m(var8));
      this.q(new float[][]{{var1, var2, var3}, {var4, var2, var3}, {var4, var2, var6}, {var1, var2, var6}}, new float[]{0.0F, -1.0F, 0.0F}, var10);
      this.q(new float[][]{{var1, var2, var6}, {var4, var2, var6}, {var4, var5, var6}, {var1, var5, var6}}, new float[]{0.0F, 0.0F, 1.0F}, var10);
      this.q(new float[][]{{var1, var2, var3}, {var4, var2, var3}, {var4, var5, var3}, {var1, var5, var3}}, new float[]{0.0F, 0.0F, -1.0F}, var10);
      return this;
   }

   rk a(float var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = 0.0625F;
      this.q(
         new float[][]{
            {var1 * var7, var3 * var7, var4 * var7},
            {var2 * var7, var3 * var7, var4 * var7},
            {var2 * var7, var3 * var7, var5 * var7},
            {var1 * var7, var3 * var7, var5 * var7}
         },
         new float[]{0.0F, 1.0F, 0.0F},
         this.m(var6)
      );
      return this;
   }

   private void q(float[][] var1, float[] var2, float var3) {
      Vector3f var4 = new Vector3f(var1[1][0] - var1[0][0], var1[1][1] - var1[0][1], var1[1][2] - var1[0][2])
         .cross(var1[2][0] - var1[0][0], var1[2][1] - var1[0][1], var1[2][2] - var1[0][2]);
      if (var4.dot(var2[0], var2[1], var2[2]) < 0.0F) {
         var1 = new float[][]{var1[3], var1[2], var1[1], var1[0]};
         var4.negate();
      }

      var4.normalize();

      for (float[] var8 : var1) {
         this.t.add(new float[]{var8[0], var8[1], var8[2], var3, 0.5F, var4.x, var4.y, var4.z});
      }
   }

   float[] A() {
      float[] var1 = new float[this.t.size() * 8];

      for (int var2 = 0; var2 < this.t.size(); var2++) {
         System.arraycopy(this.t.get(var2), 0, var1, var2 * 8, 8);
      }

      return var1;
   }
}
