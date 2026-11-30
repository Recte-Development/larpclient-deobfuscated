package com.larpclient.loader.features.q8;

import java.util.List;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

final class e {
   static final double T = 1.25;
   static final double o = 3.5;
   private static final double[] p = new double[]{1.25, 0.6, 0.0};

   private e() {
   }

   static Vec3 Z(LocalPlayer var0, Vec3 var1) {
      int var10000 = __$h.e;
      Level var3 = var0.level();
      EntityDimensions var4 = var0.getDimensions(Pose.STANDING);
      double[] var5 = p;
      int var6 = var5.length;
      int var2 = var10000;
      int var7 = 0;

      while (var7 < var6) {
         double var8 = var5[var7];
         AABB var10 = var4.makeBoundingBox(var1.x, var0.getY() + var8, var1.z);
         if (var3.noCollision(var10)) {
            double var11 = var8 + 3.5;
            double var13 = Entity.collideBoundingBox(var0, new Vec3(0.0, -var11, 0.0), var10, var3, List.of()).y;
            if (var13 <= -var11 + 1.0E-6) {
               return new Vec3(var1.x, var0.getY(), var1.z);
            }

            return new Vec3(var1.x, var0.getY() + var8 + var13 + K(var0), var1.z);
         }

         var7++;
         if (var2 != 0) {
            break;
         }
      }

      return null;
   }

   static double K(LocalPlayer var0) {
      int var1 = __$h.e;
      LocalPlayer var10000 = var0;
      if (var1 == 0) {
         if (var0.onGround()) {
            return 0.0;
         }

         var10000 = var0;
      }

      Level var2 = var10000.level();
      AABB var3 = var0.getBoundingBox();
      double var4 = Entity.collideBoundingBox(var0, new Vec3(0.0, -3.5, 0.0), var3, var2, List.of()).y;
      double var6 = var4;
      if (var1 == 0) {
         if (var4 <= -3.499999) {
            return 0.0;
         }

         var6 = var4;
      }

      return -var6;
   }

   static float q(Entity var0, Entity var1) {
      return (float)(Mth.atan2(var1.getZ() - var0.getZ(), var1.getX() - var0.getX()) * 180.0F / (float)Math.PI) - 90.0F;
   }

   static float A(Entity var0, Entity var1) {
      double var2 = var1.getX() - var0.getX();
      double var4 = var1.getZ() - var0.getZ();
      double var6 = var1.getEyeY() - var0.getEyeY();
      return (float)(-(Mth.atan2(var6, Math.sqrt(var2 * var2 + var4 * var4)) * 180.0F / (float)Math.PI));
   }
}
