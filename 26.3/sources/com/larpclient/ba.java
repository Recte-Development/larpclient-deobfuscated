package com.larpclient;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice.MappedView;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.BlendFactor;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.pip.GuiBannerResultRenderer;
import net.minecraft.client.gui.render.pip.GuiBookModelRenderer;
import net.minecraft.client.gui.render.pip.GuiEntityRenderer;
import net.minecraft.client.gui.render.pip.GuiProfilerChartRenderer;
import net.minecraft.client.gui.render.pip.GuiSkinRenderer;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher.PreparedFrame;
import net.minecraft.client.renderer.gizmos.DrawableGizmoPrimitives;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.client.renderer.state.gui.GuiRenderState.TraverseRange;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.gizmos.SimpleGizmoCollector.GizmoInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import org.joml.Vector4f;

final class ba {
   private static  Vector4f e;
   private static final int Z = 3;
   static RenderPipeline L;
   static RenderPipeline o;
   static RenderPipeline n;
   static RenderPipeline k;
   static RenderPipeline S;
   private final GuiRenderState X = new GuiRenderState();
   private GuiRenderer b;
   private TextureTarget W;
   private TextureTarget u;
   private TextureTarget Q;
   private TextureTarget R;
   private TextureTarget y;
   private TextureTarget U;
   private boolean w;
   private long i = -1L;
   private final ba.l[] C = new ba.l[3];
   private boolean g;
   private boolean x;
   private boolean m;
   private boolean D;
   private long K = -1L;
   private long s = -1L;
   private int M;
   private static  String[] a;
   private static  String[] c;

   private static ColorTargetState Q() {
      return new ColorTargetState(new BlendFunction(BlendFactor.ONE_MINUS_DST_ALPHA, BlendFactor.ONE, BlendFactor.ONE_MINUS_DST_ALPHA, BlendFactor.ONE));
   }

   GuiRenderState U() {
      return this.X;
   }

