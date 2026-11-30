package com.larpclient;

import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class mb {
   public static double J(double var0) {
      double var2 = Math.clamp(var0 - 0.5, 0.0, 1.0);
      return var2 * var2 * (3.0 - 2.0 * var2);
   }

   public static float[] o(AABB var0, Vec3 var1, Vec3 var2, float var3, float var4) {
      boolean var5 = qe.L;
      byte var10000 = (byte)(var0.contains(var1) ? 1 : 0);
      if (!var5) {
         if (var10000 == 0) {
            float[] var6 = h_.J(var1, var2);
            if (Math.hypot(var2.x - var1.x, var2.z - var1.z) < 1.0E-6) {
               var6[0] = var3;
            }

            return var6;
         }

         var10000 = 2;
      }

      float[] var7 = new float[var10000];
      var7[0] = var3;
      var7[1] = var4;
      return var7;
   }

   public static float[] E(AABB var0, Vec3 var1, Vec3 var2, AABB var3, Vec3 var4, float var5, float var6, double var7) {
      double var18 = 0;
      net.minecraft.world.phys.AABB var19 = null;
      byte var10000 = (byte)(qe.L ? 1 : 0);
      float[] var10 = o(var0, var1, var2, var5, var6);
      boolean var9 = (boolean)(var10000 != 0);
      if (var0.contains(var1)) {
         return var10;
      }

      float var11 = var5;
      float var12 = var6;
      if (var3 != null && var4 != null) {
         label59: {
            double var10001;
            label60: {
               var10000 = (byte)(var3.contains(var4) ? 1 : 0);
               if (!var9) {
                  if (var10000 != 0) {
                     return h_.C(var11, var12, var10[0], var10[1], var7);
                  }

                  var18 = var1.distanceToSqr(var4);
                  var10001 = 1.0;
                  if (var9) {
                     break label60;
                  }

                  double var22;
                  var10000 = (byte)((var22 = var18 - 1.0) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1));
               }

               if (var10000 > 0) {
                  return h_.C(var11, var12, var10[0], var10[1], var7);
               }

               var19 = var0;
               if (var9) {
                  break label59;
               }

               var18 = var0.getCenter().distanceToSqr(var3.getCenter());
               var10001 = 1.0;
            }

            if (!(var18 <= var10001)) {
               return h_.C(var11, var12, var10[0], var10[1], var7);
            }

            var19 = var3;
         }

         Vec3 var13 = D(var19, c(var0, var2));
         float[] var14 = h_.J(var4, var13);
         if (var9) {
            return var10;
         }

         float var15 = Mth.wrapDegrees(var10[0] - var14[0]);
         float var16 = var10[1] - var14[1];
         if (Math.abs(var15) <= 60.0F) {
            if (var9) {
               return h_.C(var16, var12, var10[0], var10[1], var7);
            }

            if (Math.abs(var16) <= 60.0F) {
               var11 += var15;
               var12 += var16;
            }
         }
      }

      return h_.C(var11, var12, var10[0], var10[1], var7);
   }

   public static Vec3 w(AABB var0, Vec3 var1) {
      double var2 = Math.min(0.001, Math.min(var0.getXsize(), Math.min(var0.getYsize(), var0.getZsize())) / 4.0);
      return new Vec3(
         Math.clamp(var1.x, var0.minX + var2, var0.maxX - var2),
         Math.clamp(var1.y, var0.minY + var2, var0.maxY - var2),
         Math.clamp(var1.z, var0.minZ + var2, var0.maxZ - var2)
      );
   }

   public static Vec3 c(AABB var0, Vec3 var1) {
      return new Vec3(
         (var1.x - var0.minX) / Math.max(0.001, var0.getXsize()),
         (var1.y - var0.minY) / Math.max(0.001, var0.getYsize()),
         (var1.z - var0.minZ) / Math.max(0.001, var0.getZsize())
      );
   }

   public static Vec3 D(AABB var0, Vec3 var1) {
      return w(var0, new Vec3(var0.minX + var1.x * var0.getXsize(), var0.minY + var1.y * var0.getYsize(), var0.minZ + var1.z * var0.getZsize()));
   }

   public static Optional<Vec3> t(AABB var0, Vec3 var1, Vec3 var2, Vec3 var3, Predicate<Vec3> var4) {
      net.minecraft.world.phys.AABB var20 = null;
      byte var10000 = (byte)(qe.L ? 1 : 0);
      Vec3 var6 = w(var0, var2);
      boolean var5 = (boolean)(var10000 != 0);
      if (var4.test(var6)) {
         return Optional.of(var6);
      }

      Vec3 var19 = var3;
      if (!var5) {
         Vec3 var10001;
         label63: {
            if (var3 != null) {
               var20 = var0;
               var10001 = var3;
               if (var5) {
                  break label63;
               }

               var6 = D(var0, var3);
               if (var4.test(var6)) {
                  return Optional.of(var6);
               }
            }

            var20 = var0;
            var10001 = var1;
         }

         var19 = w(var20, var10001);
      }

      var6 = var19;
      var10000 = (byte)(var4.test(var6) ? 1 : 0);
      if (!var5) {
         if (var10000 != 0) {
            return Optional.of(var6);
         }

         var10000 = 3;
      }

      double[] var22 = new double[var10000];
      var22[0] = 0.5;
      var22[1] = 0.9;
      var22[2] = 0.1;
      double[] var7 = var22;
      int var8 = var7.length;
      int var9 = 0;

      while (var9 < var8) {
         double[] var23 = var7;

         label54:
         while (true) {
            double var10 = var23[var9];
            double[][] var12 = new double[][]{{0.5, 0.5}, {0.1, 0.1}, {0.1, 0.9}, {0.9, 0.1}, {0.9, 0.9}};
            int var13 = var12.length;
            int var14 = 0;

            while (var14 < var13) {
               var23 = var12[var14];
               if (var5) {
                  continue label54;
               }

               double[] var15 = var23;
               if (!var5) {
                  var6 = D(var0, new Vec3(var15[0], var10, var15[1]));
                  if (var4.test(var6)) {
                     return Optional.of(var6);
                  }

                  var14++;
               }

               if (var5) {
                  break;
               }
            }

            var9++;
            if (var5) {
               return Optional.empty();
            }
            break;
         }
      }

      return Optional.empty();
   }

   public static Vec3 l(AABB var0, Vec3 var1, Vec3 var2, double var3, Predicate<Vec3> var5) {
      boolean var10000 = qe.L;
      Vec3 var7 = new Vec3(var2.x, 0.0, var2.z).scale(var3);
      boolean var6 = var10000;
      Vec3 var9 = var7;
      if (!var6) {
         if (var7.lengthSqr() > 0.25) {
            var7 = var7.normalize().scale(0.5);
         }

         var9 = w(var0, var1.add(var7));
      }

      Vec3 var8 = var9;
      return var5.test(var8) ? var8 : var1;
   }

   private mb() {
   }
}
