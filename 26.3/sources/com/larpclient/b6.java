package com.larpclient;

import com.larpclient.module.Module;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import java.util.Optional;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class b6 {
   private static  RenderType g;
   private static  RenderType N;
   private static  int[] V;
   private static  int[] T;
   private static int j;
   private final g6 r;
   private final Matrix4f z;
   private final Vec3 Z;
   private final Vector3f f;
   private final Vector3f k;
   public static int O;

   public b6(PoseStack var1, g6 var2, CameraRenderState var3) {
      int var4 = O;
      super();
      if (var4 == 0) {
         if (j != bk.U) {
            bg.V(g.pipeline());
            bg.V(N.pipeline());
            j = bk.U;
         }

         this.r = var2;
         this.z = var1.last().pose();
         this.Z = var3.pos;
         this.f = new Vector3f(1.0F, 0.0F, 0.0F).rotate(var3.orientation);
         this.k = new Vector3f(0.0F, 1.0F, 0.0F).rotate(var3.orientation);
      }

      if (var4 != 0) {
         Module.Z = !Module.Z;
      }
   }

   private void V(VertexConsumer var1, double var2, double var4, double var6, int var8) {
      var1.addVertex(this.z, (float)(var2 - this.Z.x), (float)(var4 - this.Z.y), (float)(var6 - this.Z.z)).setColor(var8);
   }

   public void d(Vec3 var1, Vec3 var2, double var3, int var5, int var6) {
      double var8 = var2.x + -var1.x;
      double var10 = var2.y + -var1.y;
      int var7 = O;
      double var12 = var2.z + -var1.z;
      double var10000 = var8 * var8 + var10 * var10 + var12 * var12;
      if (var7 == 0) {
         if (var10000 < 1.0E-10) {
            return;
         }

         var10000 = this.Z.x + -var1.x;
      }

      double var14 = var10000;
      double var16 = this.Z.y + -var1.y;
      double var18 = this.Z.z + -var1.z;
      double var20 = var10 * var18 - var12 * var16;
      double var22 = var12 * var14 - var8 * var18;
      double var24 = var8 * var16 - var10 * var14;
      var10000 = var20 * var20 + var22 * var22 + var24 * var24;
      if (var7 == 0) {
         if (var10000 < 1.0E-10) {
            var20 = this.f.x;
            var22 = this.f.y;
            var24 = this.f.z;
         }

         var10000 = Math.sqrt(var20 * var20 + var22 * var22 + var24 * var24);
      }

      label32: {
         double var26 = var10000;
         if (var7 == 0) {
            if (var26 < 1.0E-5F) {
               var24 = 0.0;
               var22 = 0.0;
               var20 = 0.0;
               if (var7 == 0) {
                  break label32;
               }
            }

            var20 /= var26;
            var22 /= var26;
         }

         var24 /= var26;
      }

      double var28 = var3 * 0.5;
      var20 *= var28;
      var22 *= var28;
      var24 *= var28;
      VertexConsumer var30 = this.r.M(g);
      this.V(var30, var1.x + var20, var1.y + var22, var1.z + var24, var5);
      this.V(var30, var2.x + var20, var2.y + var22, var2.z + var24, var6);
      this.V(var30, var2.x + -var20, var2.y + -var22, var2.z + -var24, var6);
      this.V(var30, var1.x + -var20, var1.y + -var22, var1.z + -var24, var5);
      if (Module.Z) {
         O = ++var7;
      }
   }

   public void v(Vec3 var1, double var2, int var4) {
      int var10000 = O;
      VertexConsumer var6 = this.r.M(N);
      float var7 = (float)(var2 * 0.5);
      int var5 = var10000;
      int var8 = 0;

      while (var8 < 4) {
         float var9 = (float)(var1.x - this.Z.x) + (this.f.x * V[var8] + this.k.x * T[var8]) * var7;
         float var10 = (float)(var1.y - this.Z.y) + (this.f.y * V[var8] + this.k.y * T[var8]) * var7;
         float var11 = (float)(var1.z - this.Z.z) + (this.f.z * V[var8] + this.k.z * T[var8]) * var7;
         var6.addVertex(this.z, var9, var10, var11).setUv(V[var8] < 0 ? 0.0F : 1.0F, T[var8] < 0 ? 0.0F : 1.0F).setColor(var4);
         var8++;
         if (var5 != 0) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