   boolean C(Object var1) {
      int var2 = md.n.n;
      Object var10000 = var1;
      if (var2 == 0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      return var10000 == this.b;
   }

   RenderTarget f() {
      return this.W;
   }

   boolean c() {
      return this.x;
   }

   boolean H() {
      int var1 = md.n.n;
      int var10000 = this.M;
      if (var1 == 0) {
         var10000 = this.M > 0 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   boolean j(long var1) {
      int var3 = md.n.n;
      long var4;
      int var10000 = (var4 = this.K - var1) == 0L ? 0 : (var4 < 0L ? -1 : 1);
      if (var3 == 0) {
         var10000 = ((var10000 == 0) ? 1 : 0);
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   RenderTarget t() {
      int var1 = md.n.n;
      ba var10000 = this;
      if (var1 == 0) {
         if (this.M <= 0) {
            return null;
         }

         var10000 = this;
      }

      return var10000.u;
   }

   boolean N() {
      int var10000 = md.n.n;
      boolean[] var2 = new boolean[]{false};
      this.X.forEachElement(var1x -> var2[0] = true, TraverseRange.ALL);
      int var1 = var10000;
      boolean[] var3 = var2;
      byte var10001 = 0;
      if (var1 == 0) {
         if (!var2[0]) {
            this.X.forEachText(var1x -> var2[0] = true);
         }

         var3 = var2;
         var10001 = 0;
      }

      if (var1 == 0) {
         if (!var3[var10001]) {
            this.X.forEachItem(var1x -> var2[0] = true);
         }

         var3 = var2;
         if (var1 != 0) {
            return var2[0];
         }

         var10001 = 0;
      }

      if (!var3[var10001]) {
         this.X.forEachPictureInPicture(var1x -> var2[0] = true);
      }

      return var2[0];
   }

   void a(long var1) {
      if (this.K != var1) {
         RenderTarget var3 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
         this.u = X(this.u, a(-5749, 27019), var3.width, var3.height, true);
         CommandEncoder var4 = RenderSystem.getDevice().createCommandEncoder();
         var4.clearColorTexture(this.u.getColorTexture(), e);
         this.K = var1;
         this.m = false;
         this.D = false;
      }
   }

   RenderTarget a$RenderTarget(long var1) {
      this.a(var1);
      this.p();
      return this.u;
   }

   private void p() {
      int var1 = md.n.n;
      ba var10000 = this;
      if (var1 == 0) {
         if (this.m) {
            return;
         }

         this.u.copyDepthFrom(Minecraft.getInstance().gameRenderer.mainRenderTarget());
         var10000 = this;
      }

      var10000.m = true;
   }

   RenderTarget Y(long var1) {
      int var10000 = md.n.n;
      this.a(var1);
      int var3 = var10000;
      RenderTarget var4 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      ba var5 = this;
      if (var3 == 0) {
         this.Q = X(this.Q, a(-5707, 1102), var4.width, var4.height, true);
         if (!this.D) {
            RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(this.Q.getColorTexture(), e, this.Q.getDepthTexture(), 0.0);
            this.D = true;
         }

         var5 = this;
      }

      return var5.Q;
   }

   void x(long var1, boolean var3) {
      RenderPass var16 = null;
      int var4 = md.n.n;
      ba var10000 = this;
      if (var4 == 0) {
         if (!this.D) {
            return;
         }

         var10000 = this;
      }

      if (var4 == 0) {
         if (var10000.K != var1) {
            return;
         }

         var10000 = this;
      }

      if (!var10000.x) {
         label60: {
            RenderTarget var5 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
            var10000 = this;
            if (var4 == 0) {
               this.p();
               if (!var3) {
                  var10000 = var5;
                  break label60;
               }

               var10000 = this;
            }

            var10000 = var10000.u;
         }

         Object var6 = var10000;

         try {
            this.M();
            GpuSampler var7 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
            RenderPass var8 = RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(() -> a(-5729, 16944), this.u.getColorTextureView(), Optional.empty());

            label77: {
               try {
                  k_.x(var8, S);
                  k_.Q(var8, a(-5739, 24072), this.Q.getColorTextureView(), var7);
                  k_.Q(var8, a(-5733, 2274), var6.getDepthTextureView(), var7);
                  var16 = var8;
                  if (var4 != 0) {
                     break label77;
                  }

                  var8.draw(3, 1, 0, 0);
               } catch (Throwable var12) {
                  if (var4 == 0 && var8 != null) {
                     try {
                        var8.close();
                     } catch (Throwable var11) {
                        var12.addSuppressed(var11);
                     }
                  }

                  throw var12;
               }

               if (var8 == null) {
                  return;
               }

               var16 = var8;
            }

            var16.close();
         } catch (RuntimeException var13) {
            this.W(a(-5731, 7143), var13);
         }
      }
   }

   void H(long var1) {
      int var3 = md.n.n;
      ba var10000 = this;
      if (var3 == 0) {
         if (this.K != var1) {
            return;
         }

         var10000 = this;
      }

      if (!var10000.x) {
         RenderTarget var4 = Minecraft.getInstance().gameRenderer.mainRenderTarget();

         try {
            this.y = X(this.y, a(-5703, 14102), var4.width, var4.height, false);
            bk.D(bg.Q, var4, this.y);
         } catch (RuntimeException var6) {
            this.W(a(-5704, 27452), var6);
         }
      }
   }

   void R(long var1) {
      int var3 = md.n.n;
      ba var10000 = this;
      if (var3 == 0) {
         if (this.K != var1) {
            return;
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (var10000.x) {
            return;
         }

         var10000 = this;
      }

      Object var13 = var10000.y;
      if (var3 == 0) {
         if (var10000.y == null) {
            return;
         }

         var13 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      }

      Object var4 = var13;

      try {
         this.M();
         GpuSampler var5 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
         CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
         RenderPass var7 = var6.createRenderPass(() -> a(-5717, -25446), this.u.getColorTextureView(), Optional.empty());
         if (var3 == 0) {
            try {
               k_.x(var7, k);
               k_.Q(var7, a(-5744, 10790), this.y.getColorTextureView(), var5);
               k_.Q(var7, a(-5733, 2274), var4.getDepthTextureView(), var5);
               var7.draw(3, 1, 0, 0);
            } catch (Throwable var11) {
               if (var3 == 0 && var7 != null) {
                  try {
                     var7.close();
                  } catch (Throwable var10) {
                     var11.addSuppressed(var10);
                  }
               }

               throw var11;
            }

            if (var7 != null) {
               var7.close();
            }

            var6.clearDepthTexture(var4.getDepthTexture(), 0.0);
         }
      } catch (RuntimeException var12) {
         this.W(a(-5710, -9243), var12);
      }
   }

   void C(long var1, Runnable var3) {
      label39: {
         int var4 = md.n.n;
         ba var10000 = this;
         if (var4 == 0) {
            if (this.K != var1) {
               break label39;
            }

            var10000 = this;
         }

         if (!var10000.x) {
            RenderTarget var5 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
            GpuTextureView var6 = rb.O;
            GpuTextureView var7 = rb.I;
            rb.O = this.u.getColorTextureView();
            rb.I = var5.getDepthTextureView();

            try {
               var3.run();
            } finally {
               rb.O = var6;
               rb.I = var7;
            }

            return;
         }
      }

      var3.run();
   }

   void S(boolean var1) {
      this.w = var1;
   }

   RenderTarget y(RenderTarget var1) {
      int var2 = md.n.n;
      ba var10000 = this;
      if (var2 == 0) {
         if (!this.w) {
            return var1;
         }

         var10000 = this;
      }

      if (var2 != 0) {
         return var10000.u;
      } else {
         return (RenderTarget)(var10000.u != null ? this.u : var1);
      }
   }

   void j$V(long var1) {
      this.a(var1);
      RenderTarget var3 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      this.R = X(this.R, a(-5708, 84), var3.width, var3.height, true);
      this.R.copyDepthFrom(var3);
      this.i = var1;
   }

   void z(long var1, Runnable var3) {
      int var4 = md.n.n;
      ba var10000 = this;
      if (var4 == 0) {
         label51:
         if (this.i == var1) {
            var10000 = this;
            if (var4 == 0) {
               if (this.R == null) {
                  break label51;
               }

               var10000 = this;
            }

            var10000.a(var1);
            GpuTextureView var5 = rb.O;
            GpuTextureView var6 = rb.I;
            RenderTarget var7 = bk.V;
            rb.O = this.u.getColorTextureView();
            rb.I = this.R.getDepthTextureView();
            bk.V = this.u;
            this.M++;

            try {
               var3.run();
            } finally {
               this.M--;
               rb.O = var5;
               rb.I = var6;
               bk.V = var7;
            }

            return;
         }

         var10000 = this;
      }

      var10000.P(var1, var3);
   }

   void P(long var1, Runnable var3) {
      this.a(var1);
      this.p();
      GpuTextureView var4 = rb.O;
      GpuTextureView var5 = rb.I;
      RenderTarget var6 = bk.V;
      rb.O = this.u.getColorTextureView();
      rb.I = this.u.getDepthTextureView();
      bk.V = this.u;
      this.M++;

      try {
         var3.run();
      } finally {
         this.M--;
         rb.O = var4;
         rb.I = var5;
         bk.V = var6;
      }
   }

   void B(Runnable var1) {
      if (this.M == 0) {
         var1.run();
      } else {
         GpuTextureView var2 = rb.O;
         GpuTextureView var3 = rb.I;
         RenderTarget var4 = bk.V;
         int var5 = this.M;
         rb.O = null;
         rb.I = null;
         bk.V = null;
         this.M = 0;

         try {
            var1.run();
         } finally {
            this.M = var5;
            rb.O = var2;
            rb.I = var3;
            bk.V = var4;
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   boolean g(long var1, long var3, boolean var5, Consumer<RenderTarget> var6, ba.u var7) {
      int var36 = 0;
      int var39 = 0;
      int var40 = 0;
      int var8 = md.n.n;
      ba var10000 = this;
      if (var8 == 0) {
         if (!this.x) {
            RenderTarget var9 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
            String var10 = a(-5735, 7786);
            long var11 = q2.W();
            boolean var26 = false /* VF: Semaphore variable */;

            boolean var32;
            short var41;
            label172: {
               int var14;
               try {
                  int var13;
                  CommandEncoder var15;
                  label155: {
                     label181: {
                        var26 = true;
                        this.M();
                        var13 = var9.width;
                        var14 = var9.height;
                        this.W = X(this.W, a(-5701, 754), var13, var14, true);
                        this.U = X(this.U, a(-5752, -5174), var13, var14, false);
                        var15 = RenderSystem.getDevice().createCommandEncoder();
                        var15.clearColorAndDepthTextures(this.W.getColorTexture(), e, this.W.getDepthTexture(), 0.0);
                        var10 = a(-5712, -27611);
                        var6.accept(this.W);
                        var10 = a(-5713, 26367);
                        var10000 = this;
                        if (var8 == 0) {
                           this.q().render();
                           this.q().endFrame();
                           var10 = a(-5732, -8263);
                           if (!var5) {
                              break label181;
                           }

                           var10000 = this;
                        }

                        if (var8 == 0) {
                           if (var10000.K != var1) {
                              break label181;
                           }

                           var10000 = this;
                        }

                        if (var8 == 0) {
                           if (var10000.u == null) {
                              break label181;
                           }

                           var10000 = this;
                        }

                        TextureTarget var38 = var10000.u;
                        if (var8 == 0) {
                           if (var10000.u.width != var13) {
                              break label181;
                           }

                           var38 = this.u;
                        }

                        var39 = var38.height;
                        if (var8 != 0) {
                           break label155;
                        }

                        if (var38.height == var14) {
                           var39 = 1;
                           break label155;
                        }
                     }

                     var39 = 0;
                  }

                  int var16 = var39;
                  GpuSampler var17 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
                  RenderPass var18 = var15.createRenderPass(() -> a(-5750, -32129), this.U.getColorTextureView(), Optional.empty());

                  label182: {
                     try {
                        k_.x(var18, var16 != 0 ? L : o);
                        if (var8 == 0) {
                           k_.Q(var18, a(-5725, 2308), this.W.getColorTextureView(), var17);
                           if (var16 != 0) {
                              k_.Q(var18, a(-5723, -31592), this.u.getColorTextureView(), var17);
                           }

                           var18.draw(3, 1, 0, 0);
                           if (var8 != 0) {
                              break label182;
                           }
                        }
                     } catch (Throwable var28) {
                        if (var8 == 0 && var18 != null) {
                           try {
                              var18.close();
                           } catch (Throwable var27) {
                              var28.addSuppressed(var27);
                           }
                        }

                        throw var28;
                     }

                     if (var18 != null) {
                        var18.close();
                     }

                     var10 = a(-5736, 3989);
                  }

                  var32 = this.S(var3, var13, var14, var7);
                  var40 = -5720;
                  var41 = -18487;
                  var26 = false;
                  break label172;
               } catch (RuntimeException var29) {
                  var36 = -5738;
                  this.X.reset();
                  var41 = 9966;
                  this.W(var10, var29);
                  var14 = 0;
                  var26 = false;
               } finally {
                  if (var26) {
                     q2.h(a(-5738, 9966), var11);
                  }
               }

               q2.h(a(var36, var41), var11);
               return com.larpclient.DecompiledValues.bool(var14);
            }

            q2.h(a(var40, var41), var11);
            return var32;
         }

         var10000 = this;
      }

      var10000.X.reset();
      return false;
   }

   void B() {
      this.X.reset();
   }

   void d(RenderTarget var1) {
      int var2 = md.n.n;
      if (bk.b()) {
         this.o(var1, null);
         if (var2 == 0) {
            return;
         }
      }

      for (int[] var4 : bk.b()) {
         this.o(var1, var4);
         if (var2 != 0) {
            break;
         }
      }
   }

   boolean L() {
      int var1 = md.n.n;
      ba var10000 = this;
      if (var1 == 0) {
         if (this.W == null) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.x) {
            return false;
         }

         var10000 = this;
      }

      var10000.o(this.W, null);
      return true;
   }

   private void o(RenderTarget var1, int[] var2) {
      int var3 = md.n.n;
      GpuTextureView var4 = bk.y();
      if (var3 == 0) {
         if (var4 == null) {
            return;
         }

         this.M();
      }

      RenderPass var5 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> a(-5718, 1677), var1.getColorTextureView(), Optional.empty());

      RenderPass var13;
      label56: {
         label48: {
            try {
               var13 = var5;
               if (var3 != 0) {
                  break label48;
               }

               k_.x(var5, n);
               k_.Q(var5, a(-5728, -12623), var4, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               if (var2 != null) {
                  int var6 = Minecraft.getInstance().getWindow().getGuiScale();
                  int var7 = var2[0];
                  int var8 = var2[1];
                  int var9 = var2[2];
                  int var10 = var2[3];
                  var5.enableScissor(
                     Math.max(0, var7 * var6),
                     Math.max(0, var1.height - (var8 + var10) * var6),
                     Math.max(0, Math.min(var9 * var6, var1.width - var7 * var6)),
                     Math.max(0, Math.min(var10 * var6, var1.height - var8 * var6))
                  );
               }

               var13 = var5;
               if (var3 != 0) {
                  break label56;
               }

               var5.draw(3, 1, 0, 0);
            } catch (Throwable var12) {
               if (var3 == 0 && var5 != null) {
                  try {
                     var5.close();
                  } catch (Throwable var11) {
                     var12.addSuppressed(var11);
                  }
               }

               throw var12;
            }

            var13 = var5;
         }

         if (var13 == null) {
            return;
         }

         var13 = var5;
      }

      var13.close();
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void T(List<GizmoInstance> var1, CameraRenderState var2, FeatureRenderDispatcher var3) {
      int var4 = md.n.n;
      short var10000 = this.x;
      if (var4 == 0) {
         if (this.x) {
            return;
         }

         var10000 = var1.isEmpty();
      }

      if (!(var10000 != 0)) {
         long var5 = q2.W();
         boolean var24 = false /* VF: Semaphore variable */;

         label175: {
            short var10001;
            try {
               var24 = true;
               long var7 = Util.getMillis();
               DrawableGizmoPrimitives var9 = new DrawableGizmoPrimitives();
               DrawableGizmoPrimitives var10 = new DrawableGizmoPrimitives();
               Iterator var11 = var1.iterator();

               PreparedFrame var13;
               while (true) {
                  if (var11.hasNext()) {
                     GizmoInstance var12 = (GizmoInstance)var11.next();
                     if (var4 != 0) {
                        var24 = false;
                        return;
                     }

                     var12.gizmo().emit(var12.isAlwaysOnTop() ? var10 : var9, var12.getAlphaMultiplier(var7));
                     if (var4 == 0) {
                        continue;
                     }
                  }

                  SubmitNodeStorage var31 = new SubmitNodeStorage();
                  var9.submit(var31, var2, false);
                  var10.submit(var31, var2, true);
                  RenderTarget var32 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
                  var13 = var3.prepareFrame(var31);

                  try {
                     RenderPass var14 = RenderSystem.getDevice()
                        .createCommandEncoder()
                        .createRenderPass(
                           () -> a(-5727, 20590), var32.getColorTextureView(), Optional.empty(), var32.getDepthTextureView(), OptionalDouble.empty()
                        );
                     if (var4 == 0) {
                        try {
                           RenderSystem.bindDefaultUniforms(var14);
                           FeatureRenderDispatcher.renderAllFeatures(var14, var13);
                        } catch (Throwable var27) {
                           if (var4 == 0 && var14 != null) {
                              try {
                                 var14.close();
                              } catch (Throwable var26) {
                                 var27.addSuppressed(var26);
                              }
                           }

                           throw var27;
                        }

                        if (var14 != null) {
                           var14.close();
                        }
                     }
                     break;
                  } catch (Throwable var28) {
                     if (var4 == 0 && var13 != null) {
                        try {
                           var13.close();
                        } catch (Throwable var25) {
                           var28.addSuppressed(var25);
                        }
                     }

                     throw var28;
                  }
               }

               PreparedFrame var39 = var13;
               if (var4 == 0) {
                  if (var13 == null) {
                     var24 = false;
                     break label175;
                  }

                  var39 = var13;
               }

               var39.close();
               var24 = false;
               break label175;
            } catch (RuntimeException var29) {
               this.W(a(-5697, 3630), var29);
               var10000 = -5719;
               var10001 = -20990;
               var24 = false;
            } finally {
               if (var24) {
                  q2.h(a(-5719, -20990), var5);
               }
            }

            q2.h(a(var10000, var10001), var5);
            return;
         }

         q2.h(a(-5702, 31826), var5);
      }
   }

   private boolean S(long var1, int var3, int var4, ba.u var5) {
      int var30 = 0;
      ba.l var7 = null;
      int var8 = 0;
      int var6 = md.n.n;

      while (var8 < 3) {
         ba.l[] var10000 = this.C;
         if (var6 == 0) {
            if (this.C[var8] == null) {
               this.C[var8] = new ba.l();
            }

            var10000 = this.C;
         }

         ba.l var9 = var10000[var8];
         ba.l var11 = var9;
         if (var6 == 0) {
            if (var9.z) {
               var8++;
               continue;
            }

            var11 = var9;
         }

         label58: {
            label73: {
               label56:
               if (var6 == 0) {
                  if (var11.j != null) {
                     var11 = var9;
                     if (var6 != 0) {
                        break label56;
                     }

                     if (var9.s == var3) {
                        var10000 = var9;
                        if (var6 != 0) {
                           break label58;
                        }

                        if (var9.k == var4) {
                           break label73;
                        }
                     }
                  }

                  var11 = var9;
               }

               if (var6 == 0) {
                  if (var11.j != null) {
                     var9.j.close();
                  }

                  var9.j = RenderSystem.getDevice().createBuffer(() -> a(-5737, -28935), 9, (long)var3 * var4 * 4L);
                  var9.s = var3;
                  var11 = var9;
               }

               var11.k = var4;
            }

            var10000 = var9;
         }

         var7 = var10000;
         break;
      }

      ba.l var13 = var7;
      if (var6 == 0) {
         if (var7 == null) {
            q2.U(a(-5699, 14907), 1L);
            return false;
         }

         var13 = var7;
      }

      ba.l var10 = var13;
      var10.z = true;
      RenderSystem.getDevice().createCommandEncoder().copyTextureToBuffer(this.U.getColorTexture(), var10.j, 0L, () -> {
         int var7x = md.n.n;
         boolean var16 = false /* VF: Semaphore variable */;

         ba.l var31;
         label208: {
            label196: {
               label187: {
                  label197: {
                     try {
                        var16 = true;
                        var31 = var10;
                        if (var7x != 0) {
                           var16 = false;
                           break label197;
                        }

                        if (!var10.C) {
                           long var32;
                           var30 = (var32 = var1 - this.s) == 0L ? 0 : (var32 < 0L ? -1 : 1);
                           if (var7x != 0) {
                              var16 = false;
                              break label187;
                           }

                           if (var30 > 0) {
                              MappedView var8x = var10.j.map(true, false);

                              label177: {
                                 try {
                                    var5.m(var1, var3, var4, var8x.data());
                                    if (var7x != 0) {
                                       break label177;
                                    }
                                 } catch (Throwable var18) {
                                    if (var7x == 0 && var8x != null) {
                                       try {
                                          var8x.close();
                                       } catch (Throwable var17) {
                                          var18.addSuppressed(var17);
                                       }
                                    }

                                    throw var18;
                                 }

                                 if (var8x != null) {
                                    var8x.close();
                                 }
                              }

                              this.s = var1;
                              var16 = false;
                           } else {
                              var16 = false;
                           }
                        } else {
                           var16 = false;
                        }
                     } catch (RuntimeException var19) {
                        gw.f(a(-5722, 2984), a(-5743, -13883), var19);
                        var16 = false;
                        break label196;
                     } finally {
                        if (var16) {
                           label199: {
                              var31 = var10;
                              if (var7x == 0) {
                                 var10.z = false;
                                 if (!var10.C) {
                                    break label199;
                                 }

                                 var31 = var10;
                              }

                              if (var7x == 0) {
                                 if (var31.j == null) {
                                    break label199;
                                 }

                                 var10.j.close();
                                 var31 = var10;
                              }

                              var31.j = null;
                           }
                        }
                     }

                     var31 = var10;
                     if (var7x != 0) {
                        break label208;
                     }

                     var10.z = false;
                     var31 = var10;
                  }

                  var30 = (var31.C ? 1 : 0);
               }

               if (var30 == 0) {
                  return;
               }

               var31 = var10;
               break label208;
            }

            var31 = var10;
            if (var7x == 0) {
               var10.z = false;
               if (!var10.C) {
                  return;
               }

               var31 = var10;
            }

            if (var7x == 0) {
               if (var31.j == null) {
                  return;
               }

               var10.j.close();
               var31 = var10;
            }

            var31.j = null;
            return;
         }

         if (var7x == 0) {
            if (var31.j == null) {
               return;
            }

            var10.j.close();
            var31 = var10;
         }

         var31.j = null;
      }, 0);
      return true;
   }

   private GuiRenderer q() {
      int var1 = md.n.n;
      ba var10000 = this;
      if (var1 == 0) {
         if (this.b == null) {
            Minecraft var2 = Minecraft.getInstance();
            this.b = new GuiRenderer(
               this.X,
               var2.gameRenderer.featureRenderDispatcher(),
               List.of(
                  new GuiEntityRenderer(var2.getEntityRenderDispatcher()),
                  new GuiSkinRenderer(),
                  new GuiBookModelRenderer(),
                  new GuiBannerResultRenderer(var2.getAtlasManager()),
                  new GuiProfilerChartRenderer()
               )
            );
            gw.a(a(-5734, -6902), a(-5726, -9911));
         }

         var10000 = this;
      }

      return var10000.b;
   }

   private void M() {
      int var1 = md.n.n;
      byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(this.g));
      if (var1 == 0) {
         if (this.g) {
            return;
         }

         var10000 = 5;
      }

      RenderPipeline[] var6 = new RenderPipeline[var10000];
      var6[0] = L;
      var6[1] = o;
      var6[2] = n;
      var6[3] = k;
      var6[4] = S;
      RenderPipeline[] var2 = var6;
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            RenderPipeline var5 = var2[var4];
            if (var1 != 0) {
               break;
            }

            bg.V(var5);
            var4++;
            if (var1 == 0) {
               continue;
            }
         }

         this.g = true;
         gw.C(a(-5722, 2984), a(-5700, -9294));
         break;
      }
   }

   private void W(String var1, RuntimeException var2) {
      this.x = true;
      gw.F(a(-5722, 2984), "Layer stage=" + var1 + " failed; Stream Proof falls back to normal drawing until it is re-enabled", var2);
   }

   private static TextureTarget X(TextureTarget var0, String var1, int var2, int var3, boolean var4) {
      int var5;
      TextureTarget var10000;
      var5 = md.n.n;
      var10000 = var0;
      label30:
      if (var5 == 0) {
         if (var0 != null) {
            var10000 = var0;
            if (var5 != 0) {
               break label30;
            }

            if (var0.width == var2) {
               var10000 = var0;
               if (var5 != 0) {
                  break label30;
               }

               if (var0.height == var3) {
                  return var0;
               }
            }
         }

         var10000 = var0;
      }

      if (var5 == 0) {
         if (var10000 != null) {
            var0.destroyBuffers();
         }

         var10000 = k_.p(var1, var2, var3, var4, GpuFormat.RGBA8_UNORM);
      }

      return var10000;
   }

   void b() {
      int var1;
      label80: {
         int var10000 = md.n.n;
         this.X.reset();
         var1 = var10000;
         ba var8 = this;
         if (var1 == 0) {
            if (this.b == null) {
               break label80;
            }

            this.b.close();
            var8 = this;
         }

         var8.b = null;
      }

      TextureTarget[] var2 = new TextureTarget[]{this.W, this.u, this.Q, this.R, this.y, this.U};
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            TextureTarget var5 = var2[var4];
            if (var1 != 0) {
               break;
            }

            if (var1 == 0) {
               if (var5 != null) {
                  var5.destroyBuffers();
               }

               var4++;
            }

            if (var1 == 0) {
               continue;
            }
         }

         this.W = this.u = this.Q = this.R = this.y = this.U = null;
         this.w = false;
         this.i = -1L;
         this.m = this.D = false;
         break;
      }

      int var6 = 0;

      ba var9;
      while (true) {
         if (var6 < 3) {
            var9 = this;
            if (var1 != 0) {
               break;
            }

            label85: {
               ba.l var7 = this.C[var6];
               ba.l var10 = var7;
               if (var1 == 0) {
                  if (var7 == null) {
                     break label85;
                  }

                  var10 = var7;
               }

               label86: {
                  if (var1 == 0) {
                     if (var10.z) {
                        var7.C = true;
                        if (var1 == 0) {
                           break label86;
                        }
                     }

                     var10 = var7;
                  }

                  if (var1 == 0) {
                     if (var10.j == null) {
                        break label86;
                     }

                     var10 = var7;
                  }

                  var10.j.close();
               }

               this.C[var6] = null;
            }

            var6++;
            if (var1 == 0) {
               continue;
            }
         }

         this.K = -1L;
         this.s = -1L;
         this.M = 0;
         this.x = false;
         var9 = this;
         break;
      }

      var9.g = false;
   }

   private static RenderPipeline y(String var0, String... var1) {
      return Q(var0, ColorTargetState.DEFAULT, var1);
   }

   private static RenderPipeline Q(String var0, ColorTargetState var1, String... var2) {
      Builder var3 = BindGroupLayout.builder();

      for (String var7 : var2) {
         var3.withUniform(var7, k_.D);
      }

      return RenderPipeline.builder(new Snippet[0])
         .withLocation(Identifier.fromNamespaceAndPath(a(-5741, -5322), var0))
         .withVertexShader(Identifier.fromNamespaceAndPath(a(-5698, -11689), a(-5721, -14181)))
         .withFragmentShader(Identifier.fromNamespaceAndPath(a(-5698, -11689), "post/" + var0))
         .withBindGroupLayout(var3.build())
         .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
         .withColorTargetState(var1)
         .withCull(false)
         .build();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class l {
      GpuBuffer j;
      int s;
      int k;
      boolean z;
      boolean C;
   }

   interface u {
      void m(long var1, int var3, int var4, ByteBuffer var5);
   }
}
