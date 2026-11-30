package com.larpclient;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.Identifier;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.lwjgl.system.MemoryStack;

public final class as implements AutoCloseable {
   private static  Vector4fc K;
   private static  RenderPipeline Z;
   private static  RenderPipeline G;
   private static  RenderPipeline R;
   private static  RenderPipeline n;
   private static  RenderPipeline m;
   private final String O;
   private final sw g = new sw();
   private TextureTarget T;
   private qu Y;
   private g6 p;
   private int j = -1;
   private boolean I;
   private boolean V;
   private boolean W;
   private boolean l;
   private boolean i;
   private boolean o;
   private float q;
   private k1.a Q;
   private static final long B = 5000000000L;
   private long r;
   private static  String[] a;
   private static  String[] b;

   public as(String var1) {
      this.O = var1;
   }

   private static RenderPipeline Z() {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(N(a(-11379, 1236)))
         .withVertexShader(N(a(-11373, 6365)))
         .withFragmentShader(N(a(-11362, 7720)))
         .withBindGroupLayout(
            BindGroupLayout.builder()
               .withUniform(a(-11368, 22972), k_.D)
               .withUniform(a(-11374, -26888), k_.D)
               .withUniform(a(-11380, 6210), k_.D)
               .withUniform(a(-11377, 15373), UniformType.UNIFORM_BUFFER)
               .build()
         )
         .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
         .withColorTargetState(ColorTargetState.DEFAULT)
         .withCull(false)
         .build();
   }

   private static RenderPipeline S(String var0, boolean var1) {
      Builder var2 = BindGroupLayout.builder().withUniform(a(-11376, -9208), k_.D).withUniform(a(-11335, -24877), UniformType.UNIFORM_BUFFER);
      if (var1) {
         var2.withUniform(a(-11389, 29432), k_.D);
      }

      return RenderPipeline.builder(new Snippet[0])
         .withLocation(N(var0))
         .withVertexShader(N(a(-11369, 10732)))
         .withFragmentShader(N("post/" + var0))
         .withBindGroupLayout(var2.build())
         .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
         .withColorTargetState(var1 ? new ColorTargetState(BlendFunction.TRANSLUCENT) : ColorTargetState.DEFAULT)
         .withCull(false)
         .build();
   }

