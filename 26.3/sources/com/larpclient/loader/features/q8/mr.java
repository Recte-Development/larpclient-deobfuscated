package com.larpclient.loader.features.q8;

import com.larpclient.g6;
import com.larpclient.k1;
import com.larpclient.rc;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

public final class mr {
   private PlayerModel c;
   private PlayerModel t;
   private int d = -1;

   public void E() {
      this.c = this.t = null;
      this.d = -1;
   }

   public void b() {
      label15: {
         int var1 = __$h.e;
         mr var10000 = this;
         if (var1 == 0) {
            if (this.d != com.larpclient.bk.U) {
               break label15;
            }

            var10000 = this;
         }

         if (var10000.c != null) {
            return;
         }
      }

      EntityModelSet var2 = Minecraft.getInstance().getEntityModels();
      this.c = new PlayerModel(var2.bakeLayer(ModelLayers.PLAYER), false);
      this.t = new PlayerModel(var2.bakeLayer(ModelLayers.PLAYER_SLIM), true);
      this.d = com.larpclient.bk.U;
   }

   public void u(AvatarRenderState var1, __ var2, __$h[] var3, Vec3 var4, PoseStack var5, g6 var6, int var7, boolean var8) {
      ModelPart var20 = null;
      int var9 = __$h.e;
      mr var10000 = this;
      if (var9 == 0) {
         if (this.d != com.larpclient.bk.U) {
            return;
         }

         var10000 = this;
      }

      if (var10000.c != null) {
         boolean var10 = var1.skin.model() == PlayerModelType.SLIM;
         PlayerModel var11 = var10 ? this.t : this.c;
         Iterator var12 = var11.root().getAllParts().iterator();

         boolean var10001;
         while (true) {
            if (var12.hasNext()) {
               ModelPart var13 = (ModelPart)var12.next();
               var13.resetPose();
               var20 = var13;
               var10001 = true;
               if (var9 != 0) {
                  break;
               }

               var13.visible = true;
               if (var9 == 0) {
                  continue;
               }
            }

            var11.hat.visible = var1.showHat;
            var11.jacket.visible = var1.showJacket;
            var11.leftSleeve.visible = var1.showLeftSleeve;
            var11.rightSleeve.visible = var1.showRightSleeve;
            var11.leftPants.visible = var1.showLeftPants;
            var20 = var11.rightPants;
            var10001 = var1.showRightPants;
            break;
         }

         var20.visible = var10001;
         ModelPart[] var18 = new ModelPart[]{var11.head, var11.body, var11.rightArm, var11.leftArm, var11.rightLeg, var11.leftLeg};
         int var19 = 0;

         while (var19 < var3.length) {
            __$h var14 = var3[var19];
            if (var9 == 0) {
               label102:
               if (!(var14.alpha() <= 0.001)) {
                  double var21 = var14.scale();
                  double var22 = 0.001;
                  if (var9 == 0) {
                     if (var21 <= 0.001) {
                        break label102;
                     }

                     var21 = var14.dissolve();
                     var22 = 1.0;
                  }

                  if (!(var21 >= var22)) {
                     var5.pushPose();

                     try {
                        A(var5, var14, var2.v, var19, var10, var4);
                        k1.J(var18[var19], var5, var6, var1.skin.body().texturePath(), var7, var14.alpha(), var14.dissolve(), var8);
                     } finally {
                        var5.popPose();
                     }
                  }
               }

               var19++;
            }

            if (var9 != 0) {
               break;
            }
         }
      }
   }

   public static void A(PoseStack var0, __$h var1, double var2, int var4, boolean var5, Vec3 var6) {
      int var7;
      label29: {
         var7 = __$h.e;
         PoseStack var10000 = var0;
         if (var7 == 0) {
            var0.translate(var1.position().x - var6.x, var1.position().y - var6.y, var1.position().z - var6.z);
            if (var1.orientation() != null) {
               rc.q(var0, var1.orientation());
               if (var7 == 0) {
                  break label29;
               }
            }

            var10000 = var0;
         }

         rc.q(var10000, new Quaternionf().rotateY((float)(Math.PI - var2)).rotateXYZ((float)var1.rx(), (float)var1.ry(), (float)var1.rz()));
      }

      label22: {
         float var8;
         label21: {
            var8 = (float)(0.9375 * var1.scale());
            if (var7 == 0) {
               if (var1.stretch() != null) {
                  break label21;
               }

               var0.scale(-var8, -var8, var8);
            }

            if (var7 == 0) {
               break label22;
            }
         }

         var0.scale((float)(-var8 * var1.stretch().x), (float)(-var8 * var1.stretch().y), (float)(var8 * var1.stretch().z));
      }

      var0.translate(-__.F(var4, var5) / 16.0, -__.j[var4][1] / 16.0, 0.0);
   }
}
