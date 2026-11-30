package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.k_;
import com.larpclient.qu;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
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
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.resources.Identifier;

public final class _0 implements AutoCloseable {
   public static final int k = 160;
   private GpuBuffer t;
   private GpuBuffer P;
   private qu H;
   private static  String[] a;
   private static  String[] b;

   public static RenderPipeline q(String var0, String... var1) {
      com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder var10 = null;
      int var10000 = __$h.e;
      Builder var3 = BindGroupLayout.builder().withUniform("SkyPalette", UniformType.UNIFORM_BUFFER);
      int var2 = var10000;

      for (String var7 : var1) {
         var3.withUniform(var7, k_.D);
         if (var2 != 0) {
            break;
         }
      }

      com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder var9 = RenderPipeline.builder(new Snippet[0]);
      String var10001 = "larp-client";
      String var10002 = var0;
      if (var2 == 0) {
         var9 = var9.withLocation(Identifier.fromNamespaceAndPath(var10001, "sky/" + var0));
         var10001 = "larp-client";
         var10002 = var0.startsWith("larp/") ? "larp/fullscreen" : "sky/dome";
      }

      label33: {
         var10 = var9.withVertexShader(Identifier.fromNamespaceAndPath(var10001, var10002));
         var10001 = "larp-client";
         var10002 = var0;
         if (var2 == 0) {
            if (var0.startsWith("larp/")) {
               var10002 = var0;
               break label33;
            }

            var10002 = var0;
         }

         var10002 = "sky/" + var10002;
      }

      com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder var8 = var10.withFragmentShader(Identifier.fromNamespaceAndPath(var10001, var10002))
         .withVertexBinding(0, DefaultVertexFormat.POSITION)
         .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
         .withDepthStencilState(Optional.empty())
         .withCull(false)
         .withColorTargetState(var0.startsWith("larp/") ? new ColorTargetState(BlendFunction.TRANSLUCENT) : ColorTargetState.DEFAULT);
      if (!var0.startsWith("larp/")) {
         var8.withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS).withBindGroupLayout(BindGroupLayouts.PROJECTION);
      }

