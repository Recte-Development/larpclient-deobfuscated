package com.larpclient;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2fStack;
import org.joml.Vector2f;

public final class hm {
   private static  Identifier P;
   private static  Identifier C;
   private static  int[] N;
   private static  int[] z;
   private static boolean k;
   static final double I = 6.0;
   public static final double d = 0.075;
   public static final double u = 0.045;
   public static final double b = 0.055;
   private static  String[] a;
   private static  String[] c;

   private hm() {
   }

   private static void q(GuiGraphicsExtractor var0, Identifier var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = gw.v;
      int var10000 = g5.q(var7);
      if (var8 == 0) {
         var7 = var10000;
         if (var4 <= 0) {
            return;
         }

         var10000 = var5;
      }

      label154: {
         if (var8 == 0) {
            if (var10000 <= 0) {
               return;
            }

            var10000 = var7;
            if (var8 != 0) {
               break label154;
            }

            var10000 = var7 >>> 24;
         }

         if (var10000 == 0) {
            return;
         }

         var10000 = Math.min(var6, Math.min(var4, var5) / 2);
      }

      int var9 = var10000;
      int var10 = 0;

      while (var10 < 3) {
         label157: {
            var10000 = var10;
            if (var8 == 0) {
               if (var10 == 0) {
                  var10000 = var3;
                  break label157;
               }

               var10000 = var10;
            }

            if (var8 == 0) {
               if (var10000 == 1) {
                  var10000 = var3 + var9;
                  break label157;
               }

               var10000 = var3 + var5;
            }

            var10000 -= var9;
         }

         int var11 = var10000;
         var10000 = var10;
         if (var8 == 0) {
            var10000 = var10 == 1 ? var5 - 2 * var9 : var9;
         }

         label119: {
            label158: {
               int var12 = var10000;
               var10000 = var12;
               if (var8 == 0) {
                  if (var12 <= 0) {
                     break label158;
                  }

                  var10000 = 0;
               }

               int var13 = var10000;

               while (var13 < 3) {
                  if (var8 != 0) {
                     break label119;
                  }

                  label160: {
                     var10000 = var13;
                     if (var8 == 0) {
                        if (var13 == 0) {
                           var10000 = var2;
                           break label160;
                        }

                        var10000 = var13;
                     }

                     if (var8 == 0) {
                        if (var10000 == 1) {
                           var10000 = var2 + var9;
                           break label160;
                        }

                        var10000 = var2 + var4;
                     }

                     var10000 -= var9;
                  }

                  int var14 = var10000;
                  var10000 = var13;
                  if (var8 == 0) {
                     var10000 = var13 == 1 ? var4 - 2 * var9 : var9;
                  }

                  int var15 = var10000;
                  if (var15 > 0) {
                     int var24;
                     RenderPipeline var10001;
                     float var10005;
                     float var10006;
                     int var10009;
                     int var10010;
                     label161: {
                        var10001 = RenderPipelines.GUI_TEXTURED;
                        var10005 = N[var13];
                        var10006 = N[var10];
                        var10009 = z[var13];
                        var10010 = z[var10];
                        var24 = (com.larpclient.DecompiledValues.integer(var1.equals(C)));
                        if (var8 == 0) {
                           if (var24 == 0) {
                              var24 = var7;
                              break label161;
                           }

                           var24 = var7;
                        }

                        double var25;
                        label93: {
                           int var10014 = var10;
                           if (var8 == 0) {
                              if (var10 == 0) {
                                 var25 = 1.0;
                                 break label93;
                              }

                              var10014 = var10;
                           }

                           var25 = var10014 == 1 ? 0.55 : 0.28;
                        }

                        var24 = gb.b(var24, var25);
                     }

                     var0.blit(var10001, var1, var14, var11, var10005, var10006, var15, var12, var10009, var10010, 128, 128, var24);
                  }

                  var13++;
                  if (var8 != 0) {
                     break;
                  }
               }
            }

            var10++;
         }

         if (var8 != 0) {
            break;
         }
      }
   }

   public static void O(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      bo.a(var0, var1, var2, var3, var4, var5, var6);
   }

