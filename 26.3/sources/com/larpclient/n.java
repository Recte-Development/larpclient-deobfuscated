package com.larpclient;

import com.larpclient.module.x4;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

public final class n {
   private static  Identifier a;
   private static  Identifier U;
   private static  p2 G;
   private static int H;
   private static boolean d;
   private static boolean v;
   private static boolean i;
   private static  Set<Identifier> o;
   private static Identifier l;
   private static  String[] b;
   private static  String[] c;

   private n() {
   }

   public static Identifier o() {
      int var0 = gw.v;
      int var10000 = H;
      if (var0 == 0) {
         if (H != bk.U) {
            H = bk.U;
            ResourceManager var1 = Minecraft.getInstance().getResourceManager();
            d = var1.getResource(a).isPresent();
            boolean var3 = var1.getResource(U).isPresent();
            if (var0 == 0) {
               v = var3;
               if (!d) {
                  gw.b("Menu", "Logo texture missing; monochrome waves remain available, retry after resource reload");
               }

               var3 = v;
            }

            if (var0 == 0) {
               if (!var3) {
                  gw.b("Menu", "High-resolution logo missing; using the 64px logo, retry after resource reload");
               }

               var3 = v;
            }

            if (var0 == 0) {
               if (var3) {
                  O(U);
               }

               l = null;
               var3 = false;
            }

            i = var3;
         }

         var10000 = (v ? 1 : 0);
      }

      Identifier var2 = var10000 != 0 ? U : a;
      Identifier var4 = var2;
      if (var0 == 0) {
         if (!var2.equals(l)) {
            l = var2;
            gw.C("Menu", "Menu logo: {}; standard backdrop and navigation retained", var2);
         }

         var4 = var2;
      }

      return var4;
   }

   private static void O(Identifier var0) {
      if (o.add(var0)) {
         long var1 = System.nanoTime();

         try {
            Minecraft.getInstance().getTextureManager().registerAndLoad(var0, new gc(var0));
            gw.C("Menu", "Mipmapped {} in {} ms", var0, (System.nanoTime() - var1) / 1000000L);
         } catch (RuntimeException var4) {
            gw.b("Menu", "Mipmapped {} unavailable; Minecraft loads it with single-level sampling", var0, var4);
         }
      }
   }

