package com.larpclient.module;

import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class d {
   private d() {
   }

   public static double J(LocalPlayer var0, AABB var1) {
      Vec3 var2 = var0.getEyePosition();
      Vec3 var3 = new Vec3(Mth.clamp(var2.x, var1.minX, var1.maxX), Mth.clamp(var2.y, var1.minY, var1.maxY), Mth.clamp(var2.z, var1.minZ, var1.maxZ));
      return var3.subtract(var2).length();
   }

   public static boolean d(LocalPlayer var0) {
      boolean var1 = v6.q;
      LocalPlayer var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.level() == null) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.hasEffect(MobEffects.LEVITATION)) {
            return false;
         }

         var10000 = var0;
      }

      label89: {
         if (!var1) {
            if (var10000.hasEffect(MobEffects.BLINDNESS)) {
               return false;
            }

            var10000 = var0;
            if (var1) {
               break label89;
            }
         }

         if (var10000.isInWater()) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.isInLava()) {
            return false;
         }

         var10000 = var0;
      }

      label90: {
         if (!var1) {
            if (var10000.getAbilities().flying) {
               return false;
            }

            var10000 = var0;
            if (var1) {
               break label90;
            }
         }

         if (var10000.isFallFlying()) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.onClimbable()) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.isPassenger();
      return var1 ? var2 : !var2;
   }

   public static boolean V(LocalPlayer var0) {
      net.minecraft.client.player.LocalPlayer var2 = null;
      boolean var1 = v6.q;
      byte var10000 = (byte)(d(var0) ? 1 : 0);
      if (!var1) {
         if (var10000 == 0) {
            return false;
         }

         var10000 = (byte)(u() ? 1 : 0);
      }

      label52: {
         if (!var1) {
            if (var10000 != 0) {
               boolean var4 = var0.onGround();
               if (!var1) {
                  var4 = !var4;
               }

               return var4;
            }

            var2 = var0;
            if (var1) {
               break label52;
            }

            double var5;
            var10000 = (byte)((var5 = var0.fallDistance - 0.0) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1));
         }

         if (var10000 <= 0) {
            return false;
         }

         var2 = var0;
      }

      boolean var3 = var2.onGround();
      return var1 ? var3 : !var3;
   }

   public static boolean X(LocalPlayer var0, AABB var1, float var2, float var3, double var4, boolean var6) {
      Vec3 var8 = var0.getEyePosition();
      Vec3 var9 = j.A(var2, var3);
      boolean var10000 = v6.q;
      Vec3 var10 = var8.add(var9.scale(var4 + 1.0));
      boolean var7 = var10000;
      double var11 = var4;
      if (!var6) {
         BlockHitResult var13 = var0.level().clip(new ClipContext(var8, var10, Block.COLLIDER, Fluid.NONE, var0));
         if (var13.getType() != Type.MISS) {
            var11 = var8.distanceTo(var13.getLocation());
         }
      }

      Vec3 var14 = var8.add(var9.scale(var11));
      var10000 = var1.clip(var8, var14).isPresent();
      if (!var7) {
         if (!var10000) {
            var10000 = var1.contains(var8);
            if (var7) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static EntityHitResult B(LocalPlayer var0, float var1, float var2, double var3, boolean var5) {
      boolean var6 = v6.q;
      LocalPlayer var10000 = var0;
      if (!var6) {
         if (var0 == null) {
            return null;
         }

         var10000 = var0;
      }

      if (var10000.level() != null && !(var3 <= 0.0)) {
         Vec3 var7;
         Vec3 var8;
         Vec3 var9;
         double var10;
         label21: {
            var7 = var0.getEyePosition();
            var8 = j.A(var1, var2);
            var9 = var7.add(var8.scale(var3));
            var10 = var3 * var3;
            if (!var5) {
               var10000 = var0;
               if (var6) {
                  break label21;
               }

               BlockHitResult var12 = var0.level().clip(new ClipContext(var7, var9, Block.COLLIDER, Fluid.NONE, var0));
               if (var12.getType() != Type.MISS) {
                  var10 = var7.distanceToSqr(var12.getLocation());
               }
            }

            var10000 = var0;
         }

         AABB var13 = var10000.getBoundingBox().expandTowards(var8.scale(var3)).inflate(1.0);
         return ProjectileUtil.getEntityHitResult(var0, var7, var9, var13, var1x -> {
            boolean var2x = v6.q;
            Entity var10000x = var1x;
            if (!var2x) {
               if (var1x == var0) {
                  return false;
               }

               var10000x = var1x;
            }

            if (!var2x) {
               if (!var10000x.isPickable()) {
                  return false;
               }

               var10000x = var1x;
            }

            if (!var2x) {
               if (!var10000x.isAlive()) {
                  return false;
               }

               var10000x = var1x;
            }

            boolean var3x = var10000x.isSpectator();
            return var2x ? var3x : !var3x;
         }, var10);
      } else {
         return null;
      }
   }

   public static boolean E(Vec3 var0, double var1, AABB var3) {
      boolean var10000 = v6.q;
      LocalPlayer var5 = Minecraft.getInstance().player;
      boolean var4 = var10000;
      LocalPlayer var8 = var5;
      if (!var4) {
         if (var5 == null) {
            return false;
         }

         var8 = var5;
      }

      Vec3 var6 = var8.getEyePosition();
      AABB var9 = var3;
      if (!var4) {
         if (var3.contains(var6)) {
            return true;
         }

         var9 = var3;
      }

      Optional var7 = var9.clip(var6, var6.add(var0.scale(var1)));
      return var7.isPresent();
   }

   public static boolean Z() {
      boolean var10000 = v6.q;
      LocalPlayer var1 = Minecraft.getInstance().player;
      boolean var0 = var10000;
      LocalPlayer var4 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var4 = var1;
      }

      if (!var0) {
         if (!var4.isUsingItem()) {
            return false;
         }

         var4 = var1;
      }

      ItemStack var2 = var4.getUseItem();
      ItemStack var5 = var2;
      if (!var0) {
         if (var2.isEmpty()) {
            return false;
         }

         var5 = var2;
      }

      if (!var0) {
         if (var5.has(DataComponents.FOOD)) {
            return true;
         }

         var5 = var2;
      }

      ItemUseAnimation var3 = var5.getUseAnimation();
      ItemUseAnimation var6 = var3;
      if (!var0) {
         if (var3 == ItemUseAnimation.EAT) {
            return true;
         }

         var6 = var3;
      }

      return var6 == ItemUseAnimation.DRINK;
   }

   public static boolean u() {
      int var10000 = (v6.q ? 1 : 0);
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = (boolean)(var10000 != 0);
      Minecraft var8 = var1;
      if (!var0) {
         if (var1.player == null) {
            return false;
         }

         var8 = var1;
      }

      if (!var0) {
         if (var8.level == null) {
            return false;
         }

         var8 = var1;
      }

      BlockPos var2 = var8.player.blockPosition();
      var10000 = (var1.level.getBlockState(var2).is(Blocks.COBWEB) ? 1 : 0);
      if (!var0) {
         if (!(var10000 != 0)) {
            var10000 = (var1.level.getBlockState(var2.above()).is(Blocks.COBWEB) ? 1 : 0);
            if (var0) {
               return var10000;
            }

            if (!(var10000 != 0)) {
               var10000 = (var1.level.getBlockState(BlockPos.containing(var1.player.getX(), var1.player.getY() + 0.5, var1.player.getZ())).is(Blocks.COBWEB) ? 1 : 0);
               if (var0) {
                  return var10000;
               }

               label98:
               if (!(var10000 != 0)) {
                  Minecraft var10 = var1;
                  if (!var0) {
                     if (var1.level.getBlockState(BlockPos.containing(var1.player.getX(), var1.player.getY() + 1.2F, var1.player.getZ())).is(Blocks.COBWEB)) {
                        break label98;
                     }

                     var10 = var1;
                  }

                  AABB var3 = var10.player.getBoundingBox();
                  int var4 = var2.getX() - 2;

                  label85:
                  while (true) {
                     var10000 = var4;
                     int var10001 = var2.getX() + 2;

                     label81:
                     while (true) {
                        if (var10000 <= var10001) {
                           var10000 = var2.getY();
                           if (var0) {
                              break;
                           }

                           int var5 = var10000 - 1;

                           while (var5 <= var2.getY() + 4) {
                              var10000 = var2.getZ();
                              var10001 = 2;
                              if (var0) {
                                 continue label81;
                              }

                              int var6 = var10000 - 2;

                              label73: {
                                 while (var6 <= var2.getZ() + 2) {
                                    if (var0) {
                                       break label73;
                                    }

                                    BlockPos var7 = new BlockPos(var4, var5, var6);
                                    if (!var0) {
                                       if (var3.intersects(new AABB(var7))) {
                                          boolean var13 = var1.level.getBlockState(var7).is(Blocks.COBWEB);
                                          if (var0) {
                                             return var13;
                                          }

                                          if (var13) {
                                             return true;
                                          }
                                       }

                                       var6++;
                                    }

                                    if (var0) {
                                       break;
                                    }
                                 }

                                 var5++;
                              }

                              if (var0) {
                                 break;
                              }
                           }

                           var4++;
                           if (!var0) {
                              continue label85;
                           }
                        }

                        var10000 = 0;
                        break;
                     }

                     return (boolean)(var10000 != 0);
                  }
               }
            }
         }

         var10000 = ((boolean)(1 != 0) ? 1 : 0);
      }

      return var10000;
   }

   public static Vec3 g(Entity var0) {
      Vec3 var1 = Minecraft.getInstance().player.getEyePosition();
      AABB var2 = var0.getBoundingBox();
      return new Vec3(Mth.clamp(var1.x, var2.minX, var2.maxX), Mth.clamp(var1.y, var2.minY, var2.maxY), Mth.clamp(var1.z, var2.minZ, var2.maxZ));
   }
}
