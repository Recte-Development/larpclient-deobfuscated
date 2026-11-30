package com.larpclient;

import java.util.Optional;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class by {
   public static Optional<Vec3> e(Vec3 var0, Vec3 var1, AABB var2, double var3) {
      boolean var5 = qe.L;
      double var10000 = var3;
      if (!var5) {
         if (!Double.isFinite(var3)) {
            return Optional.empty();
         }

         var10000 = var3;
      }

      double var8;
      int var6 = (var8 = var10000 - 0.0) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
      if (!var5) {
         if (var6 < 0) {
            return Optional.empty();
         }

         if (var5) {
            return var2.clip(var0, var0.add(var1.normalize().scale(var3)));
         }

         var6 = (com.larpclient.DecompiledValues.integer(var2.contains(var0)));
      }

      return var6 != 0 ? Optional.of(var0) : var2.clip(var0, var0.add(var1.normalize().scale(var3)));
   }

   public static double Z(Vec3 var0, AABB var1) {
      return var0.distanceTo(
         new Vec3(Math.clamp(var0.x, var1.minX, var1.maxX), Math.clamp(var0.y, var1.minY, var1.maxY), Math.clamp(var0.z, var1.minZ, var1.maxZ))
      );
   }

   public static boolean N(Vec3 var0, Vec3 var1, AABB var2) {
      int var10000 = (com.larpclient.DecompiledValues.integer(qe.L));
      double var4 = var0.distanceToSqr(var1);
      boolean var3 = com.larpclient.DecompiledValues.bool(var10000);
      AABB var7 = var2;
      if (!var3) {
         if (var2.contains(var0)) {
            double var10;
            var10000 = (var10 = var4 - 1.0E-7) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
            if (!var3) {
               var10000 = var10000 > 0 ? 1 : 0;
            }

            return com.larpclient.DecompiledValues.bool(var10000);
         }

         var7 = var2;
      }

      Optional var6 = var7.clip(var0, var1);
      byte var8 = (byte)(com.larpclient.DecompiledValues.byteValue(var6.isPresent()));
      if (!var3) {
         if (var8 == 0) {
            return false;
         }

         double var11;
         var8 = (byte)((var11 = var0.distanceToSqr((Vec3)var6.get()) + 1.0E-7 - var4) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1));
      }

      return (boolean)(var3 ? (var8 != 0) : var8 < 0);
   }

   private by() {
   }
}
