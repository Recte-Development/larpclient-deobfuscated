package com.larpclient;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.CollisionContext;

public final class ha {
   public static ha.i t(ClientLevel var0, Vec3 var1, Vec3 var2) {
      int var3 = gw.v;
      if (var0 != null) {
         ClientLevel var6;
         label55: {
            BlockPos var10001;
            label56: {
               double var8;
               int var10000 = (var8 = var1.distanceToSqr(var2) - 64.0) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
               if (var3 == 0) {
                  if (var10000 > 0) {
                     return null;
                  }

                  var6 = var0;
                  var10001 = BlockPos.containing(var1);
                  if (var3 != 0) {
                     break label56;
                  }

                  var10000 = (com.larpclient.DecompiledValues.integer(var0.hasChunkAt(var10001)));
               }

               if (var10000 == 0) {
                  return null;
               }

               var6 = var0;
               if (var3 != 0) {
                  break label55;
               }

               var10001 = BlockPos.containing(var2);
            }

            if (!var6.hasChunkAt(var10001)) {
               return null;
            }

            var6 = var0;
         }

         BlockHitResult var4 = var6.clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, CollisionContext.empty()));
         BlockHitResult var7 = var4;
         if (var3 == 0) {
            if (var4.getType() != Type.BLOCK) {
               return null;
            }

            var7 = var4;
         }

         if (var3 == 0) {
            if (var7.isInside()) {
               return null;
            }

            var7 = var4;
         }

         Direction var5 = var7.getDirection();
         return new ha.i(var4.getLocation(), new Vec3(var5.getStepX(), var5.getStepY(), var5.getStepZ()));
      } else {
         return null;
      }
   }

   private ha() {
   }

   public record i(Vec3 point, Vec3 normal) {
   }

   @FunctionalInterface
   public interface s {
      ha.i g(Vec3 var1, Vec3 var2);
   }
}
