package com.larpclient.loader.features.q8;

import com.larpclient.k_;
import com.larpclient.qu;
import com.larpclient.rb;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.ScissorState;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import org.lwjgl.system.MemoryStack;

public final class bc {
   private static  RenderType[][] Y;
   private static qu v;
   private static int K;
   private static int t;
   private static float x;
   private static  String[] a;
   private static  String[] b;

   public static void u(int var0) {
      t = var0;
      x = (float)(System.nanoTime() / 1.0E9 % 3600.0);
   }

   public static RenderType w(int var0, boolean var1) {
      int var2;
      int var10000;
      label59: {
         label62: {
            var2 = __$h.e;
            var10000 = K;
            if (var2 == 0) {
               if (K != com.larpclient.bk.U) {
                  G();
                  K = com.larpclient.bk.U;

                  for (RenderType[] var6 : Y) {
                     if (var2 != 0) {
                        break label62;
                     }

                     Arrays.fill(var6, null);
                     if (var2 != 0) {
                        break;
                     }
                  }
               }

               var10000 = (var1 ? 1 : 0);
            }

            if (var2 != 0) {
               break label59;
            }

            if (var10000 != 0) {
               var10000 = 1;
               break label59;
            }
         }

         var10000 = 0;
      }

      int var7 = var10000;
      RenderType[] var11 = Y[var0];
      if (var2 == 0) {
         if (var11[var7] == null) {
            Builder var9;
            label35: {
               label34: {
                  Identifier var8 = Identifier.fromNamespaceAndPath("larp-client", "jump/jumpring");
                  var9 = RenderPipeline.builder(new Snippet[]{RenderPipelines.DEBUG_FILLED_SNIPPET})
                     .withLocation(Identifier.fromNamespaceAndPath("larp-client", "jump_" + var0 + "_" + var7))
                     .withVertexShader(var8)
                     .withFragmentShader(var8)
                     .withVertexBinding(0, DefaultVertexFormat.ENTITY)
                     .withShaderDefine("LARP_JUMP")
                     .withShaderDefine("JUMP_STYLE", var0)
                     .withBindGroupLayout(BindGroupLayout.builder().withUniform("JumpParameters", UniformType.UNIFORM_BUFFER).build())
                     .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA))
                     .withCull(false);
                  if (var2 == 0) {
                     if (var1 == false) {
                        break label34;
                     }

                     var9.withDepthStencilState(Optional.empty());
                  }

                  if (var2 == 0) {
                     break label35;
                  }
               }

               var9.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false));
            }

            RenderPipeline var10 = var9.build();
            com.larpclient.bg.V(var10);
            Y[var0][var7] = RenderType.create("larp_jump_" + var0 + "_" + var7, RenderSetup.builder(var10).sortOnUpload().createRenderSetup());
         }

         var11 = Y[var0];
      }

      return var11[var7];
   }

   public static boolean G(PreparedRenderType var0, ExecuteInfo var1) {
      RenderPass var20 = null;
      int var2 = __$h.e;
      boolean var10000 = var0.pipeline().getShaderDefines().flags().contains("LARP_JUMP");
      if (var2 == 0) {
         if (var10000) {
            CommandEncoder var3;
            label99: {
               var3 = RenderSystem.getDevice().createCommandEncoder();
               qu var17 = v;
               if (var2 == 0) {
                  if (v != null) {
                     break label99;
                  }

                  var17 = new qu(() -> "Larp jump parameters", 128, 16);
               }

               v = var17;
            }

            MemoryStack var5 = MemoryStack.stackPush();

            GpuBuffer var4;
            label92: {
               try {
                  ByteBuffer var6 = var5.malloc(16);
                  var6.putFloat((t >> 16 & 0xFF) / 255.0F).putFloat((t >> 8 & 0xFF) / 255.0F).putFloat((t & 0xFF) / 255.0F).putFloat(x).flip();
                  var4 = v.k(var6);
                  if (var2 != 0) {
                     break label92;
                  }
               } catch (Throwable var14) {
                  if (var2 == 0 && var5 != null) {
                     try {
                        var5.close();
                     } catch (Throwable var12) {
                        var14.addSuppressed(var12);
                     }
                  }

                  throw var14;
               }

               if (var5 != null) {
                  var5.close();
               }
            }

            RenderTarget var15 = k_.Y(var0);
            GpuTextureView var18 = rb.O;
            if (var2 == 0) {
               var18 = rb.O != null ? rb.O : var15.getColorTextureView();
            }

            GpuTextureView var16 = var18;
            GpuTextureView var19 = rb.I;
            if (var2 == 0) {
               var19 = rb.I != null ? rb.I : var15.getDepthTextureView();
            }

            GpuTextureView var7 = var19;
            RenderPass var8 = var3.createRenderPass(() -> "Larp jump circles", var16, Optional.empty(), var7, OptionalDouble.empty());

            label106: {
               try {
                  k_.x(var8, var0.pipeline());
                  ScissorState var9 = var0.scissorState();
                  if (var2 == 0) {
                     if (var9.enabled()) {
                        var8.enableScissor(var9.x(), var9.y(), var9.width(), var9.height());
                     }

                     RenderSystem.bindDefaultUniforms(var8);
                     var8.setUniform("DynamicTransforms", var0.dynamicTransforms());
                     var8.setUniform("JumpParameters", var4.slice());
                     var20 = var8;
                     if (var2 != 0) {
                        break label106;
                     }

                     var8.setVertexBuffer(0, var1.vertexBuffer().slice());
                     var8.setIndexBuffer(var1.indexBuffer(), var1.indexType());
                     var8.drawIndexed(var1.indexCount(), 1, var1.firstIndex(), var1.baseVertex(), 0);
                  }
               } catch (Throwable var13) {
                  if (var2 == 0 && var8 != null) {
                     try {
                        var8.close();
                     } catch (Throwable var11) {
                        var13.addSuppressed(var11);
                     }
                  }

                  throw var13;
               }

               if (var8 == null) {
                  return true;
               }

               var20 = var8;
            }

            var20.close();
            return true;
         }

         var10000 = false;
      }

      return var10000;
   }

   public static void G() {
      int var0 = __$h.e;
      qu var10000 = v;
      if (var0 == 0) {
         if (v == null) {
            return;
         }

         var10000 = v;
      }

      var10000.close();
      v = null;
   }

   private bc() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