   static void N(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      q(var0, P, var1, var2, var3, var4, var5, var6);
   }

   static void M(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      q(var0, C, var1, var2, var3, var4, var5, var6);
   }

   public static void h(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, double var8) {
      O(var0, var1, var2, var3, var4, var5, gb.o(var6, var7, 0.6));
      bo.J(var0, var1, var2, var3, var4, var5, gb.b(mk.G, var8), gb.b(mk.I, var8));
   }

   public static void g(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6, double var7) {
      h(var0, var1, var2, var3, var4, var5, var6, var6, var7);
   }

   public static void e(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      c(var0, var1, var2, var3, var4);
      J(var0, var1, var2, var3, var4);
   }

   public static void c(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      int var5;
      int var6;
      int var10000;
      label73: {
         label77: {
            var5 = gw.v;
            var6 = Minecraft.getInstance().level != null ? 1 : 0;
            var10000 = var6;
            if (var5 == 0) {
               if (var6 == 0) {
                  break label77;
               }

               var10000 = (com.larpclient.DecompiledValues.integer(me.q()));
            }

            if (var5 == 0) {
               if (var10000 != 0) {
                  break label77;
               }

               var10000 = (com.larpclient.DecompiledValues.integer(me.M()));
            }

            if (var5 != 0) {
               break label73;
            }

            if (var10000 != 0) {
               var10000 = 1;
               break label73;
            }
         }

         var10000 = 0;
      }

      int var7 = var10000;
      if (var5 == 0) {
         if (var7 != 0) {
            b(var0, var1, var2, var3, var4, mk.f, 1.0);
         }

         D(var0, var1, var2, var3, var4);
      }

      int var10006;
      label56: {
         label78: {
            var10006 = var6;
            if (var5 == 0) {
               if (var6 == 0) {
                  break label78;
               }

               var10006 = var7;
            }

            if (var5 != 0) {
               break label56;
            }

            if (var10006 == 0) {
               var10006 = mk.i();
               break label56;
            }
         }

         var10006 = mk.xQ;
      }

      O(var0, var1, var2, var3, var4, mk.f, var10006);
      double var8 = mk.H();
      byte var10 = (byte)(com.larpclient.DecompiledValues.byteValue(mk.Q()));
      if (var5 == 0) {
         if (var10 == 0) {
            return;
         }

         double var11;
         var10 = (byte)((var11 = var8 - 0.01) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1));
      }