   public static void w(GuiGraphicsExtractor var0, int var1, int var2) {
      boolean var28 = false;
      double var30 = 0;
      int var3 = gw.v;
      int var10000 = var1;
      if (var3 == 0) {
         if (var1 <= 0) {
            return;
         }

         var10000 = var2;
      }

      if (var10000 > 0) {
         Minecraft var4;
         kz var5;
         label267: {
            label266: {
               var4 = Minecraft.getInstance();
               var5 = mz.c();
               kz var27 = var5;
               if (var3 == 0) {
                  if (!var5.a) {
                     break label266;
                  }

                  var27 = var5;
               }

               if (var27.D != pi.p.J) {
                  var28 = true;
                  break label267;
               }
            }

            var28 = false;
         }

         boolean var6;
         Identifier var7;
         label258: {
            var6 = var28;
            var7 = o();
            Screen var11 = var4.gui.screen();
            Screen var29 = var11;
            if (var3 == 0) {
               if (!(var11 instanceof c)) {
                  var30 = 1.0;
                  break label258;
               }

               var29 = var11;
            }

            c var10 = (c)var29;
            var30 = var10.o().L();
         }

         double var8 = var30;
         G.d(System.nanoTime(), var6, (Double)var4.options.panoramaSpeed().get());
         var0.fill(0, 0, var1, var2, gb.o(-16777216, -16185079, var8));
         byte var21 = (byte)(x4.X(var0, var1, var2, var8) ? 1 : 0);
         var0.nextStratum();
         float var22 = 1 / Math.max(1, var4.getWindow().getGuiScale());
         int var12 = 0;

         while (true) {
            label249:
            if (var12 < 2) {
               var10000 = var21;
               if (var3 != 0) {
                  break;
               }

               if (var3 == 0) {
                  if (var21 != 0) {
                     var10000 = (x4.f() ? 1 : 0);
                     if (var3 != 0) {
                        break;
                     }

                     if (var10000 == 0) {
                        break label249;
                     }
                  }

                  var10000 = var12;
               }

               if (var3 == 0) {
                  var10000 = var10000 == 1 ? 1 : 0;
               }

               int var13 = var10000;
               double var32 = 1.0 - var8;
               int var10001 = var1;
               if (var3 == 0) {
                  var32 *= p2.n(var1, var2);
                  var10001 = var13 != 0 ? 1 : -1;
               }

               float var14 = (float)(var32 * var10001);
               Matrix3x2f var15 = new Matrix3x2f(var0.pose()).translate(var14, 0.0F);
               int var16 = (int)Math.ceil(p2.n(var1, var2) + var22);
               ScreenRectangle var17 = new ScreenRectangle(var13 != 0 ? var1 - var16 : 0, 0, var16, var2).transformMaxBounds(var15);
               if (var3 == 0) {
                  if (com.larpclient.MinecraftPrivateAccess.scissorPeek(var0) != null) {
                     var17 = com.larpclient.MinecraftPrivateAccess.scissorPeek(var0).intersection(var17);
                  }

                  com.larpclient.MinecraftPrivateAccess.guiRenderState(var0).addGuiElement(new n.g(var15, var1, var2, (boolean)(var13 != 0), G.Y(), var22, com.larpclient.MinecraftPrivateAccess.scissorPeek(var0), var17));
                  var12++;
               }

               if (var3 == 0) {
                  continue;
               }
            }

            var10000 = (var7.equals(a) ? 1 : 0);
            break;
         }

         label230: {
            label279: {
               if (var3 == 0) {
                  if (var10000 != 0) {
                     var10000 = (d ? 1 : 0);
                     if (var3 != 0) {
                        break label230;
                     }

                     if (!d) {
                        break label279;
                     }
                  }

                  var10000 = (var5.m ? 1 : 0);
               }

               if (var3 != 0) {
                  break label230;
               }

               if (var10000 != 0) {
                  var0.nextStratum();
                  var12 = 0;

                  while (var12 < 18) {
                     p2.s var24 = G.p(var12, var1, var2);
                     if (var3 != 0) {
                        return;
                     }

                     label281: {
                        double var33 = var24.alpha();
                        if (var3 == 0) {
                           if (var33 < 0.001) {
                              break label281;
                           }

                           var33 = var24.size();
                        }

                        int var25 = (int)Math.round(var33);
                        var0.pose().pushMatrix();

                        try {
                           double var34 = 1.0 - var8;
                           int var35 = var1;
                           if (var3 == 0) {
                              var34 *= p2.n(var1, var2);
                              var35 = var12 % 2 == 0 ? -1 : 1;
                           }

                           double var26 = var34 * var35;
                           var0.pose().translate((float)(var24.x() + var26), (float)var24.y());
                           var0.pose().rotate((float)var24.rotation());
                           var0.blit(
                              RenderPipelines.GUI_TEXTURED,
                              var7,
                              -var25 / 2,
                              -var25 / 2,
                              0.0F,
                              0.0F,
                              var25,
                              var25,
                              64,
                              64,
                              64,
                              64,
                              gb.n(-1, var24.alpha() * var8)
                           );
                        } finally {
                           var0.pose().popMatrix();
                        }
                     }

                     var12++;
                     if (var3 != 0) {
                        break;
                     }
                  }
               }
            }

            var10000 = (i ? 1 : 0);
         }

         if (var3 == 0) {
            if (var10000 != 0) {
               return;
            }

            var10000 = 1;
         }

         i = (boolean)(var10000 != 0);
         gw.C("Menu", "Lit monochrome side waves ready; {} logo slots, shaded folds, Minecraft panorama speed controls motion", 18);
      }
   }

