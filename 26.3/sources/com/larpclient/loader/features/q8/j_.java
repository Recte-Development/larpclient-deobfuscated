package com.larpclient.loader.features.q8;

import com.larpclient.k_;
import com.larpclient.qu;
import com.larpclient.rb;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.ScissorState;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.PreparedRenderType.Texture;
import net.minecraft.client.renderer.rendertype.RenderSetup.RenderSetupBuilder;
import net.minecraft.resources.Identifier;
import org.joml.Vector3fc;
import org.lwjgl.system.MemoryStack;

public final class j_ {
   public static final int W = 4;
   public static final int P = 3;
   private static  String O;
   public static  Identifier u;
   private static  RenderType[][] t;
   private static  RenderType[][] d;
   private static  RenderType[] L;
   private static int z;
   private static qu k;
   private static  float[] X;
   private static  String[] a;
   private static  String[] b;

   public static RenderType d(int var0, boolean var1) {
      return O(t, "shape", var0, var1, false);
   }

   public static RenderType V(int var0, boolean var1) {
      return O(d, "skin", var0, var1, true);
   }

   public static RenderType I(boolean var0) {
      int var10000 = __$h.e;
      s();
      int var1 = var10000;
      byte var3 = (byte)(var0 ? 1 : 0);
      if (var1 == 0) {
         var3 = (byte)(var0 != false ? 1 : 0);
      }

      byte var2 = var3;
      RenderType[] var4 = L;
      if (var1 == 0) {
         if (L[var2] == null) {
            L[var2] = B("pop", 0, (boolean)var0, false);
         }

         var4 = L;
      }

      return var4[var2];
   }

   private static RenderType O(RenderType[][] var0, String var1, int var2, boolean var3, boolean var4) {
      s();
      int var10000 = __$h.e;
      int var6 = Math.clamp(var2, 0, var0.length - 1);
      int var5 = var10000;
      byte var8 = (byte)(var3 ? 1 : 0);
      if (var5 == 0) {
         var8 = (byte)(var3 != false ? 1 : 0);
      }

      byte var7 = var8;
      RenderType[][] var9 = var0;
      if (var5 == 0) {
         if (var0[var6][var7] == null) {
            var0[var6][var7] = B(var1, var6, (boolean)var3, var4);
         }

         var9 = var0;
      }

      return var9[var6][var7];
   }

   private static void s() {
      int var0 = __$h.e;
      int var10000 = z;
      if (var0 == 0) {
         if (z == com.larpclient.bk.U) {
            return;
         }

         G();
         var10000 = com.larpclient.bk.U;
      }

      z = var10000;
      RenderType[][] var1 = t;
      int var2 = var1.length;
      int var3 = 0;

      while (true) {
         if (var3 < var2) {
            RenderType[] var4 = var1[var3];
            if (var0 != 0) {
               break;
            }

            Arrays.fill(var4, null);
            var3++;
            if (var0 == 0) {
               continue;
            }
         }

         var1 = d;
         var2 = var1.length;
         break;
      }

      var3 = 0;

      while (true) {
         if (var3 < var2) {
            RenderType[] var6 = var1[var3];
            Arrays.fill(var6, null);
            if (var0 != 0) {
               break;
            }

            var3++;
            if (var0 == 0) {
               continue;
            }
         }

         Arrays.fill(L, null);
         break;
      }
   }

   private static RenderType B(String var0, int var1, boolean var2, boolean var3) {
      int var10000 = __$h.e;
      Builder var5 = BindGroupLayout.builder().withUniform("CrystalParameters", UniformType.UNIFORM_BUFFER);
      int var4 = var10000;
      byte var9 = (byte)(var3 ? 1 : 0);
      if (var4 == 0) {
         if (var3 != false) {
            var5.withUniform("Sampler0", k_.D);
         }

         var9 = 1;
      }

      Snippet[] var10 = new Snippet[var9];
      var10[0] = RenderPipelines.DEBUG_FILLED_SNIPPET;
      com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder var11 = RenderPipeline.builder(var10);
      String var10001 = "larp-client";
      byte var10004 = (byte)(var2 ? 1 : 0);
      if (var4 == 0) {
         var10004 = (byte)(var2 != false ? 1 : 0);
      }

      com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder var6;
      label42: {
         label41: {
            var6 = var11.withLocation(Identifier.fromNamespaceAndPath(var10001, "crystal_" + var0 + "_" + var1 + "_" + var10004))
               .withVertexShader(Identifier.fromNamespaceAndPath("larp-client", "crystal/crystal"))
               .withFragmentShader(Identifier.fromNamespaceAndPath("larp-client", "crystal/" + var0))
               .withVertexBinding(0, DefaultVertexFormat.ENTITY)
               .withShaderDefine("LARP_CRYSTAL_VIEW")
               .withShaderDefine("CRYSTAL_VARIANT", var1)
               .withBindGroupLayout(var5.build())
               .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA))
               .withCull(false);
            if (var4 == 0) {
               if (var2 == false) {
                  break label41;
               }

               var6.withDepthStencilState(Optional.empty());
            }

            if (var4 == 0) {
               break label42;
            }
         }

