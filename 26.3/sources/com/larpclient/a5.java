package com.larpclient;

import com.larpclient.module.Module;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class a5 {
   private static final Vector3f[] Z = new Vector3f[]{new Vector3f(-0.031F, 0.08F, -0.067F), new Vector3f(0.088F, 0.08F, -0.067F)};
   private static final Vector3f[] z = new Vector3f[]{new Vector3f(-0.038F, 0.002F, -0.068F), new Vector3f(0.096F, 0.002F, -0.068F)};
   private static final Vector3f[] U = new Vector3f[]{new Vector3f(0.001F, -0.105F, -0.062F), new Vector3f(0.055F, -0.105F, -0.062F)};
   private static final Vector3f[] E = new Vector3f[]{new Vector3f(-0.001F, -0.194F, -0.067F), new Vector3f(0.057F, -0.194F, -0.067F)};
   private static final float m = 0.002F;
   private static final float M = -0.194F;
   private static final float G = 0.9F;
   private static final float Q = 0.7F;
   private final mu.a X;
   private final mu.a V;
   private final int[] b;
   private final float[] K;
   private final Matrix4f[] F;
   private final Matrix4f[] W;
   private final Vector3f l;
   private final Vector3f N;
   private float A;

   public a5(mu.a var1) {
      boolean var10000 = mp.Z;
      super();
      this.F = new Matrix4f[]{new Matrix4f(), new Matrix4f(), new Matrix4f(), new Matrix4f()};
      this.W = new Matrix4f[]{new Matrix4f(), new Matrix4f(), new Matrix4f(), new Matrix4f()};
      this.l = new Vector3f();
      this.N = new Vector3f();
      boolean var2 = var10000;
      mp.j var3 = mp.O(var1);
      this.X = var1;
      this.V = var3.mesh();
      this.b = var3.joints();
      this.K = (float[])this.V.vertices().clone();
      if (Module.Z) {
         mp.Z = !var2;
      }
   }

   public mu.a g() {
      return this.X;
   }

   public mu.a R() {
      return this.V;
   }

   public float[] P() {
      return this.K;
   }

   private static void f(Matrix4f var0, Matrix4f var1, Vector3f var2, float var3) {
      var0.set(var1).translate(var2).rotateX(var3).translate(-var2.x, -var2.y, -var2.z);
   }

   private static float w(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   public float[] m(float var1, float var2) {
      a5 var30 = null;
      float var4 = Math.clamp(var2, 0.0F, 1.0F);
      float var5 = var1 * 0.6662F;
      float var6 = (float)Math.cos(var5) * var4;
      int var10000 = (com.larpclient.DecompiledValues.integer(mp.Z));
      float var7 = (float)Math.sin(var5) * var4;
      float[] var8 = new float[]{var6 * 0.9F, -var6 * 0.9F};
      boolean var3 = com.larpclient.DecompiledValues.bool(var10000);
      float[] var9 = new float[]{-var6 * 0.7F, var6 * 0.7F};
      float[] var10 = new float[]{Math.max(0.0F, var7) * 0.9F, Math.max(0.0F, -var7) * 0.9F};
      Matrix4f var11 = new Matrix4f();
      int var12 = 0;

      while (var12 < 2) {
         float var25 = -0.3F;
         float var10001 = var4;
         if (!var3) {
            var25 = -0.3F * var4;
            var10001 = var12 == 0 ? Math.max(0.0F, var9[var12]) : 0.0F;
         }

         float var13 = var25 - var10001;
         f(this.F[var12], var11, Z[var12], var9[var12]);
         f(this.W[var12], this.F[var12], z[var12], var13);
         f(this.F[var12 + 2], var11, U[var12], var8[var12]);
         f(this.W[var12 + 2], this.F[var12 + 2], E[var12], var10[var12]);
         var12++;
         if (var3) {
            Module.Z = !Module.Z;
            break;
         }
      }

      float[] var22 = this.V.vertices();
      float var23 = Float.POSITIVE_INFINITY;
      int var14 = 0;

      while (true) {
         if (var14 < this.b.length) {
            var10000 = var14 * 5;
            if (var3) {
               break;
            }

            label78: {
               int var15 = var10000;
               int var16 = this.b[var14];
               float var17 = var22[var15];
               float var18 = var22[var15 + 1];
               float var19 = var22[var15 + 2];
               a5 var27 = this;
               if (!var3) {
                  this.l.set(var17, var18, var19);
                  if (var16 > 0) {
                     var10000 = var16;
                     if (!var3) {
                        var10000 = var16 >= 3 ? 1 : 0;
                     }

                     int var20 = var10000;
                     var10000 = var16 - 1;
                     byte var31 = 2;
                     if (!var3) {
                        var10000 %= 2;
                        var31 = (byte)(var20 != 0 ? 2 : 0);
                     }

                     int var21 = var10000 + var31;
                     this.N.set(this.l);
                     this.F[var21].transformPosition(this.l);
                     this.W[var21].transformPosition(this.N);
                     this.l.lerp(this.N, w(((var20 != 0 ? -0.194F : 0.002F) + 0.013F - var18) / 0.026F));
                     if (var3) {
                        break label78;
                     }

                     if (var20 != 0) {
                        var23 = Math.min(var23, this.l.y);
                     }
                  }

                  this.K[var15] = this.l.x;
                  this.K[var15 + 1] = this.l.y;
                  var27 = this;
               }

               var27.K[var15 + 2] = this.l.z;
               var14++;
            }

            if (!var3) {
               continue;
            }
         }

         this.A = var23 - this.V.minimumY();
         var10000 = 1;
         break;
      }

      var14 = var10000;

      while (true) {
         if (var14 < this.K.length) {
            var30 = this;
            if (var3) {
               break;
            }

            this.K[var14] = this.K[var14] - this.A;
            var14 += 5;
            if (!var3) {
               continue;
            }
         }

         var30 = this;
         break;
      }

      return var30.K;
   }

   public Vector3f W(boolean var1, Vector3f var2) {
      boolean var3 = mp.Z;
      byte var10001 = (byte)(com.larpclient.DecompiledValues.byteValue(var1));
      if (!var3) {
         var10001 = (byte)(var1 != false ? 0 : 1);
      }

      return this.W[var10001].transformPosition(var2).sub(0.0F, this.A, 0.0F);
   }
}
