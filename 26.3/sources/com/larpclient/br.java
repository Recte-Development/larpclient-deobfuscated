package com.larpclient;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.resources.Identifier;

public final class br {
   private static  VertexFormat N;
   private static  RenderPipeline M;
   static final double l = 2.0;
   static final double q = 1.6;
   private static TextureTarget u;
   private static boolean z;
   private static int F;
   private final String W;
   private final long Y;
   private final double y;
   private final List<br.l> e;
   private final List<br.j> V;
   private boolean s;
   private static  String[] a;
   private static  String[] b;

   private br(String var1, List<br.l> var2, int var3) {
      boolean var10000 = mz.Y;
      this.V = new ArrayList<>();
      this.W = var1;
      boolean var4 = var10000;
      this.e = List.copyOf(var2);
      this.Y = System.nanoTime();
      this.y = var3 * (var1.equals("CRT") ? 1.6 : 2.0) * 1000000.0;
      Random var5 = new Random(this.Y);
      int var6 = 0;

      while (var6 < var2.size()) {
         this.x(var6, (br.l)var2.get(var6), var5);
         var6++;
         if (var4) {
            break;
         }
      }
   }

   static br h(String var0, List<br.l> var1, int var2) {
      boolean var3 = mz.Y;
      boolean var10000 = var1.isEmpty();
      if (!var3) {
         if (var10000) {
            return null;
         }

         var10000 = A();
      }

      if (var10000) {
         gw.C("GUI", "{} close effect over {} window(s), {} ms", var0, var1.size(), Math.round(var2 * (var0.equals("CRT") ? 1.6 : 2.0)));
         return new br(var0, var1, var2);
      } else {
         return null;
      }
   }

