package com.larpclient;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class mc {
   private static  sw K;
   private static  Set<String> E;
   private static  RenderPipeline Z;
   private static qu b;
   private static int H;
   private static boolean Y;
   private static boolean q;
   private static int A;
   private static  String[] a;
   private static  String[] c;

   public static void q() {
      int var0 = gw.v;
      int var10000 = H;
      if (var0 == 0) {
         if (H != bk.U) {
            H = bk.U;
            E.clear();
            q = false;

            try {
               g();
            } catch (RuntimeException var2) {
               q = true;
               gw.F(a(29641, 12173), "Generation cleanup failed; base materials retained until resource reload", var2);
            }
         }

         Y = false;
         var10000 = 0;
      }

      A = var10000;
   }

   public static boolean s(String var0, Runnable var1, double var2) {
      int var4 = gw.v;
      int var10000 = (q ? 1 : 0);
      if (var4 == 0) {
         if (!q) {
            if (var4 != 0) {
               return (boolean)(A != 0);
            }

            if (A < 2) {
               var10000 = (k8.Q() ? 1 : 0);
               if (var4 != 0) {
                  return var10000;
               }

               if (var10000 != 0) {
                  double var35;
                  var10000 = (var35 = var2 - 0.0) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
                  if (var4 != 0) {
                     return (boolean)(var10000 != 0);
                  }

                  if (var10000 > 0) {
                     byte var38 = (byte)(E.contains(var0) ? 1 : 0);
                     if (var4 != 0) {
                        return (boolean)(var38 != 0);
                     }

                     if (var38 == 0) {
                        GpuTextureView var5 = rb.O;
                        GpuTextureView var6 = rb.I;
                        long var7 = q2.W();

                        try {
                           GpuTextureView var9 = a2.C();
                           GpuTextureView var10 = a2.G();
                           GpuTextureView var33 = var9;
                           if (var4 == 0) {
                              if (var9 == null) {
                                 return false;
                              }

                              var33 = var10;
                           }

                           if (var33 != null) {
                              label174: {
                                 qu var34 = b;
                                 if (var4 == 0) {
                                    if (b != null) {
                                       break label174;
                                    }

                                    bg.V(Z);
                                    var34 = new qu(() -> "Larp refraction parameters", 128, 16);
                                 }

                                 b = var34;
                                 gw.C("Refraction", "Localized depth-aware pipeline ready; shared scene samples and mask");
                              }

                              RenderTarget var11 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
                              K.q(var11.width, var11.height, 1, sw.h.H);
                              Y = true;
                              CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
                              var12.clearColorTexture(K.n.getColorTexture(), new Vector4f());
                              rb.O = K.n.getColorTextureView();
                              rb.I = var10;
                              var1.run();
                              rb.O = var5;
                              rb.I = var6;
                              MemoryStack var14 = MemoryStack.stackPush();

                              GpuBuffer var13;
                              label167: {
                                 try {
                                    ByteBuffer var15 = var14.malloc(16);
                                    var15.putFloat((float)Math.clamp(var2, 0.0, 24.0) / var11.width)
                                       .putFloat((float)Math.clamp(var2, 0.0, 24.0) / var11.height)
                                       .putFloat(0.0F)
                                       .putFloat(0.0F)
                                       .flip();
                                    var13 = b.k(var15);
                                    if (var4 != 0) {
                                       break label167;
                                    }
                                 } catch (Throwable var28) {
                                    if (var4 == 0 && var14 != null) {
                                       try {
                                          var14.close();
                                       } catch (Throwable var26) {
                                          var28.addSuppressed(var26);
                                       }
                                    }

                                    throw var28;
                                 }

                                 if (var14 != null) {
                                    var14.close();
                                 }
                              }

                              RenderTarget var31 = h4.C(var11);
                              RenderPass var32 = var12.createRenderPass(
                                 () -> "Larp localized refraction " + var0, var31.getColorTextureView(), Optional.empty()
                              );

                              try {
                                 k_.x(var32, Z);
                                 var32.setUniform("Refraction", var13.slice());
                                 GpuSampler var16 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
                                 if (var4 != 0) {
                                    return true;
                                 }

                                 k_.Q(var32, "Source", var9, var16);
                                 k_.Q(var32, "Mask", K.n.getColorTextureView(), var16);
                                 k_.Q(var32, "SceneDepth", var10, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                                 var32.draw(3, 1, 0, 0);
                              } catch (Throwable var27) {
                                 if (var4 == 0 && var32 != null) {
                                    try {
                                       var32.close();
                                    } catch (Throwable var25) {
                                       var27.addSuppressed(var25);
                                    }
                                 }

                                 throw var27;
                              }

                              if (var32 != null) {
                                 var32.close();
                              }

                              A++;
                              a2.U();
                              q2.U(a(29647, -19568), 1L);
                              return true;
                           }

                           return false;
                        } catch (RuntimeException var29) {
                           E.add(var0);
                           gw.F("Refraction", "Owner=" + var0 + "; mask/composite failed, base material retained until resource reload", var29);
                           return false;
                        } finally {
                           rb.O = var5;
                           rb.I = var6;
                           q2.h(var0 + " refraction CPU", var7);
                        }
                     }
                  }
               }
            }
         }

         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   public static void V() {
      if (!Y) {
         g();
      }

      q2.i("Refraction mask bytes (estimate)", K.K());
      q2.i("Refraction quarantined owners", E.size());
   }

   public static void g() {
      int var0 = gw.v;

      try {
         K.close();
      } finally {
         label42: {
            qu var3 = b;
            b = null;
            qu var10000 = var3;
            if (var0 == 0) {
               if (var3 == null) {
                  break label42;
               }

               var10000 = var3;
            }

            var10000.close();
         }
      }
   }

   private static Identifier j(String var0) {
      return Identifier.fromNamespaceAndPath("larp-client", var0);
   }

   private mc() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
