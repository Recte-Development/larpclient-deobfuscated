package com.larpclient;

import com.larpclient.module.xn;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class sd implements bh {
   public static  RenderType s;
   private static  RenderType[][] n;
   private static  RenderType[][] m;
   private static  RenderType D;
   private static  double[] N;
   private final double[] p = new double[18];
   private static  RenderType[] z;
   private static  RenderType U;
   private boolean V;
   private h0.q Q = ((h0.q)null).m;
   private boolean H;
   private final g6 c;
   private final PoseStack j;
   private final Vector3f W;
   private final Vector3f q;
   private final Matrix4f v;
   private final Vec3 X;
   private static  double[] K;
   private static  double[] Z;
   private static  String[] a;
   private static  String[] b;

   public void e(Vec3 var1, double var2, float var4, float var5, int var6, int var7, boolean var8, float var9) {
      float var20 = 0;

      int var10000 = gw.v;
      RenderType var11 = xn.S(var7, var8);
      int var10 = var10000;
      if (var11 != null) {
         VertexConsumer var12 = this.c.M(var11);
         int var13 = Float.floatToRawIntBits(var4);
         int var14 = Float.floatToRawIntBits(var5);
         int var15 = Math.clamp(Math.round(var9 * 255.0F), 0, 255) << 24 | var6 & 16777215;
         int var16 = 0;

         while (var16 < 4) {
            label33: {
               label32: {
                  var10000 = var16;
                  if (var10 == 0) {
                     if (var16 == 0) {
                        break label32;
                     }

                     var10000 = var16;
                  }

                  if (var10000 != 3) {
                     var20 = 1.25F;
                     break label33;
                  }
               }

               var20 = -1.25F;
            }

            float var17 = var20;
            float var18 = var16 < 2 ? -1.25F : 1.25F;
            var12.addVertex(this.v, (float)(var1.x + var17 * var2 - this.X.x), (float)(var1.y + 0.02 - this.X.y), (float)(var1.z + var18 * var2 - this.X.z))
               .setColor(var15)
               .setUv(var17, var18)
               .setUv1(var13 & 65535, var13 >>> 16)
               .setUv2(var14 & 65535, var14 >>> 16)
               .setNormal(0.0F, 1.0F, 0.0F);
            var16++;
            if (var10 != 0) {
               break;
            }
         }
      }
   }

   public Vector3fc m() {
      return this.W;
   }

   public Vector3fc c() {
      return this.q;
   }

   public void n(RenderType var1, double var2, double var4, double var6, int var8, float var9, float var10, float var11, float var12) {
      int var13 = Float.floatToRawIntBits(var11);
      int var14 = Float.floatToRawIntBits(var12);
      this.c
         .M(var1)
         .addVertex(this.v, (float)(var2 - this.X.x), (float)(var4 - this.X.y), (float)(var6 - this.X.z))
         .setColor(var8)
         .setUv(var9, var10)
         .setUv1(var13 & 65535, var13 >>> 16)
         .setUv2(var14 & 65535, var14 >>> 16)
         .setNormal(0.0F, 1.0F, 0.0F);
   }

   public void v(boolean var1) {
      boolean var10001;
      label22: {
         label24: {
            int var2 = gw.v;
            var10001 = var1;
            if (var2 == 0) {
               if (!var1) {
                  break label24;
               }

               var10001 = aq.J();
            }

            if (var2 != 0) {
               break label22;
            }

            if (var10001) {
               var10001 = true;
               break label22;
            }
         }

         var10001 = false;
      }

      this.V = var10001;
   }

   public void o() {
      this.c.e();
   }

   @Override
   public void blend(h0.q var1) {
      this.Q = var1;
   }

   @Override
   public void solid(boolean var1) {
      this.H = var1;
   }

   public static RenderType M(h0.q var0) {
      return z[var0.ordinal()];
   }

   public static RenderType m$RenderType() {
      return U;
   }

   public static void a() {
      RenderType[] var1 = n[((h0.c)null).o.ordinal()];
      int var2 = var1.length;
      int var0 = gw.v;
      int var3 = 0;

      while (true) {
         if (var3 < var2) {
            RenderType var4 = var1[var3];
            if (var0 != 0) {
               break;
            }

            bg.V(var4.pipeline());
            var3++;
            if (var0 == 0) {
               continue;
            }
         }

         var1 = z;
         var2 = var1.length;
         break;
      }

      var3 = 0;

      while (true) {
         if (var3 < var2) {
            RenderType var6 = var1[var3];
            if (var0 != 0) {
               break;
            }

            bg.V(var6.pipeline());
            var3++;
            if (var0 == 0) {
               continue;
            }
         }

         bg.V(U.pipeline());
         bg.V(D.pipeline());
         break;
      }
   }

   static PreparedRenderType n(PreparedRenderType var0) {
      int var2 = 0;
      int var1 = gw.v;

      PreparedRenderType var10000;
      while (true) {
         if (var2 < 3) {
            var10000 = var0;
            if (var1 != 0) {
               break;
            }

            if (var0.pipeline() == m[0][var2].pipeline()) {
               var10000 = k_.v(var0, n[0][var2].pipeline());
               break;
            }

            var2++;
            if (var1 == 0) {
               continue;
            }
         }

         throw new IllegalArgumentException(a(6204, -20710));
      }

      return var10000;
   }

   public static void R() {
      int var10000 = gw.v;
      RenderType[] var1 = m[((h0.c)null).o.ordinal()];
      int var2 = var1.length;
      int var0 = var10000;
      int var3 = 0;

      while (var3 < var2) {
         RenderType var4 = var1[var3];
         bg.V(var4.pipeline());
         var3++;
         if (var0 != 0) {
            break;
         }
      }
   }

   public sd(PoseStack var1, g6 var2) {
      this(var1, var2, Minecraft.getInstance().gameRenderer.mainCamera().position(), Minecraft.getInstance().gameRenderer.mainCamera().rotation());
   }

   public sd(PoseStack var1, g6 var2, CameraRenderState var3) {
      this(var1, var2, var3.pos, var3.orientation);
   }

   private sd(PoseStack var1, g6 var2, Vec3 var3, Quaternionfc var4) {
      this.c = var2;
      this.j = var1;
      this.W = new Vector3f(1.0F, 0.0F, 0.0F).rotate(var4);
      this.q = new Vector3f(0.0F, 1.0F, 0.0F).rotate(var4);
      this.v = var1.last().pose();
      this.X = var3;
   }

   public PoseStack E() {
      return this.j;
   }

   public g6 h() {
      return this.c;
   }

   public Vec3 B() {
      return this.X;
   }

   public Matrix4f t(Matrix4f var1) {
      return new Matrix4f(this.v).invert().mul(var1);
   }

   public void J(RenderType var1, double var2, double var4, double var6, double var8, double var10, double var12, int var14) {
      double var31 = 0;

      VertexConsumer var16 = this.c.M(var1);
      int var10000 = gw.v;
      double var17 = Math.cos(var12);
      int var15 = var10000;
      double var19 = Math.sin(var12);
      int var21 = 0;

      while (var21 < 4) {
         label29: {
            label28: {
               var10000 = var21;
               if (var15 == 0) {
                  if (var21 == 0) {
                     break label28;
                  }

                  var10000 = var21;
               }

               if (var10000 != 3) {
                  var31 = 1.0;
                  break label29;
               }
            }

            var31 = -1.0;
         }

         double var22 = var31;
         double var24 = var21 < 2 ? -1.0 : 1.0;
         double var26 = (var22 * var17 - var24 * var10 * var19) * var8;
         double var28 = (var22 * var19 + var24 * var10 * var17) * var8;
         var16.addVertex(
               this.v,
               (float)(var2 - this.X.x + this.W.x * var26 + this.q.x * var28),
               (float)(var4 - this.X.y + this.W.y * var26 + this.q.y * var28),
               (float)(var6 - this.X.z + this.W.z * var26 + this.q.z * var28)
            )
            .setUv((float)((var22 + 1.0) * 0.5), (float)((var24 + 1.0) * 0.5))
            .setColor(var14);
         var21++;
         if (var15 != 0) {
            break;
         }
      }
   }

   public void v(RenderType var1, Matrix4f var2, float[] var3, int[] var4) {
      H(this.c, var1, var2, var3, var4);
   }

   public void O(EntityRenderState var1, k1.a var2, int var3, double var4) {
      k1.B(var1, this.j, this.c, var2, var3, var4, false);
   }

   @Override
   public Vector3f viewer(Matrix4f var1, Vector3f var2) {
      return new Matrix4f(var1).invert().transformPosition(var2.set(0.0F, 0.0F, 0.0F));
   }

   @Override
   public void modelVertex(Matrix4f var1, float var2, float var3, float var4, int var5) {
      this.c.M(this.H ? U : z[this.Q.ordinal()]).addVertex(var1, var2, var3, var4).setColor(var5);
   }

   public void U(RenderType var1, Vec3 var2, Quaternionfc var3, float var4, float[] var5, int[] var6) {
      Matrix4f var7 = new Matrix4f(this.v)
         .translate((float)(var2.x - this.X.x), (float)(var2.y - this.X.y), (float)(var2.z - this.X.z))
         .rotate(var3)
         .scale(var4);
      H(this.c, var1, var7, var5, var6);
   }

   public static void H(g6 var0, RenderType var1, Matrix4f var2, float[] var3, int[] var4) {
      int var10000 = gw.v;
      VertexConsumer var6 = var0.M(var1);
      int var7 = 0;
      int var5 = var10000;

      while (var7 < var4.length) {
         int var8 = var7 * 5;
         var6.addVertex(var2, var3[var8], var3[var8 + 1], var3[var8 + 2]).setUv(var3[var8 + 3], var3[var8 + 4]).setColor(var4[var7]);
         var7++;
         if (var5 != 0) {
            break;
         }
      }
   }

   @Override
   public void vertex(double var1, double var3, double var5, int var7) {
      this.c
         .M(z[this.Q.ordinal()])
         .addVertex(this.v, (float)(var1 - this.X.x), (float)(var3 - this.X.y), (float)(var5 - this.X.z))
         .setColor(this.Q == ((h0.q)null).w ? j(var7) : var7);
   }

   private void n(VertexConsumer var1, double var2, double var4, double var6, int var8) {
      var1.addVertex(this.v, (float)(var2 - this.X.x), (float)(var4 - this.X.y), (float)(var6 - this.X.z)).setColor(var8);
   }

   @Override
   public void ribbon(Vec3 var1, Vec3 var2, double var3, int var5, int var6) {
      this.w(var1.x, var1.y, var1.z, var2.x, var2.y, var2.z, var3, var3, var5, var6);
   }

   public void w(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, int var17, int var18) {
      double var20 = var7 - var1;
      int var19 = gw.v;
      double var22 = var9 - var3;
      double var24 = var11 - var5;
      double var10000 = var20;
      if (var19 == 0) {
         if (var20 * var20 + var22 * var22 + var24 * var24 < 1.0E-10) {
            return;
         }

         var10000 = this.X.x - var1;
      }

      double var26 = var10000;
      double var28 = this.X.y - var3;
      double var30 = this.X.z - var5;
      double var32 = var22 * var30 - var24 * var28;
      double var34 = var24 * var26 - var20 * var30;
      double var36 = var20 * var28 - var22 * var26;
      double var38 = Math.sqrt(var32 * var32 + var34 * var34 + var36 * var36);
      var10000 = var38;
      if (var19 == 0) {
         if (var38 < 1.0E-8) {
            var32 = this.W.x;
            var34 = this.W.y;
            var36 = this.W.z;
            var38 = 1.0;
         }

         var32 /= var38 * 2.0;
         var34 /= var38 * 2.0;
         var10000 = var36 / (var38 * 2.0);
      }

      var36 = var10000;
      this.vertex(var1 + var32 * var13, var3 + var34 * var13, var5 + var36 * var13, var17);
      this.vertex(var7 + var32 * var15, var9 + var34 * var15, var11 + var36 * var15, var18);
      this.vertex(var7 - var32 * var15, var9 - var34 * var15, var11 - var36 * var15, var18);
      this.vertex(var1 - var32 * var13, var3 - var34 * var13, var5 - var36 * var13, var17);
   }

   public void n(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, int var17, int var18) {
      this.w(var1, var3, var5, var7, var9, var11, var13 * 2.5, var15 * 2.5, gb.b(var17, 0.07), gb.b(var18, 0.07));
      this.w(var1, var3, var5, var7, var9, var11, var13 * 1.25, var15 * 1.25, gb.b(var17, 0.3), gb.b(var18, 0.3));
      this.w(
         var1,
         var3,
         var5,
         var7,
         var9,
         var11,
         var13 * 0.23,
         var15 * 0.23,
         gb.o(var17, var17 & 0xFF000000 | 16777215, 0.48),
         gb.o(var18, var18 & 0xFF000000 | 16777215, 0.48)
      );
   }

   public void s(gd.m var1, boolean var2) {
      int var4 = 0;
      int var3 = gw.v;

      do {
         byte var10001;
         if (var2 != false) {
            var10001 = 3;
            if (var3 == 0) {
            }
         } else {
            var10001 = 1;
         }

         if (var4 >= var10001) {
            break;
         }

         double var26;
         label81: {
            int var10000 = (com.larpclient.DecompiledValues.integer(var2));
            if (var3 == 0) {
               if (var2 == false) {
                  var26 = 1.0;
                  break label81;
               }

               var10000 = var4;
            }

            if (var3 == 0) {
               if (var10000 == 0) {
                  var26 = 2.5;
                  break label81;
               }

               var10000 = var4;
            }

            var26 = var10000 == 1 ? 1.25 : 0.23;
         }

         double var5 = var26;
         int var7 = 1;

         while (true) {
            if (var7 < var1.s) {
               Vec3 var8 = var1.D[var7 - 1];
               if (var3 != 0) {
                  break;
               }

               Vec3 var9 = var1.D[var7];
               if (var3 == 0) {
                  label54:
                  if (!(var8.distanceToSqr(this.X) > var1.d)) {
                     Vec3 var27 = var8;
                     if (var3 == 0) {
                        if (var8.distanceToSqr(var9) < 1.0E-10) {
                           break label54;
                        }

                        var27 = var1.S[var7 - 1];
                     }

                     Vec3 var10 = var27;
                     Vec3 var11 = var1.S[var7];
                     double var12 = var10.x * var5;
                     double var14 = var10.y * var5;
                     double var16 = var10.z * var5;
                     double var18 = var11.x * var5;
                     double var20 = var11.y * var5;
                     double var22 = var11.z * var5;
                     int var24 = T(var1.c[var7 - 1], var4, (boolean)var2);
                     int var25 = T(var1.c[var7], var4, (boolean)var2);
                     this.vertex(var8.x + var12, var8.y + var14, var8.z + var16, var24);
                     this.vertex(var9.x + var18, var9.y + var20, var9.z + var22, var25);
                     this.vertex(var9.x - var18, var9.y - var20, var9.z - var22, var25);
                     this.vertex(var8.x - var12, var8.y - var14, var8.z - var16, var24);
                  }

                  var7++;
               }

               if (var3 == 0) {
                  continue;
               }
            }

            var4++;
            break;
         }
      } while (var3 == 0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void M(gd.m var1, double var2) {
      int var10000 = gw.v;
      var2 = Math.clamp(var2, 0.0, 0.95);
      int var4 = var10000;
      int var5 = 1;

      while (var5 < var1.s) {
         Vec3 var6 = var1.D[var5 - 1];
         Vec3 var7 = var1.D[var5];
         if (var4 == 0) {
            label40:
            if (!(var6.distanceToSqr(this.X) > var1.d)) {
               Vec3 var18 = var6;
               if (var4 == 0) {
                  if (var6.distanceToSqr(var7) < 1.0E-10) {
                     break label40;
                  }

                  var18 = var1.S[var5 - 1];
               }

               Vec3 var8;
               Vec3 var9;
               int var10;
               int var11;
               var8 = var18;
               var9 = var1.S[var5];
               var10 = var1.c[var5 - 1];
               var11 = var1.c[var5];
               var10000 = var10;
               label47:
               if (var4 == 0) {
                  if (var10 >>> 24 == 0) {
                     var10000 = var11;
                     if (var4 != 0) {
                        break label47;
                     }

                     if (var11 >>> 24 == 0) {
                        break label40;
                     }
                  }

                  var10000 = var10 & 16777215;
               }

               int var12 = var10000;
               int var13 = var11 & 16777215;
               double var21;
               var10000 = (var21 = var2 - 0.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
               int var14;
               if (var4 == 0) {
                  if (var10000 > 0) {
                     this.vertex(var6.x + var8.x * var2, var6.y + var8.y * var2, var6.z + var8.z * var2, var10);
                     this.vertex(var7.x + var9.x * var2, var7.y + var9.y * var2, var7.z + var9.z * var2, var11);
                     this.vertex(var7.x - var9.x * var2, var7.y - var9.y * var2, var7.z - var9.z * var2, var11);
                     this.vertex(var6.x - var8.x * var2, var6.y - var8.y * var2, var6.z - var8.z * var2, var10);
                     var14 = -1;
                     if (var14 > 1) {
                        break label40;
                     }
                  } else {
                     var14 = -1;
                     if (var14 > 1) {
                        break label40;
                     }
                  }
               } else {
                  var14 = var10000;
                  if (var14 > 1) {
                     break label40;
                  }
               }

               while (true) {
                  double var15 = var2 * var14;
                  this.vertex(var6.x + var8.x * var15, var6.y + var8.y * var15, var6.z + var8.z * var15, var10);
                  this.vertex(var7.x + var9.x * var15, var7.y + var9.y * var15, var7.z + var9.z * var15, var11);
                  if (var4 == 0) {
                     this.vertex(var7.x + var9.x * var14, var7.y + var9.y * var14, var7.z + var9.z * var14, var13);
                     this.vertex(var6.x + var8.x * var14, var6.y + var8.y * var14, var6.z + var8.z * var14, var12);
                     var14 += 2;
                     if (var4 != 0 || var14 > 1) {
                        break;
                     }
                  } else {
                     this.vertex(var7.x, var9.y - var8.y * var2, var6.z - var8.z * var2, var10);
                     var14 = -1;
                     if (var14 > 1) {
                        break;
                     }
                  }
               }
            }

            var5++;
         }

         if (var4 != 0) {
            break;
         }
      }
   }

   private static int T(int var0, int var1, boolean var2) {
      int var3 = gw.v;
      int var10000 = (com.larpclient.DecompiledValues.integer(var2));
      if (var3 == 0) {
         if (var2 == false) {
            return var0;
         }

         var10000 = var1;
      }

      if (var3 == 0) {
         if (var10000 < 2) {
            return gb.b(var0, var1 == 0 ? 0.07 : 0.3);
         }

         var10000 = var0;
      }

      return gb.o(var10000, var0 & 0xFF000000 | 16777215, 0.48);
   }

   public void S(Vec3 var1, double var2, double var4, int var6) {
      this.I(var1.x, var1.y, var1.z, var2, var4, var6);
   }

   public void I(double var1, double var3, double var5, double var7, double var9, int var11) {
      this.y(var1, var3, var5, var7, var9, var11, 0.0, 1.0, 0.0);
   }

   public void y(double var1, double var3, double var5, double var7, double var9, int var11, double var12, double var14, double var16) {
      int var18;
      label102: {
         var18 = gw.v;
         double var19 = Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
         if (var18 == 0) {
            if (var19 < 1.0E-8) {
               var12 = 0.0;
               var14 = 1.0;
               var16 = 0.0;
               if (var18 == 0) {
                  break label102;
               }
            }

            var12 /= var19;
            var14 /= var19;
         }

         var16 /= var19;
      }

      double var69;
      label95: {
         var69 = var14;
         if (var18 == 0) {
            if (Math.abs(var14) > 0.95) {
               var69 = 1.0;
               break label95;
            }

            var69 = var16;
         }

         var69 = -var69;
      }

      double var21 = var69;
      double var23 = 0.0;
      var69 = var14;
      if (var18 == 0) {
         var69 = Math.abs(var14) > 0.95 ? 0.0 : var12;
      }

      double var25 = var69;
      double var27 = var21 * var12 + var23 * var14 + var25 * var16;
      var21 -= var12 * var27;
      var23 -= var14 * var27;
      var25 -= var16 * var27;
      double var29 = Math.sqrt(var21 * var21 + var23 * var23 + var25 * var25);
      var21 /= var29;
      var23 /= var29;
      var25 /= var29;
      double var31 = var23 * var16 - var25 * var14;
      double var33 = var25 * var12 - var21 * var16;
      double var35 = var21 * var14 - var23 * var12;
      VertexConsumer var37 = this.c.M(z[this.Q.ordinal()]);
      int var38 = this.Q == ((h0.q)null).w ? 1 : 0;
      int var39 = 0;

      while (var39 < 4) {
         double var40 = Math.max(0.0, var7 + (var39 / 2.0 - 1.0) * var9);
         var69 = 0.0;
         double var10001 = var7;
         double var10002 = ((var39 + 1) / 2.0 - 1.0) * var9;

         label86:
         while (true) {
            double var42;
            label84: {
               var42 = Math.max(var69, var10001 + var10002);
               int var72 = var39;
               if (var18 == 0) {
                  if (var39 == 0) {
                     var69 = 0.0;
                     break label84;
                  }

                  var72 = var39;
               }

               var69 = var72 == 2 ? 1.0 : 0.22;
            }

            double var44;
            label78: {
               var44 = var69;
               int var74 = var39;
               if (var18 == 0) {
                  if (var39 == 3) {
                     var69 = 0.0;
                     break label78;
                  }

                  var74 = var39;
               }

               var69 = var74 == 1 ? 1.0 : 0.22;
            }

            double var46 = var69;
            int var48 = gb.b(var11, var44);
            int var49 = gb.b(var11, var46);
            int var76 = var38;
            if (var18 == 0) {
               if (var38 != 0) {
                  var48 = j(var48);
                  var49 = j(var49);
               }

               var76 = 0;
            }

            int var50 = var76;

            while (var50 < 64) {
               double var51 = var21 * K[var50] + var31 * Z[var50];
               double var53 = var23 * K[var50] + var33 * Z[var50];
               double var55 = var25 * K[var50] + var35 * Z[var50];
               var69 = var21 * K[var50 + 1];
               var10001 = var31;
               var10002 = Z[var50 + 1];
               if (var18 != 0) {
                  continue label86;
               }

               double var57 = var69 + var31 * var10002;
               double var59 = var23 * K[var50 + 1] + var33 * Z[var50 + 1];
               double var61 = var25 * K[var50 + 1] + var35 * Z[var50 + 1];
               this.n(var37, var1 + var51 * var40, var3 + var53 * var40, var5 + var55 * var40, var48);
               this.n(var37, var1 + var57 * var40, var3 + var59 * var40, var5 + var61 * var40, var48);
               this.n(var37, var1 + var57 * var42, var3 + var59 * var42, var5 + var61 * var42, var49);
               this.n(var37, var1 + var51 * var42, var3 + var53 * var42, var5 + var55 * var42, var49);
               var50++;
               if (var18 != 0) {
                  break;
               }
            }

            var39++;
            if (var18 != 0) {
               return;
            }
            break;
         }
      }
   }

   public void Z(double var1, double var3, double var5, double var7, double var9, double var11, double var13, int var15) {
      int var10000 = gw.v;
      hn.b(this.p, var7, var9, var11, var13);
      int var17 = 0;
      int var16 = var10000;

      label29:
      while (true) {
         var10000 = var17;
         int var10001 = hn.Z();

         label27:
         while (var10000 < var10001) {
            int var18 = hn.b(this.p, var17, var15);
            int var19 = 0;

            while (var19 < 4) {
               var10000 = var17;
               var10001 = var19;
               if (var16 != 0) {
                  continue label27;
               }

               int var20 = hn.a(var17, var19) * 3;
               this.vertex(var1 + this.p[var20], var3 + this.p[var20 + 1], var5 + this.p[var20 + 2], var18);
               var19++;
               if (var16 != 0) {
                  break;
               }
            }

            var17++;
            if (var16 != 0) {
               return;
            }
            continue label29;
         }

         return;
      }
   }

   public void o(double var1, double var3, double var5, double var7, double var9, int var11, int var12, boolean var13) {
      int var14 = gw.v;
      byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(var13));
      if (var14 == 0) {
         var10000 = (byte)(var13 != false ? var12 * 2 : var12);
      }

      byte var15 = var10000;
      int var16 = 0;

      while (var16 < var15) {
         double var17;
         double var19;
         double var25;
         label47: {
            label46: {
               var17 = var9 + var16 * Math.PI * 2.0 / var15;
               var19 = var9 + (var16 + 1) * Math.PI * 2.0 / var15;
               int var10001 = (com.larpclient.DecompiledValues.integer(var13));
               if (var14 == 0) {
                  if (var13 == false) {
                     break label46;
                  }

                  var10001 = var16 % 2;
               }

               if (var10001 == 1) {
                  var25 = 0.4;
                  break label47;
               }
            }

            var25 = 1.0;
         }

         double var21;
         label38: {
            label37: {
               var21 = var7 * var25;
               int var26 = (com.larpclient.DecompiledValues.integer(var13));
               if (var14 == 0) {
                  if (var13 == false) {
                     break label37;
                  }

                  var26 = (var16 + 1) % 2;
               }

               if (var26 == 1) {
                  var25 = 0.4;
                  break label38;
               }
            }

            var25 = 1.0;
         }

         double var23 = var7 * var25;
         this.vertex(var1, var3, var5, var11);
         this.vertex(
            var1 + this.W.x * Math.cos(var17) * var21 + this.q.x * Math.sin(var17) * var21,
            var3 + this.W.y * Math.cos(var17) * var21 + this.q.y * Math.sin(var17) * var21,
            var5 + this.W.z * Math.cos(var17) * var21 + this.q.z * Math.sin(var17) * var21,
            var11
         );
         this.vertex(
            var1 + this.W.x * Math.cos(var19) * var23 + this.q.x * Math.sin(var19) * var23,
            var3 + this.W.y * Math.cos(var19) * var23 + this.q.y * Math.sin(var19) * var23,
            var5 + this.W.z * Math.cos(var19) * var23 + this.q.z * Math.sin(var19) * var23,
            var11
         );
         this.vertex(var1, var3, var5, var11);
         var16++;
         if (var14 != 0) {
            break;
         }
      }
   }

   private static int j(int var0) {
      double var1 = (var0 >>> 24) / 255.0;
      return var0 & 0xFF000000 | (int)((var0 >> 16 & 0xFF) * var1) << 16 | (int)((var0 >> 8 & 0xFF) * var1) << 8 | (int)((var0 & 0xFF) * var1);
   }

   public void G(RenderType var1, double var2, double var4, double var6, double var8, double var10, int var12) {
      double var29 = 0;

      int var10000 = gw.v;
      VertexConsumer var14 = this.c.M(var1);
      double var15 = Math.cos(var10);
      double var17 = Math.sin(var10);
      int var13 = var10000;
      int var19 = 0;

      while (var19 < 4) {
         label29: {
            label28: {
               var10000 = var19;
               if (var13 == 0) {
                  if (var19 == 0) {
                     break label28;
                  }

                  var10000 = var19;
               }

               if (var10000 != 3) {
                  var29 = 1.0;
                  break label29;
               }
            }

            var29 = -1.0;
         }

         double var20 = var29;
         double var22 = var19 < 2 ? -1.0 : 1.0;
         double var24 = (var20 * var15 - var22 * var17) * var8;
         double var26 = (var20 * var17 + var22 * var15) * var8;
         var14.addVertex(
               this.v,
               (float)(var2 - this.X.x + this.W.x * var24 + this.q.x * var26),
               (float)(var4 - this.X.y + this.W.y * var24 + this.q.y * var26),
               (float)(var6 - this.X.z + this.W.z * var24 + this.q.z * var26)
            )
            .setUv((float)((var20 + 1.0) * 0.5), (float)((var22 + 1.0) * 0.5))
            .setColor(var12);
         var19++;
         if (var13 != 0) {
            break;
         }
      }
   }

   public void b(double var1, double var3, double var5, double var7, double var9, int var11) {
      this.q(var1, var3, var5, var7, var9, var11, b8.y.Y, 0.0, 0.0, 0.0);
   }

   public void q(double var1, double var3, double var5, double var7, double var9, int var11, b8.y var12, double var13, double var15, double var17) {
      this.p(var1, var3, var5, var7, var9, var11, var12, var13, var15, var17, ((h0.c)null).o);
   }

   public void H(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17, int var19, b8.y var20) {
      double var30 = 0;

      int var10000 = gw.v;
      int var22 = H(var20);
      VertexConsumer var23 = this.c.M(n[((h0.c)null).o.ordinal()][this.Q.ordinal()]);
      int var24 = 0;
      int var21 = var10000;

      while (var24 < 4) {
         label29: {
            label28: {
               var10000 = var24;
               if (var21 == 0) {
                  if (var24 == 0) {
                     break label28;
                  }

                  var10000 = var24;
               }

               if (var10000 != 3) {
                  var30 = 1.0;
                  break label29;
               }
            }

            var30 = -1.0;
         }

         double var25 = var30;
         double var27 = var24 < 2 ? -1.0 : 1.0;
         var23.addVertex(
               this.v,
               (float)(var1 - this.X.x + var7 * var25 + var13 * var27),
               (float)(var3 - this.X.y + var9 * var25 + var15 * var27),
               (float)(var5 - this.X.z + var11 * var25 + var17 * var27)
            )
            .setUv((float)((var22 + (var25 + 1.0) * 0.5) / 9.0), (float)((var27 + 1.0) * 0.5))
            .setColor(var19);
         var24++;
         if (var21 != 0) {
            break;
         }
      }
   }

   private static int H(b8.y var0) {
      int var1 = gw.v;
      int var10000 = 0;
      if (var1 == 0) {
         switch (var0) {
            case e:
               var10000 = 0;
               break;
            case z:
               var10000 = 1;
               break;
            case P:
               var10000 = 2;
               break;
            case Y:
            case E:
               var10000 = 3;
               break;
            case o:
               var10000 = 4;
               break;
            case h:
            case f:
               var10000 = 5;
               break;
            case K:
               var10000 = 6;
               break;
            case V:
               var10000 = 7;
               break;
            default:
               var10000 = 8;
         }
      }

      return var10000;
   }

   public void p(double var1, double var3, double var5, double var7, double var9, int var11, b8.y var12, double var13, double var15, double var17, h0.c var19) {
      b8.y var38 = null;
      int var20;
      int var21;
      double var22;
      label66: {
         double var39;
         label65: {
            label64: {
               int var10000 = gw.v;
               var21 = H(var12);
               var20 = var10000;
               var22 = 1.0;
               if (var20 == 0) {
                  if (var12 != b8.y.W) {
                     var38 = var12;
                     if (var20 != 0) {
                        break label64;
                     }

                     if (var12 != b8.y.P) {
                        break label66;
                     }
                  }

                  var39 = var13;
                  if (var20 != 0) {
                     break label65;
                  }

                  var9 = Math.atan2(var13 * this.q.x + var15 * this.q.y + var17 * this.q.z, var13 * this.W.x + var15 * this.W.y + var17 * this.W.z);
               }

               var38 = var12;
            }

            var39 = var38 == b8.y.W ? 3.0 : 1.6;
         }

         var22 = var39;
      }

      VertexConsumer var24 = this.c.M((this.V ? m : n)[var19.ordinal()][this.Q.ordinal()]);
      double var25 = Math.cos(var9);
      double var27 = Math.sin(var9);
      int var29 = 0;

      while (var29 < 4) {
         double var41;
         label47: {
            label46: {
               int var40 = var29;
               if (var20 == 0) {
                  if (var29 == 0) {
                     break label46;
                  }

                  var40 = var29;
               }

               if (var40 != 3) {
                  var41 = 1.0;
                  break label47;
               }
            }

            var41 = -1.0;
         }

         double var30 = var41;
         double var32 = var29 < 2 ? -1.0 : 1.0;
         double var34 = (var30 * var22 * var25 - var32 * var27) * var7;
         double var36 = (var30 * var22 * var27 + var32 * var25) * var7;
         var24.addVertex(
               this.v,
               (float)(var1 - this.X.x + this.W.x * var34 + this.q.x * var36),
               (float)(var3 - this.X.y + this.W.y * var34 + this.q.y * var36),
               (float)(var5 - this.X.z + this.W.z * var34 + this.q.z * var36)
            )
            .setUv((float)((var21 + (var30 + 1.0) * 0.5) / 9.0), (float)((var32 + 1.0) * 0.5))
            .setColor(var11);
         var29++;
         if (var20 != 0) {
            break;
         }
      }
   }

   public void b(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, int var17) {
      int var10000 = gw.v;
      ks.v(N, var7, var9, var11, var13, var15);
      VertexConsumer var19 = this.c.M(D);
      int var18 = var10000;
      int var20 = 0;

      label29:
      while (true) {
         var10000 = var20;
         int var10001 = 18;

         label27:
         while (var10000 < var10001) {
            int var21 = ks.C(N, var20, var17);
            int var22 = 0;

            while (var22 < 4) {
               var10000 = var20;
               var10001 = var22;
               if (var18 != 0) {
                  continue label27;
               }

               int var23 = ks.D(var20, var22) * 3;
               var19.addVertex(this.v, (float)(var1 - this.X.x + N[var23]), (float)(var3 - this.X.y + N[var23 + 1]), (float)(var5 - this.X.z + N[var23 + 2]))
                  .setUv((float)ks.b(var20, var22), (float)ks.z(var20, var22))
                  .setColor(var21);
               var22++;
               if (var18 != 0) {
                  break;
               }
            }

            var20++;
            if (var18 != 0) {
               return;
            }
            continue label29;
         }

         return;
      }
   }

   public void K(Vec3 var1, double var2, double var4, double var6, double var8, int var10, int var11, double var12) {
      int var10000 = gw.v;
      int var15 = Math.clamp((int)Math.ceil(Math.abs(var8 - var6) * 12.0), 4, 96);
      int var16 = 0;
      int var14 = var10000;

      while (var16 < var15) {
         double var17 = (double)var16 / var15;
         double var19 = (double)(var16 + 1) / var15;
         double var21 = var6 + (var8 - var6) * var17;
         double var23 = var6 + (var8 - var6) * var19;
         int var25 = gb.o(var10, var11, var17);
         int var26 = gb.o(var10, var11, var19);
         double var27 = var1.y + Math.sin(var21 * 2.0) * var12;
         double var29 = var1.y + Math.sin(var23 * 2.0) * var12;
         this.vertex(var1.x + Math.cos(var21) * var2, var27, var1.z + Math.sin(var21) * var2, var25);
         this.vertex(var1.x + Math.cos(var23) * var2, var29, var1.z + Math.sin(var23) * var2, var26);
         this.vertex(var1.x + Math.cos(var23) * (var2 + var4), var29, var1.z + Math.sin(var23) * (var2 + var4), gb.b(var26, 0.15));
         this.vertex(var1.x + Math.cos(var21) * (var2 + var4), var27, var1.z + Math.sin(var21) * (var2 + var4), gb.b(var25, 0.15));
         var16++;
         if (var14 != 0) {
            break;
         }
      }
   }

   public void q(Vec3 var1, double var2, double var4, int var6) {
      int var8 = 0;
      int var7 = gw.v;

      while (var8 < 40) {
         double var9 = var8 * Math.PI / 20.0;
         double var11 = (var8 + 1) * Math.PI / 20.0;
         this.vertex(var1.x + Math.cos(var9) * var2, var1.y, var1.z + Math.sin(var9) * var2, var6);
         this.vertex(var1.x + Math.cos(var11) * var2, var1.y, var1.z + Math.sin(var11) * var2, var6);
         this.vertex(var1.x + Math.cos(var11) * (var2 + var4), var1.y, var1.z + Math.sin(var11) * (var2 + var4), var6);
         this.vertex(var1.x + Math.cos(var9) * (var2 + var4), var1.y, var1.z + Math.sin(var9) * (var2 + var4), var6);
         var8++;
         if (var7 != 0) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
