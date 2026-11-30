package com.larpclient;

import com.larpclient.module.o9;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.InteractionHand;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class p5 {
   private static final long a = 250000000L;
   private static final p5.x[] b = new p5.x[]{new p5.x(), new p5.x()};
   private static float L;
   private static float e;
   private static int r;
   private static int B;
   private static long z;

   public static boolean d() {
      Minecraft var1 = Minecraft.getInstance();
      int var10000 = gw.v;
      o9 var2 = o9.d();
      int var0 = var10000;
      o9 var3 = var2;
      if (var0 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      if (var3.isRuntimeActive()) {
         Minecraft var4 = var1;
         if (var0 == 0) {
            if (var1.player == null) {
               return false;
            }

            var4 = var1;
         }

         if (var0 == 0) {
            if (var4.gui.screen() == null) {
               return false;
            }

            var4 = var1;
         }

         if (var4.gui.screen().getClass() == ChatScreen.class) {
            return true;
         }
      }

      return false;
   }

   public static void V() {
      if (d()) {
         Minecraft var0 = Minecraft.getInstance();
         CameraRenderState var1 = var0.gameRenderer.gameRenderState().levelRenderState.cameraRenderState;
         Window var2 = var0.getWindow();
         if (var1 != null && var2.getHeight() > 0) {
            float var3 = (float)Math.tan(Math.toRadians(var1.hudFov) / 2.0);
            e = 1.0F / var3;
            L = e * var2.getHeight() / var2.getWidth();
            r = var2.getGuiScaledWidth();
            B = var2.getGuiScaledHeight();
            z++;
         }
      }
   }

   public static void B(InteractionHand var0, boolean var1, PoseStack var2, ItemStackRenderState var3) {
      int var4 = gw.v;
      int var10000 = (d() ? 1 : 0);
      if (var4 == 0) {
         if (!(var10000 != 0)) {
            return;
         }

         float var8;
         var10000 = (var8 = e - 0.0F) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
      }

      if (var10000 != 0) {
         Matrix4f var5 = new Matrix4f(RenderSystem.getModelViewStack()).mul(var2.last().pose());
         p5.x var6 = K(var0, var1);
         Vector3f var7 = new Vector3f();
         var3.visitExtents(var3x -> var6.O(var5.transformPosition(var3x, var7)));
      }
   }

   public static void A(InteractionHand var0, boolean var1, PoseStack var2, ModelPart var3) {
      int var4 = gw.v;
      int var10000 = (d() ? 1 : 0);
      if (var4 == 0) {
         if (!(var10000 != 0)) {
            return;
         }

         float var9;
         var10000 = (var9 = e - 0.0F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      }

      if (var10000 != 0) {
         Matrix4f var5 = new Matrix4f(RenderSystem.getModelViewStack());
         p5.x var6 = K(var0, var1);
         PoseStack var7 = new PoseStack();
         rc.a(var7, var2.last().pose());
         Vector3f var8 = new Vector3f();
         var3.getExtentsForGui(var7, var3x -> var6.O(var5.transformPosition(var3x, var8)));
      }
   }

   public static void V(InteractionHand var0, boolean var1, PoseStack var2, float[] var3, int var4) {
      int var5 = gw.v;
      int var10000 = (d() ? 1 : 0);
      if (var5 == 0) {
         if (!(var10000 != 0)) {
            return;
         }

         float var10;
         var10000 = (var10 = e - 0.0F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
      }

      if (var10000 != 0) {
         Matrix4f var6 = new Matrix4f(RenderSystem.getModelViewStack()).mul(var2.last().pose());
         p5.x var7 = K(var0, var1);
         Vector3f var8 = new Vector3f();
         byte var9 = 0;

         while (var9 < var3.length) {
            var7.O(var6.transformPosition(var4 * var3[var9], var3[var9 + 1], var3[var9 + 2], var8));
            var9 += 8;
            if (var5 != 0) {
               break;
            }
         }
      }
   }

   public static p5.u u(InteractionHand var0) {
      int var10000 = gw.v;
      p5.x var2 = b[var0.ordinal()];
      int var1 = var10000;
      var10000 = var2.r;
      if (var1 == 0) {
         if (var2.r == 0) {
            return null;
         }

         long var8;
         var10000 = (var8 = System.nanoTime() - var2.k - 250000000L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
      }

      if (var10000 <= 0) {
         double var3 = var2.y / var2.r;
         int var5 = (int)Math.floor(var2.q);
         int var6 = (int)Math.floor(var2.F);
         return new p5.u(
            var0,
            var2.P,
            var5,
            var6,
            Math.max(1, (int)Math.ceil(var2.A) - var5),
            Math.max(1, (int)Math.ceil(var2.Q) - var6),
            2.0 * var3 / (L * r),
            2.0 * var3 / (e * B)
         );
      } else {
         return null;
      }
   }

   private static p5.x K(InteractionHand var0, boolean var1) {
      int var2 = gw.v;
      p5.x var3 = b[var0.ordinal()];
      if (var2 == 0) {
         if (var3.Y != z) {
            var3.x(z, var1);
         }

         var3.k = System.nanoTime();
      }

      return var3;
   }

   private p5() {
   }

   public record u(InteractionHand hand, boolean left, int x, int y, int width, int height, double unitsPerPixelX, double unitsPerPixelY) {
      public boolean contains(double var1, double var3) {
         int var5 = gw.v;
         double var10000 = var1;
         if (var5 == 0) {
            if (!(var1 >= this.x)) {
               return false;
            }

            var10000 = var3;
         }

         int var7;
         p5.u var10002;
         label42: {
            double var10001 = this.y;
            if (var5 == 0) {
               if (!(var10000 >= var10001)) {
                  return false;
               }

               var10000 = var1;
               var7 = this.x;
               var10002 = this;
               if (var5 != 0) {
                  break label42;
               }

               var10001 = this.x + this.width;
            }

            if (!(var10000 < var10001)) {
               return false;
            }

            var10000 = var3;
            var7 = this.y;
            var10002 = this;
         }

         double var8;
         int var6 = (var8 = var10000 - (var7 + var10002.height)) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
         return (boolean)(var5 != 0 ? (var6 != 0) : var6 < 0);
      }
   }

   private static final class x {
      long Y = -1L;
      long k;
      boolean P;
      int r;
      double q;
      double F;
      double A;
      double Q;
      double y;

      void x(long var1, boolean var3) {
         this.Y = var1;
         this.P = var3;
         this.r = 0;
         this.y = 0.0;
         this.q = this.F = Double.MAX_VALUE;
         this.A = this.Q = -Double.MAX_VALUE;
      }

      void O(Vector3fc var1) {
         int var2 = gw.v;
         Vector3fc var10000 = var1;
         if (var2 == 0) {
            if (var1.z() > -0.01F) {
               return;
            }

            var10000 = var1;
         }

         float var3 = -var10000.z();
         double var4 = (p5.L * var1.x() / var3 + 1.0F) / 2.0F * p5.r;
         double var6 = (1.0F - p5.e * var1.y() / var3) / 2.0F * p5.B;
         this.q = Math.min(this.q, var4);
         this.A = Math.max(this.A, var4);
         this.F = Math.min(this.F, var6);
         this.Q = Math.max(this.Q, var6);
         this.y += var3;
         this.r++;
      }
   }
}
