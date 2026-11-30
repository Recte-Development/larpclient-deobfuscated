package com.larpclient;

import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class g8 implements x.e {
   private final Level D;
   private final Entity K;

   public g8(Level var1, Entity var2) {
      this.D = var1;
      this.K = var2;
   }

   @Override
   public double clip(Vec3 var1, Vec3 var2) {
      boolean var10000 = qe.L;
      double var4 = var1.distanceTo(var2);
      boolean var3 = var10000;
      double var12 = var4;
      if (!var3) {
         if (!(var4 < 1.0E-7)) {
            BlockHitResult var6 = this.D.clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, this.K));
            double var7 = var6.getType() == Type.MISS ? 1.0 : var1.distanceTo(var6.getLocation()) / var4;

            for (Entity var10 : this.D.getEntities(this.K, new AABB(var1, var2).inflate(1.0), var0 -> {
               boolean var1x = qe.L;
               Entity var10000x = var0;
               if (!var1x) {
                  if (!var0.canBeHitByProjectile()) {
                     return (double)(false ? 1 : 0);
                  }

                  var10000x = var0;
               }

               if (!var1x) {
                  if (var10000x instanceof Projectile) {
                     return (double)(false ? 1 : 0);
                  }

                  var10000x = var0;
               }

               boolean var2x = var10000x.isSpectator();
               return (double)(double)((var1x ? var2x : (!var2x ? (1 != 0) : 0 != 0)) ? 1 : 0);
            })) {
               Optional var11 = var10.getBoundingBox().inflate(0.3).clip(var1, var2);
               if (var11.isPresent()) {
                  var7 = Math.min(var7, var1.distanceTo((Vec3)var11.get()) / var4);
               }

               if (var3) {
                  break;
               }
            }

            return var7;
         }

         var12 = 1.0;
      }

      return var12;
   }

   @Override
   public boolean water(Vec3 var1) {
      return this.D.getFluidState(BlockPos.containing(var1)).is(FluidTags.WATER);
   }
}
