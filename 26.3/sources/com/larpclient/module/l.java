package com.larpclient.module;

import com.larpclient.gb;
import com.larpclient.mk;
import java.util.Optional;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class l {
   private static final int Q = 64;
   private static final float Y = 3.5F;
   private static final double H = 0.06;
   private static final double f = 0.07;
   private static final double j = 1.8;
   private static Object B;
   private static long E = Long.MIN_VALUE;
   private static double o;
   private static double b = Double.NaN;

   public static void o() {
      LevelRenderEvents.BEFORE_GIZMOS.register(l::i);
   }

   private static void i(LevelRenderContext var0) {
      boolean var10000 = v4.d;
      v4 var2 = v4.N();
      boolean var1 = var10000;
      Minecraft var3 = Minecraft.getInstance();
      v4 var5 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var5 = var2;
      }

      if (var5.isRuntimeActive()) {
         Minecraft var6 = var3;
         if (!var1) {
            if (var3.player == null) {
               return;
            }

            var6 = var3;
         }

         if (!var1) {
            if (var6.level == null) {
               return;
            }

            var6 = var3;
         }

         if (!var1) {
            if (var6.gui.screen() != null) {
               return;
            }

            var6 = var3;
         }

         if (!var1) {
            if (var6.gameRenderer.gameRenderState().guiRenderState.isHudHidden) {
               return;
            }

            var6 = var3;
         }

         float var4 = var6.getDeltaTracker().getGameTimeDeltaPartialTick(false);
         d(var2, var3, var4);
         M(var2, var3.player, var4);
      }
   }

   private static void d(v4 var0, Minecraft var1, float var2) {
      long var10000 = 0;
      LocalPlayer var4;
      label31: {
         double var7;
         label30: {
            var4 = var1.player;
            boolean var3 = v4.d;
            long var5 = var1.level.getGameTime();
            if (!var3) {
               label27: {
                  if (B == var1.level) {
                     var10000 = E;
                     if (var3) {
                        break label27;
                     }

                     if (E == var5) {
                        break label31;
                     }
                  }

                  B = var1.level;
                  var10000 = var5;
               }

               E = var10000;
               var7 = var0.n(var4);
               if (var3) {
                  break label30;
               }

               o = var7;
            }

            var7 = o > 0.0 ? o(var1, var4, o) : Double.NaN;
         }

         b = var7;
      }

      Z(var4, o, b, var2);
   }

   private static void Z(LocalPlayer var0, double var1, double var3, float var5) {
      boolean var10000 = v4.d;
      v4 var7 = v4.N();
      boolean var6 = var10000;
      double var14 = var1;
      if (!var6) {
         if (var1 <= 0.0) {
            return;
         }

         var14 = var3;
      }

      if (!Double.isNaN(var14) && var7 != null) {
         Vec3 var8 = var0.getPosition(var5);
         double var9 = var7.l(var1, var8.y + var0.getEyeHeight(), var3);
         if (!(var9 <= 0.0)) {
            Vec3 var11 = new Vec3(var8.x, var3 + 0.06, var8.z);
            int var12 = gb.o(mk.W, -1, 0.3) | 0xFF000000;
            int var13 = 0;

            while (var13 < 64) {
               Gizmos.line(C(var11, var13, var9), C(var11, var13 + 1, var9), var12, 3.5F);
               var13++;
               if (var6) {
                  break;
               }
            }
         }
      }
   }

   private static double o(Minecraft var0, LocalPlayer var1, double var2) {
      boolean var10000 = v4.d;
      Vec3 var5 = var1.position().add(0.0, 0.05, 0.0);
      Vec3 var6 = var1.getEyePosition().subtract(0.0, 1.8 + var2, 0.0);
      BlockHitResult var7 = var0.level.clip(new ClipContext(var5, var6, Block.COLLIDER, Fluid.NONE, var1));
      boolean var4 = var10000;
      BlockHitResult var8 = var7;
      if (!var4) {
         if (var7.getType() != Type.BLOCK) {
            return Double.NaN;
         }

         var8 = var7;
      }

      return var8.getLocation().y;
   }

   private static void M(v4 var0, LocalPlayer var1, float var2) {
      LivingEntity var3 = var0.I();
      if (var3 != null) {
         l(var1, var3, var2);
      }
   }

   private static void l(LocalPlayer var0, LivingEntity var1, float var2) {
      AABB var4;
      Vec3 var5;
      Vec3 var6;
      Optional var8;
      int var12;
      label14: {
         int var10000 = (v4.d ? 1 : 0);
         var4 = var1.getBoundingBox().move(var1.getPosition(var2).subtract(var1.position()));
         var5 = var0.getEyePosition(var2);
         var6 = var0.getViewVector(var2);
         Vec3 var7 = var5.add(var6.scale(var5.distanceTo(var4.getCenter()) + var4.getSize()));
         var8 = var4.inflate(var1.getPickRadius()).clip(var5, var7);
         boolean var3 = (boolean)(var10000 != 0);
         var10000 = (var8.isPresent() ? 1 : 0);
         if (!var3) {
            if (var10000 != 0) {
               var12 = gb.o(mk.W, -8327246, 0.35);
               break label14;
            }

            var10000 = mk.W;
         }

         var12 = gb.o(var10000, -12672, 0.5);
      }

      int var9 = var12 | 0xFF000000;
      Gizmos.cuboid(var4, GizmoStyle.stroke(var9, 2.0F)).setAlwaysOnTop();
      Vec3 var10 = var8.orElseGet(() -> L(var5, var6, var4.getCenter()));
      Gizmos.cuboid(new AABB(var10, var10).inflate(0.07), GizmoStyle.fill(var9)).setAlwaysOnTop();
   }

   private static Vec3 L(Vec3 var0, Vec3 var1, Vec3 var2) {
      return var0.add(var1.scale(Math.max(0.0, var2.subtract(var0).dot(var1))));
   }

   private static Vec3 C(Vec3 var0, int var1, double var2) {
      double var4 = (Math.PI * 2) * var1 / 64.0;
      return var0.add(Math.cos(var4) * var2, 0.0, Math.sin(var4) * var2);
   }

   private l() {
   }
}
