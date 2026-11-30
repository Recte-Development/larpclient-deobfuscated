package com.larpclient.loader.features.q8;

import org.joml.Vector2f;
import org.joml.Vector3f;

public final class mo {
   private static final double b = 19.0;
   private static final double P = 6.0;
   private static final double A = 1.2;
   static final float o = 0.095F;
   static final float W = 0.55F;
   private static final float T = -0.8F;
   private static final float E = 0.6F;
   private Object r;
   private boolean g;
   private int w;
   private double a;
   private double F;
   private double H;

   public void L() {
      this.r = null;
      this.g = false;
      this.F = this.H = 0.0;
   }

   public float H(Object var1, boolean var2, int var3, double var4) {
      int var6 = __$h.e;
      int var7 = var1 != this.r ? 1 : 0;
      int var10000 = var7;
      if (var6 == 0) {
         if (var7 != 0) {
            this.L();
            this.r = var1;
         }

         var10000 = (var2 ? 1 : 0);
      }

      label78: {
         label77: {
            label82: {
               if (var6 == 0) {
                  if (var10000 == 0) {
                     break label82;
                  }

                  var10000 = var7;
               }

               if (var6 == 0) {
                  if (var10000 != 0) {
                     if (var3 <= 0) {
                        break label77;
                     }
                     break label82;
                  }

                  var10000 = (this.g ? 1 : 0);
               }

               if (var6 != 0) {
                  break label78;
               }

               if (var10000 == 0) {
                  break label77;
               }

               var10000 = var3;
               if (var6 != 0) {
                  break label78;
               }

               if (var3 < this.w) {
                  break label77;
               }
            }

            var10000 = 0;
            break label78;
         }

         var10000 = 1;
      }

      double var11;
      double var13;
      int var8 = var10000;
      this.g = (boolean)var2;
      this.w = var3;
      double var9 = Math.max(0.0, var4 - this.a);
      var11 = 0.0;
      var13 = 0.0;
      double var25;
      var10000 = (var25 = var9 - 1.2) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
      label56:
      if (var6 == 0) {
         label54:
         if (var10000 < 0) {
            double var24 = this.F;
            if (var6 == 0) {
               if (this.F == 0.0) {
                  double var26;
                  var10000 = (var26 = this.H - 0.0) == 0.0 ? 0 : (var26 < 0.0 ? -1 : 1);
                  if (var6 != 0) {
                     break label56;
                  }

                  if (var10000 == 0) {
                     break label54;
                  }
               }

               var24 = Math.exp(-6.0 * var9);
            }

            double var15 = var24;
            double var17 = Math.cos(19.0 * var9);
            double var19 = Math.sin(19.0 * var9);
            double var21 = (this.H + 6.0 * this.F) / 19.0;
            var11 = var15 * (this.F * var17 + var21 * var19);
            var13 = var15 * 19.0 * (var21 * var17 - this.F * var19) - 6.0 * var11;
         }

         var10000 = var8;
      }

      if (var10000 != 0) {
         this.F = var11;
         this.H = Math.clamp(var13 + 34.0, -42.0, 42.0);
         this.a = var4;
      }

      return (float)Math.clamp(var11, -1.2, 1.2);
   }

   static Vector2f N(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - 0.025F) / 0.6F, 0.0F, 1.0F);
      float var4 = -0.8F * var0 + 0.62F * var3 * (float)Math.sin(var1 - 0.7F);
      float var5 = 0.6F * var0 + 0.27F * var3 * (float)Math.sin(var1 * 2.0F - 1.1F);
      return new Vector2f(var4, var5);
   }

   static void I(float var0, float var1, float var2, Vector3f var3, Vector3f var4) {
      int var5 = __$h.e;
      float var10000 = var3.y;
      if (var5 == 0) {
         if (var3.y <= 0.095F) {
            return;
         }

         var10000 = var0;
      }

      if (var5 == 0) {
         if (var10000 < 1.0E-5F) {
            return;
         }

         var10000 = var3.y - 0.095F;
      }

      float var6 = var10000;
      float var7 = var0 * var6;
      float var8 = (float)Math.sin(var7);
      float var9 = (float)Math.cos(var7);
      float var10 = (float)Math.sin(var7 * 0.5F);
      float var11 = var1 * var3.x + var2 * var3.z;
      float var12 = 2.0F * var10 * var10 / var0 + var11 * (var9 - 1.0F);
      var3.set(var3.x + var1 * var12, 0.095F + var8 / var0 - var11 * var8, var3.z + var2 * var12);
      float var13 = var1 * var4.x + var2 * var4.z;
      float var14 = var4.y / (1.0F - var0 * var11);
      float var15 = var14 * var8 + var13 * (var9 - 1.0F);
      var4.set(var4.x + var1 * var15, var14 * var9 - var13 * var8, var4.z + var2 * var15).normalize();
   }
}
