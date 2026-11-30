package com.larpclient;

import com.larpclient.module.wy;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model.Simple;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;

public final class s extends Simple {
   private final HumanoidModel<HumanoidRenderState> F;
   private final ModelPart L;
   private final ModelPart X;
   private final ModelPart u;
   private final ModelPart k;
   private final ModelPart o;
   private final ModelPart h;
   private final AvatarRenderState V = new AvatarRenderState();
   private ky.a I;
   private ky.j f;
   private float w;
   private float T;
   private float O;
   private Object J;
   private static  String[] a;
   private static  String[] b;

   public s(ModelPart var1) {
      super(var1, RenderTypes::entityTranslucent);
      this.F = new HumanoidModel(var1, RenderTypes::entityTranslucent);
      this.L = var1.getChild("head");
      this.X = var1.getChild("body");
      this.u = var1.getChild("right_arm");
      this.k = var1.getChild("left_arm");
      this.o = var1.getChild("right_leg");
      this.h = var1.getChild("left_leg");
   }

   public void X(p4.q var1) {
      this.h(var1, null);
   }

   public void h(p4.q var1, p4.a var2) {
      int var3;
      boolean var6;
      label40: {
         label43: {
            this.V.ageInTicks = var1.ageInTicks();
            int var10000 = p4.J;
            this.V.walkAnimationPos = var1.walkPosition();
            this.V.walkAnimationSpeed = var1.walkSpeed();
            var3 = var10000;
            this.V.yRot = (float)Math.toDegrees(var1.headYaw());
            this.V.xRot = (float)Math.toDegrees(var1.headPitch());
            p4.a var10001 = var2;
            if (var3 == 0) {
               if (var2 == null) {
                  break label43;
               }

               var10001 = var2;
            }

            var6 = var10001.crouch();
            if (var3 != 0) {
               break label40;
            }

            if (var6) {
               var6 = true;
               break label40;
            }
         }

         var6 = false;
      }

      this.V.isCrouching = var6;
      ky.u(this.V, var1);
      this.F.setupAnim(this.V);
      p4.a var5 = var2;
      if (var3 == 0) {
         if (var2 == null) {
            return;
         }

         var5 = var2;
      }

      if (var3 == 0) {
         if (var5.weight() <= 0.0F) {
            return;
         }

         var5 = var2;
      }

      float var4 = var5.weight();
      H(this.u, var2.rightArmX(), var2.rightArmZ(), var4);
      H(this.k, var2.leftArmX(), var2.leftArmZ(), var4);
      H(this.o, var2.rightLegX(), var2.rightLegZ(), var4);
      H(this.h, var2.leftLegX(), var2.leftLegZ(), var4);
      this.L.zRot = this.L.zRot + var2.headRoll() * var4;
   }

   private static void H(ModelPart var0, float var1, float var2, float var3) {
      var0.xRot = var0.xRot + (var1 - var0.xRot) * var3;
      var0.zRot = var0.zRot + (var2 - var0.zRot) * var3;
   }

   public void L(float var1, float var2, float var3) {
      this.w = var1;
      this.T = var2;
      this.O = var3;
   }

   public void j(PoseStack var1) {
      label25: {
         int var2 = p4.J;
         float var10000 = this.w;
         if (var2 == 0) {
            if (this.w != 0.0F) {
               break label25;
            }

            var10000 = this.T;
         }

         if (var2 == 0) {
            if (var10000 != 0.0F) {
               break label25;
            }

            var10000 = this.O;
         }

         if (var10000 == 0.0F) {
            return;
         }
      }

      var1.translate(this.T, this.O, 0.0F);
      var1.rotateAround(Axis.ZP.rotation(this.w), 0.0F, -1.251F, 0.0F);
   }

   AvatarRenderState Z() {
      return this.V;
   }

   ModelPart o() {
      return this.L;
   }

   ModelPart G() {
      return this.X;
   }

   ModelPart K() {
      return this.o;
   }

   ModelPart p() {
      return this.h;
   }

   void J(ky.a var1) {
      int var2;
      pb var5;
      label71: {
         int var10000 = p4.J;
         this.I = var1;
         var2 = var10000;
         ky.a var4 = var1;
         if (var2 == 0) {
            if (var1 == null) {
               var5 = null;
               break label71;
            }

            var4 = var1;
         }

         var5 = var4.korblox();
      }

      pb var3;
      boolean var6;
      label65: {
         label74: {
            var3 = var5;
            ky.a var10001 = var1;
            if (var2 == 0) {
               if (var1 == null) {
                  break label74;
               }

               var10001 = var1;
            }

            var6 = var10001.headless();
            if (var2 != 0) {
               break label65;
            }

            if (var6) {
               var6 = false;
               break label65;
            }
         }

         var6 = true;
      }

      label54: {
         label75: {
            this.L.visible = var6;
            pb var7 = var3;
            if (var2 == 0) {
               if (var3 == null) {
                  break label75;
               }

               var7 = var3;
            }

            var6 = var7.right();
            if (var2 != 0) {
               break label54;
            }

            if (var6) {
               var6 = false;
               break label54;
            }
         }

         var6 = true;
      }

      label43: {
         label76: {
            this.o.visible = var6;
            pb var9 = var3;
            if (var2 == 0) {
               if (var3 == null) {
                  break label76;
               }

               var9 = var3;
            }

            var6 = var9.left();
            if (var2 != 0) {
               break label43;
            }

            if (var6) {
               var6 = false;
               break label43;
            }
         }

         var6 = true;
      }

      this.h.visible = var6;
      this.J = wy.B(this.X, this.o, this.h, this.V, this.J);
   }

   ky.a Y() {
      return this.I;
   }

   void n(ky.j var1) {
      this.f = var1;
   }

   ky.j w() {
      return this.f;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
