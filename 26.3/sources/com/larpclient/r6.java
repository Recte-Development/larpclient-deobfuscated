package com.larpclient;

import com.larpclient.module.xm;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.io.IOException;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;

public final class r6 {
   private static final int i = 16742436;
   private static final int g = 5949695;
   private static Map<ml, Long> Z;
   private static Map<ml, Long> C;
   private static  String[] a;
   private static  String[] b;

   private r6() {
   }

   public static Identifier x(ml var0) {
      return Identifier.fromNamespaceAndPath(a(-30592, 16806), "models/emotes/" + var0.T + "/albedo.png");
   }

   public static boolean N(PlayerModel var0, AvatarRenderState var1, HumanoidArm var2, PoseStack var3, SubmitNodeCollector var4, int var5) {
      boolean var19 = false;
      boolean var6 = k9.p;
      if (var2 != HumanoidArm.RIGHT) {
         return false;
      }

      hp var7 = (hp)var1;
      float var8 = var7.larp$emoteWeight();
      ml var9 = ml.K(var7.larp$emoteProp());
      float var20;
      int var10000 = (var20 = var8 - 0.0F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
      if (!var6) {
         if (var10000 > 0 && var9 != null) {
            label90: {
               label100: {
                  xm var10 = xm.N();
                  xm var18 = var10;
                  if (!var6) {
                     if (var10 == null) {
                        break label100;
                     }

                     var18 = var10;
                  }

                  var19 = var18.I(var1);
                  if (var6) {
                     break label90;
                  }

                  if (var19) {
                     return false;
                  }
               }

               var19 = m(var9);
            }

            if (!var6) {
               if (var19) {
                  float[] var11 = var7.larp$emoteSample();
                  int var12 = k9.l.z.ordinal() * 10;
                  double var13 = X(var11[var12 + 7], 1.0) * var8;
                  if (!var6) {
                     if (var13 < 0.001) {
                        return true;
                     }

                     var3.pushPose();

                     try {
                        var0.translateToHand(var1, HumanoidArm.RIGHT, var3);
                        var9.i(var3, X(var11[var12 + 3], 0.0), X(var11[var12 + 4], 0.0), X(var11[var12 + 5], 0.0), var13);
                        v(var9, var3, var4, var5, var9.r(var7.larp$emoteCycle()) * var8);
                     } finally {
                        var3.popPose();
                     }
                  }

                  return true;
               }

               var19 = false;
            }

            return var19;
         }

         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   public static void v(ml var0, PoseStack var1, SubmitNodeCollector var2, int var3, float var4) {
      boolean var10000 = k9.p;
      Identifier var6 = x(var0);
      boolean var5 = var10000;
      int var7 = 0xFF000000 | N(var0 == ml.m ? 16742436 : 5949695, var4);
      if (!var5) {
         if (var0 == ml.m) {
            var2.submitCustomGeometry(var1, RenderTypes.entitySolid(var6), (var1x, var2x) -> h3.E(o.C, var1x, var2x, var3));
            if (!var5) {
               if (var4 > 0.0F) {
                  var2.order(1).submitCustomGeometry(var1, RenderTypes.eyes(var6), (var1x, var2x) -> r(o.b, var1x, var2x, var7));
               }

               q2.i(a(-30587, -17289), (o.C.length + o.b.length) / 8 / 4);
            }

            return;
         }

         var2.submitCustomGeometry(var1, RenderTypes.entitySolid(var6), (var1x, var2x) -> h3.E(ql.w, var1x, var2x, var3));
         if (var5) {
            return;
         }

         var2.order(1).submitCustomGeometry(var1, RenderTypes.entityTranslucent(var6), (var1x, var2x) -> h3.E(ql.u, var1x, var2x, var3));
      }

      if (var4 > 0.0F) {
         var2.order(2).submitCustomGeometry(var1, RenderTypes.eyes(var6), (var1x, var2x) -> r(ql.M, var1x, var2x, var7));
      }

      q2.i(a(-30591, -22575), (ql.w.length + ql.u.length + ql.M.length) / 8 / 4);
   }

   private static int N(int var0, float var1) {
      float var2 = Math.clamp(var1, 0.0F, 1.0F);
      return Math.round((var0 >> 16 & 0xFF) * var2) << 16 | Math.round((var0 >> 8 & 0xFF) * var2) << 8 | Math.round((var0 & 0xFF) * var2);
   }

   private static double X(float var0, double var1) {
      boolean var3 = k9.p;
      float var10000 = var0;
      if (!var3) {
         if (Float.isNaN(var0)) {
            return var1;
         }

         var10000 = var0;
      }

      return var10000;
   }

   private static void r(float[] var0, Pose var1, VertexConsumer var2, int var3) {
      byte var5 = 0;
      boolean var4 = k9.p;

      while (var5 < var0.length) {
         var2.addVertex(var1, var0[var5], var0[var5 + 1], var0[var5 + 2])
            .setColor(var3)
            .setUv(var0[var5 + 3], var0[var5 + 4])
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(15728880)
            .setNormal(var1, var0[var5 + 5], var0[var5 + 6], var0[var5 + 7]);
         var5 += 8;
         if (var4) {
            break;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static boolean m(ml var0) {
      long var2 = bk.U;
      boolean var1 = k9.p;
      Long var10000 = var2;
      if (!var1) {
         if (var10000.equals(C.get(var0))) {
            return false;
         }

         var10000 = var2;
      }

      label22:
      if (var1) {
         try {
            gw.C(a(-30585, 30528), a(-30588, -24218), var0.u, var2);
            return true;
         } catch (IOException | RuntimeException var5) {
            C.put(var0, var2);
            gw.F(a(-30586, 23385), var0.u + " palette unavailable; held items stay visible until resource reload", var5);
            return false;
         }
      } else {
         if (var10000.equals(Z.get(var0))) {
            return true;
         }

         try {
            Minecraft.getInstance().getResourceManager().getResourceOrThrow(x(var0));
            Z.put(var0, var2);
            break label22;
         } catch (IOException | RuntimeException var6) {
            C.put(var0, var2);
            gw.F(a(-30586, 23385), var0.u + " palette unavailable; held items stay visible until resource reload", var6);
            return false;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
