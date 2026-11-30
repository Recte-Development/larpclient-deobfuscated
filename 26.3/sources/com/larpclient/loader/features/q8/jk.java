package com.larpclient.loader.features.q8;

import com.larpclient.loader.n1;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public final class jk implements n1 {
   private static  String[] a;
   private static  String[] b;

   public float[] pose(String var1, float var2, PlayerModel var3, AvatarRenderState var4) {
      return o(var1, var2, var3, var4);
   }

   public static float[] o(String var0, float var1, PlayerModel var2, AvatarRenderState var3) {
      int var10000 = __$h.e;
      float var5 = Math.min(1.0F, var3.walkAnimationSpeed) * var1 / 100.0F;
      int var4 = var10000;
      float var18 = var5;
      if (var4 == 0) {
         if (var5 < 0.02F) {
            return null;
         }

         var18 = var3.walkAnimationPos * 0.6662F;
      }

      float var7;
      float var8;
      float var9;
      float var10;
      float var11;
      float var12;
      float var13;
      float var14;
      float var6 = var18;
      var7 = (float)Math.sin(var6);
      var8 = (float)Math.cos(var6);
      var9 = Math.max(0.0F, var7);
      var10 = Math.max(0.0F, -var7);
      var11 = 0.3F + Math.max(0.0F, -var8) * 0.4F;
      var12 = 0.3F + Math.max(0.0F, var8) * 0.4F;
      var13 = var9 * 1.1F;
      var14 = var10 * 1.1F;
      String var15 = var0;
      byte var16 = -1;
      var10000 = var15.hashCode();
      label106:
      if (var4 == 0) {
         switch (var10000) {
            case -146984598:
               var10000 = (var15.equals("Swagger") ? 1 : 0);
               if (var4 != 0) {
                  break label106;
               }

               if (var10000 == 0) {
                  break;
               }

               var16 = 0;
               if (var4 == 0) {
                  break;
               }
            case 79133258:
               var10000 = (var15.equals("Robot") ? 1 : 0);
               if (var4 != 0) {
                  break label106;
               }

               if (var10000 == 0) {
                  break;
               }

               var16 = 1;
               if (var4 == 0) {
                  break;
               }
            case -1814054907:
               var10000 = (var15.equals("Sneaky") ? 1 : 0);
               if (var4 != 0) {
                  break label106;
               }

               if (var10000 == 0) {
                  break;
               }

               var16 = 2;
               if (var4 == 0) {
                  break;
               }
            case -1837217410:
               var10000 = (var15.equals("Hands in pockets") ? 1 : 0);
               if (var4 != 0) {
                  break label106;
               }

               if (var10000 == 0) {
                  break;
               }

               var16 = 3;
               if (var4 == 0) {
                  break;
               }
            case 1030459349:
               var10000 = (var15.equals("Ninja run") ? 1 : 0);
               if (var4 != 0) {
                  break label106;
               }

               if (var10000 == 0) {
                  break;
               }

               var16 = 4;
               if (var4 == 0) {
                  break;
               }
            case -1612488122:
               var10000 = (var15.equals("Zombie") ? 1 : 0);
               if (var4 != 0) {
                  break label106;
               }

               if (var10000 == 0) {
                  break;
               }

               var16 = 5;
               if (var4 == 0) {
                  break;
               }
            case 1995629244:
               var10000 = (var15.equals("Bouncy") ? 1 : 0);
               if (var4 != 0) {
                  break label106;
               }

               if (var10000 == 0) {
                  break;
               }

               var16 = 6;
               if (var4 == 0) {
                  break;
               }
            case -1835930460:
               var10000 = (var15.equals("Runway") ? 1 : 0);
               if (var4 != 0) {
                  break label106;
               }

               if (var10000 != 0) {
                  var16 = 7;
               }
         }

         var10000 = var16;
      }

      if (var4 == 0) {
         switch (var10000) {
            case 0:
               var2.body.yRot += var7 * 0.28F * var5;
               var2.rightArm.xRot = var8 * 1.25F * var5;
               var2.leftArm.xRot = -var8 * 1.25F * var5;
               var2.rightArm.zRot += 0.18F * var5;
               var2.leftArm.zRot -= 0.18F * var5;
               var2.head.zRot += var7 * 0.08F * var5;
               var11 = 0.45F + Math.max(0.0F, -var8) * 0.4F;
               var12 = 0.45F + Math.max(0.0F, var8) * 0.4F;
               var13 = var9 * 0.9F;
               var14 = var10 * 0.9F;
               if (var4 == 0) {
                  break;
               }
            case 1:
               float var17 = Math.round(var8 * 2.0F) / 2.0F;
               var2.rightArm.xRot = var17 * 0.8F * var5;
               var2.leftArm.xRot = -var17 * 0.8F * var5;
               var2.rightArm.zRot = var2.leftArm.zRot = 0.0F;
               var2.rightLeg.xRot = -var17 * 0.7F * var5;
               var2.leftLeg.xRot = var17 * 0.7F * var5;
               var2.head.yRot = var2.head.xRot = 0.0F;
               var12 = 1.57F;
               var11 = 1.57F;
               var13 = Math.max(0.0F, var17) * 0.6F;
               var14 = Math.max(0.0F, -var17) * 0.6F;
               if (var4 == 0) {
                  break;
               }
            case 2:
               var2.rightArm.xRot = (-0.7F + var8 * 0.25F) * var5;
               var2.leftArm.xRot = (-0.7F - var8 * 0.25F) * var5;
               var2.rightArm.zRot -= 0.1F * var5;
               var2.leftArm.zRot += 0.1F * var5;
               var2.body.xRot += 0.2F * var5;
               var2.head.xRot += 0.15F * var5;
               var2.rightLeg.xRot = var8 * 0.7F * var5;
               var2.leftLeg.xRot = -var8 * 0.7F * var5;
               var12 = 1.5F;
               var11 = 1.5F;
               var13 = 0.7F + var9 * 0.5F;
               var14 = 0.7F + var10 * 0.5F;
               if (var4 == 0) {
                  break;
               }
            case 3:
               var2.rightArm.xRot = var2.leftArm.xRot = 0.2F * var5;
               var2.rightArm.zRot = 0.05F;
               var2.leftArm.zRot = -0.05F;
               var2.rightLeg.xRot *= 0.75F;
               var2.leftLeg.xRot *= 0.75F;
               var2.head.zRot += var7 * 0.05F * var5;
               var12 = 0.9F;
               var11 = 0.9F;
               var13 = var9 * 0.6F;
               var14 = var10 * 0.6F;
               if (var4 == 0) {
                  break;
               }
            case 4:
               var2.rightArm.xRot = var2.leftArm.xRot = 1.25F * var5;
               var2.rightArm.zRot = 0.2F * var5;
               var2.leftArm.zRot = -0.2F * var5;
               var2.body.xRot += 0.35F * var5;
               var2.head.xRot -= 0.2F * var5;
               var2.rightLeg.xRot = var8 * 1.6F * var5;
               var2.leftLeg.xRot = -var8 * 1.6F * var5;
               var12 = 0.1F;
               var11 = 0.1F;
               var13 = var9 * 1.5F;
               var14 = var10 * 1.5F;
               if (var4 == 0) {
                  break;
               }
            case 5:
               var2.rightArm.xRot = -1.45F + var7 * 0.06F;
               var2.leftArm.xRot = -1.45F - var7 * 0.06F;
               var2.rightLeg.xRot *= 0.45F;
               var2.leftLeg.xRot *= 0.45F;
               var2.head.zRot += var7 * 0.12F * var5;
               var2.body.zRot += var7 * 0.05F * var5;
               var12 = 0.15F;
               var11 = 0.15F;
               var13 = var9 * 0.3F;
               var14 = var10 * 0.3F;
               if (var4 == 0) {
                  break;
               }
            case 6:
               var2.rightArm.xRot = var8 * 1.3F * var5;
               var2.leftArm.xRot = -var8 * 1.3F * var5;
               var2.rightLeg.xRot = var8 * 1.5F * var5;
               var2.leftLeg.xRot = -var8 * 1.5F * var5;
               var2.head.xRot = var2.head.xRot + Math.abs(var7) * 0.12F * var5;
               var12 = 0.8F;
               var11 = 0.8F;
               var13 = var9 * 1.6F;
               var14 = var10 * 1.6F;
               if (var4 == 0) {
                  break;
               }
            case 7:
               var2.body.zRot += var7 * 0.1F * var5;
               var2.body.yRot += var7 * 0.12F * var5;
               var2.rightArm.xRot = var8 * 0.45F * var5;
               var2.leftArm.xRot = -var8 * 0.45F * var5;
               var2.rightLeg.yRot = -0.18F * var5;
               var2.leftLeg.yRot = 0.18F * var5;
               var2.head.zRot -= var7 * 0.04F * var5;
               var12 = 0.25F;
               var11 = 0.25F;
               var13 = var9 * 0.7F;
               var14 = var10 * 0.7F;
         }

         var10000 = 4;
      }

      float[] var20 = new float[var10000];
      var20[0] = -var11 * var5;
      var20[1] = -var12 * var5;
      var20[2] = var13 * var5;
      var20[3] = var14 * var5;
      return var20;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