   public static void C() {
      H = -1;
      l = null;
      i = false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   record g(Matrix3x2fc pose, int width, int height, boolean right, double time, float feather, ScreenRectangle scissorArea, ScreenRectangle bounds)
      implements GuiElementRenderState {
      public RenderPipeline pipeline() {
         return RenderPipelines.GUI;
      }

      public TextureSetup textureSetup() {
         return TextureSetup.noTexture();
      }

      public void buildVertices(VertexConsumer var1) {
      com.larpclient.n.g var26 = null;
         int var2;
         float var3;
         float var24;
         label72: {
            int var10000 = gw.v;
            var3 = (float)p2.n(this.width, this.height);
            var2 = var10000;
            n.g var23 = this;
            if (var2 == 0) {
               if (!this.right) {
                  var24 = 0.0F;
                  break label72;
               }

               var23 = this;
            }

            var24 = var23.width;
         }

         float var4 = var24;
         int var5 = 0;

         while (var5 < 6) {
            int var6 = 0;

            while (true) {
               if (var6 < 96) {
                  double var7 = var6 / 96.0;
                  double var9 = (var6 + 1.0) / 96.0;
                  float var11 = (float)(var7 * this.height);
                  float var12 = (float)(var9 * this.height);
                  float var13 = (float)(var3 * p2.Q(var7, this.time, var5, this.right));
                  float var14 = (float)(var3 * p2.Q(var9, this.time, var5, this.right));
                  if (var2 != 0) {
                     break;
                  }

                  int var25 = (this.right ? 1 : 0);
                  if (var2 == 0) {
                     if (this.right) {
                        var13 = this.width - var13;
                        var14 = this.width - var14;
                     }

                     var25 = p2.B(var7, var5, this.right);
                  }

                  int var15 = var25;
                  int var16 = p2.B(var9, var5, this.right);
                  int var17 = 0;

                  label57: {
                     label56: {
                        while (true) {
                           if (var17 < 4) {
                              double var18 = p2.c(var17);
                              double var20 = p2.c(var17 + 1);
                              if (var2 != 0) {
                                 break;
                              }

                              this.quad(
                                 var1,
                                 (float)(var4 + (var13 - var4) * var18),
                                 var11,
                                 (float)(var4 + (var14 - var4) * var18),
                                 var12,
                                 (float)(var4 + (var14 - var4) * var20),
                                 var12,
                                 (float)(var4 + (var13 - var4) * var20),
                                 var11,
                                 p2.X(var7, var5, this.right, var18),
                                 p2.X(var9, var5, this.right, var18),
                                 p2.X(var9, var5, this.right, var20),
                                 p2.X(var7, var5, this.right, var20)
                              );
                              var17++;
                              if (var2 == 0) {
                                 continue;
                              }
                           }

                           var26 = this;
                           if (var2 != 0) {
                              break label56;
                           }

                           if (this.right) {
                              var24 = -this.feather;
                              break label57;
                           }
                           break;
                        }

                        var26 = this;
                     }

                     var24 = var26.feather;
                  }

                  float var22 = var24;
                  this.quad(var1, var13, var11, var14, var12, var14 + var22, var12, var13 + var22, var11, var15, var16, var16 & 16777215, var15 & 16777215);
                  var6++;
                  if (var2 == 0) {
                     continue;
                  }
               }

               var5++;
               break;
            }

            if (var2 != 0) {
               break;
            }
         }
      }

      private void quad(
         VertexConsumer var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         int var10,
         int var11,
         int var12,
         int var13
      ) {
         int var14 = gw.v;
         if (this.right) {
            var1.addVertexWith2DPose(this.pose, var8, var9).setColor(var13);
            var1.addVertexWith2DPose(this.pose, var6, var7).setColor(var12);
            var1.addVertexWith2DPose(this.pose, var4, var5).setColor(var11);
            var1.addVertexWith2DPose(this.pose, var2, var3).setColor(var10);
            if (var14 == 0) {
               return;
            }
         }

         var1.addVertexWith2DPose(this.pose, var2, var3).setColor(var10);
         var1.addVertexWith2DPose(this.pose, var4, var5).setColor(var11);
         var1.addVertexWith2DPose(this.pose, var6, var7).setColor(var12);
         var1.addVertexWith2DPose(this.pose, var8, var9).setColor(var13);
      }
   }
}