      if (var10 > 0) {
         bo.H(var0, var1, var2, var3, var4 * 0.5F, mk.f, gb.n(mk.W, 0.07 * var8), gb.n(mk.W, 0.0));
      }
   }

   public static void b(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, double var6) {
      y(var0, var1, var2, var3, var4, var5, var5, var5, var5, var6);
   }

   public static void y(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, double var9) {
      int var11 = gw.v;
      float var10000 = var3;
      float var10001 = 0.0F;
      if (var11 == 0) {
         if (var3 <= 0.0F) {
            return;
         }

         var10000 = var4;
         var10001 = 0.0F;
      }

      if (!(var10000 <= var10001)) {
         Matrix3x2fStack var12 = var0.pose();
         Vector2f var13 = var12.transformPosition(var1, var2, new Vector2f());
         float var14 = var3 * var12.m00();
         float var15 = var3 * var12.m01();
         float var16 = var4 * var12.m10();
         float var17 = var4 * var12.m11();
         float var18 = (float)Math.sqrt(Math.abs(var12.m00() * var12.m11() - var12.m01() * var12.m10()));
         me.Y(
            var13.x + Math.min(0.0F, var14) + Math.min(0.0F, var16),
            var13.y + Math.min(0.0F, var15) + Math.min(0.0F, var17),
            Math.abs(var14) + Math.abs(var16),
            Math.abs(var15) + Math.abs(var17),
            var5 * var18,
            var6 * var18,
            var7 * var18,
            var8 * var18,
            (float)(Math.clamp(var9, 0.0, 1.0) * g5.F())
         );
      }
   }

   public static hm.d x(boolean var0) {
      hm.d var1 = new hm.d(k);
      k = var0;
      return var1;
   }

   public static void c(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, double var9) {
      int var11 = gw.v;
      boolean var10000 = k;
      if (var11 == 0) {
         if (!k) {
            return;
         }

         var10000 = me.M();
      }

      if (var11 == 0) {
         if (!var10000) {
            return;
         }

         var10000 = me.q();
      }

      if (!var10000) {
         y(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }
   }

   public static void e(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5) {
      c(var0, var1, var2, var3, var4, var5, var5, var5, var5, 1.0);
   }

   public static void X(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      int var10000 = gw.v;
      double var6 = mk.H();
      int var5 = var10000;
      double var11;
      var10000 = (var11 = var6 - 0.01) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      if (var5 == 0) {
         if (var10000 <= 0) {
            return;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(me.G()));
      }

      double var8 = var10000 != 0 ? 0.5 + 0.5 * Math.sin(System.nanoTime() / 1.0E9 * 1.6) : 0.5;
      B(var0, var1, var2, var3, var4, mk.f, 14.0F, gb.n(mk.W, (0.12 + 0.05 * var8) * var6));
   }

   public static void J(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      if (mk.Q()) {
         bo.J(var0, var1, var2, var3, var4, mk.f, gb.o(mk.G, gb.n(mk.W, 0.5), 0.65 * mk.h()), mk.I);
      } else {
         bo.J(var0, var1, var2, var3, var4, mk.f, mk.G, mk.I);
      }
   }

   public static void H(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6, double var7) {
      label15: {
         int var9 = gw.v;
         byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(mk.Q()));
         if (var9 == 0) {
            if (var10000 == 0) {
               break label15;
            }

            double var10;
            var10000 = (byte)((var10 = var7 - 0.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1));
         }

         if (var10000 > 0) {
            bo.g(var0, var1, var2, var3, var4, var5, 10.0F + 6.0F * (float)var7, gb.b(mk.xY, 0.35 * var7), gb.b(mk.xY, 0.7 * var7));
         }
      }

      O(var0, var1, var2, var3, var4, var5, var6);
      bo.J(var0, var1, var2, var3, var4, var5, mk.G, mk.G);
   }

   public static void B(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      int var8 = gw.v;
      boolean var10000 = mk.Q();
      if (var8 == 0) {
         if (!var10000) {
            return;
         }

         var10000 = me.E();
      }

      if (var10000) {
         bo.g(var0, var1, var2, var3, var4, var5, var6, var7, var7);
      }
   }

   public static void g(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = gw.v;
      boolean var10000 = mk.Q();
      if (var7 == 0) {
         if (!var10000) {
            return;
         }

         var10000 = me.G();
      }

      double var8 = var10000 ? System.nanoTime() / 1.0E9 / 6.0 : 0.0;
      bo.y(var0, var1, var2, var3, var4, var5, me.E() ? 6.0F : 0.0F, var8, var6);
   }

   public static void v(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, double var5) {
      int var7 = gw.v;
      byte var10005 = (byte)(com.larpclient.DecompiledValues.byteValue(mk.Q()));
      if (var7 == 0) {
         var10005 = (byte)(var10005 != 0 ? Math.min(8, var4 / 2) : mk.v);
      }

      G(var0, var1, var2, var3, var4, var10005, var5);
   }

   public static void G(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, double var6) {
      int var8 = gw.v;
      int var10000 = (com.larpclient.DecompiledValues.integer(mk.Q()));
      if (var8 == 0) {
         if (var10000 == 0) {
            GuiGraphicsExtractor var10 = var0;
            if (var8 == 0) {
               g(var0, var1, var2, var3, var4, var5, mk.P, 0.5 + 0.6 * var6);
               if (!(var6 > 0.001)) {
                  return;
               }

               var10 = var0;
            }

            bo.J(var10, var1, var2, var3, var4, var5, gb.n(mk.a, 0.45 * var6), gb.n(mk.a, 0.25 * var6));
            return;
         }

         var10000 = mk.M(var1, mk.P);
      }

      int var9 = var10000;
      if (var8 == 0) {
         if (var6 > 0.001) {
            bo.g(var0, var1, var2, var3, var4, var5, 7.0F, gb.n(var9, 0.24 * var6), gb.n(var9, 0.24 * var6));
         }

         O(var0, var1, var2, var3, var4, var5, Q(gb.o(mk.P, mk.N, 0.5 * var6), 0.055 + 0.03 * var6));
         bo.J(var0, var1, var2, var3, var4, var5, gb.o(mk.G, gb.n(var9, 0.9), var6), gb.o(mk.I, gb.n(var9, 0.9), var6));
      }
   }

   public static void Y(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      if (mk.Q()) {
         H(var0, var1, var2, var3, var4, mk.n, Q(gb.o(mk.xf, mk.i | 0xFF000000, 0.35), 0.045), 1.0);
      } else {
         O(var0, var1, var2, var3, var4, mk.u, mk.V);
         qo.n(var0, var1, var2 + 4, Math.max(0, var4 - 8), true, mk.G);
      }
   }

   public static void B(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5) {
      if (mk.Q()) {
         bo.M(var0, var1 - 1, var2 - 1, var3 + 2, var4 + 2, var5 + 1, gb.n(mk.M(var1, mk.xf), 0.85));
      } else {
         bo.J(var0, var1 - 1, var2 - 1, var3 + 2, var4 + 2, var5 + 1, gb.b(mk.a, 0.55), gb.b(mk.a, 0.3));
      }
   }

   public static void H(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, double var5, boolean var7) {
      g(var0, var1, var2, var3, var4, mk.v, gb.o(mk.xf, mk.N, var7 ? 1.0 : var5), 0.6 + var5 * 0.4);
   }

   public static void H(GuiGraphicsExtractor var0, int var1, int var2, boolean var3) {
      X(var0, var1, var2, var3 ? 1.0 : 0.0);
   }

   public static void X(GuiGraphicsExtractor var0, int var1, int var2, double var3) {
      int var5 = gw.v;
      int var10004 = mk.T(var1);
      int var10005 = mk.l;
      if (var5 == 0) {
         var10005 = b0.controlInk(mk.l) == -15132391 ? 1 : 0;
      }

      f(var0, var1, var2, var3, var10004, (var10005 != 0));
   }

   public static void f(GuiGraphicsExtractor var0, int var1, int var2, double var3, int var5, boolean var6) {
      int var17 = 0;
      double var28 = 0;
      int var10000 = gw.v;
      double var8 = Math.clamp(var3, 0.0, 1.0);
      int var7 = var10000;
      int var10 = b0.readableAccent(var5, mk.xf | 0xFF000000);
      int var11 = b0.controlInk(var10);
      int var22 = (com.larpclient.DecompiledValues.integer(mk.Q()));
      if (var7 == 0) {
         if (var22 != 0) {
            var22 = (byte)-1;
            if (var7 == 0) {
               var22 = (byte)(b0.contrast(-1, var10) >= 2.2 ? -1 : -15132388);
            }

            label113: {
               var17 = var22;
               var22 = (com.larpclient.DecompiledValues.integer(var6));
               if (var7 == 0) {
                  if (var6 != false) {
                     var22 = -2894888;
                     break label113;
                  }

                  var22 = mk.xv | 0xFF000000;
               }

               var22 = gb.o(var22, mk.a, 0.12);
            }

            int var18 = var22;
            int var26 = (com.larpclient.DecompiledValues.integer(var6));
            if (var7 == 0) {
               var26 = var6 != false ? -1 : -3552816;
            }

            byte var19;
            var19 = (byte)var26;
            String var14 = mk.a().switches();
            byte var15 = -1;
            var26 = var14.hashCode();
            label106:
            if (var7 == 0) {
               switch (var26) {
                  case -1810807491:
                     var26 = (com.larpclient.DecompiledValues.integer(var14.equals("Square")));
                     if (var7 != 0) {
                        break label106;
                     }

                     if (var26 == 0) {
                        break;
                     }

                     var15 = 0;
                     if (var7 == 0) {
                        break;
                     }
                  case -1565776511:
                     var26 = (com.larpclient.DecompiledValues.integer(var14.equals("Minimal")));
                     if (var7 != 0) {
                        break label106;
                     }

                     if (var26 != 0) {
                        var15 = 1;
                     }
               }

               var26 = var15;
            }

            label123: {
               if (var7 == 0) {
                  switch (var26) {
                     case 0:
                        m(var0, var1, var2, var8, var10, var18, gb.o(var19, var17, var8), (boolean)var6);
                        return;
                     case 1:
                        h(var0, var1, var2, var8, var10, var18, (boolean)var6);
                        return;
                  }

                  var28 = var8;
                  if (var7 != 0) {
                     break label123;
                  }

                  double var31;
                  var26 = (var31 = var8 - 0.01) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
               }

               if (var26 > 0) {
                  B(var0, var1, var2, 24.0F, 13.0F, 6.5F, 5.0F, gb.n(var10, 0.35 * var8));
               }

               bo.a(var0, var1, var2, 24.0F, 13.0F, 6.5F, gb.o(var18, var10, var8));
               var28 = var8;
            }

            label125: {
               double var10001 = 0.01;
               if (var7 == 0) {
                  if (var28 > 0.01) {
                     bo.j(var0, var1, var2, 24.0F, 13.0F, 6.5F, gb.n(mk.x, 0.0), gb.n(mk.x, 0.55 * var8));
                  }

                  var28 = var8;
                  if (var7 != 0) {
                     break label125;
                  }

                  var10001 = 0.999;
               }

               if (var28 < var10001) {
                  bo.J(var0, var1, var2, 24.0F, 13.0F, 6.5F, gb.b(mk.G, 1.0 - var8), gb.b(mk.I, 1.0 - var8));
               }

               var28 = 3.15 * (1.0 - Math.abs(var8 * 2.0 - 1.0));
            }

            float var20 = (float)var28;
            float var21 = 9.0F + var20;
            float var16 = var1 + 2 + (float)(11.0 * var8) - var20 * (float)var8;
            GuiGraphicsExtractor var29 = var0;
            float var30 = var16;
            float var10002 = var2 + 2;
            float var10003 = var21;
            if (var7 == 0) {
               bo.g(var0, var16, var10002, var21, 9.0F, 4.5F, 3.0F, 1207959552, 1509949440);
               bo.a(var0, var16, var2 + 2, var21, 9.0F, 4.5F, gb.o(var19, var17, var8));
               if (var6 == false) {
                  return;
               }

               var29 = var0;
               var30 = var16;
               var10002 = var2 + 2;
               var10003 = var21;
            }

            bo.J(var29, var30, var10002, var10003, 9.0F, 4.5F, 469762048, 704643072);
            return;
         }

         var22 = (com.larpclient.DecompiledValues.integer(var6));
      }

      if (var7 == 0) {
         var22 = var22 != 0 ? -9143678 : -12961217;
      }

      int var12 = gb.o(var22, var10, var8);
      g(var0, var1 + 1, var2 + 1, 22, 12, 6, var12, 0.35);
      int var13 = var1 + 3 + (int)Math.round(var8 * 10.0);
      O(var0, var13, var2 + 3, 8, 8, 4, 939524096);
      O(var0, var13, var2 + 3, 8, 8, 4, gb.o(-1776408, var11, var8));
   }

   private static void m(GuiGraphicsExtractor var0, int var1, int var2, double var3, int var5, int var6, int var7, boolean var8) {
      int var9 = gw.v;
      double var10000 = var3;
      if (var9 == 0) {
         if (var3 > 0.01) {
            B(var0, var1, var2, 24.0F, 13.0F, 2.5F, 5.0F, gb.n(var5, 0.3 * var3));
         }

         bo.a(var0, var1, var2, 24.0F, 13.0F, 2.5F, gb.o(var6, var5, var3));
         var10000 = var3;
      }

      double var13;
      int var11 = (var13 = var10000 - 0.999) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
      if (var9 == 0) {
         if (var11 < 0) {
            bo.J(var0, var1, var2, 24.0F, 13.0F, 2.5F, gb.b(mk.G, 1.0 - var3), gb.b(mk.I, 1.0 - var3));
         }

         var11 = var1 + 2;
      }

      float var10 = var11 + (float)(11.0 * var3);
      bo.g(var0, var10, var2 + 2, 9.0F, 9.0F, 1.5F, 2.5F, 1073741824, 1342177280);
      GuiGraphicsExtractor var12 = var0;
      float var10001 = var10;
      float var10002 = var2 + 2;
      float var10003 = 9.0F;
      float var10004 = 9.0F;
      float var10005 = 1.5F;
      if (var9 == 0) {
         bo.a(var0, var10, var10002, 9.0F, 9.0F, 1.5F, var7);
         if (!var8) {
            return;
         }

         var12 = var0;
         var10001 = var10;
         var10002 = var2 + 2;
         var10003 = 9.0F;
         var10004 = 9.0F;
         var10005 = 1.5F;
      }

      bo.J(var12, var10001, var10002, var10003, var10004, var10005, 469762048, 704643072);
   }

   private static void h(GuiGraphicsExtractor var0, int var1, int var2, double var3, int var5, int var6, boolean var7) {
      bo.a(var0, var1 + 1, var2 + 4, 22.0F, 5.0F, 2.5F, gb.o(var6, gb.n(var5, 0.55), var3));
      float var9 = 5.5F;
      int var10000 = gw.v;
      float var10 = var1 + 1 + var9 + (float)((22.0F - 2.0F * var9) * var3);
      bo.g(var0, var10 - var9, var2 + 1, 2.0F * var9, 2.0F * var9, var9, 2.5F, 1073741824, 1342177280);
      int var8 = var10000;
      byte var13 = (byte)(com.larpclient.DecompiledValues.byteValue(var7));
      if (var8 == 0) {
         var13 = (byte)(var7 != false ? -1 : -1776408);
      }

      int var11 = gb.o(var13, var5 | 0xFF000000, var3);
      bo.a(var0, var10 - var9, var2 + 1, 2.0F * var9, 2.0F * var9, var9, var11);
      float var12 = var9 * 0.42F;
      bo.a(var0, var10 - var12, var2 + 1 + var9 - var12, 2.0F * var12, 2.0F * var12, var12, gb.o(gb.n(mk.l, 0.6), -1, var3));
   }

   public static void R(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = gw.v;
      int var10000 = var4;
      if (var6 == 0) {
         if (var4 <= var3) {
            return;
         }

         var10000 = Math.min(var3, Math.max(18, var3 * var3 / var4));
      }

      int var7 = var10000;
      int var8 = (int)((double)(var3 - var7) * var5 / (var4 - var3));
      int var10002 = var2 + var8;
      byte var10006 = (byte)(com.larpclient.DecompiledValues.byteValue(mk.Q()));
      if (var6 == 0) {
         var10006 = (byte)(var10006 != 0 ? gb.n(mk.D, 0.4) : -2139654281);
      }

      O(var0, var1, var10002, 2, var7, 1, var10006);
   }

   public static void n(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, int var6, double var7) {
      if (var7 > 0.0) {
         bo.g(var0, var1, var2, var3, var4, var5, 5.0F + 4.0F * (float)var7, gb.n(-16777216, 0.08 * var7), gb.n(-16777216, 0.2 * var7));
      }

      bo.a(var0, var1, var2, var3, var4, var5, var6);
      bo.J(var0, var1, var2, var3, var4, var5, gb.b(mk.G, 0.8), gb.b(mk.I, 0.8));
   }

   public static boolean D() {
      int var0 = gw.v;
      int var10000 = (com.larpclient.DecompiledValues.integer(mk.Q()));
      if (var0 == 0) {
         if (var10000 == 0) {
            return false;
         }

         if (var0 != 0) {
            return com.larpclient.DecompiledValues.bool(mk.xf);
         }

         var10000 = b0.controlInk(mk.xf | 0xFF000000);
      }

      return var10000 == -1;
   }

   public static int Q(int var0, double var1) {
      int var3 = gw.v;
      byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(D()));
      if (var3 == 0) {
         var10000 = (byte)(var10000 != 0 ? gb.n(mk.a, Math.clamp(var1, 0.0, 1.0)) : var0);
      }

      return var10000;
   }

   public static int U(double var0) {
      var0 = Math.clamp(var0, 0.0, 1.0);
      return Q(gb.b(mk.xf, var0), 0.075 * var0);
   }

   public static int I(int var0, double var1) {
      return gb.o(var0 | 0xFF000000, mk.a | 0xFF000000, 0.065 + 0.045 * Math.clamp(var1, 0.0, 1.0));
   }

   public static void Q(GuiGraphicsExtractor var0, int var1, int var2, double var3, int var5) {
      int var10000 = gw.v;
      var3 = Math.clamp(var3, 0.0, 1.0);
      int var6 = var10000;
      int var7 = mk.r(var1, var5);
      var10000 = mk.xf;
      if (var6 == 0) {
         var10000 = b0.controlInk(mk.xf | 0xFF000000) == -15132391 ? 1 : 0;
      }

      int var8 = var10000;
      int var9 = gb.o(I(var5, 0.0), mk.a | 0xFF000000, var8 != 0 ? 0.2 : 0.07);
      var10000 = var8;
      if (var6 == 0) {
         var10000 = var8 != 0 ? -1 : -3158058;
      }

      int var10 = var10000;
      var10000 = var7;
      if (var6 == 0) {
         var10000 = b0.controlInk(var7) == -1 ? -1 : -15198181;
      }

      int var12;
      int var11 = var10000;
      var12 = gb.o(var10, var11, var3);
      String var13 = mk.a().switches();
      byte var14 = -1;
      var10000 = var13.hashCode();
      label54:
      if (var6 == 0) {
         switch (var10000) {
            case -1810807491:
               var10000 = (com.larpclient.DecompiledValues.integer(var13.equals("Square")));
               if (var6 != 0) {
                  break label54;
               }

               if (var10000 == 0) {
                  break;
               }

               var14 = 0;
               if (var6 == 0) {
                  break;
               }
            case -1565776511:
               var10000 = (com.larpclient.DecompiledValues.integer(var13.equals("Minimal")));
               if (var6 != 0) {
                  break label54;
               }

               if (var10000 != 0) {
                  var14 = 1;
               }
         }

         var10000 = var14;
      }

      switch (var10000) {
         case 0:
            m(var0, var1, var2, var3, var7, var9, var12, (var8 != 0));
            return;
         case 1:
            h(var0, var1, var2, var3, var7, var9, (var8 != 0));
            return;
         default:
            bo.a(var0, var1, var2, 24.0F, 13.0F, 6.5F, gb.o(var9, var7, var3));
            float var16 = (float)(2.6999999999999997 * (1.0 - Math.abs(var3 * 2.0 - 1.0)));
            float var17 = var1 + 2 + (float)(11.0 * var3) - var16 * (float)var3;
            bo.g(var0, var17, var2 + 2, 9.0F + var16, 9.0F, 4.5F, 2.0F, 637534208, 939524096);
            bo.a(var0, var17, var2 + 2, 9.0F + var16, 9.0F, 4.5F, var12);
      }
   }

   public static void F(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, double var5) {
      g(var0, var1, var2, var3, var4, mk.S, gb.b(mk.xQ, var5), var5 * 0.7);
   }

   public static void H(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5) {
      U(var0, var1, var2, var3, var4, mk.u, var5);
   }

   public static void U(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      bo.J(var0, var1, var2, var3, var4, var5, var6, gb.b(var6, 0.28));
   }

   public static void D(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      z(var0, var1, var2, var3, var4, mk.f);
   }

   public static void z(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = gw.v;
      byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(mk.Q()));
      if (var6 == 0) {
         if (var10000 != 0) {
            bo.g(var0, var1, var2, var3, var4, var5, 30.0F, gb.b(mk.xY, 0.25), mk.xY);
            bo.g(var0, var1, var2, var3, var4, var5, 6.0F, gb.b(mk.xY, 0.45), gb.b(mk.xY, 0.7));
            return;
         }

         var10000 = 8;
      }

      byte var7 = var10000;

      while (var7 >= 2) {
         O(var0, var1 - var7, var2 - var7 + 5, var3 + var7 * 2, var4 + var7 * 2, mk.f + var7, 150994944);
         var7 -= 2;
         if (var6 != 0) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record d(boolean previous) implements AutoCloseable {
      @Override
      public void close() {
         hm.k = this.previous;
      }
   }
}
