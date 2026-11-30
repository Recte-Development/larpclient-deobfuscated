package com.larpclient;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

public final class bo {
   private static boolean E;
   private static boolean b;
   private static boolean X;
   private static boolean H;
   private static boolean c;
   private static boolean a;
   public static final int B = 2;
   private static  VertexFormat F;
   private static  VertexFormat M;
   private static  VertexFormat q;
   private static boolean L;
   private static boolean h;
   private static boolean N;
   public static final float z = 64.0F;
   private static boolean t;
   private static boolean x;
   private static boolean o;
   private static boolean v;
   private static boolean i;
   private static  String[] d;
   private static  String[] e;

   private bo() {
   }

   public static boolean o(RenderPipeline var0) {
      int var1 = gw.v;
      RenderPipeline var10000 = var0;
      if (var1 == 0) {
         if (var0 == ((bo.x)null).d) {
            return true;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == ((bo.x)null).z) {
            return true;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == ((bo.x)null).i) {
            return true;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == ((bo.x)null).Z) {
            return true;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == ((bo.x)null).I) {
            return true;
         }

         var10000 = var0;
      }

      return var10000 == ((bo.x)null).m;
   }

   public static RenderPipeline T(RenderPipeline var0) {
      boolean var2 = false;
      int var1 = gw.v;
      RenderPipeline var10000 = var0;
      if (var1 == 0) {
         if (!o(var0)) {
            return null;
         }

         var10000 = var0;
      }

      label68: {
         if (var1 == 0) {
            if (var10000 == ((bo.x)null).m) {
               return null;
            }

            var2 = true;
            if (var1 != 0) {
               break label68;
            }

            t = true;
            var10000 = var0;
         }

         if (var10000 == ((bo.x)null).I) {
            return v ? ((bo.x)null).n : null;
         }

         var2 = x;
      }

      if (!var2) {
         return null;
      }

      var10000 = var0;
      if (var1 == 0) {
         if (var0 == ((bo.x)null).d) {
            return ((bo.x)null).Y;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == ((bo.x)null).z) {
            return ((bo.x)null).T;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         var10000 = var10000 == ((bo.x)null).i ? ((bo.x)null).H : ((bo.x)null).s;
      }

      return var10000;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void x() {
      int var0;
      boolean var10000;
      var0 = gw.v;
      var10000 = E;
      label159:
      if (var0 == 0) {
         if (E) {
            var10000 = b;
            if (var0 != 0) {
               break label159;
            }

            if (!b) {
               var10000 = X;
               if (var0 != 0) {
                  break label159;
               }

               if (!X) {
                  try {
                     bg.V(((bo.x)null).d);
                     bg.V(((bo.x)null).z);
                     bg.V(((bo.x)null).i);
                     bg.V(((bo.x)null).Z);
                     b = true;
                     gw.C(a(14206, -9494), a(14203, -15611));
                  } catch (RuntimeException var6) {
                     X = true;
                     gw.F(a(14204, 9984), a(14186, 27300), var6);
                  }
               }
            }
         }

         var10000 = H;
      }

      label149:
      if (var0 == 0) {
         if (var10000) {
            var10000 = b;
            if (var0 != 0) {
               break label149;
            }

            if (b) {
               var10000 = c;
               if (var0 != 0) {
                  break label149;
               }

               if (!c) {
                  var10000 = a;
                  if (var0 != 0) {
                     break label149;
                  }

                  if (!a) {
                     try {
                        bg.V(((bo.x)null).I);
                        c = true;
                        gw.C(a(14204, 9984), a(14192, 5960));
                     } catch (RuntimeException var5) {
                        a = true;
                        gw.F(a(14204, 9984), a(14196, 29530), var5);
                     }
                  }
               }
            }
         }

         var10000 = L;
      }

      label136:
      if (var0 == 0) {
         if (var10000) {
            var10000 = b;
            if (var0 != 0) {
               break label136;
            }

            if (b) {
               var10000 = h;
               if (var0 != 0) {
                  break label136;
               }

               if (!h) {
                  var10000 = N;
                  if (var0 != 0) {
                     break label136;
                  }

                  if (!N) {
                     try {
                        bg.V(((bo.x)null).m);
                        h = true;
                        gw.C(a(14204, 9984), a(14187, 1188));
                     } catch (RuntimeException var4) {
                        N = true;
                        gw.F(a(14204, 9984), a(14195, 32428), var4);
                     }
                  }
               }
            }
         }

         var10000 = t;
      }

      label123:
      if (var0 == 0) {
         if (var10000) {
            var10000 = b;
            if (var0 != 0) {
               break label123;
            }

            if (b) {
               var10000 = x;
               if (var0 != 0) {
                  break label123;
               }

               if (!x) {
                  var10000 = o;
                  if (var0 != 0) {
                     break label123;
                  }

                  if (!o) {
                     try {
                        bg.V(((bo.x)null).Y);
                        bg.V(((bo.x)null).T);
                        bg.V(((bo.x)null).H);
                        bg.V(((bo.x)null).s);
                        x = true;
                        gw.C(a(14204, 9984), a(14198, -30437));
                     } catch (RuntimeException var3) {
                        o = true;
                        gw.F(a(14204, 9984), a(14202, 25975), var3);
                     }
                  }
               }
            }
         }

         var10000 = t;
      }

      if (var0 == 0) {
         if (!var10000) {
            return;
         }

         var10000 = x;
      }

      if (var0 == 0) {
         if (!var10000) {
            return;
         }

         var10000 = c;
      }

      if (var0 == 0) {
         if (!var10000) {
            return;
         }

         var10000 = v;
      }

      if (var0 == 0) {
         if (var10000) {
            return;
         }

         var10000 = i;
      }

      if (var0 != 0) {
         try {
            v = var10000;
         } catch (RuntimeException var2) {
            i = true;
            gw.F(a(14204, 9984), a(14184, 4856), var2);
         }
      } else if (!var10000) {
         label86:
         try {
            bg.V(((bo.x)null).n);
            var10000 = true;
            break label86;
         } catch (RuntimeException var7) {
            i = true;
            gw.F(a(14204, 9984), a(14184, 4856), var7);
         }
      }
   }

   public static void Q() {
      N = false;
      h = false;
      a = false;
      c = false;
      X = false;
      b = false;
      i = false;
      v = false;
      o = false;
      x = false;
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      int var10 = 0;
      int var11 = 0;
      int var7 = gw.v;
      float var10000 = var3;
      if (var7 == 0) {
         if (var3 <= 0.0F) {
            return;
         }

         var10000 = var4;
      }

      if (var7 == 0) {
         if (var10000 <= 0.0F) {
            return;
         }

         var10000 = Math.clamp(var5, 0.0F, Math.min(var3, var4) * 0.5F);
      }

      float var8;
      label72: {
         label58: {
            var8 = var10000;
            if (var7 == 0) {
               if (var8 == 0.0F) {
                  float var12;
                  var10 = (var12 = var1 - (int)var1) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
                  if (var7 != 0) {
                     break label58;
                  }

                  if ((var10 == 0)) {
                     float var13;
                     var10 = (var13 = var2 - (int)var2) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
                     if (var7 != 0) {
                        break label58;
                     }

                     if ((var10 == 0)) {
                        float var14;
                        var10 = (var14 = var3 - (int)var3) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
                        if (var7 != 0) {
                           break label58;
                        }

                        if ((var10 == 0)) {
                           float var15;
                           var10 = (var15 = var4 - (int)var4) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
                           if (var7 != 0) {
                              break label58;
                           }

                           if ((var10 == 0)) {
                              qo.M(var0, (int)var1, (int)var2, (int)var3, (int)var4, var6);
                              return;
                           }
                        }
                     }
                  }
               }

               var11 = 1;
               if (var7 != 0) {
                  break label72;
               }

               E = true;
            }

            var10 = (b ? 1 : 0);
         }

         if ((var10 == 0)) {
            hm.N(var0, Math.round(var1), Math.round(var2), Math.round(var3), Math.round(var4), Math.max(1, Math.round(var8)), var6);
            return;
         }

         var11 = g5.q(var6);
      }

      int var9 = var11;
      if (var7 == 0) {
         if (var9 >>> 24 == 0) {
            return;
         }

         com.larpclient.MinecraftPrivateAccess.guiRenderState(var0).addGuiElement(new bo.j(var0.pose(), var1, var2, var3, var4, K(var8, var3, var4), var9, com.larpclient.MinecraftPrivateAccess.scissorPeek(var0)));
      }
   }

   private static float K(float var0, float var1, float var2) {
      return Math.min(Math.max(var0, Math.max(0.5F, Math.max(var1, var2) / 1000.0F)), Math.min(var1, var2) * 0.5F);
   }

   public static void H(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      int var8 = gw.v;
      float var10000 = var3;
      if (var8 == 0) {
         if (var3 <= 0.0F) {
            return;
         }

         var10000 = var4;
      }

      float var14;
      int var11 = (var14 = var10000 - 0.0F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
      if (var8 == 0) {
         if (var11 <= 0) {
            return;
         }

         var11 = var6;
      }

      if (var11 == var7) {
         a(var0, var1, var2, var3, var4, var5, var6);
      } else {
         float var9 = Math.clamp(var5, 0.0F, Math.min(var3, var4) * 0.5F);
         var10000 = var9;
         if (var8 == 0) {
            float var10001;
            label62: {
               if (var9 == 0.0F) {
                  var10000 = var1;
                  var10001 = (int)var1;
                  if (var8 != 0) {
                     break label62;
                  }

                  if (var1 == var10001) {
                     var10000 = var2;
                     var10001 = var2;
                     if (var8 != 0) {
                        break label62;
                     }

                     if (var2 == (int)var2) {
                        var10000 = var3;
                        var10001 = var3;
                        if (var8 != 0) {
                           break label62;
                        }

                        if (var3 == (int)var3) {
                           var10000 = var4;
                           var10001 = (int)var4;
                           if (var8 != 0) {
                              break label62;
                           }

                           if (var4 == var10001) {
                              qo.q(var0, (int)var1, (int)var2, (int)var3, (int)var4, var6, var7);
                              return;
                           }
                        }
                     }
                  }
               }

               var10000 = var9;
               var10001 = var3;
            }

            var10000 = K(var10000, var10001, var4);
         }

         var9 = var10000;
         if (var8 == 0) {
            E = true;
            if (!b) {
               hm.N(var0, Math.round(var1), Math.round(var2), Math.round(var3), Math.round(var4), Math.max(1, Math.round(var9)), gb.o(var6, var7, 0.5));
               return;
            }

            var6 = g5.q(var6);
            if (var8 != 0) {
               return;
            }

            var7 = g5.q(var7);
         }

         if (var6 >>> 24 != 0 || var7 >>> 24 != 0) {
            com.larpclient.MinecraftPrivateAccess.guiRenderState(var0).addGuiElement(new bo.j(var0.pose(), var1, var2, var3, var4, var9, var6, var7, com.larpclient.MinecraftPrivateAccess.scissorPeek(var0)));
         }
      }
   }

   public static void j(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      int var8 = gw.v;
      float var10000 = var3;
      if (var8 == 0) {
         if (var3 <= 0.0F) {
            return;
         }

         var10000 = var4;
      }

      if (!(var10000 <= 0.0F)) {
         var0.pose().pushMatrix();

         try {
            var0.pose().translate(var1, var2 + var4).rotate((float) (-Math.PI / 2));
            H(var0, 0.0F, 0.0F, var4, var3, var5, var6, var7);
         } finally {
            var0.pose().popMatrix();
         }
      }
   }

   public static void J(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      int var8 = gw.v;
      float var10000 = var3;
      if (var8 == 0) {
         if (var3 <= 0.0F) {
            return;
         }

         var10000 = var4;
      }

      if (var8 == 0) {
         if (var10000 <= 0.0F) {
            return;
         }

         var10000 = Math.clamp(var5, 0.5F, Math.max(0.5F, Math.min(var3, var4) * 0.5F));
      }

      float var9 = var10000;
      E = true;
      if (var8 == 0) {
         if (!b) {
            hm.M(var0, Math.round(var1), Math.round(var2), Math.round(var3), Math.round(var4), Math.max(1, Math.round(var9)), var6);
            return;
         }

         var6 = g5.q(var6);
         if (var8 != 0) {
            return;
         }

         var7 = g5.q(var7);
      }

      if (var6 >>> 24 != 0 || var7 >>> 24 != 0) {
         com.larpclient.MinecraftPrivateAccess.guiRenderState(var0).addGuiElement(new bo.j(var0.pose(), var1, var2, var3, var4, var9, var6, var7, true, com.larpclient.MinecraftPrivateAccess.scissorPeek(var0)));
      }
   }

   public static void M(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      int var7;
      float var10000;
      label41: {
         var7 = gw.v;
         var10000 = var3;
         float var10001 = 0.0F;
         if (var7 == 0) {
            if (var3 <= 0.0F) {
               return;
            }

            var10000 = var4;
            if (var7 != 0) {
               break label41;
            }

            var10001 = 0.0F;
         }

         if (var10000 <= var10001) {
            return;
         }

         var10000 = Math.clamp(var5, 0.5F, Math.max(0.5F, Math.min(var3, var4) * 0.5F));
      }

      float var8 = var10000;
      if (var7 == 0) {
         E = true;
         if (!b) {
            hm.M(var0, Math.round(var1), Math.round(var2), Math.round(var3), Math.round(var4), Math.max(1, Math.round(var8)), var6);
            return;
         }

         var6 = g5.q(var6);
         if (var7 != 0) {
            return;
         }
      }

      if (var6 >>> 24 != 0) {
         com.larpclient.MinecraftPrivateAccess.guiRenderState(var0)
            .addGuiElement(
               new bo.j(
                  new Matrix3x2f(var0.pose()),
                  var1,
                  var2,
                  var3,
                  var4,
                  var8,
                  var6,
                  var6,
                  true,
                  true,
                  com.larpclient.MinecraftPrivateAccess.scissorPeek(var0),
                  bo.j.bounds(var0.pose(), var1, var2, var3, var4, com.larpclient.MinecraftPrivateAccess.scissorPeek(var0))
               )
            );
      }
   }

   public static void g(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      int var12 = 0;
      int var9;
      float var10000;
      label54: {
         var9 = gw.v;
         var10000 = var3;
         float var10001 = 0.0F;
         if (var9 == 0) {
            if (var3 <= 0.0F) {
               return;
            }

            var10000 = var4;
            if (var9 != 0) {
               break label54;
            }

            var10001 = 0.0F;
         }

         if (var10000 <= var10001) {
            return;
         }

         var10000 = var6;
      }

      if (var9 == 0) {
         if (var10000 <= 0.0F) {
            return;
         }

         var10000 = Math.clamp(var5, 0.5F, Math.max(0.5F, Math.min(var3, var4) * 0.5F));
      }

      float var10;
      label35: {
         label56: {
            var10 = var10000;
            E = true;
            if (var9 == 0) {
               if (!b) {
                  return;
               }

               var7 = g5.q(var7);
               var12 = g5.q(var8);
               if (var9 != 0) {
                  break label56;
               }

               var8 = var12;
            }

            if (var7 >>> 24 != 0) {
               break label35;
            }

            var12 = var8 >>> 24;
         }

         if (var12 == 0) {
            return;
         }
      }

      float var11 = var6 + 1.0F;
      com.larpclient.MinecraftPrivateAccess.guiRenderState(var0)
         .addGuiElement(
            new bo.j(
               new Matrix3x2f(var0.pose()),
               var1,
               var2,
               var3,
               var4,
               var10,
               var7,
               var8,
               false,
               false,
               var11,
               com.larpclient.MinecraftPrivateAccess.scissorPeek(var0),
               bo.j.bounds(var0.pose(), var1, var2, var3, var4, var11, com.larpclient.MinecraftPrivateAccess.scissorPeek(var0))
            )
         );
   }

   public static void y(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, double var7, int var9) {
      int var10 = gw.v;
      float var10000 = var3;
      if (var10 == 0) {
         if (var3 <= 0.0F) {
            return;
         }

         var10000 = var4;
      }

      if (var10 == 0) {
         if (var10000 <= 0.0F) {
            return;
         }

         var10000 = Math.clamp(var5, 0.5F, Math.max(0.5F, Math.min(var3, var4) * 0.5F));
      }

      float var11 = var10000;
      E = true;
      H = true;
      if (var10 == 0) {
         if (!c) {
            return;
         }

         var9 = g5.q(var9);
      }

      if (var9 >>> 24 != 0) {
         float var12 = Math.max(0.0F, var6) + 1.0F;
         com.larpclient.MinecraftPrivateAccess.guiRenderState(var0)
            .addGuiElement(
               new bo.j(
                  new Matrix3x2f(var0.pose()),
                  var1,
                  var2,
                  var3,
                  var4,
                  var11,
                  var9,
                  var9,
                  false,
                  false,
                  var12,
                  (float)(var7 - Math.floor(var7)),
                  com.larpclient.MinecraftPrivateAccess.scissorPeek(var0),
                  bo.j.bounds(var0.pose(), var1, var2, var3, var4, var12, com.larpclient.MinecraftPrivateAccess.scissorPeek(var0))
               )
            );
      }
   }

   public static void F(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      int var10;
      float var10000;
      label50: {
         var10 = gw.v;
         var10000 = var3;
         float var10001 = 0.0F;
         if (var10 == 0) {
            if (var3 <= 0.0F) {
               return;
            }

            var10000 = var4;
            if (var10 != 0) {
               break label50;
            }

            var10001 = 0.0F;
         }

         if (var10000 <= var10001) {
            return;
         }

         var10000 = var8;
      }

      if (var10 == 0) {
         if (var10000 <= 0.0F) {
            return;
         }

         var10000 = K(Math.clamp(var5, 0.0F, Math.min(var3, var4) * 0.5F), var3, var4);
      }

      float var11 = var10000;
      int var12 = (com.larpclient.DecompiledValues.bool(E = (1 != 0)) ? 1 : 0);
      if (var10 == 0) {
         L = true;
         if (!h) {
            return;
         }

         var9 = g5.q(var9);
         if (var10 != 0) {
            return;
         }

         var12 = var9 >>> 24;
      }

      if (var12 != 0) {
         com.larpclient.MinecraftPrivateAccess.guiRenderState(var0)
            .addGuiElement(
               new bo.p(
                  new Matrix3x2f(var0.pose()),
                  var1,
                  var2,
                  var3,
                  var4,
                  var11,
                  (var6 - var1 - var3 / 2.0F) / var11,
                  (var7 - var2 - var4 / 2.0F) / var11,
                  var8 / var11,
                  var9,
                  com.larpclient.MinecraftPrivateAccess.scissorPeek(var0),
                  bo.j.bounds(var0.pose(), var1, var2, var3, var4, com.larpclient.MinecraftPrivateAccess.scissorPeek(var0))
               )
            );
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record j(
      Matrix3x2fc pose,
      float x,
      float y,
      float width,
      float height,
      float radius,
      int color,
      int bottomColor,
      boolean rim,
      boolean ring,
      float padding,
      float sweep,
      ScreenRectangle scissorArea,
      ScreenRectangle bounds
   ) implements GuiElementRenderState {
      public j(
         Matrix3x2fc var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         int var7,
         int var8,
         boolean var9,
         boolean var10,
         float var11,
         ScreenRectangle var12,
         ScreenRectangle var13
      ) {
         this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, -1.0F, var12, var13);
      }

      public j(
         Matrix3x2fc var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         int var7,
         int var8,
         boolean var9,
         boolean var10,
         ScreenRectangle var11,
         ScreenRectangle var12
      ) {
         this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, 1.0F, var11, var12);
      }

      public j(Matrix3x2fc var1, float var2, float var3, float var4, float var5, float var6, int var7, ScreenRectangle var8) {
         this(var1, var2, var3, var4, var5, var6, var7, var7, var8);
      }

      public j(Matrix3x2fc var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, ScreenRectangle var9) {
         this(var1, var2, var3, var4, var5, var6, var7, var8, false, var9);
      }

      public j(Matrix3x2fc var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, boolean var9, ScreenRectangle var10) {
         this(new Matrix3x2f(var1), var2, var3, var4, var5, var6, var7, var8, var9, false, var10, bounds(var1, var2, var3, var4, var5, var10));
      }

      static ScreenRectangle bounds(Matrix3x2fc var0, float var1, float var2, float var3, float var4, ScreenRectangle var5) {
         return bounds(var0, var1, var2, var3, var4, 1.0F, var5);
      }

      static ScreenRectangle bounds(Matrix3x2fc var0, float var1, float var2, float var3, float var4, float var5, ScreenRectangle var6) {
         int var8 = (int)Math.floor(var1 - var5);
         int var10000 = gw.v;
         int var9 = (int)Math.floor(var2 - var5);
         int var10 = (int)Math.ceil(var1 + var3 + var5);
         int var7 = var10000;
         int var11 = (int)Math.ceil(var2 + var4 + var5);
         ScreenRectangle var12 = new ScreenRectangle(var8, var9, var10 - var8, var11 - var9).transformMaxBounds(var0);
         ScreenRectangle var13 = var6;
         if (var7 == 0) {
            if (var6 == null) {
               return var12;
            }

            var13 = var6;
         }

         return var13.intersection(var12);
      }

      public boolean glow() {
         int var1 = gw.v;
         float var2;
         int var10000 = (var2 = this.padding - 1.0F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         if (var1 == 0) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }

      public boolean contourLight() {
         int var1 = gw.v;
         float var2;
         int var10000 = (var2 = this.sweep - 0.0F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         if (var1 == 0) {
            var10000 = var10000 >= 0 ? 1 : 0;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }

      public RenderPipeline pipeline() {
         int var1 = gw.v;
         bo.j var10000 = this;
         if (var1 == 0) {
            if (this.contourLight()) {
               return ((bo.x)null).I;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (var10000.glow()) {
               return ((bo.x)null).Z;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (var10000.ring) {
               return ((bo.x)null).i;
            }

            var10000 = this;
         }

         return var10000.rim ? ((bo.x)null).z : ((bo.x)null).d;
      }

      public TextureSetup textureSetup() {
         return TextureSetup.noTexture();
      }

      public void buildVertices(VertexConsumer var1) {
         float var2 = this.padding;
         float var3 = (this.width * 0.5F + var2) / this.radius;
         float var4 = (this.height * 0.5F + var2) / this.radius;
         this.vertex(var1, this.x - var2, this.y - var2, -var3, -var4, this.color);
         this.vertex(var1, this.x - var2, this.y + this.height + var2, -var3, var4, this.bottomColor);
         this.vertex(var1, this.x + this.width + var2, this.y + this.height + var2, var3, var4, this.bottomColor);
         this.vertex(var1, this.x + this.width + var2, this.y - var2, var3, -var4, this.color);
      }

      private void vertex(VertexConsumer var1, float var2, float var3, float var4, float var5, int var6) {
         int var10000 = gw.v;
         VertexConsumer var8 = var1.addVertex(
               this.pose.m00() * var2 + this.pose.m10() * var3 + this.pose.m20(),
               this.pose.m01() * var2 + this.pose.m11() * var3 + this.pose.m21(),
               this.padding / this.radius
            )
            .setUv(var4, var5)
            .setColor(var6);
         int var7 = var10000;
         if (this.contourLight()) {
            int var10001 = Math.round(this.sweep * 32768.0F);
            short var10002 = 32767;
            if (var7 == 0) {
               var10001 &= 32767;
               var10002 = (short)(this.glow() ? 1 : 0);
            }

            var8.setUv2(var10001, var10002);
         }
      }
   }

   public record p(
      Matrix3x2fc pose,
      float x,
      float y,
      float width,
      float height,
      float radius,
      float circleX,
      float circleY,
      float circle,
      int color,
      ScreenRectangle scissorArea,
      ScreenRectangle bounds
   ) implements GuiElementRenderState {
      public RenderPipeline pipeline() {
         return ((bo.x)null).m;
      }

      public TextureSetup textureSetup() {
         return TextureSetup.noTexture();
      }

      public void buildVertices(VertexConsumer var1) {
         float var2 = 1.0F;
         float var3 = (this.width * 0.5F + var2) / this.radius;
         float var4 = (this.height * 0.5F + var2) / this.radius;
         this.vertex(var1, this.x - var2, this.y - var2, -var3, -var4);
         this.vertex(var1, this.x - var2, this.y + this.height + var2, -var3, var4);
         this.vertex(var1, this.x + this.width + var2, this.y + this.height + var2, var3, var4);
         this.vertex(var1, this.x + this.width + var2, this.y - var2, var3, -var4);
      }

      private void vertex(VertexConsumer var1, float var2, float var3, float var4, float var5) {
         var1.addVertex(
               this.pose.m00() * var2 + this.pose.m10() * var3 + this.pose.m20(),
               this.pose.m01() * var2 + this.pose.m11() * var3 + this.pose.m21(),
               1.0F / this.radius
            )
            .setUv(var4, var5)
            .setColor(this.color)
            .setUv1(fixed(this.circleX), fixed(this.circleY))
            .setUv2(fixed(this.circle), 0);
      }

      private static int fixed(float var0) {
         return Math.clamp(Math.round(var0 * 64.0F), -32768, 32767);
      }
   }

   private static final class x {
      static RenderPipeline d;
      static RenderPipeline z;
      static RenderPipeline i;
      static RenderPipeline Z;
      static RenderPipeline I;
      static RenderPipeline m;
      static RenderPipeline Y;
      static RenderPipeline T;
      static RenderPipeline H;
      static RenderPipeline s;
      static RenderPipeline n;
      private static  String[] a;
      private static  String[] b;

      private static RenderPipeline p(boolean var0) {
         Builder var1 = RenderPipeline.builder(new Snippet[]{RenderPipelines.GUI_SNIPPET})
            .withLocation(Identifier.fromNamespaceAndPath(a(-10301, -22781), var0 ? a(-10290, 28018) : a(-10293, 9551)))
            .withVertexShader(Identifier.fromNamespaceAndPath(a(-10303, -1683), a(-10295, -117)))
            .withFragmentShader(Identifier.fromNamespaceAndPath(a(-10303, -1683), a(-10298, 30046)))
            .withVertexBinding(0, var0 ? bo.M : DefaultVertexFormat.POSITION_COLOR_TEX_LIGHTMAP)
            .withShaderDefine(a(-10287, -11495));
         if (var0) {
            var1.withShaderDefine(a(-10292, 30659));
         }

         return var1.build();
      }

      private static RenderPipeline r(int var0, boolean var1) {
         String var2 = var0 < 0 ? a(-10304, -29085) : (var0 == 0 ? a(-10288, 21552) : (var0 == 1 ? a(-10297, -13022) : a(-10296, 13055)));
         Builder var3 = RenderPipeline.builder(new Snippet[]{RenderPipelines.GUI_SNIPPET})
            .withLocation(Identifier.fromNamespaceAndPath(a(-10303, -1683), var1 ? var2 + "_sized" : var2))
            .withVertexShader(Identifier.fromNamespaceAndPath(a(-10303, -1683), a(-10298, 30046)))
            .withFragmentShader(Identifier.fromNamespaceAndPath(a(-10303, -1683), a(-10298, 30046)))
            .withVertexBinding(0, var1 ? bo.F : DefaultVertexFormat.POSITION_TEX_COLOR);
         if (var0 < 0) {
            var3.withShaderDefine(a(-10294, -5272));
         }

         if (var0 > 0) {
            var3.withShaderDefine(a(-10289, -2140));
         }

         if (var0 > 1) {
            var3.withShaderDefine(a(-10302, 22596), var0);
         }

         if (var1) {
            var3.withShaderDefine(a(-10300, 16736));
         }

         return var3.build();
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
