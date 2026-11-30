package com.larpclient;

import com.larpclient.loader.us;
import com.larpclient.module.xt;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.phys.AABB;

public final class sj {
   private sj() {
   }

   public static void l(ItemEntityRenderState var0, PoseStack var1, CameraRenderState var2) {
      int var10000 = gw.v;
      xt var4 = xt.X();
      int var3 = var10000;
      xt var12 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return;
         }

         var12 = var4;
      }

      if (var12.i()) {
         us var5 = xt.L();
         if (var5 != null) {
            AABB var6 = var0.item.getModelBoundingBox();
            float var7 = (float)Math.sin(var0.ageInTicks / 10.0F + var0.bobOffset) * 0.1F + 0.1F;
            float var8 = -((float)var6.minY) + 0.0625F;
            float var9 = ItemEntity.getSpin(var0.ageInTicks, var0.bobOffset);
            gq var10 = (gq)var0;
            us.l var11 = var5.sample(
               var10.larp$isGrounded(), var10.larp$isFloating(), var4.Z(), var0.ageInTicks, var0.bobOffset, var6.minY, var6.minZ, var6.maxZ
            );
            PoseStack var13 = var1;
            Axis var10001 = Axis.YP;
            float var10002 = var9;
            if (var3 == 0) {
               rc.q(var1, Axis.YP.rotation(-var9));
               var1.translate(0.0F, -var7 - var8, 0.0F);
               var1.translate(0.0, var11.height(), 0.0);
               if (var11.billboard()) {
                  rc.q(var1, var2.orientation);
                  var1.scale(1.1F, 1.1F, 1.0F);
                  if (var3 == 0) {
                     return;
                  }
               }

               rc.q(var1, Axis.YP.rotation((float)var11.yaw()));
               rc.q(var1, Axis.XP.rotation((float)var11.pitch()));
               var13 = var1;
               var10001 = Axis.ZP;
               var10002 = (float)var11.roll();
            }

            rc.q(var13, var10001.rotation(var10002));
         }
      }
   }
}
