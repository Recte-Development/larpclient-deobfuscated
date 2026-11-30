package com.larpclient;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2fStack;

public final class gt {
   public static final float l = 5.0F;
   public static final float W = -2.0F;
   public static final float z = 14.0F;
   static final float E = 10.0F;
   public static final float X = 4.6F;
   public static final float o = 5.0F;
   public static final float m = 5.2F;
   private static final int H = 24;
   private static boolean N;
   private static boolean L;
   private static boolean c;
   private static int Z;
   private static LinkedHashMap<String, gt.n> K;
   private static final double h = 1.0E20;
   private static  String[] a;
   private static  String[] b;

   private gt() {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void h() {
      int var0 = gw.v;
      boolean var10000 = N;
      if (var0 == 0) {
         if (!N) {
            return;
         }

         var10000 = L;
      }

      if (var0 == 0) {
         if (var10000) {
            return;
         }

         var10000 = c;
      }

      if (var0 != 0) {
         try {
            L = var10000;
            gw.C("UI", "Menu label goo ready: letter distance fields with a pointer droplet; soft glow remains the fallback");
         } catch (RuntimeException var2) {
            c = true;
            gw.F("UI", "Menu label goo pipeline unavailable; labels keep the soft glow until resource reload", var2);
         }
      } else if (!var10000) {
         label30:
         try {
            bg.V(gt.u.P);
            var10000 = true;
            break label30;
         } catch (RuntimeException var3) {
            c = true;
            gw.F("UI", "Menu label goo pipeline unavailable; labels keep the soft glow until resource reload", var3);
         }
      }
   }

   public static void R() {
      c = false;
      L = false;
   }

   public static void Y() {
      int var10000 = gw.v;
      Iterator var1 = K.values().iterator();
      int var0 = var10000;

      while (true) {
         if (var1.hasNext()) {
            gt.n var2 = (gt.n)var1.next();
            var2.close();
            if (var0 != 0) {
               break;
            }

            if (var0 == 0) {
               continue;
            }
         }

         K.clear();
         break;
      }
   }

   public static boolean H(
      GuiGraphicsExtractor var0, String var1, ri.j var2, float var3, float var4, double var5, double var7, double var9, int var11, double var12, float var14
   ) {
      int var15 = gw.v;
      int var10000 = 1;
      if (var15 == 0) {
         N = true;
         label78:
         if (L) {
            var10000 = (com.larpclient.DecompiledValues.integer(var1.isBlank()));
            if (var15 == 0) {
               if (var10000 != 0) {
                  break label78;
               }

               var10000 = g5.q(gb.n(var11 | 0xFF000000, var12));
            }

            int var16 = var10000;
            var10000 = var16;
            if (var15 == 0) {
               if (var16 >>> 24 != 0) {
                  double var38;
                  var10000 = (var38 = Math.max(var5, var9) - 0.004) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
                  if (var15 != 0) {
                     return com.larpclient.DecompiledValues.bool(var10000);
                  }

                  if (var10000 > 0) {
                     gt.n var17;
                     try {
                        var17 = g(var1, var2);
                     } catch (RuntimeException var30) {
                        c = true;
                        Y();
                        gw.F(a(-12291, -11546), "Menu label goo field failed; labels keep the soft glow until resource reload", var30);
                        return false;
                     }

                     gt.n var36 = var17;
                     if (var15 == 0) {
                        if (var17 == null) {
                           return false;
                        }

                        var36 = var17;
                     }

                     float var18;
                     float var19;
                     float var20;
                     float var21;
                     label59: {
                        var18 = var36.originX;
                        var19 = var17.originY;
                        var20 = var18 + var17.width / var17.perUnit;
                        var21 = var19 + var17.height / var17.perUnit;
                        double var37 = var7;
                        if (var15 == 0) {
                           if (!(var7 > 0.0)) {
                              break label59;
                           }

                           var37 = 4.6F * var7;
                        }

                        float var22 = (float)var37 + 5.0F + 5.2F;
                        var18 = Math.min(var18, var3 - var22);
                        var19 = Math.min(var19, var4 - var22);
                        var20 = Math.max(var20, var3 + var22);
                        var21 = Math.max(var21, var4 + var22);
                     }

                     Matrix3x2fStack var31 = var0.pose();
                     float[] var23 = new float[8];
                     float[] var24 = new float[8];
                     float[][] var25 = new float[][]{{var18, var19}, {var18, var21}, {var20, var21}, {var20, var19}};
                     int var26 = 0;

                     while (true) {
                        if (var26 < 4) {
                           float var27 = var25[var26][0];
                           float var28 = var25[var26][1];
                           if (var15 != 0) {
                              break;
                           }

                           var23[var26 * 2] = var31.m00() * var27 + var31.m10() * var28 + var31.m20();
                           var23[var26 * 2 + 1] = var31.m01() * var27 + var31.m11() * var28 + var31.m21();
                           var24[var26 * 2] = (var27 - var17.originX) * var17.perUnit;
                           var24[var26 * 2 + 1] = (var28 - var17.originY) * var17.perUnit;
                           var26++;
                           if (var15 == 0) {
                              continue;
                           }
                        }

                        var26 = Math.round((float)Math.clamp(var5, 0.0, 1.0) * 255.0F) | Math.round((float)Math.clamp(var9, 0.0, 1.0) * 127.0F) << 8;
                        break;
                     }

                     ScreenRectangle var32 = com.larpclient.MinecraftPrivateAccess.scissorPeek(var0);
                     ScreenRectangle var33 = new ScreenRectangle(
                           (int)Math.floor(var18), (int)Math.floor(var19), (int)Math.ceil(var20 - var18) + 1, (int)Math.ceil(var21 - var19) + 1
                        )
                        .transformMaxBounds(var31);
                     GpuSampler var29 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
                     com.larpclient.MinecraftPrivateAccess.guiRenderState(var0)
                        .addGuiElement(
                           new gt.s(
                              TextureSetup.singleTexture(var17.view, var29),
                              var23,
                              var24,
                              var16,
                              K((var3 - var17.originX) * var17.perUnit),
                              K((var4 - var17.originY) * var17.perUnit),
                              Math.round((float)Math.clamp(var7, 0.0, 1.0) * 32767.0F),
                              var26,
                              var14,
                              var32,
                              var32 == null ? var33 : var32.intersection(var33)
                           )
                        );
                     return true;
                  }
               }

               var10000 = 1;
            }

            return com.larpclient.DecompiledValues.bool(var10000);
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   private static int K(float var0) {
      return Math.clamp(Math.round(var0 * 4.0F), -32768, 32767);
   }

   private static gt.n g(String var0, ri.j var1) {
      int var2;
      label87: {
         var2 = gw.v;
         int var10000 = Z;
         if (var2 == 0) {
            if (Z == bk.U) {
               break label87;
            }

            Y();
            var10000 = bk.U;
         }

         Z = var10000;
      }

      String var3 = var1.name() + "\n" + var0;
      gt.n var4 = K.get(var3);
      gt.n var22 = var4;
      if (var2 == 0) {
         if (var4 == null) {
            long var5 = System.nanoTime();
            ma.a var7 = ma.V(var0, var1, 5.0F, (int)Math.ceil(50.0));
            ma.a var23 = var7;
            if (var2 == 0) {
               if (var7 == null) {
                  return null;
               }

               var23 = var7;
            }

            int var8 = var23.width();
            int var9 = var7.height();
            float[] var10 = A(var7.alpha(), var8, var9);
            GpuDevice var11 = RenderSystem.getDevice();
            GpuTexture var12 = var11.createTexture(() -> "Larp menu goo field", 5, GpuFormat.RGBA8_UNORM, var8, var9, 1, 1);

            GpuTextureView var13;
            try {
               NativeImage var14 = new NativeImage(Format.RGBA, var8, var9, false);

               try {
                  int var15 = 0;

                  while (var15 < var9) {
                     int var16 = 0;

                     while (true) {
                        if (var16 < var8) {
                           if (var2 != 0) {
                              break;
                           }

                           var14.setPixel(var16, var15, w(var10[var15 * var8 + var16] / var7.perUnit()));
                           var16++;
                           if (var2 == 0) {
                              continue;
                           }
                        }

                        var15++;
                        break;
                     }

                     if (var2 != 0) {
                        break;
                     }
                  }

                  var11.createCommandEncoder().writeToTexture(var12, var14, 0, 0, 0, 0);
                  var13 = var11.createTextureView(var12);
               } catch (Throwable var18) {
                  try {
                     var14.close();
                  } catch (Throwable var17) {
                     var18.addSuppressed(var17);
                  }

                  throw var18;
               }

               var14.close();
            } catch (RuntimeException var19) {
               var12.close();
               throw var19;
            }

            gt.n var20 = new gt.n(var12, var13, var8, var9, var7.originX(), var7.originY(), var7.perUnit());
            if (var2 == 0) {
               K.put(var3, var20);
               if (K.size() > 24) {
                  Entry var21 = K.entrySet().iterator().next();
                  ((gt.n)var21.getValue()).close();
                  K.remove(var21.getKey());
               }

               gw.a("UI", "Goo field for \"{}\": {}x{} texels in {} ms", var0, var8, var9, Math.round((System.nanoTime() - var5) / 100000.0) / 10.0);
            }

            return var20;
         }

         var22 = var4;
      }

      return var22;
   }

   public static int w(float var0) {
      float var1 = Math.clamp((var0 - -2.0F) / 16.0F, 0.0F, 1.0F);
      int var2 = Math.round(var1 * 65535.0F);
      return 0xFF000000 | var2 >>> 8 << 16 | (var2 & 0xFF) << 8;
   }

   public static float j(int var0) {
      float var1 = (var0 >>> 16 & 0xFF) / 255.0F;
      float var2 = (var0 >>> 8 & 0xFF) / 255.0F;
      float var3 = var1 * 0.99610895F + var2 * 0.0038910506F;
      return -2.0F + var3 * 16.0F;
   }

   public static float[] A(int[] var0, int var1, int var2) {
      int var4 = var1 * var2;
      double[] var5 = new double[var4];
      int var3 = gw.v;
      double[] var6 = new double[var4];
      int var7 = 0;

      while (true) {
         if (var7 < var4) {
            if (var3 != 0) {
               break;
            }

            label72: {
               double var8 = var0[var7] / 255.0;
               double var10000 = var8;
               if (var3 == 0) {
                  if (var8 >= 1.0) {
                     var5[var7] = 0.0;
                     var6[var7] = 1.0E20;
                     if (var3 == 0) {
                        break label72;
                     }
                  }

                  var10000 = var8;
               }

               if (var3 == 0) {
                  if (var10000 <= 0.0) {
                     var5[var7] = 1.0E20;
                     var6[var7] = 0.0;
                     if (var3 == 0) {
                        break label72;
                     }
                  }

                  var10000 = 0.5 - var8;
               }

               double var10 = var10000;
               double var10002 = var10;
               if (var3 == 0) {
                  var10002 = var10 > 0.0 ? var10 * var10 : 0.0;
               }

               var5[var7] = var10002;
               var10002 = var10;
               if (var3 == 0) {
                  var10002 = var10 < 0.0 ? var10 * var10 : 0.0;
               }

               var6[var7] = var10002;
            }

            var7++;
            if (var3 == 0) {
               continue;
            }
         }

         W(var5, var1, var2);
         W(var6, var1, var2);
         break;
      }

      float[] var12 = new float[var4];
      int var13 = 0;

      float[] var14;
      while (true) {
         if (var13 < var4) {
            var14 = var12;
            if (var3 != 0) {
               break;
            }

            var12[var13] = (float)(Math.sqrt(var5[var13]) - Math.sqrt(var6[var13]));
            var13++;
            if (var3 == 0) {
               continue;
            }
         }

         var14 = var12;
         break;
      }

      return var14;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static void W(double[] var0, int var1, int var2) {
      int var4 = Math.max(var1, var2);
      double[] var5 = new double[var4];
      double[] var6 = new double[var4 + 1];
      int[] var7 = new int[var4];
      int var3 = gw.v;
      int var8 = 0;

      while (true) {
         if (var8 < var1) {
            if (var3 == 0) {
               O(var0, var8, var1, var2, var5, var7, var6);
               var8++;
               if (var3 == 0) {
                  continue;
               }

               var8 = 0;
            } else {
               O(var0, var8, var1, var2, var5, var7, var6);
               var8++;
               if (var3 != 0) {
                  return;
               }
            }
         } else {
            var8 = 0;
         }

         while (var8 < var2) {
            O(var0, var8 * var1, 1, var1, var5, var7, var6);
            var8++;
            if (var3 != 0) {
               return;
            }
         }

         return;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static void O(double[] var0, int var1, int var2, int var3, double[] var4, int[] var5, double[] var6) {
      double var15 = 0;
      int var16 = 0;
      int var8 = 0;
      int var7 = gw.v;

      double[] var10000;
      int var10001;
      while (true) {
         if (var8 < var3) {
            var10000 = var4;
            var10001 = var8;
            if (var7 != 0) {
               break;
            }

            var4[var8] = var0[var1 + var8 * var2];
            var8++;
            if (var7 == 0) {
               continue;
            }
         }

         var8 = 0;
         var5[0] = 0;
         var6[0] = -1.0E20;
         var10000 = var6;
         var10001 = 1;
         break;
      }

      var10000[var10001] = 1.0E20;
      int var9 = 1;

      label79:
      while (true) {
         if (var9 >= var3) {
            var8 = 0;
            var9 = 0;
            if (var9 >= var3) {
               return;
            }

            var15 = var6[var8 + 1];
            var16 = var9;
            break;
         }

         while (true) {
            int var12 = var5[var8];
            var15 = var4[var9] - var4[var12] + (double)var9 * var9;
            var16 = var12;
            if (var7 != 0) {
               break label79;
            }

            double var10 = (var15 - var16 * var12) / (2.0 * (var9 - var12));
            if (var10 <= var6[var8]) {
               if (--var8 > -1) {
                  continue;
               }
            }

            do {
               var5[++var8] = var9;
               if (var7 == 0) {
                  var6[var8] = var10;
                  var6[var8 + 1] = 1.0E20;
                  var9++;
                  if (var7 == 0) {
                     continue label79;
                  }

                  var8 = 0;
                  var9 = 0;
                  if (var9 >= var3) {
                     return;
                  }

                  var15 = var6[var8 + 1];
                  var16 = var9;
                  break label79;
               }
            } while (var8 <= -1);
         }
      }

      while (true) {
         while (!(var15 < var16)) {
            int var13 = var5[var8];
            var0[var1 + var9 * var2] = var4[var13] + (double)(var9 - var13) * (var9 - var13);
            if (var7 != 0 || ++var9 >= var3) {
               return;
            }

            var15 = var6[var8 + 1];
            var16 = var9;
         }

         var8++;
         if (var7 == 0) {
            if (var7 != 0) {
               int var14 = var5[var8];
               var0[var1 + var9 * var2] = var4[var14] + (double)(var9 - var14) * (var9 - var14);
               if (var7 != 0 || ++var9 >= var3) {
                  break;
               }

               var15 = var6[var8 + 1];
               var16 = var9;
            } else {
               var15 = var6[var8 + 1];
               var16 = var9;
            }
         } else {
            if (var9 >= var3) {
               break;
            }

            var15 = var6[var8 + 1];
            var16 = var9;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record n(GpuTexture texture, GpuTextureView view, int width, int height, float originX, float originY, float perUnit) {
      void close() {
         this.view.close();
         this.texture.close();
      }
   }

   private record s(
      TextureSetup textureSetup,
      float[] corners,
      float[] texels,
      int color,
      int dropX,
      int dropY,
      int drop,
      int amounts,
      float clock,
      ScreenRectangle scissorArea,
      ScreenRectangle bounds
   ) implements GuiElementRenderState {
      public RenderPipeline pipeline() {
         return gt.u.P;
      }

      public void buildVertices(VertexConsumer var1) {
         int var3 = 0;
         int var2 = gw.v;

         while (var3 < 4) {
            var1.addVertex(this.corners[var3 * 2], this.corners[var3 * 2 + 1], this.clock)
               .setUv(this.texels[var3 * 2], this.texels[var3 * 2 + 1])
               .setColor(this.color)
               .setUv1(this.dropX, this.dropY)
               .setUv2(this.drop, this.amounts);
            var3++;
            if (var2 != 0) {
               break;
            }
         }
      }
   }

   private static final class u {
      static VertexFormat U;
      static RenderPipeline P;

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