   private boolean c() {
      int var1;
      boolean var3;
      label32: {
         label31: {
            var1 = gw.v;
            GpuTextureView var10000 = rb.O;
            if (var1 == 0) {
               if (rb.O != null) {
                  break label31;
               }

               var10000 = rb.I;
            }

            if (var10000 == null) {
               var3 = true;
               break label32;
            }
         }

         var3 = false;
      }

      boolean var2 = var3;
      var3 = var2;
      if (var1 == 0) {
         if (!var2) {
            if (var1 != 0) {
               return this.V;
            }

            if (!this.V) {
               this.V = true;
               gw.b(this.O, a(-11381, -27997));
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private boolean s() {
      int var1 = gw.v;
      as var10000 = this;
      if (var1 == 0) {
         if (this.j != bk.U) {
            this.close();
            this.j = bk.U;
            this.I = false;
            this.Q = null;
         }

         var10000 = this;
      }

      boolean var4 = var10000.I;
      if (var1 == 0) {
         if (!var10000.I) {
            boolean var7 = this.c();
            if (var1 != 0) {
               return var7;
            }

            if (var7) {
               try {
                  RenderTarget var2;
                  var2 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
                  var10000 = this;
                  label52:
                  if (var1 == 0) {
                     label50:
                     if (this.T != null) {
                        var10000 = this;
                        if (var1 == 0) {
                           if (this.T.width == var2.width) {
                              var10000 = this;
                              if (var1 != 0) {
                                 break label52;
                              }

                              if (this.T.height == var2.height) {
                                 break label50;
                              }
                           }

                           var10000 = this;
                        }

                        var10000.close();
                     }

                     var10000 = this;
                  }

                  if (var1 == 0) {
                     if (var10000.T != null) {
                        return true;
                     }

                     bg.V(Z);
                     bg.V(G);
                     bg.V(R);
                     bg.V(n);
                     this.g.q(var2.width, var2.height, 1, sw.h.p);
                     this.T = k_.p("Larp " + this.O + " gradient", var2.width, var2.height, false, GpuFormat.RGBA8_UNORM);
                     this.Y = new qu(() -> "Larp " + this.O + " gradient parameters", 128, 80);
                     var10000 = this;
                  }

                  gw.C(var10000.O, a(-11371, -700), var2.width, var2.height);
                  return true;
               } catch (RuntimeException var3) {
                  this.p(a(-11366, 26000), var3);
                  return false;
               }
            }
         }

         var4 = false;
      }

      return var4;
   }

   public void Y(List<as.o> var1, PoseStack var2, ae.w var3, boolean var4, k1.a var5, double var6, float var8) {
      if (var1.isEmpty()) {
         this.Y();
      } else {
         this.w((var6x, var7) -> {
            int var8x = gw.v;
            boolean var9 = var7 != k1.a.Z;

            for (as.o var11 : var1) {
               if (var8x == 0) {
                  if (var9) {
                     int var12;
                     label31: {
                        ae.w var10000 = var3;
                        if (var8x == 0) {
                           if (var3.entityColor()) {
                              var12 = V(var11.color);
                              break label31;
                           }

                           var10000 = var3;
                        }

                        var12 = var10000.color2();
                     }

                     k1.l(var12, var6, var8);
                  }

                  k1.r(var11.state, var2, var6x, var7, var11.color, 1.0, false, false);
               }

               if (var8x != 0) {
                  break;
               }
            }
         }, var3, var4, var5, a(-11333, -17348));
      }
   }

   public void m(as.h var1, ae.w var2, boolean var3, k1.a var4) {
      this.w(var1, var2, var3, var4, a(-11365, -31464));
   }

   public void Y() {
      int var10000 = gw.v;
      long var2 = System.nanoTime();
      int var1 = var10000;
      long var4 = this.r;
      if (var1 == 0) {
         if (this.r == 0L) {
            this.r = var2;
            if (var1 == 0) {
               return;
            }
         }

         var4 = var2 - this.r;
      }

      if (var4 > 5000000000L) {
         this.close();
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void w(as.h var1, ae.w var2, boolean var3, k1.a var4, String var5) {
      as var34 = null;
      int var6;
      k1.a var33;
      label305: {
         label304: {
            label308: {
               int var10000 = gw.v;
               this.r = 0L;
               var6 = var10000;
               boolean var31 = this.s();
               if (var6 == 0) {
                  if (!var31) {
                     return;
                  }

                  var33 = var4;
                  if (var6 != 0) {
                     break label308;
                  }

                  var31 = k1.J(var4);
               }

               if (var31) {
                  var33 = var4;
                  if (var6 != 0) {
                     break label305;
                  }

                  if (var4 != this.Q) {
                     break label304;
                  }
               }

               var33 = k1.a.Z;
            }

            var4 = var33;
         }

         var33 = var4;
      }

      boolean var7 = var33 != k1.a.Z;
      boolean var8 = false;
      GpuTextureView var9 = rb.O;
      GpuTextureView var10 = rb.I;
      boolean var18 = false /* VF: Semaphore variable */;

      label319: {
         try {
            float var37;
            label264: {
               var18 = true;
               var34 = this;
               boolean var10001 = true;
               if (var6 == 0) {
                  this.i = true;
                  this.o = var3;
                  var34 = this;
                  if (!var7) {
                     var37 = 0.0F;
                     break label264;
                  }

                  var10001 = k1.W(var4);
               }

               var37 = var10001 ? 2.0F : 1.0F;
            }

            var34.q = var37;
            if (a2.G() == null) {
               throw new IllegalStateException(a(-11388, 14188));
            }

            label270: {
               as var35 = this;
               if (var6 == 0) {
                  if (this.p != null) {
                     break label270;
                  }

                  var35 = this;
               }

               var35.p = new g6();
            }

            CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
            var11.clearColorTexture(this.g.n.getColorTexture(), K);
            var11.clearDepthTexture(this.g.n.getDepthTexture(), 0.0);
            rb.O = this.g.n.getColorTextureView();
            rb.I = this.g.n.getDepthTextureView();

            try {
               k1.v(this.g.n.width, this.g.n.height);
               var8 = var7;
               var1.B(this.p, var4);
               this.p.e();
               var8 = false;
            } finally {
               int[] var12 = k1.Q();
               rb.O = var9;
               rb.I = var10;
            }

            Object var25;
            label279: {
               var33 = (k1.a)var25;
               if (var6 == 0) {
                  if (var25 == null) {
                     break label279;
                  }

                  var33 = (k1.a)var25;
               }

               if (((Object[])var33)[2] <= 0) {
                  var18 = false;
                  break label319;
               }
            }

            this.w(var2, (int[])var25);
            var18 = false;
            break label319;
         } catch (RuntimeException var23) {
            label259: {
               label258: {
                  if (var6 == 0) {
                     if (!var8) {
                        break label258;
                     }

                     this.Q = var4;
                     gw.F(this.O, "stage=surface style " + var4 + "; gradient surface retained until resource reload", var23);
                     this.close();
                  }

                  if (var6 == 0) {
                     var18 = false;
                     break label259;
                  }
               }

               this.p(var5, var23);
               var18 = false;
            }
         } finally {
            if (var18) {
               rb.O = var9;
               if (var6 == 0) {
                  rb.I = var10;
                  if (this.p != null) {
                     this.p.E();
                  }

                  this.i = false;
                  this.q = 0.0F;
               }
            }
         }

         rb.O = var9;
         rb.I = var10;
         if (var6 == 0) {
            if (this.p != null) {
               this.p.E();
            }

            this.i = false;
            this.q = 0.0F;
         }

         return;
      }

      rb.O = var9;
      if (var6 == 0) {
         rb.I = var10;
         if (this.p != null) {
            this.p.E();
         }

         this.i = false;
         this.q = 0.0F;
      }
   }

   private static int V(int var0) {
      return 0xFF000000 | (var0 >> 16 & 0xFF) * 56 / 255 << 16 | (var0 >> 8 & 0xFF) * 56 / 255 << 8 | (var0 & 0xFF) * 56 / 255;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public boolean v() {
      int var10000 = gw.v;
      this.W = false;
      int var1 = var10000;
      as var5 = this;
      label26:
      if (var1 != 0) {
         try {
            if (var1 == 0) {
               if (!var5.l) {
                  bg.V(m);
                  this.l = true;
               }

               bk.D(bg.Q, h4.Q(Minecraft.getInstance().gameRenderer.mainRenderTarget()), this.T);
               var5 = this;
            }

            var5.W = true;
            return true;
         } catch (RuntimeException var3) {
            this.p(a(-11334, 1788), var3);
            return false;
         }
      } else {
         if (!this.s()) {
            return false;
         }

         try {
            var5 = this;
            break label26;
         } catch (RuntimeException var4) {
            this.p(a(-11334, 1788), var4);
            return false;
         }
      }
   }

   public void K(ae.w var1) {
      int var2 = gw.v;
      RenderTarget var3 = this.Z$RenderTarget();
      if (var2 == 0) {
         if (var3 == null) {
            return;
         }

         try {
            this.w(var1, null);
         } catch (RuntimeException var5) {
            this.p(a(-11375, -11992), var5);
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void T(List<as.s> var1) {
      int var10000 = gw.v;
      RenderTarget var3 = this.Z$RenderTarget();
      int var2 = var10000;
      if (var3 != null) {
         long var4 = q2.W();
         boolean var11 = false /* VF: Semaphore variable */;

         label78: {
            try {
               var11 = true;

               for (as.s var7 : var1) {
                  this.I(Z, this.g.n, this.T, var7.frame(), 0.0F, 0.0F, var7);
                  this.I(n, this.T, var3, var7.frame(), 0.0F, 0.0F, var7);
                  if (var2 != 0) {
                     var11 = false;
                     return;
                  }

                  if (var2 != 0) {
                     break;
                  }
               }

               a2.U();
               var11 = false;
               break label78;
            } catch (RuntimeException var12) {
               this.p(a(-11382, 29896), var12);
               var11 = false;
            } finally {
               if (var11) {
                  q2.h(this.O + " gradient post", var4);
               }
            }

            q2.h(this.O + " gradient post", var4);
            return;
         }

         q2.h(this.O + " gradient post", var4);
      }
   }

   private RenderTarget Z$RenderTarget() {
      RenderPass var11 = null;
      as var10;
      label71: {
         int var1 = gw.v;
         var10 = this;
         if (var1 == 0) {
            if (!this.W) {
               return null;
            }

            var10 = this;
            if (var1 != 0) {
               break label71;
            }

            this.W = false;
            var10 = this;
         }

         if (var10.c()) {
            try {
               RenderTarget var2 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
               if (var1 == 0) {
                  if (var2.width == this.T.width && var2.height == this.T.height) {
                     CommandEncoder var3 = RenderSystem.getDevice().createCommandEncoder();
                     RenderPass var4 = var3.createRenderPass(() -> "Larp " + this.O + " silhouette", this.g.n.getColorTextureView(), Optional.empty());

                     label74: {
                        try {
                           k_.x(var4, m);
                           GpuSampler var5 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
                           var11 = var4;
                           if (var1 != 0) {
                              break label74;
                           }

                           k_.Q(var4, a(-11383, -29051), this.T.getColorTextureView(), var5);
                           k_.Q(var4, a(-11364, -21859), h4.Q(var2).getColorTextureView(), var5);
                           k_.Q(var4, a(-11378, 25968), var2.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                           var4.draw(3, 1, 0, 0);
                        } catch (Throwable var8) {
                           if (var1 == 0 && var4 != null) {
                              try {
                                 var4.close();
                              } catch (Throwable var7) {
                                 var8.addSuppressed(var7);
                              }
                           }

                           throw var8;
                        }

                        if (var4 == null) {
                           return var2;
                        }

                        var11 = var4;
                     }

                     var11.close();
                     return var2;
                  }

                  this.close();
               }

               return null;
            } catch (RuntimeException var9) {
               this.p(a(-11387, 31538), var9);
               return null;
            }
         }

         var10 = this;
      }

      var10.close();
      return null;
   }

   public static int[][] M(int[] var0, float var1, float var2) {
      int var4;
      int var10;
      label14: {
         var10 = gw.v;
         var4 = (int)Math.ceil(Math.max(var1, 1.0F));
         int var3 = var10;
         float var9 = var2;
         if (var3 == 0) {
            if (!(var2 > 0.0F)) {
               var10 = 0;
               break label14;
            }

            var9 = Math.clamp(var2, 1.0F, 32.0F);
         }

         var10 = (int)Math.ceil(var9);
      }

      int var5 = var10;
      int[] var6 = S(var0, var4 + var5 + 2);
      int[] var7 = S(var6, var5 + 1);
      int[] var8 = S(var7, var5 + 1);
      return new int[][]{S(var8, var4 + 1), var8, var7, var6};
   }

   private static int[] S(int[] var0, int var1) {
      return new int[]{var0[0] - var1, var0[1] - var1, var0[2] + 2 * var1, var0[3] + 2 * var1};
   }

   private static as.s b(int[][] var0, int var1, ae.w var2) {
      int var3 = gw.v;
      int[][] var10000 = var0;
      if (var3 == 0) {
         if (var0 == null) {
            return null;
         }

         var10000 = var0;
      }

      int[] var4 = var10000[var1];
      return new as.s(var4[0], var4[1], var4[2], var4[3], var2);
   }

   private void w(ae.w var1, int[] var2) {
      int[][] var11 = null;
      int var10000 = gw.v;
      long var4 = q2.W();
      int var3 = var10000;

      try {
         label106: {
            int[] var10 = var2;
            if (var3 == 0) {
               if (var2 == null) {
                  var11 = null;
                  break label106;
               }

               var10 = var2;
            }

            float var14;
            float var10001;
            label97: {
               var10001 = var1.lineWidth();
               ae.w var10002 = var1;
               if (var3 == 0) {
                  if (!var1.glowing()) {
                     var14 = 0.0F;
                     break label97;
                  }

                  var10002 = var1;
               }

               var14 = var10002.radius();
            }

            var11 = M(var10, var10001, var14);
         }

         int[][] var6 = var11;
         as var12 = this;
         if (var3 == 0) {
            if (this.i) {
               this.I(G, this.g.n, this.g.q, var1, 0.0F, 0.0F, b(var6, 0, var1));
            }

            var12 = this;
         }

         RenderPipeline var13;
         TextureTarget var16;
         label86: {
            var13 = Z;
            as var15 = this;
            if (var3 == 0) {
               if (this.i) {
                  var16 = this.g.q;
                  break label86;
               }

               var15 = this;
            }

            var16 = var15.g.n;
         }

         Object var10003 = this.T;
         ae.w var10004 = var1;
         float var10005 = 0.0F;
         float var10006 = 0.0F;
         int[][] var10007 = var6;
         if (var3 == 0) {
            var12.I(Z, var16, this.T, var1, 0.0F, 0.0F, b(var6, 1, var1));
            if (var1.glowing()) {
               this.I(R, this.T, this.g.q, var1, 1.0F, 0.0F, b(var6, 2, var1));
               this.I(R, this.g.q, this.g.l, var1, 0.0F, 1.0F, b(var6, 3, var1));
            }

            var12 = this;
            var13 = n;
            var16 = this.T;
            var10003 = h4.C(Minecraft.getInstance().gameRenderer.mainRenderTarget());
            var10004 = var1;
            var10005 = 0.0F;
            var10006 = 0.0F;
            var10007 = var6;
         }

         var12.I(var13, var16, (RenderTarget)var10003, var10004, var10005, var10006, b(var10007, 3, var1));
         a2.U();
      } finally {
         q2.h(this.O + " gradient post", var4);
      }
   }

   private void I(RenderPipeline var1, RenderTarget var2, RenderTarget var3, ae.w var4, float var5, float var6, as.s var7) {
      java.nio.ByteBuffer var25 = null;
      int var10000 = gw.v;
      CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
      MemoryStack var11 = MemoryStack.stackPush();
      int var8 = var10000;

      GpuBuffer var10;
      label109: {
         try {
            ByteBuffer var12 = var11.malloc(80);
            ByteBuffer var24 = var12.putFloat(var4.lineWidth());
            float var10001 = var4.scale();
            if (var8 == 0) {
               var24.putFloat(var10001).putFloat(var4.fill()).putFloat(var4.outline());
               var24 = var12;
               var10001 = var4.entityColor() ? 1.0F : 0.0F;
            }

            label102: {
               var25 = var24.putFloat(var10001);
               ae.w var29 = var4;
               if (var8 == 0) {
                  var25 = var25.putFloat(var4.phase()).putFloat(var4.radius());
                  if (!var4.glowing()) {
                     var10001 = 0.0F;
                     break label102;
                  }

                  var29 = var4;
               }

               var10001 = var29.intensity();
            }

            var25.putFloat(var10001);
            Y(var12, var4.color1());
            Y(var12, var4.color2());
            ByteBuffer var26 = var12;
            var10001 = var5;
            if (var8 == 0) {
               var26 = var12.putFloat(var5).putFloat(var6);
               var10001 = this.o ? 1.0F : 0.0F;
            }

            var26.putFloat(var10001).putFloat(this.q).flip();
            var10 = this.Y.k(var12);
            if (var8 != 0) {
               break label109;
            }
         } catch (Throwable var19) {
            if (var8 == 0 && var11 != null) {
               try {
                  var11.close();
               } catch (Throwable var17) {
                  var19.addSuppressed(var17);
               }
            }

            throw var19;
         }

         if (var11 != null) {
            var11.close();
         }
      }

      RenderPass var20 = var9.createRenderPass(() -> "Larp " + this.O + " " + var1.getLocation(), var3.getColorTextureView(), Optional.empty());

      try {
         RenderPass var27 = var20;
         if (var8 == 0) {
            k_.x(var20, var1);
            if (var7 != null) {
               int var21 = Math.clamp(var7.x(), 0, var3.width);
               int var13 = Math.clamp(var7.y(), 0, var3.height);
               int var14 = Math.clamp(var7.x() + var7.width(), var21, var3.width);
               int var15 = Math.clamp(var7.y() + var7.height(), var13, var3.height);
               var20.enableScissor(var21, var3.height - var15, var14 - var21, var15 - var13);
            }

            var27 = var20;
         }

         var27.setUniform(a(-11335, -24877), var10.slice());
         GpuSampler var22 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
         k_.Q(var20, a(-11376, -9208), var2.getColorTextureView(), var22);
         RenderPipeline var28 = var1;
         if (var8 == 0) {
            if (var1 == G) {
               GpuSampler var23 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
               k_.Q(var20, a(-11376, -9208), var2.getColorTextureView(), var23);
               k_.Q(var20, a(-11384, -27005), this.g.n.getDepthTextureView(), var23);
               k_.Q(var20, a(-11386, -25320), a2.G(), var23);
            }

            var28 = var1;
         }

         if (var28 == n) {
            k_.Q(var20, a(-11329, 32419), (var4.glowing() ? this.g.l : this.T).getColorTextureView(), var22);
         }

         var20.draw(3, 1, 0, 0);
         q2.U(this.O + " fullscreen draws", 1L);
         if (var8 != 0) {
            return;
         }
      } catch (Throwable var18) {
         if (var8 == 0 && var20 != null) {
            try {
               var20.close();
            } catch (Throwable var16) {
               var18.addSuppressed(var16);
            }
         }

         throw var18;
      }

      if (var20 != null) {
         var20.close();
      }
   }

   private static void Y(ByteBuffer var0, int var1) {
      var0.putFloat((var1 >> 16 & 0xFF) / 255.0F).putFloat((var1 >> 8 & 0xFF) / 255.0F).putFloat((var1 & 0xFF) / 255.0F).putFloat((var1 >>> 24) / 255.0F);
   }

   private void p(String var1, RuntimeException var2) {
      this.I = true;
      this.close();
      gw.F(this.O, "stage=" + var1 + "; gradient pass disabled until resource reload; ordinary models retained", var2);
   }

   @Override
   public void close() {
      this.W = false;
      int var10000 = gw.v;
      this.l = false;
      this.r = 0L;
      int var1 = var10000;
      TextureTarget var2 = this.T;
      this.T = null;
      qu var3 = this.Y;
      this.Y = null;
      g6 var4 = this.p;
      this.p = null;
      RuntimeException var5 = null;
      Runnable[] var6 = new Runnable[]{this.g::close, () -> {
         int var1x = gw.v;
         TextureTarget var10000x = var2;
         if (var1x == 0) {
            if (var2 == null) {
               return;
            }

            var10000x = var2;
         }

         var10000x.destroyBuffers();
      }, () -> {
         int var1x = gw.v;
         qu var10000x = var3;
         if (var1x == 0) {
            if (var3 == null) {
               return;
            }

            var10000x = var3;
         }

         var10000x.close();
      }, () -> {
         int var1x = gw.v;
         g6 var10000x = var4;
         if (var1x == 0) {
            if (var4 == null) {
               return;
            }

            var10000x = var4;
         }

         var10000x.close();
      }};
      int var7 = var6.length;
      int var8 = 0;

      while (true) {
         if (var8 < var7) {
            Runnable var9 = var6[var8];
            var10000 = var1;

            try {
               if (var10000 != 0) {
                  break;
               }

               var9.run();
            } catch (RuntimeException var11) {
               label46: {
                  RuntimeException var13 = var5;
                  if (var1 == 0) {
                     if (var5 == null) {
                        var5 = var11;
                        if (var1 == 0) {
                           break label46;
                        }
                     }

                     var13 = var5;
                  }

                  var13.addSuppressed(var11);
               }
            }

            var8++;
            if (var1 == 0) {
               continue;
            }
         }

         if (var5 != null) {
            gw.F(this.O, a(-11390, 23441), var5);
         }
         break;
      }
   }

   private static Identifier N(String var0) {
      return Identifier.fromNamespaceAndPath(a(-11370, -28773), var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public interface h {
      void B(g6 var1, k1.a var2);
   }

   public record o(EntityRenderState state, int color) {
   }

   public record s(int x, int y, int width, int height, ae.w frame) {
   }
}
