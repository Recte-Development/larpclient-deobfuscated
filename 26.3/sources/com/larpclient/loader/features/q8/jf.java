package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class jf {
   public static final float e = 0.262F;
   public static final float f = 0.0115F;
   public static final float a = 0.155F;
   private static final float P = 0.012F;
   private static final float q = (float)Math.tan(Math.toRadians(8.0));
   public static final float M = 0.15F;
   public static final float m = 0.155F + 0.262F * q + 0.0115F + 0.09F;
   private static final int s = 96;
   private static final int A = 10;
   private static final int J = 48;
   private static final int d = 12;
   private static final int z = 16776168;
   private static final int V = 16765034;
   private static final int o = 16764757;
   private static final int K = 16757294;
   private static final int W = 16748316;
   private static final float[] t = new float[]{0.0F, 0.012F, 0.026F, 0.046F};
   private static final float[] T = new float[]{0.62F, 0.36F, 0.12F, 0.0F};
   private static final float[] n = new float[]{0.0F, 0.22F, 0.48F, 0.75F, 1.0F};
   private static final float[] h = new float[]{1.0F, 0.72F, 0.32F, 0.08F, 0.0F};
   private static final float[] g = new float[291];
   private static final float[] C = new float[291];
   private static final float[] F = new float[3201];
   private static final int[] X = new int[1067];
   private static final float[] l = new float[13];
   private static final float[] k = new float[13];
   private static final float[] R = new float[291];

   private jf() {
   }

   public static void q(com.larpclient.bh var0, Matrix4f var1, double var2, double var4, double var6) {
      float var8 = (float)var2;
      float var9 = (float)Math.clamp(var4, 0.0, 1.0);
      H(var0, var1, var8, var9);
      Vector3f var10 = var0.viewer(var1, new Vector3f());
      float var11 = 1.0F + 0.07F * (float)Math.sin(var6 * 1.5);
      var0.blend(((com.larpclient.h0.q)null).m);
      J(var0, var1, var8, var9 * var11, var6, var10);
      var0.blend(((com.larpclient.h0.q)null).q);
      Y(var0, var1, var8, var9 * var11, var6, var10);
      var0.blend(((com.larpclient.h0.q)null).m);
   }

   public static void P(com.larpclient.bh var0, Matrix4f var1, double var2, double var4, double var6) {
      float var8 = (float)var2;
      float var9 = (float)Math.clamp(var4, 0.0, 1.0);
      H(var0, var1, var8, var9);
      var0.blend(((com.larpclient.h0.q)null).q);
      Y(var0, var1, var8, var9, var6, var0.viewer(var1, new Vector3f()));
      var0.blend(((com.larpclient.h0.q)null).m);
   }

   private static void H(com.larpclient.bh var0, Matrix4f var1, float var2, float var3) {
      int var10000 = __$h.e;
      int var5 = (int)(var3 * 255.0F) << 24;
      var0.blend(((com.larpclient.h0.q)null).m);
      int var4 = var10000;
      double var11;
      int var10001 = (var11 = var3 - 0.995) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      if (var4 == 0) {
         var10001 = var10001 >= 0 ? 1 : 0;
      }

      var0.solid((var10001 != 0));

      try {
         int var6 = 0;

         while (var6 < 96) {
            int var7 = 0;

            while (true) {
               if (var7 < 10) {
                  c(var0, var1, var2, var5, var6, var7);
                  c(var0, var1, var2, var5, var6 + 1, var7);
                  c(var0, var1, var2, var5, var6 + 1, var7 + 1);
                  if (var4 != 0) {
                     break;
                  }

                  c(var0, var1, var2, var5, var6, var7 + 1);
                  var7++;
                  if (var4 == 0) {
                     continue;
                  }
               }

               var6++;
               break;
            }

            if (var4 != 0) {
               break;
            }
         }
      } finally {
         var0.solid(false);
      }
   }

   private static void c(com.larpclient.bh var0, Matrix4f var1, float var2, int var3, int var4, int var5) {
      int var6 = var4 * 11 + var5;
      int var7 = var6 * 3;
      var0.modelVertex(var1, F[var7] * var2, -0.5F - F[var7 + 1] * var2, F[var7 + 2] * var2, var3 | X[var6]);
   }

   private static float x(int var0, double var1) {
      double var3 = var0 * Math.PI * 2.0 / 96.0;
      return 1.0F + 0.2F * (float)Math.sin(var3 * 3.0 - var1 * 0.9) * (float)Math.sin(var3 * 2.0 + var1 * 0.55);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static void Y(com.larpclient.bh var0, Matrix4f var1, float var2, float var3, double var4, Vector3f var6) {
      int var8 = 0;
      int var7 = __$h.e;

      while (true) {
         float var22;
         float var23;
         int var24;
         if (var8 <= 96) {
            var22 = g[var8 * 3] * var2;
            var23 = -0.5F - g[var8 * 3 + 1] * var2;
            float var11 = g[var8 * 3 + 2] * var2;
            float var12 = var6.x - var22;
            float var13 = var6.y - var23;
            float var14 = var6.z - var11;
            float var15 = C[var8 * 3];
            float var16 = -C[var8 * 3 + 1];
            float var17 = C[var8 * 3 + 2];
            float var18 = var16 * var14 - var17 * var13;
            if (var7 == 0) {
               float var19 = var17 * var12 - var15 * var14;
               float var20 = var15 * var13 - var16 * var12;
               float var21 = (float)Math.sqrt(var18 * var18 + var19 * var19 + var20 * var20);
               if (var7 == 0) {
                  if (var21 < 1.0E-6F) {
                     var18 = 0.0F;
                     var19 = 1.0F;
                     var20 = 0.0F;
                     var21 = 1.0F;
                  }

                  R[var8 * 3] = var18 / var21;
                  R[var8 * 3 + 1] = var19 / var21;
                  R[var8 * 3 + 2] = var20 / var21;
                  var8++;
               }

               if (var7 == 0) {
                  continue;
               }

               var8 = 0;
               if (var8 >= 96) {
                  break;
               }

               float var10000 = R[var8 * 3] * R[var8 * 3 + 3] + R[var8 * 3 + 1] * R[var8 * 3 + 4];
               if (var7 == 0) {
                  var10000 = var10000 + R[var8 * 3 + 2] * R[var8 * 3 + 5] < 0.0F ? -1.0F : 1.0F;
               }

               var22 = var10000;
               var23 = var3 * x(var8, var4);
               var24 = 0;
            } else {
               var22 = var17 < var12 ? -1.0F : 1.0F;
               var23 = var3 * x(var8, var4);
               var24 = 0;
            }
         } else {
            var8 = 0;
            if (var8 >= 96) {
               break;
            }

            float var30 = R[var8 * 3] * R[var8 * 3 + 3] + R[var8 * 3 + 1] * R[var8 * 3 + 4];
            if (var7 == 0) {
               var30 = var30 + R[var8 * 3 + 2] * R[var8 * 3 + 5] < 0.0F ? -1.0F : 1.0F;
            }

            var22 = var30;
            var23 = var3 * x(var8, var4);
            var24 = 0;
         }

         while (true) {
            while (true) {
               if (var24 >= t.length - 1) {
                  var8++;
                  if (var7 != 0) {
                     return;
                  }
                  break;
               }

               float var25 = t[var24] * var2;
               float var26 = t[var24 + 1] * var2;
               int var27 = x(16776168, 16748316, var24 / 3.0F, T[var24] * var23);
               int var28 = x(16776168, 16748316, (var24 + 1) / 3.0F, T[var24 + 1] * var23);
               if (var7 != 0) {
                  if (var7 != 0) {
                     return;
                  }
                  break;
               }

               byte var29 = -1;

               while (true) {
                  if (var29 <= 1) {
                     d(var0, var1, var2, var8, var29 * var25, 1.0F, var27);
                     d(var0, var1, var2, var8, var29 * var26, 1.0F, var28);
                     if (var7 != 0) {
                        break;
                     }

                     d(var0, var1, var2, var8 + 1, var29 * var26, var22, var28);
                     d(var0, var1, var2, var8 + 1, var29 * var25, var22, var27);
                     var29 += 2;
                     if (var7 == 0) {
                        continue;
                     }

                     var24++;
                     break;
                  }

                  var24++;
                  break;
               }

               if (var7 != 0) {
                  var8++;
                  if (var7 != 0) {
                     return;
                  }
                  break;
               }
            }

            if (var8 >= 96) {
               return;
            }

            float var31 = R[var8 * 3] * R[var8 * 3 + 3] + R[var8 * 3 + 1] * R[var8 * 3 + 4];
            if (var7 == 0) {
               var31 = var31 + R[var8 * 3 + 2] * R[var8 * 3 + 5] < 0.0F ? -1.0F : 1.0F;
            }

            var22 = var31;
            var23 = var3 * x(var8, var4);
            var24 = 0;
         }
      }
   }

   private static void d(com.larpclient.bh var0, Matrix4f var1, float var2, int var3, float var4, float var5, int var6) {
      float var7 = var4 * var5;
      var0.modelVertex(
         var1,
         g[var3 * 3] * var2 + R[var3 * 3] * var7,
         -0.5F - g[var3 * 3 + 1] * var2 + R[var3 * 3 + 1] * var7,
         g[var3 * 3 + 2] * var2 + R[var3 * 3 + 2] * var7,
         var6
      );
   }

   private static void J(com.larpclient.bh var0, Matrix4f var1, float var2, float var3, double var4, Vector3f var6) {
      float var8 = 0.0F;
      float var9 = -0.5F - 0.155F * var2;
      float var10 = 0.012F * var2;
      float var11 = var6.x - var8;
      float var12 = var6.y - var9;
      float var13 = var6.z - var10;
      int var7 = __$h.e;
      float var14 = (float)Math.sqrt(var11 * var11 + var12 * var12 + var13 * var13);
      if (var7 == 0) {
         if (var14 < 1.0E-5F) {
            return;
         }

         var11 /= var14;
         var12 /= var14;
         var13 /= var14;
      }

      float var15 = -var13;
      float var16 = var11;
      float var17 = (float)Math.sqrt(var15 * var15 + var16 * var16);
      if (var7 == 0) {
         if (var17 < 1.0E-4F) {
            var15 = 1.0F;
            var16 = 0.0F;
            var17 = 1.0F;
         }

         var15 /= var17;
         var16 /= var17;
      }

      float var18 = -var12 * var16;
      float var19 = var13 * var15 - var11 * var16;
      float var20 = var12 * var15;
      int var21 = 0;

      while (var21 < 48) {
         int var22 = var21 * 96 / 48;
         float var23 = g[var22 * 3] * var2;
         float var24 = -0.5F - g[var22 * 3 + 1] * var2;
         float var25 = g[var22 * 3 + 2] * var2;
         float var26 = var3 * x(var22, var4);
         B(var0, var1, var23, var24, var25, 0.15F * var2, 0.085F * var26, 16757294, 16748316, var15, var16, var18, var19, var20);
         B(var0, var1, var23, var24, var25, 0.0675F * var2, 0.2F * var26, 16764757, 16757294, var15, var16, var18, var19, var20);
         var21++;
         if (var7 != 0) {
            break;
         }
      }
   }

   private static void B(
      com.larpclient.bh var0,
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      int var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      int var15 = 0;
      int var14 = __$h.e;

      while (var15 < n.length - 1) {
         float var16 = n[var15] * var5;
         float var17 = n[var15 + 1] * var5;
         int var18 = x(var7, var8, n[var15], var6 * h[var15]);
         int var19 = x(var7, var8, n[var15 + 1], var6 * h[var15 + 1]);
         int var20 = 0;

         while (true) {
            if (var20 < 12) {
               M(var0, var1, var2, var3, var4, var16, var20, var9, var10, var11, var12, var13, var18);
               if (var14 != 0) {
                  break;
               }

               M(var0, var1, var2, var3, var4, var17, var20, var9, var10, var11, var12, var13, var19);
               M(var0, var1, var2, var3, var4, var17, var20 + 1, var9, var10, var11, var12, var13, var19);
               M(var0, var1, var2, var3, var4, var16, var20 + 1, var9, var10, var11, var12, var13, var18);
               var20++;
               if (var14 == 0) {
                  continue;
               }
            }

            var15++;
            break;
         }

         if (var14 != 0) {
            break;
         }
      }
   }

   private static void M(
      com.larpclient.bh var0,
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      int var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      int var12
   ) {
      float var13 = l[var6] * var5;
      float var14 = k[var6] * var5;
      var0.modelVertex(var1, var2 + var7 * var13 + var9 * var14, var3 + var10 * var14, var4 + var8 * var13 + var11 * var14, var12);
   }

   private static int x(int var0, int var1, float var2, float var3) {
      int var4 = Math.clamp((int)(var3 * 255.0F), 0, 255);
      return var4 << 24 | gb.o(var0, var1, var2) & 16777215;
   }

   static {
      for (int var0 = 0; var0 <= 96; var0++) {
         double var1 = var0 * Math.PI * 2.0 / 96.0;
         float var3 = (float)Math.sin(var1);
         float var4 = (float)(-Math.cos(var1));
         float var5 = var3 * 0.262F;
         float var6 = var4 * 0.262F;
         float var7 = 0.155F - var6 * q;
         g[var0 * 3] = var5;
         g[var0 * 3 + 1] = var7;
         g[var0 * 3 + 2] = var6 + 0.012F;
         float var8 = (float)Math.cos(var1);
         float var9 = (float)Math.sin(var1);
         float var10 = -var9 * q;
         float var11 = (float)Math.sqrt(var8 * var8 + var10 * var10 + var9 * var9);
         C[var0 * 3] = var8 / var11;
         C[var0 * 3 + 1] = var10 / var11;
         C[var0 * 3 + 2] = var9 / var11;

         for (int var12 = 0; var12 <= 10; var12++) {
            double var13 = var12 * Math.PI * 2.0 / 10.0;
            float var15 = (float)Math.cos(var13) * 0.0115F;
            float var16 = (float)Math.sin(var13) * 0.0115F;
            int var17 = (var0 * 11 + var12) * 3;
            F[var17] = var5 + var3 * var15;
            F[var17 + 1] = var7 + var16;
            F[var17 + 2] = var6 + 0.012F + var4 * var15;
            X[var17 / 3] = gb.o(16765034, 16776168, 0.5 + 0.5 * Math.sin(var13));
         }
      }

      for (int var18 = 0; var18 <= 12; var18++) {
         double var19 = var18 * Math.PI * 2.0 / 12.0;
         l[var18] = (float)Math.cos(var19);
         k[var18] = (float)Math.sin(var19);
      }
   }
}