      return var8.withBindGroupLayout(var3.build()).build();
   }

   private void i(boolean var1) {
      int var2;
      _0 var10000;
      label104: {
         var2 = __$h.e;
         if (!var1) {
            var10000 = this;
            if (var2 != 0) {
               break label104;
            }

            label101:
            if (this.t == null) {
               gw.C("Sky", "Sky renderer initialized: camera-centered cube projected as directions (view bobbing translation ignored), no depth writes", new Object[0]);
               ByteBufferBuilder var3 = ByteBufferBuilder.exactlySized(36 * DefaultVertexFormat.POSITION.getVertexSize());

               try {
                  BufferBuilder var4 = new BufferBuilder(var3, PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION);
                  float[][] var5 = new float[][]{
                     {-1.0F, -1.0F, -1.0F},
                     {1.0F, -1.0F, -1.0F},
                     {1.0F, 1.0F, -1.0F},
                     {-1.0F, 1.0F, -1.0F},
                     {-1.0F, -1.0F, 1.0F},
                     {1.0F, -1.0F, 1.0F},
                     {1.0F, 1.0F, 1.0F},
                     {-1.0F, 1.0F, 1.0F}
                  };
                  int[][] var6 = new int[][]{{0, 1, 2, 3}, {5, 4, 7, 6}, {4, 0, 3, 7}, {1, 5, 6, 2}, {3, 2, 6, 7}, {4, 5, 1, 0}};
                  int[] var7 = new int[]{0, 1, 2, 0, 2, 3};
                  int[][] var8 = var6;
                  int var9 = var8.length;
                  int var10 = 0;

                  while (var10 < var9) {
                     int[] var11 = var8[var10];
                     if (var2 != 0) {
                        break label101;
                     }

                     int[] var12 = var7;
                     int var13 = var12.length;
                     int var14 = 0;

                     while (true) {
                        if (var14 < var13) {
                           int var15 = var12[var14];
                           float[] var16 = var5[var11[var15]];
                           var4.addVertex(var16[0], var16[1], var16[2]);
                           if (var2 != 0) {
                              break;
                           }

                           var14++;
                           if (var2 == 0) {
                              continue;
                           }
                        }

                        var10++;
                        break;
                     }

                     if (var2 != 0) {
                        break;
                     }
                  }

                  MeshData var21 = var4.buildOrThrow();
                  if (var2 == 0) {
                     try {
                        this.t = RenderSystem.getDevice().createBuffer(() -> "Larp sky cube", 32, var21.vertexBuffer());
                     } catch (Throwable var19) {
                        if (var2 == 0 && var21 != null) {
                           try {
                              var21.close();
                           } catch (Throwable var18) {
                              var19.addSuppressed(var18);
                           }
                        }

                        throw var19;
                     }

                     if (var21 != null) {
                        var21.close();
                     }
                  }
               } catch (Throwable var20) {
                  if (var2 == 0 && var3 != null) {
                     try {
                        var3.close();
                     } catch (Throwable var17) {
                        var20.addSuppressed(var17);
                     }
                  }

                  throw var20;
               }

               ByteBufferBuilder var22 = var3;
               if (var2 == 0) {
                  if (var3 == null) {
                     break label101;
                  }

                  var22 = var3;
               }

               var22.close();
            }
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (var10000.H != null) {
            return;
         }

         var10000 = this;
      }

      var10000.H = new qu(() -> "Larp sky uniforms", 128, 160);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void J(jx var1, m4 var2, ByteBuffer var3) {
      int var4;
      byte var5;
      label81: {
         int var10000 = __$h.e;
         var5 = (byte)(k_.L(var2.V()).getPath().startsWith("larp/") ? 1 : 0);
         var4 = var10000;
         _0 var15 = this;
         if (var4 == 0) {
            this.i((var5 != 0));
            if (var5 == 0) {
               break label81;
            }

            var15 = this;
         }

         if (var4 == 0) {
            if (var15.P != null) {
               break label81;
            }

            var15 = this;
         }

         var15.u();
      }

      RenderPass var9;
      label90: {
         Throwable var10;
         label63: {
            CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
            GpuBuffer var7 = this.H.k(var3);
            GpuBufferSlice var8 = var5 != 0 ? null : RenderSystem.getDynamicUniforms().writeTransform(RenderSystem.getModelViewMatrixCopy());
            var9 = var6.createRenderPass(
               () -> "Larp world sky", var1.k.getColorTextureView(), Optional.empty(), var1.k.getDepthTextureView(), OptionalDouble.empty()
            );
            if (var4 == 0) {
               try {
                  k_.x(var9, var2.V());
                  if (var5 == 0) {
                     RenderSystem.bindDefaultUniforms(var9);
                     var9.setUniform("DynamicTransforms", var8);
                  }

                  var9.setUniform("SkyPalette", var7.slice());
                  var2.bindTextures(var9);
               } catch (Throwable var14) {
                  var10 = var14;
                  if (var4 != 0) {
                     throw var14;
                  }
                  break label63;
               }
            }

            try {
               var9.setVertexBuffer(0, (var5 != 0 ? this.P : this.t).slice());
               byte var10001 = var5;
               if (var4 == 0) {
                  var10001 = (byte)(var5 != 0 ? 3 : 36);
               }

               var9.draw(var10001, 1, 0, 0);
               if (var4 != 0) {
                  return;
               }
               break label90;
            } catch (Throwable var13) {
               var10 = var13;
               if (var4 != 0) {
                  throw var13;
               }
            }
         }

         if (var9 != null) {
            try {
               var9.close();
            } catch (Throwable var12) {
               var10.addSuppressed(var12);
            }
         }

         throw var10;
      }

      if (var9 != null) {
         var9.close();
      }
   }

   private void u() {
      int var10000 = __$h.e;
      ByteBufferBuilder var2 = ByteBufferBuilder.exactlySized(3 * DefaultVertexFormat.POSITION.getVertexSize());
      int var1 = var10000;

      try {
         BufferBuilder var3 = new BufferBuilder(var2, PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION);
         var3.addVertex(-1.0F, -1.0F, 0.0F);
         var3.addVertex(3.0F, -1.0F, 0.0F);
         var3.addVertex(-1.0F, 3.0F, 0.0F);
         MeshData var4 = var3.buildOrThrow();
         if (var1 == 0) {
            try {
               this.P = RenderSystem.getDevice().createBuffer(() -> "Larp full-screen sky", 32, var4.vertexBuffer());
            } catch (Throwable var9) {
               if (var1 == 0 && var4 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }
               }

               throw var9;
            }

            if (var4 != null) {
               var4.close();
            }
         }
      } catch (Throwable var10) {
         if (var1 == 0 && var2 != null) {
            try {
               var2.close();
            } catch (Throwable var7) {
               var10.addSuppressed(var7);
            }
         }

         throw var10;
      }

      label54: {
         ByteBufferBuilder var11 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               break label54;
            }

            var11 = var2;
         }

         var11.close();
      }

      gw.C("SkyShader", "Full-screen sky triangle initialized; one fragment per pixel, camera rays independent of native sky transforms", new Object[0]);
   }

   @Override
   public void close() {
      int var1 = __$h.e;
      _0 var10000 = this;
      if (var1 == 0) {
         if (this.t != null) {
            this.t.close();
            this.t = null;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.P != null) {
            this.P.close();
            this.P = null;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.H == null) {
            return;
         }

         this.H.close();
         var10000 = this;
      }

      var10000.H = null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
