package com.larpclient;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Arrays;
import org.joml.Matrix3f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class m6 {
   public static final String S = "ak47";
   public static final double y = -1.0;
   public static final double N = 8.0;
   public static final double C = -1.5;
   public static final double X = -2.0;
   public static final double B = 1.2;
   public static final double W = 3.3;
   public static final double G = 0.64;
   public static final float E = -0.11886F;
   public static final float t = -0.77511F;
   public static final float h = -0.04688F;
   public static final float i = -0.11886F;
   public static final float Y = -0.19011F;
   public static final int b = 32;
   public static final int s = 2;
   public static final int Z = 12;
   public static final int L = 8;
   static final float o = 1.0F;
   static final float u = 4.5F;
   static final float I = 1.6F;
   static final float P = 14.0F;
   static final int O = 4;
   static final float Q = 7.0F;
   static final float w = 0.035F;
   private static final float J = 0.03125F;
   private static final float d = 0.0625F;
   private static final int p = 2;
   private static final int R = 4;
   private static  String a;

   private m6() {
   }

   public static float[] X(rr.p var0) {
      float[] var17 = null;
      boolean var1 = k9.p;
      Object var10000 = var0;
      if (!var1) {
         if (var0.parts().size() != 1) {
            throw new IllegalArgumentException(a);
         }

         var10000 = var0.parts().getFirst();
      }

      float[] var2 = ((rr.t)var10000).vertices();
      int var3 = var2.length / 15;
      float[] var4 = new float[var3 * 4 * 8];
      int var5 = 0;
      int var6 = 0;

      while (var6 < var3) {
         int var7;
         int[] var8;
         label98: {
            var7 = var6 * 15;
            var8 = null;
            int var16 = var6 + 1;
            if (!var1) {
               if (var16 >= var3) {
                  break label98;
               }

               var16 = var7 + 15;
            }

            int var9;
            label99: {
               var9 = var16;
               var17 = var2;
               int var10001 = var7;
               if (!var1) {
                  label81: {
                     if (r(var2, var7, var9)) {
                        var17 = var2;
                        if (var1) {
                           break label81;
                        }

                        if (r(var2, var7 + 10, var9 + 5)) {
                           var8 = new int[]{var7, var7 + 5, var7 + 10, var9 + 10};
                           break label98;
                        }
                     }

                     var17 = var2;
                  }

                  if (var1) {
                     break label99;
                  }

                  var10001 = var7;
               }

               if (!r(var17, var10001, var9)) {
                  break label98;
               }

               var17 = var2;
            }

            byte var18 = (byte)(r(var17, var7 + 5, var9 + 10) ? 1 : 0);
            if (!var1) {
               if (var18 == 0) {
                  break label98;
               }

               var18 = 4;
            }

            int[] var19 = new int[var18];
            var19[0] = var9;
            var19[1] = var9 + 5;
            var19[2] = var9 + 10;
            var19[3] = var7 + 10;
            var8 = var19;
         }

         label63: {
            label62: {
               int[] var20 = var8;
               if (!var1) {
                  if (var8 != null) {
                     break label62;
                  }

                  var20 = new int[]{var7, var7 + 5, var7 + 10, var7 + 10};
               }

               var8 = var20;
               if (!var1) {
                  break label63;
               }
            }

            var6++;
         }

         float[] var15 = C(var2, var8[0], var8[1], var8[2]);
         int[] var10 = var8;
         int var11 = var10.length;
         int var12 = 0;

         while (true) {
            if (var12 < var11) {
               int var13 = var10[var12];
               int var14 = var5++ * 8;
               System.arraycopy(var2, var13, var4, var14, 5);
               System.arraycopy(var15, 0, var4, var14 + 5, 3);
               if (var1) {
                  break;
               }

               var12++;
               if (!var1) {
                  continue;
               }
            }

            var6++;
            break;
         }

         if (var1) {
            break;
         }
      }

      return Arrays.copyOf(var4, var5 * 8);
   }

   private static boolean r(float[] var0, int var1, int var2) {
      boolean var3;
      float[] var5;
      float var10000;
      label34: {
         var3 = k9.p;
         var10000 = var0[var1];
         float var10001 = var0[var2];
         if (!var3) {
            if (var10000 != var10001) {
               return false;
            }

            var10000 = var0[var1 + 1];
            var5 = var0;
            if (var3) {
               break label34;
            }

            var10001 = var0[var2 + 1];
         }

         if (var10000 != var10001) {
            return false;
         }

         var10000 = var0[var1 + 2];
         var5 = var0;
      }

      float var6;
      int var4 = (var6 = var10000 - var5[var2 + 2]) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
      return (boolean)(((var3 ? (var4 != 0) : !(var4 != 0)) ? 1 : 0) != 0);
   }

   private static float[] C(float[] var0, int var1, int var2, int var3) {
      boolean var10000 = k9.p;
      Vector3f var5 = new Vector3f(var0[var2] - var0[var1], var0[var2 + 1] - var0[var1 + 1], var0[var2 + 2] - var0[var1 + 2])
         .cross(var0[var3] - var0[var1], var0[var3 + 1] - var0[var1 + 1], var0[var3 + 2] - var0[var1 + 2]);
      boolean var4 = var10000;
      if (!var4) {
         if (var5.lengthSquared() < 1.0E-20F) {
            return new float[]{0.0F, -1.0F, 0.0F};
         }

         var5.normalize();
      }

      return new float[]{var5.x, var5.y, var5.z};
   }

   public static void t(PoseStack var0, boolean var1, double var2, double var4, double var6, double var8) {
      label11: {
         boolean var10 = k9.p;
         if (var1) {
            var0.translate(-0.0625, 0.5, -0.09375);
            rc.q(var0, new Quaternionf().rotationZYX((float)var6, (float)var4, (float)var2));
            if (!var10) {
               break label11;
            }
         }

         var0.translate(-0.125, 0.075, 0.20625);
         rc.q(var0, a());
      }

      var0.scale((float)var8, (float)var8, (float)var8);
   }

   public static Quaternionf a() {
      float var0 = (float)Math.sin(0.64);
      float var1 = (float)Math.cos(0.64);
      return new Quaternionf().setFromNormalized(new Matrix3f(0.0F, 0.0F, 1.0F, -var1, var0, 0.0F, -var0, -var1, 0.0F));
   }

   public static int E(float var0, int var1) {
      boolean var2 = k9.p;
      float var10000 = var0;
      if (!var2) {
         if (!(var0 >= 0.0F)) {
            return -1;
         }

         var10000 = var0 * 32.0F / 2.0F;
      }

      int var3 = (int)Math.floor(var10000) - var1;
      int var4 = var3;
      if (!var2) {
         if (var3 < 0) {
            return -1;
         }

         var4 = var3;
      }

      if (var2) {
         return var4;
      } else {
         return var4 < 12 ? var3 : -1;
      }
   }

   public static float g(float var0, int var1) {
      return var0 * 32.0F - var1 * 2;
   }

   public static float[] f(float var0) {
      boolean var1;
      m6.q var2;
      int var30;
      boolean var10000 = k9.p;
      var2 = new m6.q();
      int var3 = E(var0, 0);
      var1 = var10000;
      var30 = var3;
      label41:
      if (!var1) {
         if (var3 >= 0) {
            float var4 = g(var0, var3);
            float var32;
            var30 = (var32 = var4 - 1.0F) == 0.0F ? 0 : (var32 < 0.0F ? -1 : 1);
            if (var1) {
               break label41;
            }

            if (var30 < 0) {
               float var5 = (float)Math.sqrt(1.0F - var4 / 1.0F);
               float var6 = 0.3F * var5;
               float var7 = 0.085F * var5;
               float var8 = 0.5F;
               float var9 = 1.0F;
               float var10 = -0.78511F;
               float var11 = var10 - var6;
               var2.s(
                  new float[]{-var7, -0.11886F, var10, var8, 0.0F},
                  new float[]{var7, -0.11886F, var10, var8, 1.0F},
                  new float[]{var7, -0.11886F, var11, var9, 1.0F},
                  new float[]{-var7, -0.11886F, var11, var9, 0.0F}
               );
               var2.s(
                  new float[]{0.0F, -0.11886F - var7, var10, var8, 0.0F},
                  new float[]{0.0F, -0.11886F + var7, var10, var8, 1.0F},
                  new float[]{0.0F, -0.11886F + var7, var11, var9, 1.0F},
                  new float[]{0.0F, -0.11886F - var7, var11, var9, 0.0F}
               );
               double var12 = var3 * 1.1;
               float var14 = var7 * 1.5F;
               float var15 = (float)Math.cos(var12) * var14;
               float var16 = (float)Math.sin(var12) * var14;
               float var17 = var10 - 0.02F;
               var2.s(
                  new float[]{-var15 + var16, -0.11886F - var16 - var15, var17, var8, 0.0F},
                  new float[]{var15 + var16, -0.11886F + var16 - var15, var17, var9, 0.0F},
                  new float[]{var15 - var16, -0.11886F + var16 + var15, var17, var9, 1.0F},
                  new float[]{-var15 - var16, -0.11886F - var16 + var15, var17, var8, 1.0F}
               );
            }
         }

         var30 = 0;
      }

      int var18 = var30;

      while (var18 < 2) {
         int var19 = E(var0, var18);
         label30:
         if (var19 >= 0) {
            float var20 = g(var0, var19) * 4.5F;
            float var21 = Math.max(0.0F, var20 - 1.6F);
            float var31 = var21;
            float var10001 = 14.0F;
            if (!var1) {
               if (var21 >= 14.0F) {
                  break label30;
               }

               var31 = (float)Math.sin(var19 * 2.39);
               var10001 = 0.022F;
            }

            float var22 = var31 * var10001;
            float var23 = (float)Math.sin(var19 * 1.71 + 1.0) * 0.018F;
            Vector3f var24 = new Vector3f(var22, var23, -1.0F).normalize();
            float var25 = 0.018F;
            float var26 = 0.15625F;
            float var13 = 0.015625F;
            float var27 = 0.484375F;
            float[] var28 = p(var24, var21);
            float[] var29 = p(var24, Math.min(var20, 14.0F));
            var2.s(
               new float[]{var28[0] - var25, var28[1], var28[2], var13, var26},
               new float[]{var28[0] + var25, var28[1], var28[2], var13, var26},
               new float[]{var29[0] + var25, var29[1], var29[2], var27, var26},
               new float[]{var29[0] - var25, var29[1], var29[2], var27, var26}
            );
            var2.s(
               new float[]{var28[0], var28[1] - var25, var28[2], var13, var26},
               new float[]{var28[0], var28[1] + var25, var28[2], var13, var26},
               new float[]{var29[0], var29[1] + var25, var29[2], var27, var26},
               new float[]{var29[0], var29[1] - var25, var29[2], var27, var26}
            );
         }

         var18++;
         if (var1) {
            break;
         }
      }

      return var2.O();
   }

   private static float[] p(Vector3f var0, float var1) {
      return new float[]{var0.x * var1, -0.11886F + var0.y * var1, -0.77511F + var0.z * var1};
   }

   public static float[] o(float var0, Vector3f var1) {
      boolean var10000 = k9.p;
      m6.q var3 = new m6.q();
      boolean var2 = var10000;
      int var4 = 0;

      while (var4 < 4) {
         int var5 = E(var0, var4);
         label23:
         if (var5 >= 0) {
            float var6 = g(var0, var5);
            float var10 = var6;
            if (!var2) {
               if (var6 >= 7.0F) {
                  break label23;
               }

               var10 = (float)Math.sin(var5 * 3.7) * 0.008F;
            }

            float var7 = var10;
            Vector3f var8 = new Vector3f(-0.04688F, -0.11886F, -0.19011F)
               .add(new Vector3f(-0.055F + var7, -0.045F, 0.012F).mul(var6))
               .add(new Vector3f(var1).mul(0.0175F * var6 * var6));
            Quaternionf var9 = new Quaternionf().rotationXYZ(var6 * 0.9F + var5, var6 * 1.3F, var5 * 0.7F);
            D(var3, var8, var9, 0.011F, 0.011F, 0.028F, 0.28125F);
         }

         var4++;
         if (var2) {
            break;
         }
      }

      return var3.O();
   }

   private static void D(m6.q var0, Vector3f var1, Quaternionf var2, float var3, float var4, float var5, float var6) {
      int var26 = 0;
      float[][] var8 = new float[][]{{1.0F, 0.0F, 0.0F}, {-1.0F, 0.0F, 0.0F}, {0.0F, 1.0F, 0.0F}, {0.0F, -1.0F, 0.0F}, {0.0F, 0.0F, 1.0F}, {0.0F, 0.0F, -1.0F}};
      boolean var7 = k9.p;
      float[] var9 = new float[]{var3, var4, var5};
      float[][] var10 = var8;
      int var11 = var10.length;
      int var12 = 0;

      while (var12 < var11) {
         float[][] var10000 = var10;

         label60:
         while (true) {
            float[] var13;
            label58: {
               var13 = var10000[var12];
               float[] var25 = var13;
               byte var10001 = 0;
               if (!var7) {
                  if (var13[0] != 0.0F) {
                     var26 = 0;
                     break label58;
                  }

                  var25 = var13;
                  var10001 = 1;
               }

               float var29;
               var26 = (var29 = var25[var10001] - 0.0F) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1);
               if (!var7) {
                  var26 = var26 != 0 ? 1 : 2;
               }
            }

            int var14 = var26;
            int var15 = (var14 + 1) % 3;
            int var16 = (var14 + 2) % 3;
            float var17 = var13[var14];
            float var18 = (var14 == 2 ? 1.5F : 0.5F) * 0.03125F;
            float[][] var19 = new float[4][];
            float[][] var20 = new float[][]{{-1.0F, -1.0F}, {1.0F, -1.0F}, {1.0F, 1.0F}, {-1.0F, 1.0F}};
            int var21 = 0;

            while (var21 < 4) {
               var10000 = var20;
               if (var7) {
                  continue label60;
               }

               int var28;
               label48: {
                  float var30;
                  var28 = (var30 = var17 - 0.0F) == 0.0F ? 0 : (var30 < 0.0F ? -1 : 1);
                  if (!var7) {
                     if (var28 > 0) {
                        var28 = var21;
                        break label48;
                     }

                     var28 = 3;
                  }

                  var28 -= var21;
               }

               float[] var22 = var20[var28];
               Vector3f var23 = new Vector3f();
               var23.setComponent(var14, var17 * var9[var14]);
               var23.setComponent(var15, var22[0] * var9[var15]);
               var23.setComponent(var16, var22[1] * var9[var16]);
               var2.transform(var23).add(var1);
               var19[var21] = new float[]{var23.x, var23.y, var23.z, var18, var6};
               var21++;
               if (var7) {
                  break;
               }
            }

            Vector3f var24 = var2.transform(new Vector3f(var13[0], var13[1], var13[2]));
            var0.z(var19, var24);
            var12++;
            if (var7) {
               return;
            }
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static final class q {
      private float[] H = new float[512];
      private int y;

      void s(float[] var1, float[] var2, float[] var3, float[] var4) {
         this.z(new float[][]{var1, var2, var3, var4}, null);
         this.z(new float[][]{var4, var3, var2, var1}, null);
      }

      void z(float[][] var1, Vector3f var2) {
         boolean var3;
         label47: {
            var3 = k9.p;
            Vector3f var10000 = var2;
            if (!var3) {
               if (var2 != null) {
                  break label47;
               }

               var10000 = new Vector3f(var1[1][0] - var1[0][0], var1[1][1] - var1[0][1], var1[1][2] - var1[0][2])
                  .cross(var1[2][0] - var1[0][0], var1[2][1] - var1[0][1], var1[2][2] - var1[0][2]);
            }

            label38: {
               Vector3f var4 = var10000;
               var10000 = var4;
               if (!var3) {
                  if (var4.lengthSquared() < 1.0E-20F) {
                     var10000 = new Vector3f(0.0F, -1.0F, 0.0F);
                     break label38;
                  }

                  var10000 = var4;
               }

               var10000 = var10000.normalize();
            }

            var2 = var10000;
         }

         label32: {
            m6.q var11 = this;
            if (!var3) {
               if (this.y + 32 <= this.H.length) {
                  break label32;
               }

               var11 = this;
            }

            var11.H = Arrays.copyOf(this.H, this.H.length * 2);
         }

         for (float[] var7 : var1) {
            System.arraycopy(var7, 0, this.H, this.y, 5);
            this.H[this.y + 5] = var2.x;
            this.H[this.y + 6] = var2.y;
            this.H[this.y + 7] = var2.z;
            this.y += 8;
            if (var3) {
               break;
            }
         }
      }

      float[] O() {
         return Arrays.copyOf(this.H, this.y);
      }
   }
}
