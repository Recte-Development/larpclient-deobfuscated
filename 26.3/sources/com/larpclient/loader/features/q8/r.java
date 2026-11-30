package com.larpclient.loader.features.q8;

import com.larpclient.loader.pt;
import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class r {
   public static final double x = 0.08;
   private bh R;
   private int S;
   private int u;
   private float h;
   private double y = Double.NaN;
   private double M = Double.NEGATIVE_INFINITY;
   private Matrix4f[] n;
   private Matrix4f[] s;

   public void h() {
      this.R = null;
      this.n = this.s = null;
      this.y = Double.NaN;
      this.M = Double.NEGATIVE_INFINITY;
   }

   public Matrix4f[] O(bh var1, pt var2, _e.f var3, int var4, float var5, double var6) {
      int var8;
      int var19;
      label127: {
         label130: {
            var8 = __$h.e;
            r var10000 = this;
            if (var8 == 0) {
               if (this.R != var1) {
                  break label130;
               }

               var10000 = this;
            }

            var19 = var10000.S;
            if (var8 != 0) {
               break label127;
            }

            if (var10000.S == var4) {
               float var22;
               var19 = (var22 = this.h - var5) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
               if (var8 != 0) {
                  break label127;
               }

               if (var19 == 0) {
                  var19 = (Double.isFinite(var6) ? 1 : 0);
                  if (var8 != 0) {
                     break label127;
                  }

                  if (var19 != 0) {
                     var19 = (Double.isFinite(this.y) ? 1 : 0);
                     if (var8 != 0) {
                        break label127;
                     }

                     if (var19 != 0) {
                        double var23;
                        var19 = (var23 = var6 - this.y) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
                        if (var8 != 0) {
                           break label127;
                        }

                        if (var19 >= 0) {
                           double var24;
                           var19 = (var24 = var6 - this.y - 0.5) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
                           if (var8 != 0) {
                              break label127;
                           }

                           if (var19 <= 0) {
                              var19 = 0;
                              break label127;
                           }
                        }
                     }
                  }
               }
            }
         }

         var19 = 1;
      }

      label131: {
         int var9 = var19;
         var19 = var9;
         if (var8 == 0) {
            if (var9 != 0) {
               this.h();
               this.R = var1;
               this.S = var4;
               this.h = var5;
               this.n = c(var1.parts().size() + 2);
               this.s = c(this.n.length);
               if (var8 == 0) {
                  break label131;
               }
            }

            var19 = (var3.Q ? 1 : 0);
         }

         label94:
         if (var8 == 0) {
            if (var19 == 0) {
               double var25;
               var19 = (var25 = var6 - this.M - 0.08) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
               if (var8 == 0) {
                  if (var19 >= 0) {
                     break label131;
                  }

                  var19 = var3.z;
               }

               if (var8 != 0) {
                  break label94;
               }

               if (var19 == this.u) {
                  break label131;
               }
            }

            var19 = 0;
         }

         int var10 = var19;

         while (var10 < this.n.length) {
            this.s[var10].set(this.n[var10]);
            if (var8 != 0) {
               break label131;
            }

            var10++;
            if (var8 != 0) {
               break;
            }
         }

         this.M = var6;
      }

      g var16 = g.sample(var1, var2, var3.z, var3.l, var4, var5);
      this.n[0].set(var16.weapon());
      this.n[1].set(var16.arm());
      PoseStack var11 = new PoseStack();
      int var12 = 0;

      while (var12 < var1.parts().size()) {
         var11.pushPose();
         var1.parts().get(var12).transform(var11, var3.z, var3.l, var4);
         this.n[var12 + 2].set(var11.last().pose());
         var11.popPose();
         var12++;
         if (var8 != 0) {
            break;
         }
      }

      float var17 = (float)Math.clamp((var6 - this.M) / 0.08, 0.0, 1.0);
      if (var8 == 0) {
         if (var17 < 1.0F) {
            float var18 = 1.0F - (1.0F - var17) * (1.0F - var17);
            Matrix4f var13 = new Matrix4f(this.n[0]).invert().mul(this.n[1]);
            Matrix4f var14 = new Matrix4f(this.s[0]).invert().mul(this.s[1]);
            S(var14, var13, var18);
            S(this.s[0], this.n[0], var18);
            this.n[1].set(this.n[0]).mul(var13);
            int var15 = 2;

            while (var15 < this.n.length) {
               if (var8 != 0) {
                  return this.s;
               }

               S(this.s[var15], this.n[var15], var18);
               var15++;
               if (var8 != 0) {
                  break;
               }
            }
         }

         this.y = var6;
         this.u = var3.z;
      }

      return this.n;
   }

   private static Matrix4f[] c(int var0) {
      Matrix4f[] var2 = new Matrix4f[var0];
      int var3 = 0;
      int var1 = __$h.e;

      Matrix4f[] var10000;
      while (true) {
         if (var3 < var0) {
            var10000 = var2;
            if (var1 != 0) {
               break;
            }

            var2[var3] = new Matrix4f();
            var3++;
            if (var1 == 0) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   private static void S(Matrix4f var0, Matrix4f var1, float var2) {
      Vector3f var3 = var0.getTranslation(new Vector3f()).lerp(var1.getTranslation(new Vector3f()), var2);
      Quaternionf var4 = var0.getUnnormalizedRotation(new Quaternionf()).normalize().slerp(var1.getUnnormalizedRotation(new Quaternionf()).normalize(), var2);
      Vector3f var5 = var0.getScale(new Vector3f()).lerp(var1.getScale(new Vector3f()), var2);
      var1.translationRotateScale(var3, var4, var5);
   }
}
