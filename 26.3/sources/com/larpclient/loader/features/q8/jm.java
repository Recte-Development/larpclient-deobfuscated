package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.pb;
import com.larpclient.q2;
import com.larpclient.loader.f4;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public final class jm implements f4 {
   private static  Identifier l;
   private static final int Q = 15728880;
   private static final int R = 64;
   private static int u;
   private static int C;
   private static  String[] a;
   private static  String[] b;

   public boolean prepare() {
      return o();
   }

   public void submit(PoseStack var1, OrderedSubmitNodeCollector var2, ModelPart var3, pb var4, int var5, int var6, boolean var7) {
      G(var1, var2, var3, var4, var5, var6, var7);
   }

   static boolean o() {
      int var1 = com.larpclient.bk.U;
      int var0 = __$h.e;
      int var10000 = u;
      if (var0 == 0) {
         if (u == var1) {
            return true;
         }

         var10000 = C;
      }

      if (var0 == 0) {
         if (var10000 != var1) {
            try {
               DynamicTexture var2 = new DynamicTexture(() -> "LARP Korblox leg", 64, 64, false);

               try {
                  label50: {
                     int[] var3 = jt.Q();
                     NativeImage var4 = var2.getPixels();
                     int var5 = 0;

                     while (var5 < var3.length) {
                        var4.setPixel(var5 % 64, var5 / 64, var3[var5]);
                        if (var0 != 0) {
                           break label50;
                        }

                        var5++;
                        if (var0 != 0) {
                           break;
                        }
                     }

                     var2.upload();
                     Minecraft.getInstance().getTextureManager().register(l, var2);
                  }
               } catch (RuntimeException var6) {
                  var2.close();
                  throw var6;
               }

               u = var1;
               gw.C("Korblox", "Leg ready: {} faces, generated {}x{} texture, resource generation {}", new Object[]{jt.I().faces(), 64, 64, var1});
               return true;
            } catch (RuntimeException var7) {
               C = var1;
               gw.F("Korblox", "Leg texture unavailable; native legs stay until resource reload", var7);
               return false;
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   static void G(PoseStack var0, OrderedSubmitNodeCollector var1, ModelPart var2, pb var3, int var4, int var5, boolean var6) {
      int var7 = __$h.e;
      var0.pushPose();
      if (var7 == 0) {
         try {
            var2.translateAndRotate(var0);
            var1.submitCustomGeometry(var0, jm.f.S, (var4x, var5x) -> r(var4x, var5x, var3, var4, var5, var6, false));
            if (var3.glow() > 0.0F) {
               var1.submitCustomGeometry(var0, jm.f.y, (var2x, var3x) -> r(var2x, var3x, var3, 15728880, OverlayTexture.NO_OVERLAY, var6, true));
            }
         } finally {
            var0.popPose();
         }
      }
   }

   static void r(Pose var0, VertexConsumer var1, pb var2, int var3, int var4, boolean var5, boolean var6) {
      long var8 = q2.W();
      jt.h var10 = jt.I();
      float[] var11 = var10.uvs();
      int var10000 = __$h.e;
      float[] var12 = var10.gradient();
      float[] var13 = new float[6];
      int var7 = var10000;
      int[] var14 = var10.quads();
      float var15 = var6 != false ? 0.5F : 0.0F;
      int var16 = 0;

      while (var16 < var10.faces()) {
         int var17 = 0;

         while (true) {
            if (var17 < 4) {
               if (var7 != 0) {
                  break;
               }

               int var10001 = var16;
               byte var10002 = 4;
               if (var7 == 0) {
                  var10001 = var16 * 4;
                  var10002 = (byte)(var5 ? (4 - var17) % 4 : var17);
               }

               int var18;
               label43: {
                  var18 = var14[var10001 + var10002];
                  jt.X(var10, var18, var2.length(), var2.thickness(), var5, var13);
                  var10000 = (var6 ? 1 : 0);
                  if (var7 == 0) {
                     if (var6 != false) {
                        var10000 = jt.I(var2.tip(), var2.glow(), var12[var18]);
                        break label43;
                     }

                     var10000 = var2.hip();
                  }

                  var10000 = jt.Z(var10000, var2.tip(), var12[var18]);
               }

               int var19 = var10000;
               var1.addVertex(var0, var13[0] / 16.0F, var13[1] / 16.0F, var13[2] / 16.0F)
                  .setColor(var19)
                  .setUv(var11[var18 * 2] + var15, var11[var18 * 2 + 1])
                  .setOverlay(var4)
                  .setLight(var3)
                  .setNormal(var0, var13[3], var13[4], var13[5]);
               var17++;
               if (var7 == 0) {
                  continue;
               }
            }

            var16++;
            break;
         }

         if (var7 != 0) {
            break;
         }
      }

      q2.h("Korblox", var8);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class f {
      static final RenderType S = RenderTypes.entityCutout(jm.l);
      static final RenderType y = RenderTypes.eyes(jm.l);
   }
}
