package com.larpclient;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;

public final class rs {
   public static final String G = "Tung Tung Tung Sahur";
   private static  Identifier P;
   private static  RenderType Y;
   private static  RenderType A;
   private static mu.a h;
   private static long r;
   private static long R;
   private static  String[] a;
   private static  String[] b;

   private static RenderType g(boolean var0) {
      Builder var1 = RenderPipeline.builder(new Snippet[]{RenderPipelines.GUI_TEXTURED_SNIPPET})
         .withLocation(Identifier.fromNamespaceAndPath("larp-client", var0 ? "sahur_strike" : "sahur_pet"))
         .withFragmentShader(Identifier.fromNamespaceAndPath("larp-client", "particle/sprite"))
         .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
         .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, true))
         .withColorTargetState(ColorTargetState.DEFAULT)
         .withCull(true);
      if (var0) {
         var1.withShaderDefine("DITHER_FADE");
      }

      return RenderType.create(
         var0 ? "larp_sahur_strike" : "larp_sahur_pet",
         RenderSetup.builder(var1.build())
            .withTexture("Sampler0", Identifier.fromNamespaceAndPath("larp-client", "models/pets/sahur/albedo.png"))
            .createRenderSetup()
      );
   }

   public static boolean A() {
      int var0 = gw.v;
      if (h != null) {
         long var1;
         int var10000 = (var1 = r - bk.U) == 0L ? 0 : (var1 < 0L ? -1 : 1);
         if (var0 != 0) {
            return (boolean)(var10000 != 0);
         }

         if (!(var10000 != 0)) {
            return true;
         }
      }

      return false;
   }

   public static mu.a d() {
      if (!A()) {
         throw new IllegalStateException("Sahur asset is not prepared");
      } else {
         return h;
      }
   }

   public static void u() {
      int var0 = gw.v;
      if (h == null || r != bk.U) {
         h = null;

         try {
            InputStream var1 = Minecraft.getInstance().getResourceManager().getResourceOrThrow(P).open();

            try {
               mu.a var2 = mu.k(var1);
               bg.V(Y.pipeline());
               if (var0 != 0) {
                  return;
               }

               h = var2;
               r = bk.U;
               gw.a(a(-11092, 16104), "Static mesh ready: {} triangles, resource generation {}", h.triangles(), r);
            } catch (Throwable var5) {
               if (var0 == 0 && var1 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var4) {
                     var5.addSuppressed(var4);
                  }
               }

               throw var5;
            }

            if (var1 != null) {
               var1.close();
            }
         } catch (IOException var6) {
            throw new IllegalStateException("Sahur asset load failed; reload resources to retry", var6);
         }
      }
   }

   public static void p() {
      int var10000 = gw.v;
      u();
      int var0 = var10000;
      long var1 = R;
      if (var0 == 0) {
         if (R == bk.U) {
            return;
         }

         bg.V(A.pipeline());
         var1 = bk.U;
      }

      R = var1;
   }

   public static void U(sd var0, Vec3 var1, Quaternionfc var2, float var3) {
      if (A()) {
         var0.U(Y, var1, var2, var3, h.vertices(), h.colors());
         q2.U("Sahur triangles", h.triangles());
      }
   }

   public static void D(PoseStack var0, g6 var1, Matrix4f var2) {
      if (A()) {
         Matrix4f var3 = new Matrix4f(var0.last().pose()).mul(var2);
         sd.H(var1, Y, var3, h.vertices(), h.colors());
         q2.U(a(-11103, -4810), h.triangles());
      }
   }

   public static void d(PoseStack var0, g6 var1, Matrix4f var2, float[] var3, int[] var4) {
      if (A()) {
         Matrix4f var5 = new Matrix4f(var0.last().pose()).mul(var2);
         sd.H(var1, Y, var5, var3, var4);
         q2.U("Sahur triangles", var4.length / 3);
      }
   }

   public static void u(PoseStack var0, g6 var1, Matrix4f var2, float[] var3, int[] var4, double var5) {
      int var7 = gw.v;
      byte var10000 = (byte)(A() ? 1 : 0);
      if (var7 == 0) {
         if (var10000 == 0) {
            return;
         }

         double var12;
         var10000 = (byte)((var12 = var5 - 0.001) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1));
      }

      if (var10000 > 0) {
         Matrix4f var8 = new Matrix4f(var0.last().pose()).mul(var2);
         VertexConsumer var9 = var1.M(A);
         int var10 = 0;

         while (true) {
            if (var10 < var4.length) {
               int var11 = var10 * 5;
               if (var7 != 0) {
                  break;
               }

               var9.addVertex(var8, var3[var11], var3[var11 + 1], var3[var11 + 2]).setUv(var3[var11 + 3], var3[var11 + 4]).setColor(gb.b(var4[var10], var5));
               var10++;
               if (var7 == 0) {
                  continue;
               }
            }

            q2.U("Sahur triangles", var4.length / 3);
            break;
         }
      }
   }

   private rs() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
