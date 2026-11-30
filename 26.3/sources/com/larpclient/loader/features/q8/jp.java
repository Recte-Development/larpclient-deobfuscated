package com.larpclient.loader.features.q8;

import com.larpclient.gr;
import com.larpclient.gw;
import com.larpclient.loader.fo;
import java.util.Locale;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class jp implements fo {
   private static final double C = 3.5;
   private boolean g;
   private static  String[] a;
   private static  String[] b;

   public com.larpclient.module.ow.v cameraPose(
      Vec3 var1, float var2, float var3, Entity var4, float var5, float var6, double var7, double var9, double var11, float var13, boolean var14
   ) {
      int var15;
      Vec3 var16;
      float var37;
      label37: {
         int var10000 = __$h.e;
         var16 = var4.getPosition(var5);
         var15 = var10000;
         Entity var36 = var4;
         if (var15 == 0) {
            if (!(var4 instanceof LivingEntity)) {
               var37 = 1.0F;
               break label37;
            }

            var36 = var4;
         }

         LivingEntity var18 = (LivingEntity)var36;
         var37 = var18.getScale();
      }

      float var17 = var37;
      float var34 = var4.getViewYRot(var5);
      float var19 = var13;
      double var20 = Math.toRadians(var34);
      double var22 = Math.toRadians(var19);
      Vec3 var24 = new Vec3(-Math.sin(var20) * Math.cos(var22), -Math.sin(var22), Math.cos(var20) * Math.cos(var22));
      Vec3 var25 = new Vec3(-Math.cos(var20), 0.0, -Math.sin(var20));
      Vec3 var26 = var16.add(0.0, var4.getBbHeight() * 0.6 + var11 * var17, 0.0);
      byte var38 = (byte)(var14 ? 1 : 0);
      if (var15 == 0) {
         var38 = (byte)(var14 != false ? 1 : -1);
      }

      Vec3 var29;
      label40: {
         double var27 = var38 * var9 * var17;
         var29 = var26.subtract(var24.scale(var7 * var17)).add(var25.scale(var27));
         BlockHitResult var30 = var4.level().clip(new ClipContext(var26, var29, Block.VISUAL, Fluid.NONE, var4));
         BlockHitResult var39 = var30;
         if (var15 == 0) {
            if (var30.getType() == Type.MISS) {
               break label40;
            }

            var39 = var30;
         }

         Vec3 var31 = var39.getLocation().subtract(var26);
         double var32 = var31.length();
         var29 = var32 < 1.0E-4 ? var26 : var26.add(var31.scale(Math.max(0.0, var32 - 0.2) / var32));
      }

      Vec3 var35 = var1.lerp(var29, var6);
      return new com.larpclient.module.ow.v(var35.x, var35.y, var35.z, var2 + Mth.wrapDegrees(var34 - var2) * var6, Mth.lerp(var6, var3, var19));
   }

   public com.larpclient.loader.fo.k lookAt(Vec3 var1, Vec3 var2, float var3) {
      double var4 = var2.x - var1.x;
      double var6 = var2.y - var1.y;
      double var8 = var2.z - var1.z;
      return new com.larpclient.loader.fo.k(
         (float)Math.toDegrees(Math.atan2(-var4, var8)), (float)(-Math.toDegrees(Math.atan2(var6, Math.hypot(var4, var8)))), var3
      );
   }

   public void face(com.larpclient.loader.fo.k var1, LivingEntityRenderState var2) {
      int var10000 = __$h.e;
      float var4 = var2.bodyRot;
      float var5 = var4 + var2.yRot;
      float var6 = var1.weight();
      float var7 = var4 + Mth.wrapDegrees(var1.yaw() - var4) * var6;
      int var3 = var10000;
      float var8 = var5 + Mth.wrapDegrees(var1.yaw() - var5) * var6;
      LivingEntityRenderState var9 = var2;
      if (var3 == 0) {
         var2.bodyRot = var7;
         var2.yRot = Mth.wrapDegrees(var8 - var7);
         if (Float.isNaN(var1.pitch())) {
            return;
         }

         var9 = var2;
      }

      var9.xRot = Mth.lerp(var6, var2.xRot, var1.pitch());
   }

   public float bodyYaw(com.larpclient.loader.fo.k var1, float var2) {
      return var2 + Mth.wrapDegrees(var1.yaw() - var2) * var1.weight();
   }

   public com.larpclient.gr.p layout(Screen var1, double[] var2, double var3, boolean var5, double var6, double var8) {
      double var48 = 0;
      double var11 = var2[0];
      double var13 = var2[1];
      int var10 = __$h.e;
      double var15 = var2[2];
      double var17 = var2[3];
      double var19 = (var11 + var15) / 2.0;
      double var21 = (var13 + var17) / 2.0;
      int var10000 = (var5 ? 1 : 0);
      if (var10 == 0) {
         var10000 = var5 != false ? 1 : -1;
      }

      double var24;
      double var26;
      double var35;
      double var41;
      double var47;
      label51: {
         label50: {
            label49: {
               byte var23 = (byte)var10000;
               var24 = -var23 * Math.toRadians(var6);
               var26 = 3.5 * Math.max(1.0, (var15 - var11) / 2.0);
               double[] var28 = com.larpclient.gr.p.of(var19, var21, 0.0, 0.0, 1.0, var24, var26).bounds(var11, var13, var15, var17);
               double var29 = 8.0;
               double var31 = var1.width;
               double var33 = var1.height;
               var35 = Math.min(Math.min(var8 / 100.0 * var33, var33 - 2.0 * var29) / (var28[3] - var28[1]), (var31 * 0.5 - var29) / (var28[2] - var28[0]));
               double var37 = var23 > 0 ? var31 * 0.71 : var31 * 0.29;
               var47 = var37 - var35 * (var28[0] + var28[2]) / 2.0;
               var47 = var23 > 0 ? Math.min(var47, var31 - var29 - var35 * var28[2]) : Math.max(var47, var29 - var35 * var28[0]);
               var41 = var33 / 2.0 - var35 * (var28[1] + var28[3]) / 2.0;
               var48 = var3;
               double var10001 = 0.999;
               if (var10 == 0) {
                  if (var3 >= 0.999) {
                     var10000 = (this.g ? 1 : 0);
                     if (var10 != 0) {
                        break label49;
                     }

                     if (!this.g) {
                        this.g = true;
                        gw.a(
                           "GUI",
                           "3D UI menu settled: {} content {}..{} x {}..{} (measured={}), scale {}, target {} {} in {}x{}",
                           new Object[]{
                              var1.getClass().getSimpleName(),
                              Math.round(var11),
                              Math.round(var15),
                              Math.round(var13),
                              Math.round(var17),
                              gr.T(var1) != null,
                              String.format(Locale.ROOT, "%.2f", var35),
                              Math.round(var47),
                              Math.round(var41),
                              var1.width,
                              var1.height
                           }
                        );
                        if (var10 == 0) {
                           break label50;
                        }
                     }
                  }

                  var48 = var3;
                  if (var10 != 0) {
                     break label51;
                  }

                  var10001 = 0.5;
               }

               double var50;
               var10000 = (var50 = var48 - var10001) == 0.0 ? 0 : (var50 < 0.0 ? -1 : 1);
            }

            if (var10000 < 0) {
               this.g = false;
            }
         }

         var48 = var3;
      }

      double var43 = var48;
      double var45 = Mth.lerp(var43, 1.0, var35);
      return com.larpclient.gr.p.of(var19, var21, Mth.lerp(var43, var19, var47), Mth.lerp(var43, var21, var41), var45, var24 * var43, var26 * var45);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
