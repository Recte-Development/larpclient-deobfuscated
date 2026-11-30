package com.larpclient;

import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.NativeImage;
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
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.BlitRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import org.joml.Matrix3x2f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class rn {
   private static  RenderPipeline V;
   private static  long t;
   private static  double[][] M;
   private static TextureTarget y;
   private static GpuBuffer D;
   private static int o;
   private static boolean W;
   private static long x;
   private static float n;
   private static float j;
   private static Map<hz, Boolean> g;
   private static int K;
   private static hz u;
   private static hz S;
   private static  sk J;
   private static  mh Z;
   private static  String[] a;
   private static  String[] b;

   private rn() {
   }

   public static void d(GuiGraphicsExtractor var0, int var1, int var2, boolean var3) {
      j(var0, var1, var2, var3 ? 0.8 : 1.0, true);
   }

   private static void j(GuiGraphicsExtractor var0, int var1, int var2, double var3, boolean var5) {
      com.mojang.blaze3d.pipeline.TextureTarget var39 = null;
      com.mojang.renderpearl.api.commands.CommandEncoder var42 = null;
      int var6 = gw.v;
      int var10000 = var1;
      if (var6 == 0) {
         if (var1 <= 0) {
            return;
         }

         var10000 = var2;
      }

      if (var10000 > 0) {
         Minecraft var7 = Minecraft.getInstance();
         double var8 = var5 ? (System.nanoTime() - t) / 1.0E9 : 0.0;
         var10000 = o;
         if (var6 == 0) {
            if (o != bk.U) {
               Z();
               o = bk.U;
               W = false;
            }

            var10000 = 0;
         }

         int var10 = var10000;
         var10000 = (W ? 1 : 0);
         if (var6 == 0) {
            if (!W) {
               try {
                  Window var11;
                  int var16;
                  int var17;
                  label170: {
                     var11 = var7.getWindow();
                     int var12 = var11.getWidth();
                     int var13 = var11.getHeight();
                     double var14 = Math.min(1.0, 900.0 / Math.max(1, var12));
                     var16 = Math.max(1, (int)Math.round(var12 * var14));
                     var17 = Math.max(1, (int)Math.round(var13 * var14));
                     if (var6 == 0) {
                        label167: {
                           if (y != null) {
                              var39 = y;
                              if (var6 != 0) {
                                 break label167;
                              }

                              if (y.width == var16) {
                                 var39 = y;
                                 if (var6 != 0) {
                                    break label167;
                                 }

                                 if (y.height == var17) {
                                    break label170;
                                 }
                              }
                           }

                           Z();
                           bg.V(V);
                           var39 = k_.p(a(-12168, 26343), var16, var17, false, GpuFormat.RGBA8_UNORM);
                        }

                        y = var39;
                     }

                     D = RenderSystem.getDevice().createBuffer(() -> "Larp menu parameters", 136, 32L);
                  }

                  label156: {
                     label187: {
                        long var18 = System.nanoTime();
                        long var43;
                        var10000 = (var43 = x - 0L) == 0L ? 0 : (var43 < 0L ? -1 : 1);
                        if (var6 == 0) {
                           if (var10000 != 0) {
                              long var44;
                              var10000 = (var44 = var18 - x - 33000000L) == 0L ? 0 : (var44 < 0L ? -1 : 1);
                              if (var6 != 0) {
                                 break label156;
                              }

                              if (var10000 < 0) {
                                 break label187;
                              }
                           }

                           var10000 = (var5 ? 1 : 0);
                        }

                        label146: {
                           label145: {
                              float var20 = var10000 ? (float)(var7.mouseHandler.xpos() / Math.max(1, var11.getScreenWidth()) - 0.5) : 0.0F;
                              float var21 = var5 ? (float)(0.5 - var7.mouseHandler.ypos() / Math.max(1, var11.getScreenHeight())) : 0.0F;
                              if (var6 == 0) {
                                 if (!var5) {
                                    break label145;
                                 }

                                 n = n + (var20 - n) * 0.025F;
                                 j = j + (var21 - j) * 0.025F;
                              }

                              if (var6 == 0) {
                                 break label146;
                              }
                           }

                           j = 0.0F;
                           n = 0.0F;
                        }

                        CommandEncoder var22 = RenderSystem.getDevice().createCommandEncoder();
                        MemoryStack var23 = MemoryStack.stackPush();

                        label188: {
                           try {
                              ByteBuffer var24 = Std140Builder.onStack(var23, 32)
                                 .putVec4(new Vector4f(var16, var17, (float)var8, 0.0F))
                                 .putVec4(new Vector4f(n, j, 0.0F, 0.0F))
                                 .get();
                              var42 = var22;
                              if (var6 != 0) {
                                 break label188;
                              }

                              var22.writeToBuffer(D.slice(), var24);
                           } catch (Throwable var29) {
                              if (var6 == 0 && var23 != null) {
                                 try {
                                    var23.close();
                                 } catch (Throwable var27) {
                                    var29.addSuppressed(var27);
                                 }
                              }

                              throw var29;
                           }

                           if (var23 != null) {
                              var23.close();
                           }

                           var42 = var22;
                        }

                        RenderPass var36 = var42.createRenderPass(() -> "Larp menu nebula", y.getColorTextureView(), Optional.empty());

                        label129: {
                           try {
                              k_.x(var36, V);
                              var36.setUniform("MenuParameters", D.slice());
                              if (var6 != 0) {
                                 break label129;
                              }

                              var36.draw(3, 1, 0, 0);
                           } catch (Throwable var28) {
                              if (var6 == 0 && var36 != null) {
                                 try {
                                    var36.close();
                                 } catch (Throwable var26) {
                                    var28.addSuppressed(var26);
                                 }
                              }

                              throw var28;
                           }

                           if (var36 != null) {
                              var36.close();
                           }
                        }

                        x = var18;
                     }

                     com.larpclient.MinecraftPrivateAccess.guiRenderState(var0)
                        .addGuiElement(
                           new BlitRenderState(
                              RenderPipelines.GUI_TEXTURED,
                              TextureSetup.singleTexture(y.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)),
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
                              null
                           )
                        );
                     var10000 = 1;
                  }

                  var10 = var10000;
               } catch (RuntimeException var30) {
                  W = true;
                  Z();
                  gw.F("Menu", "Nebula unavailable; using dark blue fallback until resource reload", var30);
               }
            }

            var10000 = var10;
         }

         if (var6 == 0) {
            if (var10000 == 0) {
               qo.q(var0, 0, 0, var1, var2, gb.n(-16116958, var3), gb.n(-16118252, var3));
            }

            var10000 = Math.max(1, var7.getWindow().getGuiScale());
         }

         double var31 = var10000;
         int var32 = Math.min(140, Math.max(1, (int)Math.round(var1 * var2 * var31 * var31 / 10000.0)));
         int var33 = 0;

         while (var33 < var32) {
            double[] var15 = M[var33];
            double var34 = (0.2 + (1.0 + Math.sin(var8 * 0.6 + var15[3])) * 0.18) * 0.26;
            int var35 = Math.max(1, (int)Math.round(var15[2] * 2.0 / var31));
            qo.M(var0, (int)(var15[0] * var1), (int)(var15[1] * var2), var35, var35, gb.n(-4201985, var34 * var3));
            var33++;
            if (var6 != 0) {
               break;
            }
         }
      }
   }

   public static double b() {
      return Z.I();
   }

   public static double i() {
      return Z.h();
   }

   public static void x(GuiGraphicsExtractor var0, int var1, int var2, hz var3, boolean var4, boolean var5) {
      int var6 = gw.v;
      Minecraft var10000 = Minecraft.getInstance();
      if (var6 == 0) {
         if (!(var10000.gui.screen() instanceof px)) {
            GuiGraphicsExtractor var12 = var0;
            int var10001 = var1;
            if (var6 == 0) {
               com.larpclient.n.w(var0, var1, var2);
               if ((var4 ? 1 : 0) == 0) {
                  return;
               }

               var12 = var0;
               var10001 = 0;
            }

            qo.M(var12, var10001, 0, var1, var2, -2012607472);
            return;
         }

         var10000 = Minecraft.getInstance();
      }

      label73: {
         Minecraft var7 = var10000;
         Window var8 = var7.getWindow();
         if (var6 == 0) {
            Z.J(
               var7.mouseHandler.xpos() / Math.max(1, var8.getScreenWidth()) * 2.0 - 1.0,
               var7.mouseHandler.ypos() / Math.max(1, var8.getScreenHeight()) * 2.0 - 1.0,
               System.nanoTime(),
               var5
            );
            if (u == var3) {
               break label73;
            }

            S = u;
            u = var3;
         }

         J.r(S != null && var5 ? 0.0 : 1.0);
      }

      double var9 = var5 ? J.L(1.0, 260) : 1.0;
      if (var6 == 0) {
         if (var9 < 0.999 && S != null) {
            P(var0, S, 0, 0, var1, var2, 1.0, var5);
         }

         P(var0, var3, 0, 0, var1, var2, var9, var5);
      }

      double var13;
      int var11 = (var13 = var9 - 0.999) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
      if (var6 == 0) {
         if (var11 >= 0) {
            S = null;
         }

         var11 = (var4 ? 1 : 0);
      }

      if (var11 != 0) {
         qo.M(var0, 0, 0, var1, var2, -2012607472);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void P(GuiGraphicsExtractor var0, hz var1, int var2, int var3, int var4, int var5, double var6, boolean var8) {
      int var9 = gw.v;
      int var10000 = var4;
      if (var9 == 0) {
         if (var4 <= 0) {
            return;
         }

         var10000 = var5;
      }

      if (var9 == 0) {
         if (var10000 <= 0) {
            return;
         }

         double var21;
         var10000 = (var21 = var6 - 0.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
      }

      if (var10000 > 0) {
         if (var1 == hz.z) {
            var0.pose().pushMatrix();
            if (var9 == 0) {
               try {
                  var0.pose().translate(var2, var3);
                  if (var8) {
                     var0.pose().translate((float)(var4 * 0.0225 * (Z.I() - 1.0)), (float)(var5 * 0.0225 * (Z.h() - 1.0)));
                     var0.pose().scale(1.045F, 1.045F);
                  }

                  j(var0, var4, var5, var6, mz.c().a);
               } finally {
                  var0.pose().popMatrix();
               }
            }
         } else {
            label125: {
               var10000 = K;
               if (var9 == 0) {
                  if (K == bk.U) {
                     break label125;
                  }

                  var10000 = bk.U;
               }

               K = var10000;
               g.clear();
            }

            Identifier var10 = Identifier.fromNamespaceAndPath("larp-client", "textures/menu/" + var1.W + ".png");
            byte var11 = g.computeIfAbsent(var1, var2x -> {
               int var3x = gw.v;

               try {
                  Resource var4x = (Resource)Minecraft.getInstance().getResourceManager().getResource(var10).orElseThrow();
                  InputStream var5x = var4x.open();

                  try {
                     label89: {
                        NativeImage var6x = NativeImage.read(var5x);

                        NativeImage var14;
                        label75: {
                           try {
                              int var10000x = var6x.getWidth();
                              if (var3x == 0) {
                                 if (var10000x != 1672) {
                                    throw new IOException("Wallpaper dimensions changed");
                                 }

                                 var14 = var6x;
                                 if (var3x != 0) {
                                    break label75;
                                 }

                                 var10000x = var6x.getHeight();
                              }

                              if (var10000x != 941) {
                                 throw new IOException("Wallpaper dimensions changed");
                              }
                           } catch (Throwable var11x) {
                              if (var3x == 0 && var6x != null) {
                                 try {
                                    var6x.close();
                                 } catch (Throwable var10x) {
                                    var11x.addSuppressed(var10x);
                                 }
                              }

                              throw var11x;
                           }

                           var14 = var6x;
                        }

                        if (var3x == 0) {
                           if (var14 == null) {
                              break label89;
                           }

                           var14 = var6x;
                        }

                        var14.close();
                     }
                  } catch (Throwable var12x) {
                     if (var3x == 0 && var5x != null) {
                        try {
                           var5x.close();
                        } catch (Throwable var9x) {
                           var12x.addSuppressed(var9x);
                        }
                     }

                     throw var12x;
                  }

                  InputStream var15 = var5x;
                  if (var3x == 0) {
                     if (var5x == null) {
                        return true;
                     }

                     var15 = var5x;
                  }

                  var15.close();
                  return true;
               } catch (IOException | RuntimeException var13) {
                  gw.b("Menu", "Missing/invalid {} artwork; using nebula fallback: {}", var1.s, var13.toString());
                  return false;
               }
            });
            var10000 = var11;
            if (var9 != 0) {
               try {
                  s8 var12 = s8.cover(var10000, var5, var8 ? 1.045 : 1.0, var8 ? Z.I() : 0.0, var8 ? Z.h() : 0.0);
                  var0.blit(
                     RenderPipelines.GUI_TEXTURED,
                     var10,
                     var2,
                     var3,
                     var12.u(),
                     var12.v(),
                     var4,
                     var5,
                     var12.width(),
                     var12.height(),
                     1672,
                     941,
                     gb.n(-1, var6)
                  );
               } catch (RuntimeException var17) {
                  g.put(var1, false);
                  gw.F(a(-12172, -18503), "Wallpaper unavailable; using nebula fallback until reload", var17);
                  P(var0, hz.z, var2, var3, var4, var5, var6, var8);
               }
            } else if (var11 == 0) {
               P(var0, hz.z, var2, var3, var4, var5, var6, var8);
            } else {
               label115:
               try {
                  var10000 = var4;
                  break label115;
               } catch (RuntimeException var18) {
                  g.put(var1, false);
                  gw.F(a(-12172, -18503), "Wallpaper unavailable; using nebula fallback until reload", var18);
                  P(var0, hz.z, var2, var3, var4, var5, var6, var8);
               }
            }
         }
      }
   }

   public static void Z() {
      int var0;
      label23: {
         var0 = gw.v;
         com.larpclient.n.C();
         if (var0 == 0) {
            if (y == null) {
               break label23;
            }

            y.destroyBuffers();
         }

         y = null;
      }

      label17: {
         GpuBuffer var10000 = D;
         if (var0 == 0) {
            if (D == null) {
               break label17;
            }

            var10000 = D;
         }

         var10000.close();
         D = null;
      }

      x = 0L;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
