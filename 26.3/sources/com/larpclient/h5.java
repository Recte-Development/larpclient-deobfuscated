package com.larpclient;

import com.larpclient.module.x6;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.Identifier;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class h5 {
   private static  sw X;
   private static  RenderPipeline w;
   private static g6 c;
   private static qu P;
   private static int A;
   private static boolean G;
   private static  String[] a;
   private static  String[] b;

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void s(PoseStack var0, EntityRenderState var1) {
      GpuTextureView var37 = null;
      int var2;
      x6 var3;
      int var32;
      label351: {
         label354: {
            var32 = gw.v;
            var3 = x6.D();
            var2 = var32;
            Object var31 = var3;
            if (var2 == 0) {
               if (var3 == null) {
                  break label354;
               }

               var31 = var3;
            }

            if (var2 == 0) {
               if (!((x6)var31).g()) {
                  break label354;
               }

               var31 = var3;
            }

            if (var2 == 0) {
               if (!((x6)var31).h()) {
                  break label354;
               }

               var31 = var3.L.getValue();
            }

            if ((Boolean)var31 && var1 != null) {
               var32 = 1;
               break label351;
            }
         }

         var32 = 0;
      }

      byte var4 = (byte)var32;
      var32 = var4;
      if (var2 == 0) {
         if (var4 == 0) {
            return;
         }

         var32 = A;
      }

      if (var2 == 0) {
         if (var32 != bk.U) {
            o();
            G = false;
            A = bk.U;
         }

         var32 = (com.larpclient.DecompiledValues.integer(G));
      }

      if (var32 == 0) {
         GpuTextureView var5 = rb.O;
         GpuTextureView var6 = rb.I;
         boolean var17 = false /* VF: Semaphore variable */;

         label368: {
            label323: {
               try {
                  label287: {
                     var17 = true;
                     g6 var35 = c;
                     if (var2 == 0) {
                        if (c != null) {
                           break label287;
                        }

                        var35 = new g6();
                     }

                     c = var35;
                  }

                  label292: {
                     qu var36 = P;
                     if (var2 == 0) {
                        if (P != null) {
                           break label292;
                        }

                        bg.V(w);
                        var36 = new qu(() -> "Larp entity halo parameters", 128, 32);
                     }

                     P = var36;
                     gw.C("SelfVisuals", "Outline pass initialized; full-resolution silhouette edges");
                  }

                  Minecraft var7 = Minecraft.getInstance();
                  RenderTarget var8 = var7.gameRenderer.mainRenderTarget();
                  X.q(var8.width, var8.height, 2, var3.A.getValue() ? sw.h.p : sw.h.h);
                  if (var2 != 0) {
                     var17 = false;
                     break label368;
                  }

                  if (var4 != 0) {
                     long var9 = q2.W();
                     d();
                     k1.v(var8.width, var8.height);

                     try {
                        k1.B(var1, var0, c, k1.a.M, -1, 1.0, true);
                     } finally {
                        int[] var11 = k1.Q();
                     }

                     label357: {
                        Object var24;
                        c.e();
                        var37 = var5;
                        label314:
                        if (var2 == 0) {
                           j(var5, var6);
                           q2.h("SelfVisuals outline mask", var9);
                           var9 = q2.W();
                           if (var24 != null) {
                              var37 = var24;
                              if (var2 != 0) {
                                 break label314;
                              }

                              if (((Object[])var24)[2] <= 0) {
                                 break label357;
                              }
                           }

                           var37 = var3.W.getValue();
                        }

                        t((Integer)var37, var3.o.getValue().floatValue(), var3.P.getValue().floatValue(), var3.A.getValue() ? 0.2F : 0.0F, (int[])var24);
                     }

                     q2.h("SelfVisuals outline composite", var9);
                     var17 = false;
                  } else {
                     var17 = false;
                  }
               } catch (RuntimeException var22) {
                  if (var2 != 0) {
                     var17 = false;
                     return;
                  }

                  G = true;
                  gw.F("SelfVisuals", "EntityMaskRenderer stage=mask/composite framebuffer=entity mask shader=post/entity_halo; disabled until reload", var22);
                  o();
                  var17 = false;
                  break label323;
               } finally {
                  if (var17) {
                     label281: {
                        j(var5, var6);
                        g6 var34 = c;
                        if (var2 == 0) {
                           if (c == null) {
                              break label281;
                           }

                           var34 = c;
                        }

                        var34.E();
                     }
                  }
               }

               j(var5, var6);
               if (var2 != 0) {
                  return;
               }
               break label368;
            }

            j(var5, var6);
            if (c != null) {
               c.E();
            }

            return;
         }

         if (c != null) {
            c.E();
         }
      }
   }

   private static void j(GpuTextureView var0, GpuTextureView var1) {
      rb.O = var0;
      rb.I = var1;
   }

   private static void d() {
      CommandEncoder var0 = RenderSystem.getDevice().createCommandEncoder();
      var0.clearColorTexture(X.n.getColorTexture(), new Vector4f());
      X.n.copyDepthFrom(Minecraft.getInstance().gameRenderer.mainRenderTarget());
      rb.O = X.n.getColorTextureView();
      rb.I = X.n.getDepthTextureView();
   }

   static int U(float var0, boolean var1) {
      int var2 = gw.v;
      int var10000 = (int)Math.ceil(var0);
      byte var10001 = 2;
      if (var2 == 0) {
         var10000 *= 2;
         var10001 = (byte)(var1 ? 12 : 0);
      }

      return var10000 + var10001 + 2;
   }

   private static void t(int var0, float var1, float var2, float var3, int[] var4) {
      int var5 = gw.v;
      if (var3 > 0.0F) {
         bk.D(bg.y, X.n, X.q);
         bk.D(bg.D, X.q, X.l);
      }

      RenderTarget var6 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      CommandEncoder var7 = RenderSystem.getDevice().createCommandEncoder();
      MemoryStack var9 = MemoryStack.stackPush();

      GpuBuffer var8;
      label85: {
         try {
            ByteBuffer var10 = var9.malloc(32);
            var10.putFloat((var0 >> 16 & 0xFF) / 255.0F).putFloat((var0 >> 8 & 0xFF) / 255.0F).putFloat((var0 & 0xFF) / 255.0F).putFloat(var2);
            var10.putFloat(var1).putFloat(var3).putFloat(1.0F / var6.width).putFloat(1.0F / var6.height);
            var10.flip();
            var8 = P.k(var10);
            if (var5 != 0) {
               break label85;
            }
         } catch (Throwable var18) {
            if (var5 == 0 && var9 != null) {
               try {
                  var9.close();
               } catch (Throwable var16) {
                  var18.addSuppressed(var16);
               }
            }

            throw var18;
         }

         if (var9 != null) {
            var9.close();
         }
      }

      RenderPass var19 = var7.createRenderPass(() -> "Larp entity outline and halo", h4.C(var6).getColorTextureView(), Optional.empty());

      RenderPass var22;
      label91: {
         try {
            var22 = var19;
            if (var5 == 0) {
               k_.x(var19, w);
               if (var4 != null) {
                  float var23;
                  int var10001 = (var23 = var3 - 0.0F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
                  if (var5 == 0) {
                     var10001 = var10001 > 0 ? 1 : 0;
                  }

                  int var20 = (com.larpclient.DecompiledValues.bool(U(var1, (var10001 != 0))) ? 1 : 0);
                  int var11 = Math.clamp(var4[0] - var20, 0, var6.width);
                  int var12 = Math.clamp(var4[1] - var20, 0, var6.height);
                  int var13 = Math.clamp(var4[0] + var4[2] + var20, var11, var6.width);
                  int var14 = Math.clamp(var4[1] + var4[3] + var20, var12, var6.height);
                  var19.enableScissor(var11, var6.height - var14, var13 - var11, var14 - var12);
               }

               var22 = var19;
            }

            var22.setUniform("Halo", var8.slice());
            GpuSampler var21 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            k_.Q(var19, "Source", (var3 > 0.0F ? X.l : X.n).getColorTextureView(), var21);
            var22 = var19;
            if (var5 != 0) {
               break label91;
            }

            k_.Q(var19, "Mask", X.n.getColorTextureView(), var21);
            var19.draw(3, 1, 0, 0);
         } catch (Throwable var17) {
            if (var5 == 0 && var19 != null) {
               try {
                  var19.close();
               } catch (Throwable var15) {
                  var17.addSuppressed(var15);
               }
            }

            throw var17;
         }

         if (var19 == null) {
            return;
         }

         var22 = var19;
      }

      var22.close();
   }

   public static void o() {
      int var0;
      label23: {
         var0 = gw.v;
         X.close();
         if (var0 == 0) {
            if (P == null) {
               break label23;
            }

            P.close();
         }

         P = null;
      }

      g6 var10000 = c;
      if (var0 == 0) {
         if (c == null) {
            return;
         }

         var10000 = c;
      }

      var10000.close();
      c = null;
   }

   private static Identifier J(String var0) {
      return Identifier.fromNamespaceAndPath("larp-client", var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
