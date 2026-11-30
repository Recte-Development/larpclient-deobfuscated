package com.larpclient;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.ScissorState;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.PreparedRenderType.Texture;
import org.lwjgl.system.MemoryStack;

public final class aq {
   private static GpuBuffer x;
   private static int f;
   public static boolean d;
   private static boolean w;
   private static boolean i;
   private static boolean g;
   private static  String[] a;
   private static  String[] b;

   public static void x(Builder var0) {
      var0.withShaderDefine("SOFT_PARTICLE")
         .withBindGroupLayout(BindGroupLayout.builder().withUniform("SceneDepth", k_.D).withUniform("ParticleDepth", UniformType.UNIFORM_BUFFER).build());
   }

   public static boolean J() {
      return w;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void c(boolean var0) {
      RuntimeException var2;
      label157: {
         int var1 = gw.v;
         boolean var10000 = false;
         if (var1 == 0) {
            w = false;

            try {
               if (f != bk.U) {
                  d();
                  g = false;
                  i = false;
                  f = bk.U;
               }

               var10000 = d;
            } catch (RuntimeException var15) {
               var2 = var15;
               i = true;
               break label157;
            }
         }

         label151: {
            try {
               if (var1 != 0) {
                  break label151;
               }

               if (!var10000) {
                  d();
                  return;
               }
            } catch (RuntimeException var18) {
               var2 = var18;
               i = true;
               break label157;
            }

            try {
               var10000 = var0;
            } catch (RuntimeException var14) {
               var2 = var14;
               i = true;
               break label157;
            }
         }

         label141: {
            try {
               if (var1 != 0) {
                  break label141;
               }

               if (!var10000) {
                  d();
                  return;
               }
            } catch (RuntimeException var17) {
               var2 = var17;
               i = true;
               break label157;
            }

            try {
               var10000 = i;
            } catch (RuntimeException var13) {
               var2 = var13;
               i = true;
               break label157;
            }
         }

         label131: {
            try {
               if (var1 != 0) {
                  break label131;
               }

               if (var10000) {
                  return;
               }
            } catch (RuntimeException var16) {
               var2 = var16;
               i = true;
               break label157;
            }

            try {
               var10000 = g;
            } catch (RuntimeException var12) {
               var2 = var12;
               i = true;
               break label157;
            }
         }

         try {
            label108: {
               if (var1 == 0) {
                  if (var10000) {
                     break label108;
                  }

                  sd.R();
                  var10000 = true;
               }

               g = var10000;
            }

            if (a2.G() == null) {
               return;
            }
         } catch (RuntimeException var11) {
            var2 = var11;
            i = true;
            break label157;
         }

         try {
            label102: {
               GpuBuffer var20 = x;
               if (var1 == 0) {
                  if (x != null) {
                     break label102;
                  }

                  var20 = RenderSystem.getDevice().createBuffer(() -> "Larp particle depth parameters", 136, 16L);
               }

               x = var20;
            }

            CommandEncoder var19 = RenderSystem.getDevice().createCommandEncoder();
            boolean var3 = RenderSystem.getDevice().getDeviceInfo().isZZeroToOne();
            MemoryStack var4 = MemoryStack.stackPush();

            try {
               ByteBuffer var5 = var4.malloc(16);
               var5.putFloat(var3 ? 1.0F : 2.0F).putFloat(var3 ? 0.0F : -1.0F).putFloat(0.16F).putFloat(0.0F).flip();
               if (var1 != 0) {
                  return;
               }

               var19.writeToBuffer(x.slice(), var5);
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

            w = true;
            q2.i("Soft particle depth consumers", 1L);
            return;
         } catch (RuntimeException var10) {
            var2 = var10;
            i = true;
         }
      }

      try {
         d();
      } catch (RuntimeException var7) {
         var2.addSuppressed(var7);
      }

      gw.F("Particles", "Soft depth unavailable; ordinary sprites retained until resource reload", var2);
   }

   static boolean f(PreparedRenderType var0, ExecuteInfo var1) {
      RenderPass var17 = null;
      int var2 = gw.v;
      boolean var10000 = var0.pipeline().getShaderDefines().flags().contains("SOFT_PARTICLE");
      if (var2 == 0) {
         if (!var10000) {
            return false;
         }

         var10000 = w;
      }

      if (var2 == 0) {
         if (var10000) {
            GpuTextureView var3 = a2.G();
            if (var2 == 0) {
               if (var3 != null) {
                  RenderTarget var4 = k_.Y(var0);
                  GpuTextureView var15 = rb.O;
                  if (var2 == 0) {
                     var15 = rb.O != null ? rb.O : var4.getColorTextureView();
                  }

                  GpuTextureView var5 = var15;
                  GpuTextureView var16 = rb.I;
                  if (var2 == 0) {
                     var16 = rb.I != null ? rb.I : var4.getDepthTextureView();
                  }

                  GpuTextureView var6 = var16;
                  if (var2 == 0) {
                     if (var3 != var6) {
                        try {
                           RenderPass var7 = RenderSystem.getDevice()
                              .createCommandEncoder()
                              .createRenderPass(() -> "Larp soft particles", var5, Optional.empty(), var6, OptionalDouble.empty());

                           label97: {
                              try {
                                 k_.x(var7, var0.pipeline());
                                 ScissorState var8 = var0.scissorState();
                                 if (var2 == 0) {
                                    if (var8.enabled()) {
                                       var7.enableScissor(var8.x(), var8.y(), var8.width(), var8.height());
                                    }

                                    RenderSystem.bindDefaultUniforms(var7);
                                    var7.setUniform("DynamicTransforms", var0.dynamicTransforms());
                                    var7.setUniform("ParticleDepth", x.slice());
                                    k_.Q(var7, "SceneDepth", var3, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                                 }

                                 for (Texture var10 : var0.textures()) {
                                    var17 = var7;
                                    if (var2 != 0) {
                                       break label97;
                                    }

                                    k_.Q(var7, var10.name(), var10.textureView(), var10.sampler());
                                    if (var2 != 0) {
                                       break;
                                    }
                                 }

                                 var7.setVertexBuffer(0, var1.vertexBuffer().slice());
                                 if (var2 != 0) {
                                    return true;
                                 }

                                 var7.setIndexBuffer(var1.indexBuffer(), var1.indexType());
                                 var7.drawIndexed(var1.indexCount(), 1, var1.firstIndex(), var1.baseVertex(), 0);
                              } catch (Throwable var13) {
                                 if (var2 == 0 && var7 != null) {
                                    try {
                                       var7.close();
                                    } catch (Throwable var12) {
                                       var13.addSuppressed(var12);
                                    }
                                 }

                                 throw var13;
                              }

                              var17 = var7;
                           }

                           if (var17 != null) {
                              var7.close();
                           }
                        } catch (RuntimeException var14) {
                           i = true;

                           try {
                              d();
                           } catch (RuntimeException var11) {
                              var14.addSuppressed(var11);
                           }

                           gw.F("Particles", "Soft particle draw failed; ordinary sprites retained until resource reload", var14);
                        }

                        return true;
                     }

                     k_.V(sd.n(var0), var1);
                  }

                  return true;
               }

               k_.V(sd.n(var0), var1);
            }

            return true;
         }

         k_.V(sd.n(var0), var1);
         var10000 = true;
      }

      return var10000;
   }

   public static void d() {
      IllegalStateException var13 = null;
      int var0 = gw.v;
      byte var10000 = 0;
      if (var0 == 0) {
         w = false;
         if (x == null) {
            return;
         }

         var10000 = 1;
      }

      AutoCloseable[] var11 = new AutoCloseable[var10000];
      var11[0] = x;
      AutoCloseable[] var1 = var11;
      x = null;
      RuntimeException var2 = null;
      AutoCloseable[] var3 = var1;
      int var4 = var3.length;
      int var5 = 0;

      while (true) {
         if (var5 < var4) {
            AutoCloseable var6 = var3[var5];
            if (var0 != 0) {
               break;
            }

            if (var0 == 0 && var6 != null) {
               try {
                  var6.close();
               } catch (Exception var10) {
                  label75: {
                     label59: {
                        Exception var12 = var10;
                        if (var0 == 0) {
                           if (!(var10 instanceof RuntimeException)) {
                              var13 = new IllegalStateException(var10);
                              break label59;
                           }

                           var12 = var10;
                        }

                        RuntimeException var9 = (RuntimeException)var12;
                        var13 = var9;
                     }

                     RuntimeException var8 = var13;
                     RuntimeException var14 = var2;
                     if (var0 == 0) {
                        if (var2 == null) {
                           var2 = var8;
                           if (var0 == 0) {
                              break label75;
                           }
                        }

                        var14 = var2;
                     }

                     var14.addSuppressed(var8);
                  }
               }
            }

            var5++;
            if (var0 == 0) {
               continue;
            }
         }

         if (var0 != 0) {
            throw var2;
         }

         if (var2 != null) {
            throw var2;
         }
         break;
      }
   }

   private aq() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
