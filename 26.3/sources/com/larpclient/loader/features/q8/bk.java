package com.larpclient.loader.features.q8;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.world.entity.Avatar;

final class bk {
   static final float E = 0.05F;
   static final float o = 0.12F;
   static final float I = 0.5F;
   static final float F = 1.2F;
   static final float V = 22.0F;
   static final float R = 40.0F;
   static final float v = 3.1F;
   static final float b = 0.17F;
   static final float n = 3.5F;
   static final float D = 0.24F;
   static final float c = 1.1F;
   static final float f = 0.8F;
   static final float S = 1.1F;
   static final float t = 0.55F;
   static final float L = 0.6662F;
   private static final int W = 10;
   private static final double s = 2.0;
   private static final Map<Avatar, bk> d = new WeakHashMap<>();
   final bk.q Z = new bk.q(3.1F, 0.17F);
   final bk.q A = new bk.q(3.1F, 0.17F);
   final bk.q h = new bk.q(3.5F, 0.24F);
   final bk.q a = new bk.q(3.5F, 0.24F);
   private final bk.q[] y = new bk.q[]{this.Z, this.A, this.h, this.a};
   private boolean u;
   private int m;
   private int Q;
   private float w;
   private float U;
   private float C;
   private float X;

   static void q(Avatar var0, float var1, float var2, float[] var3) {
      bk var4 = d.computeIfAbsent(var0, var0x -> new bk());
      var4.t(var0);
      var4.A(var1, var2, var3);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void t(Avatar var1) {
      int var18 = 0;
      int var19 = 0;
      int var3;
      double var4;
      double var6;
      double var8;
      bk var17;
      label77: {
         int var2;
         label78: {
            label79: {
               var3 = var1.tickCount;
               int var10000 = __$h.e;
               var4 = var1.getX() - var1.xo;
               var2 = var10000;
               var6 = var1.getY() - var1.yo;
               var8 = var1.getZ() - var1.zo;
               var17 = this;
               if (var2 == 0) {
                  if (this.u) {
                     var18 = var3;
                     if (var2 != 0) {
                        break label79;
                     }

                     if (var3 >= this.m) {
                        var18 = var3;
                        if (var2 != 0) {
                           break label79;
                        }

                        if (var3 - this.m <= 10) {
                           double var21;
                           var19 = (var21 = var4 * var4 + var6 * var6 + var8 * var8 - 4.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
                           if (var2 != 0) {
                              break label78;
                           }

                           if (var19 <= 0) {
                              var19 = var3;
                              break label78;
                           }
                        }
                     }
                  }

                  var17 = this;
               }

               if (var2 != 0) {
                  break label77;
               }

               var18 = (var17.u ? 1 : 0);
            }

            if (var18 != 0 && var3 == this.m) {
               return;
            }

            var17 = this;
            break label77;
         }

         if (var2 == 0) {
            if (var19 == this.m) {
               return;
            }

            var19 = this.m;
         }

         while (var19 < var3 - 1) {
            this.O();
            this.m++;
            if (var2 != 0) {
               break;
            }

            var19 = this.m;
         }

         float var10 = (float)Math.toRadians(var1.yBodyRot);
         float var11 = (float)(-var4 * Math.sin(var10) + var8 * Math.cos(var10));
         float var12 = Z(var1);
         float var13 = var1.isCrouching() ? -1.2F : 0.0F;
         float var14 = 1.92F * (float)var6 + (var12 - this.C) + (var13 - this.X);
         float var15 = 1.92F * var11;
         int var20 = var1.hurtTime;
         if (var2 == 0) {
            var20 = var1.hurtTime > this.Q ? 1 : 0;
         }

         int var16 = var20;
         this.Q = var1.hurtTime;
         this.C = var12;
         this.X = var13;
         this.p(var14, var15, (var16 != 0));
         this.m = var3;
         return;
      }

      var17.u(var3, var1, var4, var6, var8);
   }

   private void u(int var1, Avatar var2, double var3, double var5, double var7) {
      this.u = true;
      int var10000 = __$h.e;
      this.m = var1;
      this.Q = var2.hurtTime;
      int var9 = var10000;
      bk var15 = this;
      float var10001 = Z(var2);
      if (var9 == 0) {
         this.C = var10001;
         var15 = this;
         var10001 = var2.isCrouching() ? -1.2F : 0.0F;
      }

      var15.X = var10001;
      float var10 = (float)Math.toRadians(var2.yBodyRot);
      this.w = 1.92F * (float)var5;
      this.U = 1.92F * (float)(-var3 * Math.sin(var10) + var7 * Math.cos(var10));

      for (bk.q var14 : this.y) {
         var14.U();
         if (var9 != 0) {
            break;
         }
      }
   }

   private static float Z(Avatar var0) {
      return 0.5F * Math.min(1.0F, var0.walkAnimation.speed()) * Math.abs((float)Math.sin(var0.walkAnimation.position() * 0.6662F));
   }

   void p(float var1, float var2, boolean var3) {
      int var4 = __$h.e;
      this.O();
      if (var4 == 0) {
         A(this.Z, this.h, var1 - this.w);
         A(this.A, this.a, var2 - this.U);
         this.w = var1;
         this.U = var2;
         if (!var3) {
            return;
         }

         this.Z.k += 22.0F;
         this.h.k += 22.0F;
         this.A.k -= 11.0F;
      }

      this.a.k += 11.0F;
   }

   private void O() {
      bk.q[] var2 = this.y;
      int var3 = var2.length;
      int var1 = __$h.e;
      int var4 = 0;

      while (var4 < var3) {
         bk.q var5 = var2[var4];
         var5.F(0.05F);
         var4++;
         if (var1 != 0) {
            break;
         }
      }
   }

   private static void A(bk.q var0, bk.q var1, float var2) {
      float var3 = Math.clamp(-var2 / 0.05F, -40.0F, 40.0F);
      var0.k += var3;
      var1.k += var3;
   }

   void A(float var1, float var2, float[] var3) {
      float var4 = Math.clamp(var1, 0.0F, 1.0F) * 0.05F;
      var3[0] = m(this.Z.j(var4), 1.1F, var2);
      var3[1] = m(this.A.j(var4), 0.8F, var2);
      var3[2] = m(this.h.j(var4), 1.1F, var2);
      var3[3] = m(this.a.j(var4), 0.55F, var2);
   }

   static float m(float var0, float var1, float var2) {
      return var2 * var1 * (float)Math.tanh(var0 / var1);
   }

   static final class q {
      final float d;
      final float v;
      final float n;
      float H;
      float k;

      q(float var1, float var2) {
         this.d = (float)((Math.PI * 2) * var1);
         this.v = var2;
         this.n = this.d * (float)Math.sqrt(1.0F - var2 * var2);
      }

      float j(float var1) {
         float var2 = this.v * this.d;
         float var3 = (float)Math.exp(-var2 * var1);
         return var3 * (this.H * (float)Math.cos(this.n * var1) + (this.k + var2 * this.H) / this.n * (float)Math.sin(this.n * var1));
      }

      void F(float var1) {
         int var10000 = __$h.e;
         float var3 = this.v * this.d;
         float var4 = (float)Math.exp(-var3 * var1);
         float var5 = (float)Math.cos(this.n * var1);
         float var6 = (float)Math.sin(this.n * var1);
         float var7 = var4 * (this.H * var5 + (this.k + var3 * this.H) / this.n * var6);
         int var2 = var10000;
         float var8 = var4 * (this.k * var5 - (var3 * this.k + this.d * this.d * this.H) / this.n * var6);
         bk.q var9 = this;
         if (var2 == 0) {
            this.H = var7;
            this.k = var8;
            if (!(Math.abs(this.H) < 1.0E-4F)) {
               return;
            }

            var9 = this;
         }

         if (var2 == 0) {
            if (!(Math.abs(var9.k) < 0.001F)) {
               return;
            }

            var9 = this;
         }

         var9.H = this.k = 0.0F;
      }

      void U() {
         this.H = this.k = 0.0F;
      }
   }
}