   private static boolean A() {
      com.mojang.blaze3d.pipeline.TextureTarget var3 = null;
      com.mojang.blaze3d.pipeline.TextureTarget var4 = null;
      boolean var0 = mz.Y;
      int var10000 = F;
      if (!var0) {
         if (F != bk.U) {
            f();
            F = bk.U;
            z = false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(z));
      }

      if (!var0) {
         if (var10000 == 0) {
            try {
               label51: {
                  label50: {
                     label49: {
                        RenderTarget var1 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
                        if (!var0) {
                           if (u != null) {
                              var3 = u;
                              if (var0) {
                                 break label49;
                              }

                              if (u.width == var1.width) {
                                 var4 = u;
                                 if (var0) {
                                    break label51;
                                 }

                                 if (u.height == var1.height) {
                                    break label50;
                                 }
                              }
                           }

                           f();
                           bg.V(M);
                        }

                        var3 = k_.p("Larp ClickGUI exit", var1.width, var1.height, false, GpuFormat.RGBA8_UNORM);
                     }

                     u = var3;
                  }

                  var4 = u;
               }

               boolean var5 = h4.p(var4);
               if (!var0) {
                  if (!var5) {
                     bk.k(u);
                  }

                  var5 = true;
               }

               return var5;
            } catch (RuntimeException var2) {
               z = true;
               f();
               gw.F("GUI", "Close effect unavailable; ClickGUI plays its reverse motion until resource reload", var2);
               return false;
            }
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   double S() {
      return Math.clamp((System.nanoTime() - this.Y) / this.y, 0.0, 1.0);
   }

   boolean K() {
      boolean var1 = mz.Y;
      double var2;
      int var10000 = (var2 = this.S() - 1.0) == 0.0 ? 0 : (var2 < 0.0 ? -1 : 1);
      if (!var1) {
         var10000 = var10000 >= 0 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public static void f() {
      boolean var0 = mz.Y;
      TextureTarget var10000 = u;
      if (!var0) {
         if (u == null) {
            return;
         }

         var10000 = u;
      }

      var10000.destroyBuffers();
      u = null;
   }

   void U(GuiGraphicsExtractor var1) {
      br var27 = null;
      boolean var2 = mz.Y;
      if (u != null) {
         double var3 = this.S();
         Window var5 = Minecraft.getInstance().getWindow();
         float var6 = var5.getGuiScale();
         float var7 = u.width;
         float var8 = u.height;
         TextureSetup var9 = TextureSetup.singleTexture(u.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         ArrayList var10 = new ArrayList();
         float var11 = Float.MAX_VALUE;
         float var12 = Float.MAX_VALUE;
         float var13 = -Float.MAX_VALUE;
         float var14 = -Float.MAX_VALUE;
         Iterator var15 = this.V.iterator();

         boolean var26;
         label73: {
            label72:
            while (true) {
               if (var15.hasNext()) {
                  br.j var16 = (br.j)var15.next();
                  float[] var17 = var16.at(this, var3);
                  if (var2) {
                     break;
                  }

                  Object var10000 = var17;

                  br.f var21;
                  label67:
                  while (true) {
                     if (!var2) {
                        if (var10000 == null) {
                           continue label72;
                        }

                        var10000 = this.e.get(var16.window);
                     }

                     br.l var18 = (br.l)var10000;
                     float var19 = var18.x + var18.width / 2.0F;
                     float var20 = var18.y + var18.height / 2.0F;
                     var21 = new br.f(new float[16], var17[8], var18);
                     int var22 = 0;

                     while (true) {
                        if (var22 >= 4) {
                           break label67;
                        }

                        var21.data[var22 * 4] = var17[var22 * 2];
                        var10000 = var21.data;
                        if (var2) {
                           break;
                        }

                        var21.data[var22 * 4 + 1] = var17[var22 * 2 + 1];
                        var21.data[var22 * 4 + 2] = var16.xs[var22] - var19;
                        var21.data[var22 * 4 + 3] = var16.ys[var22] - var20;
                        var11 = Math.min(var11, var17[var22 * 2]);
                        var12 = Math.min(var12, var17[var22 * 2 + 1]);
                        var13 = Math.max(var13, var17[var22 * 2]);
                        var14 = Math.max(var14, var17[var22 * 2 + 1]);
                        var22++;
                        if (var2) {
                           break label67;
                        }
                     }
                  }

                  var10.add(var21);
                  if (!var2) {
                     continue;
                  }
               }

               var26 = this.s;
               if (var2) {
                  break label73;
               }

               if (!this.s) {
                  this.s = true;
                  gw.a("GUI", "{} close effect drawing {} of {} pieces at {}", this.W, var10.size(), this.V.size(), String.format(Locale.ROOT, "%.2f", var3));
               }
               break;
            }

            var26 = var10.isEmpty();
         }

         label81: {
            if (!var2) {
               if (!var26) {
                  int var23 = (int)Math.floor(var11);
                  int var24 = (int)Math.floor(var12);
                  ScreenRectangle var25 = new ScreenRectangle(var23, var24, (int)Math.ceil(var13) - var23 + 1, (int)Math.ceil(var14) - var24 + 1);
                  com.larpclient.MinecraftPrivateAccess.guiRenderState(var1).addGuiElement(new br.v(var9, List.copyOf(var10), var6, var7, var8, var25));
               }

               var27 = this;
               if (var2) {
                  break label81;
               }

               var26 = this.W.equals("CRT");
            }

            if (!var26) {
               return;
            }

            var27 = this;
         }

         var27.G(var1, var3);
      }
   }

   private void G(GuiGraphicsExtractor var1, double var2) {
      boolean var10000 = mz.Y;
      double var5 = Math.min(1.0, var2 / 0.55);
      boolean var4 = var10000;
      double var7 = 0.9 * var5 * (1.0 - P(0.85, 1.0, var2));
      if (!(var7 < 0.01)) {
         for (br.l var10 : this.e) {
            float[] var11 = e(var2);
            float var12 = var10.x + var10.width / 2.0F;
            float var13 = var10.y + var10.height / 2.0F;
            float var14 = var10.width * var11[0];
            float var15 = Math.max(1.0F, var10.height * var11[1]);
            bo.a(var1, var12 - var14 / 2.0F, var13 - var15 / 2.0F, var14, var15, Math.min(var10.radius, Math.min(var14, var15) / 2.0F), gb.n(-1, var7));
            if (var4) {
               break;
            }
         }
      }
   }

   private static float[] e(double var0) {
      float var5;
      float var8;
      label14: {
         double var3 = Math.min(1.0, var0 / 0.55);
         boolean var10000 = mz.Y;
         var5 = (float)(1.0 - sk.y.Y.p(var3) * 0.99);
         boolean var2 = var10000;
         double var7 = var0;
         if (!var2) {
            if (var0 < 0.55) {
               var8 = 1.0F;
               break label14;
            }

            var7 = Math.max(0.003, 1.0 - sk.y.Y.p((var0 - 0.55) / 0.45));
         }

         var8 = (float)var7;
      }

      float var6 = var8;
      return new float[]{var6, var5};
   }

   private static double P(double var0, double var2, double var4) {
      double var6 = Math.clamp((var4 - var0) / (var2 - var0), 0.0, 1.0);
      return var6 * var6 * (3.0 - 2.0 * var6);
   }

   private void x(int var1, br.l var2, Random var3) {
      boolean var4;
      int var10000;
      String var5 = this.W;
      var4 = mz.Y;
      byte var6 = -1;
      var10000 = var5.hashCode();
      label117:
      if (!var4) {
         switch (var10000) {
            case -576022087:
               var10000 = (com.larpclient.DecompiledValues.integer(var5.equals("Shatter")));
               if (var4) {
                  break label117;
               }

               if (var10000 == 0) {
                  break;
               }

               var6 = 0;
               if (!var4) {
                  break;
               }
            case 79973746:
               var10000 = (com.larpclient.DecompiledValues.integer(var5.equals("Slice")));
               if (var4) {
                  break label117;
               }

               if (var10000 == 0) {
                  break;
               }

               var6 = 1;
               if (!var4) {
                  break;
               }
            case -1586642796:
               var10000 = (com.larpclient.DecompiledValues.integer(var5.equals("Crumble")));
               if (var4) {
                  break label117;
               }

               if (var10000 == 0) {
                  break;
               }

               var6 = 2;
               if (!var4) {
                  break;
               }
            case -704368912:
               var10000 = (com.larpclient.DecompiledValues.integer(var5.equals("Implode")));
               if (var4) {
                  break label117;
               }

               if (var10000 != 0) {
                  var6 = 3;
               }
         }

         var10000 = var6;
      }

      if (!var4) {
         switch (var10000) {
            case 0:
               this.r(var1, var2, var3);
               if (!var4) {
                  return;
               }
            case 1:
               byte var7 = 7;
               int var8 = 0;

               while (var8 < var7) {
                  float var9 = var2.y + var2.height * var8 / var7;
                  float var10 = var2.y + var2.height * (var8 + 1) / var7;
                  if (var4) {
                     return;
                  }

                  this.V
                     .add(
                        new br.j(
                           var1,
                           new float[]{var2.x, var2.x, var2.x + var2.width, var2.x + var2.width},
                           new float[]{var9, var10, var10, var9},
                           var8 % 2 == 0 ? -1.0F : 1.0F,
                           var8 - (var7 - 1) / 2.0F,
                           0.0F,
                           0.06F * var8,
                           var3.nextFloat()
                        )
                     );
                  var8++;
                  if (var4) {
                     break;
                  }
               }

               if (!var4) {
                  return;
               }
            case 2:
            case 3:
               float var10001 = Math.min(var2.width, var2.height);
               byte var10002 = (byte)(com.larpclient.DecompiledValues.byteValue(this.W.equals("Crumble")));
               if (!var4) {
                  var10002 = (byte)(var10002 != 0 ? 9 : 6);
               }

               float var17 = Math.max(18.0F, var10001 / var10002);
               int var18 = Math.max(2, Math.round(var2.width / var17));
               int var19 = Math.max(2, Math.round(var2.height / var17));
               int var20 = 0;

               while (var20 < var19) {
                  int var11 = 0;

                  while (true) {
                     if (var11 < var18) {
                        float var12 = var2.x + var2.width * var11 / var18;
                        float var13 = var2.x + var2.width * (var11 + 1) / var18;
                        if (var4) {
                           break;
                        }

                        float var14 = var2.y + var2.height * var20 / var19;
                        float var15 = var2.y + var2.height * (var20 + 1) / var19;
                        float var16 = this.W.equals("Crumble")
                           ? 0.42F * (1.0F - (var20 + 0.5F) / var19) + 0.12F * var3.nextFloat()
                           : 0.22F * var3.nextFloat();
                        this.V
                           .add(
                              new br.j(
                                 var1,
                                 new float[]{var12, var12, var13, var13},
                                 new float[]{var14, var15, var15, var14},
                                 var3.nextFloat() - 0.5F,
                                 var3.nextFloat() - 0.5F,
                                 var3.nextFloat() * 2.0F - 1.0F,
                                 var16,
                                 var3.nextFloat()
                              )
                           );
                        var11++;
                        if (!var4) {
                           continue;
                        }
                     }

                     var20++;
                     break;
                  }

                  if (var4) {
                     break;
                  }
               }

               if (!var4) {
                  return;
               }
         }

         this.V
            .add(
               new br.j(
                  var1,
                  new float[]{var2.x, var2.x, var2.x + var2.width, var2.x + var2.width},
                  new float[]{var2.y, var2.y + var2.height, var2.y + var2.height, var2.y},
                  0.0F,
                  0.0F,
                  0.0F,
                  0.0F,
                  0.0F
               )
            );
      }
   }

   private void r(int var1, br.l var2, Random var3) {
      float[] var33 = null;
      int var5 = Math.clamp(Math.round(5.0F * var2.width / Math.max(1.0F, var2.height)), 3, 9);
      byte var6 = 5;
      float[][] var7 = new float[var6 + 1][var5 + 1];
      float[][] var8 = new float[var6 + 1][var5 + 1];
      boolean var4 = mz.Y;
      float var9 = var2.width / var5;
      float var10 = var2.height / var6;
      int var11 = 0;

      while (var11 <= var6) {
         int var12 = 0;

         while (true) {
            if (var12 <= var5) {
               if (var4) {
                  break;
               }

               int var10000;
               label133: {
                  label147: {
                     var10000 = var11;
                     if (!var4) {
                        if (var11 <= 0) {
                           break label147;
                        }

                        var10000 = var11;
                     }

                     if (!var4) {
                        if (var10000 >= var6) {
                           break label147;
                        }

                        var10000 = var12;
                     }

                     if (!var4) {
                        if (var10000 <= 0) {
                           break label147;
                        }

                        var10000 = var12;
                     }

                     if (var4) {
                        break label133;
                     }

                     if (var10000 < var5) {
                        var10000 = 1;
                        break label133;
                     }
                  }

                  var10000 = 0;
               }

               int var13 = var10000;
               float[] var32 = var7[var11];
               float var10002 = var2.x;
               float var10003 = var12;
               if (!var4) {
                  var10002 = var2.x + var10003 * var9;
                  var10003 = var13 != 0 ? (var3.nextFloat() - 0.5F) * 0.64F * var9 : 0.0F;
               }

               label111: {
                  var32[var12] = var10002 + var10003;
                  var33 = var8[var11];
                  var10002 = var2.y;
                  var10003 = var11;
                  float var10004 = var10;
                  if (!var4) {
                     var10002 = var2.y + var10003 * var10;
                     if (var13 == 0) {
                        var10003 = 0.0F;
                        break label111;
                     }

                     var10003 = (var3.nextFloat() - 0.5F) * 0.64F;
                     var10004 = var10;
                  }

                  var10003 *= var10004;
               }

               var33[var12] = var10002 + var10003;
               var12++;
               if (!var4) {
                  continue;
               }
            }

            var11++;
            break;
         }

         if (var4) {
            break;
         }
      }

      float var29 = var2.x + var2.width * (0.4F + 0.2F * var3.nextFloat());
      float var30 = var2.y + var2.height * (0.4F + 0.2F * var3.nextFloat());
      float var31 = (float)Math.hypot(var2.width, var2.height) / 2.0F;
      int var14 = 0;

      while (var14 < var6) {
         int var15 = 0;

         while (true) {
            if (var15 < var5) {
               if (var4) {
                  break;
               }

               float[][] var16;
               int[][] var35;
               label88: {
                  var16 = new float[][]{
                     {var7[var14][var15], var8[var14][var15]},
                     {var7[var14 + 1][var15], var8[var14 + 1][var15]},
                     {var7[var14 + 1][var15 + 1], var8[var14 + 1][var15 + 1]},
                     {var7[var14][var15 + 1], var8[var14][var15 + 1]}
                  };
                  byte var34 = (byte)(com.larpclient.DecompiledValues.byteValue(var3.nextBoolean()));
                  if (!var4) {
                     if (var34 != 0) {
                        var35 = new int[][]{{0, 1, 2}, {0, 2, 3}};
                        break label88;
                     }

                     var34 = 2;
                  }

                  var35 = new int[var34][];
                  var35[0] = new int[]{0, 1, 3};
                  var35[1] = new int[]{1, 2, 3};
               }

               int[][] var17 = var35;
               int[][] var18 = var17;
               int var19 = var18.length;
               int var20 = 0;

               label81: {
                  while (var20 < var19) {
                     int[] var21 = var18[var20];
                     float[] var22 = new float[]{var16[var21[0]][0], var16[var21[1]][0], var16[var21[2]][0], var16[var21[2]][0]};
                     float[] var23 = new float[]{var16[var21[0]][1], var16[var21[1]][1], var16[var21[2]][1], var16[var21[2]][1]};
                     float var24 = (var22[0] + var22[1] + var22[2]) / 3.0F;
                     float var25 = (var23[0] + var23[1] + var23[2]) / 3.0F;
                     float var26 = var24 - var29;
                     float var27 = var25 - var30;
                     float var28 = (float)Math.hypot(var26, var27);
                     if (var4) {
                        break label81;
                     }

                     if (!var4) {
                        if (var28 < 0.001F) {
                           var26 = var3.nextFloat() - 0.5F;
                           var27 = -0.5F;
                           var28 = (float)Math.hypot(var26, var27);
                        }

                        this.V
                           .add(
                              new br.j(
                                 var1,
                                 var22,
                                 var23,
                                 var26 / var28,
                                 var27 / var28,
                                 var3.nextFloat() * 2.0F - 1.0F,
                                 0.18F * Math.min(1.0F, var28 / var31),
                                 var3.nextFloat()
                              )
                           );
                        var20++;
                     }

                     if (var4) {
                        break;
                     }
                  }

                  var15++;
               }

               if (!var4) {
                  continue;
               }
            }

            var14++;
            break;
         }

         if (var4) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record f(float[] data, float alpha, br.l window) {
   }

   private record j(int window, float[] xs, float[] ys, float dirX, float dirY, float spin, float delay, float speed) {
      private static  String[] a;
      private static  String[] b;

      float[] at(br var1, double var2) {
      float[] var50 = null;
      float var52 = 0;
      float[] var53 = null;

         boolean var4;
         double var5;
         br.l var7;
         float var8;
         float var9;
         int var46;
         label143: {
            label146: {
               var5 = Math.clamp((var2 - this.delay) / Math.max(0.001, 1.0F - this.delay), 0.0, 1.0);
               boolean var10000 = mz.Y;
               var7 = var1.e.get(this.window);
               var4 = var10000;
               var8 = 0.0F;
               var9 = 0.0F;
               float var45 = this.xs[2];
               float var10001 = this.xs[3];
               if (!var4) {
                  if (var45 != var10001) {
                     break label146;
                  }

                  var45 = this.ys[2];
                  var10001 = this.ys[3];
               }

               float var57;
               var46 = (var57 = var45 - var10001) == 0.0F ? 0 : (var57 < 0.0F ? -1 : 1);
               if (var4) {
                  break label143;
               }

               if (var46 == 0) {
                  var46 = 3;
                  break label143;
               }
            }

            var46 = 4;
         }

         int var10 = var46;
         int var11 = 0;

         while (true) {
            if (var11 < var10) {
               float var47 = var8 + this.xs[var11] / var10;
               if (var4) {
                  break;
               }

               var8 = var47;
               var9 += this.ys[var11] / var10;
               var11++;
               if (!var4) {
                  continue;
               }
            }

            float var48 = 0.0F;
            break;
         }

         float var13;
         float var14;
         float var17;
         float var12 = 0.0F;
         var13 = 0.0F;
         var14 = 1.0F;
         double var15 = 1.0;
         var17 = Math.max(var7.width, var7.height);
         String var18 = var1.W;
         byte var19 = -1;
         var46 = var18.hashCode();
         label123:
         if (!var4) {
            switch (var46) {
               case -576022087:
                  var46 = (com.larpclient.DecompiledValues.integer(var18.equals("Shatter")));
                  if (var4) {
                     break label123;
                  }

                  if (var46 == 0) {
                     break;
                  }

                  var19 = 0;
                  if (!var4) {
                     break;
                  }
               case -1586642796:
                  var46 = (com.larpclient.DecompiledValues.integer(var18.equals("Crumble")));
                  if (var4) {
                     break label123;
                  }

                  if (var46 == 0) {
                     break;
                  }

                  var19 = 1;
                  if (!var4) {
                     break;
                  }
               case 79973746:
                  var46 = (com.larpclient.DecompiledValues.integer(var18.equals("Slice")));
                  if (var4) {
                     break label123;
                  }

                  if (var46 == 0) {
                     break;
                  }

                  var19 = 2;
                  if (!var4) {
                     break;
                  }
               case -704368912:
                  var46 = (com.larpclient.DecompiledValues.integer(var18.equals("Implode")));
                  if (var4) {
                     break label123;
                  }

                  if (var46 != 0) {
                     var19 = 3;
                  }
            }

            var46 = var19;
         }

         float var30;
         switch (var46) {
            case 0:
               float var20 = (float)(sk.y.G.p(var5) * (0.35 + 0.45 * this.speed) * var17 * 0.9);
               var30 = this.dirX * var20;
               var12 = this.dirY * var20 + (float)(var5 * var5 * var7.height * 0.9);
               var13 = (float)(this.spin * 2.4 * var5);
               var14 = (float)(1.0 - 0.25 * var5);
               var15 = 1.0 - br.P(0.55, 1.0, var5);
               if (!var4) {
                  break;
               }
            case 1:
               double var35 = var5 * var5;
               var30 = (float)(this.dirX * 1.2 * (this.xs[3] - this.xs[0]) * var5);
               var12 = (float)(var35 * (var7.height * 0.9 + 60.0));
               var13 = (float)(this.spin * 1.4 * var5);
               var15 = 1.0 - br.P(0.6, 1.0, var5);
               if (!var4) {
                  break;
               }
            case 2:
               var30 = (float)(this.dirX * sk.y.Y.p(var5) * var7.width * 0.75);
               var12 = (float)(this.dirY * 4.0F * var5);
               var15 = 1.0 - br.P(0.35, 1.0, var5);
               if (!var4) {
                  break;
               }
            case 3:
               double var36 = sk.y.Y.p(var5);
               float var22 = var7.x + var7.width / 2.0F;
               float var23 = var7.y + var7.height / 2.0F;
               double var24 = var36 * 1.6;
               float var26 = (float)((var8 - var22) * (1.0 - var36));
               float var27 = (float)((var9 - var23) * (1.0 - var36));
               float var28 = (float)(var26 * Math.cos(var24) - var27 * Math.sin(var24));
               float var29 = (float)(var26 * Math.sin(var24) + var27 * Math.cos(var24));
               var30 = var22 + var28 - var8;
               var12 = var23 + var29 - var9;
               var13 = (float)(var24 + this.spin * 0.6 * var36);
               var14 = (float)(1.0 - var36);
               var15 = 1.0 - br.P(0.5, 1.0, var5);
               if (!var4) {
                  break;
               }
            default:
               float[] var37 = br.e(var2);
               float var21 = var7.x + var7.width / 2.0F;
               float var40 = var7.y + var7.height / 2.0F;
               float[] var42 = new float[9];
               int var44 = 0;

               int var54;
               float var10002;
               while (true) {
                  if (var44 < 4) {
                     var50 = var42;
                     var54 = var44 * 2;
                     var10002 = var21;
                     if (var4) {
                        break;
                     }

                     var42[var54] = var21 + (this.xs[var44] - var21) * var37[0];
                     var42[var44 * 2 + 1] = var40 + (this.ys[var44] - var40) * var37[1];
                     var44++;
                     if (!var4) {
                        continue;
                     }
                  }

                  var50 = var42;
                  var54 = 8;
                  var10002 = (float)(1.0 - br.P(0.85, 1.0, var2));
                  break;
               }

               var50[var54] = var10002;
               return var42[8] <= 0.002F ? null : var42;
         }

         label152: {
            double var58;
            var46 = (var58 = var15 - 0.002) == 0.0 ? 0 : (var58 < 0.0 ? -1 : 1);
            if (!var4) {
               if (var46 <= 0) {
                  return null;
               }

               var52 = var14;
               if (var4) {
                  break label152;
               }

               float var59;
               var46 = (var59 = var14 - 0.002F) == 0.0F ? 0 : (var59 < 0.0F ? -1 : 1);
            }

            if (var46 <= 0) {
               return null;
            }

            var52 = (float)Math.cos(var13);
         }

         float var33 = var52;
         float var34 = (float)Math.sin(var13);
         float[] var38 = new float[9];
         int var39 = 0;

         int var55;
         float var56;
         while (true) {
            if (var39 < 4) {
               float var41 = (this.xs[var39] - var8) * var14;
               float var43 = (this.ys[var39] - var9) * var14;
               var38[var39 * 2] = var8 + var30 + var41 * var33 - var43 * var34;
               var53 = var38;
               var55 = var39 * 2 + 1;
               var56 = var9 + var12;
               if (var4) {
                  break;
               }

               var38[var55] = var56 + var41 * var34 + var43 * var33;
               var39++;
               if (!var4) {
                  continue;
               }
            }

            var53 = var38;
            var55 = 8;
            var56 = (float)var15;
            break;
         }

         var53[var55] = var56;
         return var38;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   record l(float x, float y, float width, float height, float radius) {
   }

   private record v(TextureSetup textureSetup, List<br.f> quads, float guiScale, float textureWidth, float textureHeight, ScreenRectangle bounds)
      implements GuiElementRenderState {
      public RenderPipeline pipeline() {
         return br.M;
      }

      public ScreenRectangle scissorArea() {
         return null;
      }

      public void buildVertices(VertexConsumer var1) {
         boolean var10000 = mz.Y;
         Iterator var3 = this.quads.iterator();
         boolean var2 = var10000;

         while (var3.hasNext()) {
            br.f var4 = (br.f)var3.next();
            br.l var5 = var4.window;
            float var6 = var5.x() + var5.width() / 2.0F;
            float var7 = var5.y() + var5.height() / 2.0F;
            int var8 = Math.clamp(Math.round(var4.alpha * 255.0F), 0, 255) << 24 | 16777215;
            int var9 = 0;

            while (true) {
               if (var9 < 4) {
                  float var10 = var4.data[var9 * 4 + 2];
                  float var11 = var4.data[var9 * 4 + 3];
                  float var12 = (var6 + var10) * this.guiScale / this.textureWidth;
                  float var13 = 1.0F - (var7 + var11) * this.guiScale / this.textureHeight;
                  if (var2) {
                     break;
                  }

                  var1.addVertex(var4.data[var9 * 4], var4.data[var9 * 4 + 1], var5.radius())
                     .setUv(var12, var13)
                     .setColor(var8)
                     .setUv1(fixed(var10), fixed(var11))
                     .setUv2(fixed(var5.width() / 2.0F), fixed(var5.height() / 2.0F));
                  var9++;
                  if (!var2) {
                     continue;
                  }
               }

               if (var2) {
                  return;
               }
               break;
            }
         }
      }

      private static int fixed(float var0) {
         return Math.clamp(Math.round(var0 * 16.0F), -32768, 32767);
      }
   }
}
