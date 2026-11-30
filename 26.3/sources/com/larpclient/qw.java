package com.larpclient;

import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.Window;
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
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.BlitRenderState;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class qw {
   private static  RenderPipeline c;
   public static final int X = 112;
   private static  long q;
   private static TextureTarget K;
   private static GpuBuffer g;
   private static int t;
   private static boolean j;
   private static long D;
   private static  String[] a;
   private static  String[] b;

   private qw() {
   }

   public static boolean y(GuiGraphicsExtractor var0, int var1, int var2, double var3, int var5, int var6, boolean var7, boolean var8, qw.f var9, double var10) {
      com.mojang.blaze3d.pipeline.TextureTarget var35 = null;
      com.mojang.renderpearl.api.commands.CommandEncoder var38 = null;
      com.mojang.renderpearl.api.commands.RenderPass var39 = null;
      int var12 = gw.v;
      int var10000 = var1;
      if (var12 == 0) {
         if (var1 > 0) {
            if (var12 != 0) {
               return (boolean)(var2 != 0);
            }

            label162:
            if (var2 > 0) {
               double var40;
               var10000 = (var40 = var3 - 0.0) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
               if (var12 == 0) {
                  if (var10000 <= 0) {
                     break label162;
                  }

                  var10000 = t;
               }

               if (var12 == 0) {
                  if (var10000 != bk.U) {
                     P();
                     t = bk.U;
                     j = false;
                  }

                  var10000 = (j ? 1 : 0);
               }

               if (var12 == 0) {
                  if (var10000 == 0) {
                     try {
                        int var16;
                        int var17;
                        label145: {
                           Window var13 = Minecraft.getInstance().getWindow();
                           double var14 = Math.min(1.0, 640.0 / Math.max(1, var13.getWidth()));
                           var16 = Math.max(1, (int)Math.round(var13.getWidth() * var14));
                           var17 = Math.max(1, (int)Math.round(var13.getHeight() * var14));
                           if (var12 == 0) {
                              label142: {
                                 if (K != null) {
                                    var35 = K;
                                    if (var12 != 0) {
                                       break label142;
                                    }

                                    if (K.width == var16) {
                                       var35 = K;
                                       if (var12 != 0) {
                                          break label142;
                                       }

                                       if (K.height == var17) {
                                          break label145;
                                       }
                                    }
                                 }

                                 P();
                                 bg.V(c);
                                 var35 = k_.p(a(-17253, 1215), var16, var17, false, GpuFormat.RGBA8_UNORM);
                              }

                              K = var35;
                              g = RenderSystem.getDevice().createBuffer(() -> "Larp aurora parameters", 136, 112L);
                           }

                           gw.a("GUI", "Aurora backdrop target {}x{}", var16, var17);
                        }

                        label173: {
                           long var18 = System.nanoTime();
                           long var41;
                           var10000 = (var41 = D - 0L) == 0L ? 0 : (var41 < 0L ? -1 : 1);
                           if (var12 == 0) {
                              if (var10000 != 0) {
                                 long var42;
                                 var10000 = (var42 = var18 - D - 33000000L) == 0L ? 0 : (var42 < 0L ? -1 : 1);
                                 if (var12 != 0) {
                                    return (boolean)(var10000 != 0);
                                 }

                                 if (var10000 < 0) {
                                    break label173;
                                 }
                              }

                              var10000 = (var8 ? 1 : 0);
                           }

                           float var20 = var10000 ? (float)((var18 - q) / 1.0E9 % 20000.0) : 0.0F;
                           CommandEncoder var21 = RenderSystem.getDevice().createCommandEncoder();
                           MemoryStack var22 = MemoryStack.stackPush();

                           label174: {
                              try {
                                 Std140Builder var23 = Std140Builder.onStack(var22, 112);
                                 Vector4f[] var24 = w(var16, var17, var20, var5, var6, var7, var9, var10);
                                 int var25 = var24.length;
                                 int var26 = 0;

                                 while (true) {
                                    if (var26 < var25) {
                                       Vector4f var27 = var24[var26];
                                       if (var12 != 0) {
                                          break;
                                       }

                                       var23.putVec4(var27);
                                       var26++;
                                       if (var12 == 0) {
                                          continue;
                                       }
                                    }

                                    var38 = var21;
                                    if (var12 != 0) {
                                       break label174;
                                    }

                                    var21.writeToBuffer(g.slice(), var23.get());
                                    break;
                                 }
                              } catch (Throwable var31) {
                                 if (var12 == 0 && var22 != null) {
                                    try {
                                       var22.close();
                                    } catch (Throwable var29) {
                                       var31.addSuppressed(var29);
                                    }
                                 }

                                 throw var31;
                              }

                              if (var22 != null) {
                                 var22.close();
                              }

                              var38 = var21;
                           }

                           RenderPass var33 = var38.createRenderPass(() -> "Larp ClickGUI aurora", K.getColorTextureView(), Optional.empty());

                           label105: {
                              label176: {
                                 try {
                                    var39 = var33;
                                    if (var12 != 0) {
                                       break label176;
                                    }

                                    k_.x(var33, c);
                                    var33.setUniform("AuroraParameters", g.slice());
                                    var33.draw(3, 1, 0, 0);
                                 } catch (Throwable var30) {
                                    if (var12 == 0 && var33 != null) {
                                       try {
                                          var33.close();
                                       } catch (Throwable var28) {
                                          var30.addSuppressed(var28);
                                       }
                                    }

                                    throw var30;
                                 }

                                 if (var33 == null) {
                                    break label105;
                                 }

                                 var39 = var33;
                              }

                              var39.close();
                           }

                           D = var18;
                        }

                        com.larpclient.MinecraftPrivateAccess.guiRenderState(var0)
                           .addGuiElement(
                              new BlitRenderState(
                                 RenderPipelines.GUI_TEXTURED,
                                 TextureSetup.singleTexture(K.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)),
                                 new Matrix3x2f(var0.pose()),
                                 0,
                                 0,
                                 var1,
                                 var2,
                                 0.0F,
                                 1.0F,
                                 1.0F,
                                 0.0F,
                                 gb.n(-1, var3),
                                 com.larpclient.MinecraftPrivateAccess.scissorPeek(var0)
                              )
                           );
                        return true;
                     } catch (RuntimeException var32) {
                        j = true;
                        P();
                        gw.F(a(-17257, 7437), var9 + " backdrop unavailable; using the plain dim until resource reload", var32);
                        return false;
                     }
                  }

                  var10000 = 0;
               }

               return (boolean)(var10000 != 0);
            }
         }

         var10000 = 1;
      }

      return (boolean)(var10000 != 0);
   }

   public static Vector4f[] n(int var0, int var1, float var2, int var3, int var4, boolean var5) {
      return w(var0, var1, var2, var3, var4, var5, qw.f.c, 0.55);
   }

   public static Vector4f[] w(int var0, int var1, float var2, int var3, int var4, boolean var5, qw.f var6, double var7) {
      int var9 = gw.v;
      float var10 = (float)Math.clamp(var7, 0.0, 1.0) * (var5 ? 0.73F : 1.0F);
      int var11 = gb.o(var3, var4, 0.5);
      int var12 = gb.o(var3, -1, 0.35);
      float var13 = (float)Math.clamp(Math.max(g(var3), g(var4)) / 0.5, 0.0, 1.0);
      float var14 = var5 ? 0.12F + 0.14F * var13 : 0.14F + 0.18F * var13;
      Vector4f[] var10000 = new Vector4f[]{new Vector4f(var0, var1, var2, 0.0F), q(var3, 0.95F), q(var4, 0.85F), null, null, null, null};
      Vector4f[] var10001 = var10000;
      byte var10002 = 3;
      Vector4f var10003 = q(var11, 0.7F);
      if (var9 == 0) {
         var10000[3] = var10003;
         var10000[4] = q(var12, 0.55F);
         var10001 = var10000;
         var10002 = 5;
         var10003 = var5 ? new Vector4f(0.086F, 0.086F, 0.1F, var10) : new Vector4f(0.03F, 0.03F, 0.04F, var10);
      }

      var10001[var10002] = var10003;
      var10000[6] = new Vector4f(var14, 0.6F, var6.ordinal(), 0.0F);
      return var10000;
   }

   static double g(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      return (Math.max(var1, Math.max(var2, var3)) - Math.min(var1, Math.min(var2, var3))) / 255.0;
   }

   private static Vector4f q(int var0, float var1) {
      return new Vector4f((var0 >> 16 & 0xFF) / 255.0F, (var0 >> 8 & 0xFF) / 255.0F, (var0 & 0xFF) / 255.0F, var1);
   }

   public static void P() {
      int var0;
      label23: {
         var0 = gw.v;
         TextureTarget var10000 = K;
         if (var0 == 0) {
            if (K == null) {
               break label23;
            }

            var10000 = K;
         }

         var10000.destroyBuffers();
         K = null;
      }

      label17: {
         GpuBuffer var1 = g;
         if (var0 == 0) {
            if (g == null) {
               break label17;
            }

            var1 = g;
         }

         var1.close();
         g = null;
      }

      D = 0L;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum f {
      c(),
      L(),
      h();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