         var6.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false));
      }

      RenderPipeline var7 = var6.build();
      com.larpclient.bg.V(var7);
      RenderSetupBuilder var8 = RenderSetup.builder(var7);
      if (var3 != false) {
         var8.withTexture("Sampler0", u);
      }

      byte var10002 = (byte)(var2 ? 1 : 0);
      if (var4 == 0) {
         var10002 = (byte)(var2 != false ? 1 : 0);
      }

      return RenderType.create("larp_crystal_" + var0 + "_" + var1 + "_" + var10002, var8.sortOnUpload().createRenderSetup());
   }

   public static void i(int var0, int var1, float var2, float var3, Vector3fc var4, Vector3fc var5, Vector3fc var6, boolean var7) {
      X[0] = (var0 >> 16 & 0xFF) / 255.0F;
      X[1] = (var0 >> 8 & 0xFF) / 255.0F;
      X[2] = (var0 & 0xFF) / 255.0F;
      X[3] = var2;
      X[4] = (var1 >> 16 & 0xFF) / 255.0F;
      int var8 = __$h.e;
      X[5] = (var1 >> 8 & 0xFF) / 255.0F;
      X[6] = (var1 & 0xFF) / 255.0F;
      X[7] = var3;
      X[8] = var4.x();
      float[] var10000 = X;
      byte var10001 = 9;
      float var10002 = var4.y();
      if (var8 == 0) {
         var10000[9] = var10002;
         X[10] = var4.z();
         var10000 = X;
         var10001 = 11;
         var10002 = var7 ? 1.0F : 0.5F;
      }

      var10000[var10001] = var10002;
      X[12] = var5.x();
      X[13] = var5.y();
      X[14] = var5.z();
      X[15] = 0.0F;
      X[16] = var6.x();
      X[17] = var6.y();
      X[18] = var6.z();
      X[19] = 0.0F;
   }

   public static boolean m(PreparedRenderType var0, ExecuteInfo var1) {
      RenderPass var24 = null;
      int var2 = __$h.e;
      boolean var10000 = var0.pipeline().getShaderDefines().flags().contains("LARP_CRYSTAL_VIEW");
      if (var2 == 0) {
         if (var10000) {
            label122: {
               qu var21 = k;
               if (var2 == 0) {
                  if (k != null) {
                     break label122;
                  }

                  var21 = new qu(() -> "Larp crystal parameters", 128, X.length * 4);
               }

               k = var21;
            }

            MemoryStack var4 = MemoryStack.stackPush();

            GpuBuffer var3;
            label115: {
               try {
                  ByteBuffer var5 = var4.malloc(X.length * 4);

                  for (float var9 : X) {
                     var5.putFloat(var9);
                     if (var2 != 0) {
                        break;
                     }
                  }

                  var3 = k.k(var5.flip());
                  if (var2 != 0) {
                     break label115;
                  }
               } catch (Throwable var14) {
                  if (var2 == 0 && var4 != null) {
                     try {
                        var4.close();
                     } catch (Throwable var12) {
                        var14.addSuppressed(var12);
                     }
                  }

                  throw var14;
               }

               if (var4 != null) {
                  var4.close();
               }
            }

            RenderTarget var15 = k_.Y(var0);
            GpuTextureView var22 = rb.O;
            if (var2 == 0) {
               var22 = rb.O != null ? rb.O : var15.getColorTextureView();
            }

            GpuTextureView var16 = var22;
            GpuTextureView var23 = rb.I;
            if (var2 == 0) {
               var23 = rb.I != null ? rb.I : var15.getDepthTextureView();
            }

            GpuTextureView var17 = var23;
            RenderPass var18 = RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(() -> "Larp crystal view", var16, Optional.empty(), var17, OptionalDouble.empty());

            label130: {
               try {
                  k_.x(var18, var0.pipeline());
                  ScissorState var19 = var0.scissorState();
                  if (var2 == 0) {
                     if (var19.enabled()) {
                        var18.enableScissor(var19.x(), var19.y(), var19.width(), var19.height());
                     }

                     RenderSystem.bindDefaultUniforms(var18);
                     var18.setUniform("DynamicTransforms", var0.dynamicTransforms());
                     var18.setUniform("CrystalParameters", var3.slice());
                  }

                  Iterator var20 = var0.textures().iterator();

                  while (true) {
                     if (var20.hasNext()) {
                        Texture var10 = (Texture)var20.next();
                        if (var2 != 0) {
                           break;
                        }

                        k_.Q(var18, var10.name(), var10.textureView(), var10.sampler());
                        if (var2 == 0) {
                           continue;
                        }
                     }

                     var24 = var18;
                     if (var2 != 0) {
                        break label130;
                     }

                     var18.setVertexBuffer(0, var1.vertexBuffer().slice());
                     var18.setIndexBuffer(var1.indexBuffer(), var1.indexType());
                     var18.drawIndexed(var1.indexCount(), 1, var1.firstIndex(), var1.baseVertex(), 0);
                     break;
                  }
               } catch (Throwable var13) {
                  if (var2 == 0 && var18 != null) {
                     try {
                        var18.close();
                     } catch (Throwable var11) {
                        var13.addSuppressed(var11);
                     }
                  }

                  throw var13;
               }

               if (var18 == null) {
                  return true;
               }

               var24 = var18;
            }

            var24.close();
            return true;
         }

         var10000 = false;
      }

      return var10000;
   }

   public static void G() {
      int var0 = __$h.e;
      qu var10000 = k;
      if (var0 == 0) {
         if (k == null) {
            return;
         }

         var10000 = k;
      }

      var10000.close();
      k = null;
   }

   private j_() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
