package com.larpclient;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class gd {
   private gd() {
   }

   public static Vec3 H(Vec3 var0, Vec3 var1, Vec3 var2, Vec3 var3, double var4) {
      int var6 = gw.v;
      double var10000 = var4;
      double var10001 = 0.0;
      if (var6 == 0) {
         if (var4 <= 0.0) {
            return var1;
         }

         var10000 = var4;
         var10001 = 1.0;
      }

      return var10000 >= var10001
         ? var2
         : m(var0, var1, var2, var3, var4, Math.sqrt(var0.distanceTo(var1)), Math.sqrt(var1.distanceTo(var2)), Math.sqrt(var2.distanceTo(var3)));
   }

   private static Vec3 m(Vec3 var0, Vec3 var1, Vec3 var2, Vec3 var3, double var4, double var6, double var8, double var10) {
      int var12;
      double var10000;
      label32: {
         var12 = gw.v;
         var10000 = var6;
         double var10001 = 1.0E-6;
         if (var12 == 0) {
            if (var6 < 1.0E-6) {
               return var1.lerp(var2, var4);
            }

            var10000 = var8;
            if (var12 != 0) {
               break label32;
            }

            var10001 = 1.0E-6;
         }

         if (var10000 < var10001) {
            return var1.lerp(var2, var4);
         }

         var10000 = var10;
      }

      if (var12 == 0) {
         if (var10000 < 1.0E-6) {
            return var1.lerp(var2, var4);
         }

         var10000 = var6 + var4 * var8;
      }

      double var13 = var10000;
      double var15 = var13 / var6;
      double var17 = (var13 - var6) / var8;
      double var19 = (var13 - var6 - var8) / var10;
      double var21 = var13 / (var6 + var8);
      double var23 = (var13 - var6) / (var8 + var10);
      return new Vec3(
         x(var0.x, var1.x, var2.x, var3.x, var15, var17, var19, var21, var23),
         x(var0.y, var1.y, var2.y, var3.y, var15, var17, var19, var21, var23),
         x(var0.z, var1.z, var2.z, var3.z, var15, var17, var19, var21, var23)
      );
   }

   private static double x(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
      double var18 = Mth.lerp(var8, var0, var2);
      double var20 = Mth.lerp(var10, var2, var4);
      double var22 = Mth.lerp(var12, var4, var6);
      double var24 = Mth.lerp(var14, var18, var20);
      double var26 = Mth.lerp(var16, var20, var22);
      return Mth.lerp(var10, var24, var26);
   }

   public static final class m {
      final Vec3[] D;
      final Vec3[] S;
      final double[] e;
      final int[] c;
      int s;
      double d = Double.POSITIVE_INFINITY;
      private static  String a;

      public m(int var1) {
         this.D = new Vec3[var1];
         this.S = new Vec3[var1];
         this.e = new double[var1];
         this.c = new int[var1];
      }

      public void D() {
         this.s = 0;
      }

      public int S() {
         return this.s;
      }

      public void j(Vec3 var1, double var2, int var4) {
         int var5 = gw.v;
         gd.m var10000 = this;
         if (var5 == 0) {
            if (this.s == this.D.length) {
               throw new IllegalStateException(a);
            }

            this.D[this.s] = var1;
            this.e[this.s] = var2;
            var10000 = this;
         }

         var10000.c[this.s++] = var4;
      }

      public void M() {
         int var1 = gw.v;
         if (this.s >= 2) {
            double var2 = 0.0;
            int var4 = 1;

            double var10000;
            label46: {
               while (true) {
                  if (var4 < this.s) {
                     var2 += this.D[var4 - 1].distanceTo(this.D[var4]);
                     if (var1 != 0) {
                        break;
                     }

                     var4++;
                     if (var1 == 0) {
                        continue;
                     }
                  }

                  var10000 = var2;
                  if (var1 != 0) {
                     break label46;
                  }

                  if (var2 < 1.0E-8) {
                     return;
                  }
                  break;
               }

               var10000 = var2 * 0.18;
            }

            double var11 = var10000;
            double var6 = 0.0;
            this.e[0] = 0.0;
            this.c[0] = this.c[0] & 16777215;
            int var8 = 1;

            while (var8 < this.s) {
               var6 += this.D[var8 - 1].distanceTo(this.D[var8]);
               var10000 = var6;
               if (var1 == 0) {
                  if (var6 >= var11) {
                     break;
                  }

                  var10000 = com.larpclient.m.z(var6 / var11);
               }

               double var9 = var10000;
               this.e[var8] = this.e[var8] * var9;
               this.c[var8] = gb.b(this.c[var8], var9);
               var8++;
               if (var1 != 0) {
                  break;
               }
            }
         }
      }

      public void T(Vec3 var1) {
      Vec3 var12 = null;
         int var2 = gw.v;
         gd.m var10000 = this;
         if (var2 == 0) {
            if (this.s < 2) {
               return;
            }

            var10000 = this;
         }

         Vec3 var3 = h(var10000.D[0], this.D[1], var1, new Vec3(1.0, 0.0, 0.0));
         this.S[0] = var3.scale(this.e[0] * 0.5);
         int var4 = 1;

         while (var4 < this.s) {
            Vec3 var5 = var4 + 1 < this.s ? h(this.D[var4], this.D[var4 + 1], var1, var3) : var3;
            Vec3 var10 = var5;
            if (var2 == 0) {
               if (var5.dot(var3) < 0.0) {
                  var5 = var5.scale(-1.0);
               }

               var10 = var3.add(var5);
            }

            label41: {
               Vec3 var6 = var10;
               Vec3 var11 = var6;
               if (var2 == 0) {
                  if (var6.lengthSqr() < 1.0E-12) {
                     var12 = var3;
                     break label41;
                  }

                  var11 = var6;
               }

               var12 = var11.normalize();
            }

            Vec3 var7 = var12;
            double var8 = Math.min(2.0, 1.0 / Math.max(0.5, Math.abs(var7.dot(var5))));
            this.S[var4] = var7.scale(this.e[var4] * 0.5 * var8);
            var3 = var5;
            var4++;
            if (var2 != 0) {
               break;
            }
         }
      }

      public Vec3 B(int var1) {
         return this.S[var1];
      }

      private static Vec3 h(Vec3 var0, Vec3 var1, Vec3 var2, Vec3 var3) {
         int var4;
         Vec3 var11;
         label40: {
            int var10000 = gw.v;
            Vec3 var5 = var1.subtract(var0);
            var4 = var10000;
            Vec3 var6 = var5.cross(var2.subtract(var0));
            double var10 = var6.lengthSqr();
            if (var4 == 0) {
               if (var10 >= 1.0E-12) {
                  return var6.normalize();
               }

               var11 = var5;
               if (var4 != 0) {
                  break label40;
               }

               var10 = var5.lengthSqr();
            }

            if (var10 < 1.0E-12) {
               return var3;
            }

            var11 = var5.normalize();
         }

         Vec3 var7 = var11;
         Vec3 var8 = var3.subtract(var7.scale(var3.dot(var7)));
         var11 = var8;
         if (var4 == 0) {
            if (var8.lengthSqr() >= 1.0E-12) {
               return var8.normalize();
            }

            var11 = var7;
         }

         if (var4 == 0) {
            var11 = Math.abs(var11.y) < 0.9 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(0.0, 0.0, 1.0);
         }

         Vec3 var9 = var11;
         return var7.cross(var9).normalize();
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   static final class z {
      private Vec3 W;
      private Vec3 x;
      private Vec3 V;
      private Vec3 P;
      private double F;
      private double L;
      private double o;

      void q(Vec3 var1, Vec3 var2, Vec3 var3, Vec3 var4) {
         this.W = var1;
         this.x = var2;
         this.V = var3;
         this.P = var4;
         this.F = Math.sqrt(var1.distanceTo(var2));
         this.L = Math.sqrt(var2.distanceTo(var3));
         this.o = Math.sqrt(var3.distanceTo(var4));
      }

      Vec3 R(double var1) {
         int var3 = gw.v;
         double var10000 = var1;
         double var10001 = 0.0;
         if (var3 == 0) {
            if (var1 <= 0.0) {
               return this.x;
            }

            var10000 = var1;
            var10001 = 1.0;
         }

         return var10000 >= var10001 ? this.V : gd.m(this.W, this.x, this.V, this.P, var1, this.F, this.L, this.o);
      }
   }
}
