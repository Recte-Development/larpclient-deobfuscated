package com.larpclient;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class ki {
   private static final int p = 512;
   private static final int w = 8240;
   private static  RenderPipeline r;
   private static  RenderPipeline x;
   private static TextureTarget Y;
   private static qu A;
   private static  String[] a;
   private static  String[] b;

   public static void J() {
      com.mojang.blaze3d.pipeline.TextureTarget var27 = null;
      int var0 = mo.w;
      int var10000 = ss.x();
      if (var0 == 0) {
         if (var10000 == 0) {
            return;
         }

         var10000 = (mo.H() ? 1 : 0);
      }

      if (var10000 != 0) {
         LevelRenderState var1 = mo.d$LevelRenderState();
         if (var1 != null) {
            RenderTarget var2;
            label154: {
               label153: {
                  var2 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
                  if (var0 == 0) {
                     if (Y != null) {
                        var27 = Y;
                        if (var0 != 0) {
                           break label153;
                        }

                        if (Y.width == var2.width) {
                           var27 = Y;
                           if (var0 != 0) {
                              break label153;
                           }

                           if (Y.height == var2.height) {
                              break label154;
                           }
                        }
                     }

                     o();
                  }

                  var27 = k_.p("Larp volumetric water surface", var2.width, var2.height, true, GpuFormat.RGBA8_UNORM);
               }

               Y = var27;
            }

            label140: {
               qu var28 = A;
               if (var0 == 0) {
                  if (A != null) {
                     break label140;
                  }

                  bg.V(r);
                  bg.V(x);
                  var28 = new qu(() -> "Larp volumetric droplet batch", 128, 8240);
               }

               A = var28;
               gw.C("TerrainMaterials", "Volumetric surface ready; {} droplets maximum, {} per draw", 4096, 512);
            }

            mo.I();
            GpuDevice var3 = RenderSystem.getDevice();
            CommandEncoder var4 = var3.createCommandEncoder();
            var4.clearColorAndDepthTextures(Y.getColorTexture(), new Vector4f(), Y.getDepthTexture(), 0.0);
            var4.copyTextureToTexture(var2.getDepthTexture(), Y.getDepthTexture(), 0, 0, 0, 0, 0, var2.width, var2.height);
            CameraRenderState var5 = var1.cameraRenderState;
            Matrix4f var6 = new Matrix4f(var5.viewRotationMatrix).invert();
            Vector3f var7 = var6.transformDirection(new Vector3f(1.0F, 0.0F, 0.0F));
            Vector3f var8 = var6.transformDirection(new Vector3f(0.0F, 1.0F, 0.0F));
            float var9 = pt.d();
            short var10 = 0;

            label133:
            do {
               var10000 = var10;

               int var11;
               GpuBuffer var12;
               label130:
               while (true) {
                  if (var10000 >= ss.x()) {
                     break label133;
                  }

                  var11 = Math.min(512, ss.x() - var10);
                  MemoryStack var13 = MemoryStack.stackPush();

                  try {
                     ByteBuffer var14 = var13.calloc(8240);
                     int var15 = 0;

                     while (var15 < var11) {
                        var10000 = var10 + var15;
                        if (var0 != 0) {
                           continue label130;
                        }

                        int var16 = var10000;
                        var14.putFloat((float)(ss.w(var16, var9) - var5.pos.x))
                           .putFloat((float)(ss.T(var16, var9) - var5.pos.y))
                           .putFloat((float)(ss.f(var16, var9) - var5.pos.z))
                           .putFloat((float)ss.h());
                        var15++;
                        if (var0 != 0) {
                           break;
                        }
                     }

                     var14.position(8192);
                     var14.putFloat(var7.x).putFloat(var7.y).putFloat(var7.z).putFloat(0.0F);
                     var14.putFloat(var8.x).putFloat(var8.y).putFloat(var8.z).putFloat(0.0F);
                     var14.putFloat(var2.width).putFloat(var2.height).putFloat(0.0F).putFloat(0.0F);
                     var14.flip();
                     var12 = A.k(var14);
                     if (var0 != 0) {
                        break;
                     }
                  } catch (Throwable var22) {
                     if (var0 == 0 && var13 != null) {
                        try {
                           var13.close();
                        } catch (Throwable var19) {
                           var22.addSuppressed(var19);
                        }
                     }

                     throw var22;
                  }

                  if (var13 != null) {
                     var13.close();
                  }
                  break;
               }

               RenderPass var26 = var4.createRenderPass(
                  () -> "Larp volumetric surface", Y.getColorTextureView(), Optional.empty(), Y.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  k_.x(var26, r);
                  if (var0 != 0) {
                     continue;
                  }

                  var26.setUniform("LarpMaterial", mo.r$GpuBuffer().slice());
                  var26.setUniform("DropletBatch", var12.slice());
                  var26.draw(6, var11, 0, 0);
               } catch (Throwable var21) {
                  if (var0 == 0 && var26 != null) {
                     try {
                        var26.close();
                     } catch (Throwable var18) {
                        var21.addSuppressed(var18);
                     }
                  }

                  throw var21;
               }

               if (var26 != null) {
                  var26.close();
               }

               var10 += 512;
            } while (var0 == 0);

            RenderPass var23 = var4.createRenderPass(() -> "Larp volumetric water composite", var2.getColorTextureView(), Optional.empty());

            try {
               k_.x(var23, x);
               var23.setUniform("LarpMaterial", mo.r$GpuBuffer().slice());
               GpuSampler var24 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
               GpuSampler var25 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
               k_.Q(var23, "SceneColor", mo.j$GpuTextureView(), var24);
               if (var0 != 0) {
                  return;
               }

               k_.Q(var23, "SceneDepth", mo.K(), var25);
               k_.Q(var23, "DropletMask", Y.getColorTextureView(), var25);
               k_.Q(var23, "DropletDepth", Y.getDepthTextureView(), var25);
               var23.draw(3, 1, 0, 0);
            } catch (Throwable var20) {
               if (var0 == 0 && var23 != null) {
                  try {
                     var23.close();
                  } catch (Throwable var17) {
                     var20.addSuppressed(var17);
                  }
               }

               throw var20;
            }

            if (var23 != null) {
               var23.close();
            }
         }
      }
   }

   public static void o() {
      int var0;
      label23: {
         var0 = mo.w;
         TextureTarget var10000 = Y;
         if (var0 == 0) {
            if (Y == null) {
               break label23;
            }

            var10000 = Y;
         }

         var10000.destroyBuffers();
         Y = null;
      }

      qu var1 = A;
      if (var0 == 0) {
         if (A == null) {
            return;
         }

         var1 = A;
      }

      var1.close();
      A = null;
   }

   private static Identifier I(String var0) {
      return Identifier.fromNamespaceAndPath("larp-client", var0);
   }

   private ki() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
