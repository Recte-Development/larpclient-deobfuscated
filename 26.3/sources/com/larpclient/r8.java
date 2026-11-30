package com.larpclient;

import com.larpclient.module.xj;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerFaceExtractor;
import net.minecraft.resources.Identifier;

public final class r8 {
   public static final int Y = 17;
   public static final int W = 172;
   public static final int g = 72;
   public static final int s = 42;
   public static final int a = 6;
   public static final int Q = 30;
   private static final int m = 11;
   private static final int t = 12;
   private static final int h = 14;
   private static final int S = 16;
   private static final int b = 11;
   private static final int R = 8;
   public static final int T = -603321844;
   public static final int c = 22;
   private static  String V;
   private static final double o = 22.0;
   private static final double e = 4.0;
   private static final double n = 6.0;
   public static final double J = 0.09;
   public static final double X = 0.12;
   public static final int r = 30;
   public static final int i = 12;
   public static final int q = 160;
   public static final int x = 38;
   public static final int d = 63;
   public static final double L = 6.0;
   private static double p;
   private static long E;
   private static  String[] f;
   private static  String[] j;

   private r8() {
   }

   public static int u(int var0) {
      return var0 + 12;
   }

   public static int u() {
      return -267645934;
   }

   public static int v() {
      return mk.W;
   }

   public static void r(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, boolean var5) {
      boolean var6;
      int var8;
      GuiGraphicsExtractor var9;
      int var10;
      label22: {
         int var7 = u(var2);
         boolean var10000 = mz.Y;
         var8 = var3 - var7;
         hm.e(var0, var8, var4, var7, 17.0F, 0.0F);
         var6 = var10000;
         var9 = var0;
         var10 = var8;
         int var10002 = var4;
         if (!var6) {
            qo.M(var0, var8, var4, var7, 17, u());
            g(var0, var8, var4, var7, 17, (boolean)var5);
            p(var0, var8, var4, var7, 17, 0);
            var9 = var0;
            if ((var5 ? 1 : 0) == 0) {
               var10 = var8;
               break label22;
            }

            var10 = var3;
            var10002 = 2;
         }

         var10 -= var10002;
      }

      qo.q(var9, var10, var4, 2, 17, mk.W, gb.o(mk.W, -1, 0.45));
      byte var10003 = (byte)(var5 ? 1 : 0);
      if (!var6) {
         var10003 = (byte)((var5 ? 1 : 0) != 0 ? 5 : 7);
      }

      p3.a(var0, var1, var8 + var10003, ai.I(var4, 17.0, 13.0), mk.W);
   }

   private static List<r8.n> Z(String var0, String var1, String var2, String var3) {

      java.lang.Boolean var10 = null;
      boolean var4;
      xj var5;
      ArrayList var6;
      Object var8;
      label85: {
         label84: {
            label83: {
               boolean var10000 = mz.Y;
               var5 = xj.G();
               var4 = var10000;
               var6 = new ArrayList();
               Object var7 = var5;
               if (!var4) {
                  if (var5 == null) {
                     break label83;
                  }

                  var8 = var5;
                  if (var4) {
                     break label85;
                  }

                  var7 = var5.a.getValue();
               }

               if (!(Boolean)var7) {
                  break label84;
               }
            }

            var6.add(new r8.n(var0, r8.u.B));
         }

         var8 = var5;
      }

      label72: {
         label71: {
            label70: {
               if (!var4) {
                  if (var8 == null) {
                     break label70;
                  }

                  var8 = var5;
                  if (var4) {
                     break label72;
                  }

                  var8 = var5.b.getValue();
               }

               if (!(Boolean)var8) {
                  break label71;
               }
            }

            var6.add(new r8.n(var1, r8.u.c));
         }

         var8 = var5;
      }

      label59: {
         label58: {
            label90: {
               if (!var4) {
                  if (var8 == null) {
                     break label90;
                  }

                  var8 = var5.X.getValue();
               }

               var10 = (Boolean)var8;
               if (var4) {
                  break label59;
               }

               if (!var10) {
                  break label58;
               }
            }

            var6.add(new r8.n(var2, r8.u.V));
         }

         var10 = var3.isEmpty();
      }

      if (!var10) {
         label91: {
            var8 = var5;
            if (!var4) {
               if (var5 == null) {
                  break label91;
               }

               var8 = var5.m.getValue();
            }

            if (var4 || !(Boolean)var8) {
               return var6;
            }
         }

         var6.add(new r8.n(var3, r8.u.R));
      }

      return var6;
   }

   public static int a(int... var0) {
      boolean var1 = mz.Y;
      int var10000 = var0.length;
      if (!var1) {
         if (var10000 == 0) {
            return 42;
         }

         var10000 = 72 + Arrays.stream(var0).sum() + (var0.length - 1) * 14;
      }

      return var10000;
   }

   public static int C(String var0, String var1, String var2, String var3) {
      return a(Z(var0, var1, var2, var3).stream().mapToInt(r8.n::width).toArray());
   }

   public static int t(double var0) {
      return 42 + (int)Math.round(22.0 * Math.clamp(var0, 0.0, 1.0));
   }

   public static int w(String var0) {
      return 24 + p3.b("XYZ " + var0, 13.0);
   }

   public static int H(int var0, String var1, double var2) {
      int var4 = 48 + w(var1);
      return var0 + (int)Math.round(Math.max(0, var4 - var0) * Math.clamp(var2, 0.0, 1.0));
   }

   public static ry.h R(int var0, int var1, int var2, boolean var3, String var4) {
      return b(var0, var1, var2, var3, w(var4));
   }

   public static ry.h b(int var0, int var1, int var2, boolean var3, int var4) {
      int var9;
      label19: {
         boolean var5 = mz.Y;
         var9 = (var3 ? 1 : 0);
         if (!var5) {
            if ((var3 ? 1 : 0) != 0) {
               var9 = var0;
               break label19;
            }

            var9 = var0 + 42;
         }

         var9 += 6;
      }

      int var6 = var9;
      int var7 = var2 - 42 - 6;
      int var8 = Math.min(var7, var4);
      return new ry.h((var3 ? 1 : 0) != 0 ? var6 + var7 - var8 : var6, var1 + 6 + 30, var8, 22);
   }

   public static boolean[] g(int var0, int var1, boolean var2) {
      boolean[] var9 = null;
      boolean var3 = mz.Y;
      int var10000 = var0;
      if (!var3) {
         var10000 = var0 > var1 ? 1 : 0;
      }

      int var4 = var10000;
      var10000 = var1;
      if (!var3) {
         var10000 = var1 > var0 ? 1 : 0;
      }

      int var5 = var10000;
      var10000 = var0;
      if (!var3) {
         var10000 = var0 <= 0 ? 1 : 0;
      }

      int var6;
      boolean[] var10001;
      byte var10002;
      int var10003;
      label113: {
         var6 = var10000;
         var9 = new boolean[8];
         var10001 = var9;
         var10002 = 0;
         var10003 = 0;
         if (!var3) {
            var9[0] = false;
            var9[1] = false;
            var10001 = var9;
            var10002 = 2;
            if ((var2 ? 1 : 0) == 0) {
               var10003 = 1;
               break label113;
            }

            var10003 = var4;
         }

         if (!var3) {
            var10003 = var10003 == 0 ? 1 : 0;
         }
      }

      label107: {
         var10001[var10002] = (boolean)(var10003 != 0);
         var10003 = (var2 ? 1 : 0);
         if (!var3) {
            if ((var2 ? 1 : 0) != 0) {
               var10003 = 1;
               break label107;
            }

            var10003 = var4;
         }

         if (!var3) {
            var10003 = var10003 == 0 ? 1 : 0;
         }
      }

      label101: {
         label100: {
            label120: {
               var9[3] = (boolean)(var10003 != 0);
               var10003 = var6;
               if (!var3) {
                  if (var6 != 0) {
                     break label120;
                  }

                  var10003 = (var2 ? 1 : 0);
               }

               if (var3) {
                  break label101;
               }

               if (var10003 == 0) {
                  break label100;
               }

               var10003 = var5;
               if (var3) {
                  break label101;
               }

               if (var5 == 0) {
                  break label100;
               }
            }

            var10003 = 0;
            break label101;
         }

         var10003 = 1;
      }

      label84: {
         label83: {
            label121: {
               var9[4] = (boolean)(var10003 != 0);
               var10003 = var6;
               if (!var3) {
                  if (var6 != 0) {
                     break label121;
                  }

                  var10003 = (var2 ? 1 : 0);
               }

               if (!var3) {
                  if (var10003 != 0) {
                     break label83;
                  }

                  var10003 = var5;
               }

               if (var3) {
                  break label84;
               }

               if (var10003 == 0) {
                  break label83;
               }
            }

            var10003 = 0;
            break label84;
         }

         var10003 = 1;
      }

      var9[5] = (boolean)(var10003 != 0);
      var9[6] = false;
      var9[7] = false;
      return var9;
   }

   private static void i(
      GuiGraphicsExtractor var0,
      int var1,
      float var2,
      int var3,
      float var4,
      int var5,
      int var6,
      int var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11
   ) {
      boolean var12 = mz.Y;
      int var10000 = var3;
      if (!var12) {
         if (var3 <= 0) {
            return;
         }

         float var22;
         var10000 = (var22 = var4 - 0.0F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
      }

      if (var10000 > 0) {
         float var18;
         float var10001;
         float var10003;
         label52: {
            var10001 = var1;
            var10003 = var3;
            int var10005 = (var8 ? 1 : 0);
            if (!var12) {
               if ((var8 ? 1 : 0) != 0) {
                  var18 = 0.0F;
                  break label52;
               }

               var10005 = var7;
            }

            var18 = var10005;
         }

         float var19;
         label46: {
            int var10006 = (var9 ? 1 : 0);
            if (!var12) {
               if ((var9 ? 1 : 0) != 0) {
                  var19 = 0.0F;
                  break label46;
               }

               var10006 = var7;
            }

            var19 = var10006;
         }

         float var20;
         label40: {
            int var10007 = (var11 ? 1 : 0);
            if (!var12) {
               if ((var11 ? 1 : 0) != 0) {
                  var20 = 0.0F;
                  break label40;
               }

               var10007 = var7;
            }

            var20 = var10007;
         }

         float var21;
         label34: {
            int var10008 = (var10 ? 1 : 0);
            if (!var12) {
               if ((var10 ? 1 : 0) != 0) {
                  var21 = 0.0F;
                  break label34;
               }

               var10008 = var7;
            }

            var21 = var10008;
         }

         hm.c(var0, var10001, var2, var10003, var4, var18, var19, var20, var21, 1.0);
         float var13 = var0.pose().m00();
         float var14 = var0.pose().m20();
         int var15 = (int)Math.floor(var14 + var13 * var1);
         int var16 = (int)Math.ceil(var14 + var13 * (var1 + var3));
         int var17 = Math.round(var14 + var13 * (var1 + var3 / 2.0F));
         E(var0, var15, var17, var5, var6, var1, var2, var3, var4, var7, (boolean)var8, (boolean)var10);
         E(var0, var17, var16, var5, var6, var1, var2, var3, var4, var7, (boolean)var9, (boolean)var11);
      }
   }

   public static float H(float var0, float var1, float var2) {
      boolean var3 = mz.Y;
      float var10000 = var1;
      if (!var3) {
         if (var1 <= 0.0F) {
            return var0;
         }

         var10000 = Math.round(var2 + var1 * var0) - var2;
      }

      return var10000 / var1;
   }

   private static void E(
      GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, float var6, int var7, float var8, int var9, boolean var10, boolean var11
   ) {
      boolean var12 = mz.Y;
      int var10000 = var2;
      if (!var12) {
         if (var2 <= var1) {
            return;
         }

         var10000 = var4;
      }

      if (!var12) {
         if (var10000 <= var3) {
            return;
         }

         var10000 = (var10 ? 1 : 0);
      }

      if (!var12) {
         var10000 = var10000 != 0 ? var9 : 0;
      }

      int var13 = var10000;
      int var24 = (var11 ? 1 : 0);
      if (!var12) {
         var24 = (var11 ? 1 : 0) != 0 ? var9 : 0;
      }

      byte var14 = (byte)var24;
      var0.pose().pushMatrix();

      try {
         var0.pose().identity();
         var0.enableScissor(var1, var3, var2, var4);
      } finally {
         var0.pose().popMatrix();
      }

      try {
         label133: {
            label152: {
               qo.g(var0, var5, var6 - var13, var7, var8 + var13 + var14, var9, u());
               xj var15 = xj.G();
               xj var25 = var15;
               if (!var12) {
                  if (var15 == null) {
                     break label152;
                  }

                  var25 = var15;
               }

               var24 = (var25.x() ? 1 : 0);
               if (var12) {
                  break label133;
               }

               if (var24 == 0) {
                  return;
               }
            }

            var24 = gb.o(mk.W, mk.x, 0.5);
         }

         int var16 = var24;
         bo.j(var0, var5, var6 - var13, var7, var8 + var13 + var14, var9, gb.n(mk.W, 0.09 * mk.h()), gb.n(var16, 0.0));
      } finally {
         var0.disableScissor();
      }
   }

   public static void N(GuiGraphicsExtractor var0, int var1, int var2, int var3, String var4, String var5, String var6, String var7) {
      y(var0, var1, var2, var3, var4, var5, var6, var7, "", 0.0);
   }

   public static void y(GuiGraphicsExtractor var0, int var1, int var2, int var3, String var4, String var5, String var6, String var7, String var8, double var9) {
      boolean var11;
      byte var51;
      label293: {
         label296: {
            boolean var10000 = mz.Y;
            xj var12 = xj.G();
            var11 = var10000;
            xj var50 = var12;
            if (!var11) {
               if (var12 == null) {
                  break label296;
               }

               var50 = var12;
            }

            var51 = (byte)(var50.S.b(a(-17104, 31598)) ? 1 : 0);
            if (var11) {
               break label293;
            }

            if (var51 != 0) {
               var51 = 1;
               break label293;
            }
         }

         var51 = 0;
      }

      byte var13 = (byte)var51;
      var9 = Math.clamp(var9, 0.0, 1.0);
      double var14 = System.nanoTime() / 1.0E9;
      int var16 = t(var9);
      var51 = var13;
      if (!var11) {
         var51 = (byte)(var13 != 0 ? var1 + var3 - 42 : var1);
      }

      label281: {
         byte var17 = var51;
         hm.e(var0, var17, var2, 42.0F, var16, 11.0F);
         qo.g(var0, var17, var2, 42.0F, var16, 11.0F, u());
         W(var0, var17, var2, 42.0F, var16, 11.0F);
         p(var0, var17, var2, 42, var16, 11);
         int var18 = var2 + (var16 - 32) / 2;
         GuiGraphicsExtractor var53 = var0;
         if (!var11) {
            if (ai.c(var0, a(-17099, -25071), var17 + 5, var18, 32.0, -1)) {
               break label281;
            }

            var53 = var0;
         }

         qo.I(var53, Identifier.fromNamespaceAndPath(a(-17102, 29472), a(-17090, 13841)), var17 + 5, var18, 32, 32, 64, 64);
      }

      List var19;
      label275: {
         label297: {
            var19 = Z(var4, var5, var6, var7);
            double var64;
            var51 = (var64 = var9 - 0.01) == 0.0 ? 0 : (var64 < 0.0 ? -1 : 1);
            if (!var11) {
               if (var51 <= 0) {
                  break label297;
               }

               var51 = (byte)(var8.isEmpty() ? 1 : 0);
            }

            if (var11) {
               break label275;
            }

            if (var51 == 0) {
               var51 = 1;
               break label275;
            }
         }

         var51 = 0;
      }

      int var20;
      var20 = var51;
      var51 = (byte)(var19.isEmpty() ? 1 : 0);
      label264:
      if (!var11) {
         if (var51 != 0) {
            var51 = var20;
            if (var11) {
               break label264;
            }

            if (var20 == 0) {
               return;
            }
         }

         var51 = var13;
      }

      label257: {
         if (!var11) {
            if (var51 != 0) {
               var51 = var1;
               break label257;
            }

            var51 = var1 + 42;
         }

         var51 += 6;
      }

      int var23;
      int var26;
      label298: {
         int var21 = var51;
         int var22 = var3 - 42 - 6;
         var23 = var2 + 6;
         int var24 = var16 - 12;
         int var25 = var21 + var22;
         var26 = var21;
         var51 = var20;
         if (!var11) {
            if (var20 == 0) {
               hm.e(var0, var21, var23, var22, var24, 8.0F);
               qo.g(var0, var21, var23, var22, var24, 8.0F, u());
               W(var0, var21, var23, var22, var24, 8.0F);
               p(var0, var21, var23, var22, var24, 8);
               if (!var11) {
                  break label298;
               }
            }

            var51 = (byte)(var19.isEmpty() ? 1 : 0);
         }

         label244: {
            if (!var11) {
               if (var51 != 0) {
                  var51 = 0;
                  break label244;
               }

               var51 = var22;
            }

            var51 = Math.min(var51, C(var4, var5, var6, var7) - 42 - 6);
         }

         int var27 = var51;
         int var28 = Math.min(var22, w(var8));
         int var29 = var23 + 30;
         int var30 = var24 - 30;
         byte var59 = var13;
         if (!var11) {
            var59 = (byte)(var13 != 0 ? var25 - var27 : var21);
         }

         var26 = var59;
         var59 = var13;
         if (!var11) {
            var59 = (byte)(var13 != 0 ? var25 - var28 : var21);
         }

         byte var31 = var59;
         boolean[] var32 = g(var27, var28, (boolean)(var13 != 0));
         float var33 = var0.pose().m11();
         float var34 = var0.pose().m21();
         float var35 = H(var29, var33, var34);
         int var36 = Math.round(var34 + var33 * var35);
         int var37 = var23 + var24;
         GuiGraphicsExtractor var61 = var0;
         int var10001 = var26;
         if (!var11) {
            i(var0, var26, var23, var27, var35 - var23, (int)Math.floor(var34 + var33 * var23), var36, 8, var32[0], var32[1], var32[2], var32[3]);
            i(var0, var31, var35, var28, var37 - var35, var36, (int)Math.ceil(var34 + var33 * var37), 8, var32[4], var32[5], var32[6], var32[7]);
            if (var27 > 0) {
               p(var0, var26, var23, var27, 30, 8);
            }

            var61 = var0;
            var10001 = var31;
         }

         p(var61, var10001, var29, var28, var30, 8);
         int var38 = Math.min(var27, var28);
         if (!var11) {
            if (var38 > 24) {
               byte var63 = var13;
               if (!var11) {
                  var63 = (byte)(var13 != 0 ? var25 - var38 : var21);
               }

               bo.a(var0, var63 + 12, var35, var38 - 24, 1.0F, 0.5F, gb.b(675036230, var9));
            }

            var0.enableScissor(var31, var29, var31 + var28, var29 + var30);
         }

         try {
            double var39 = ai.I(var29, 22.0, 13.0);
            p3.w(var0, a(-17101, 18956), var31 + 12, var39, 13.0, gb.b(mk.W, var9));
            p3.w(var0, " " + var8, var31 + 12 + p3.b(a(-17103, 7317), 13.0), var39, 13.0, gb.b(-1, var9));
         } finally {
            var0.disableScissor();
         }
      }

      int var45 = var26 + 12;
      double var46 = ai.F(var23, 30.0, 13.0);

      for (r8.n var48 : var19) {
         int var49 = var45;
         r8.n var62 = var48;
         if (!var11) {
            switch (var48.kind()) {
               case B:
                  if (Minecraft.getInstance().player != null) {
                     PlayerFaceExtractor.extractRenderState(var0, Minecraft.getInstance().player.getSkin(), var45, var23 + 7, 16);
                  }

                  var45 += 22;
                  if (!var11) {
                     break;
                  }
               case V:
                  x(var0, var45, var23 + 8, var14);
                  var45 += 17;
            }

            var62 = var48;
         }

         label226: {
            if (var62.kind() == r8.u.R) {
               E(var0, var48.label(), var45, var46, var14);
               if (!var11) {
                  break label226;
               }
            }

            p3.w(var0, var48.label(), var45, var46, 13.0, -1);
         }

         var45 = var49 + var48.width() + 14;
         if (var11) {
            break;
         }
      }
   }

   private static void x(GuiGraphicsExtractor var0, int var1, int var2, double var3) {
      double[] var6 = new double[]{5.2, 7.1, 4.3};
      double[] var7 = new double[]{0.0, 1.7, 3.1};
      int var8 = 0;
      boolean var5 = mz.Y;

      while (var8 < 3) {
         int var9 = 4 + (int)Math.round(10.0 * (0.5 + 0.5 * Math.sin(var3 * var6[var8] + var7[var8])));
         bo.a(var0, var1 + var8 * 4, var2 + 14 - var9, 3.0F, var9, 1.0F, mk.W);
         var8++;
         if (var5) {
            break;
         }
      }
   }

   private static void E(GuiGraphicsExtractor var0, String var1, int var2, double var3, double var5) {
      boolean var7 = mz.Y;
      int var8 = var1.indexOf(58);
      if (!var7) {
         if (var8 >= 0) {
            String var9 = var1.substring(0, var8 + 1);
            double var10 = 0.55 + 0.45 * Math.cos(var5 * Math.PI * 2.0);
            p3.w(var0, var1.substring(0, var8), var2, var3, 13.0, -1);
            p3.w(var0, ":", var2 + p3.b(var1.substring(0, var8), 13.0), var3, 13.0, gb.b(-1, var10));
            p3.w(var0, var1.substring(var8 + 1), var2 + p3.b(var9, 13.0), var3, 13.0, -1);
            return;
         }

         p3.w(var0, var1, var2, var3, 13.0, -1);
      }
   }

   public static void p(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5) {
      o(var0, var1, var2, var3, var4, var5, 1.0);
   }

   public static void o(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, double var6) {
      int var28 = 0;
      boolean var8;
      double var29;
      label129: {
         label130: {
            label131: {
               boolean var10000 = mz.Y;
               xj var9 = xj.G();
               var8 = var10000;
               xj var27 = var9;
               if (!var8) {
                  if (var9 == null) {
                     break label131;
                  }

                  var27 = var9;
               }

               var28 = (var27.p() ? 1 : 0);
               if (var8) {
                  break label130;
               }

               if (var28 == 0) {
                  return;
               }
            }

            var29 = var6;
            if (var8) {
               break label129;
            }

            double var33;
            var28 = (byte)((var33 = var6 - 0.01) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1));
         }

         if (var28 <= 0) {
            return;
         }

         var29 = System.nanoTime() / 1.0E9 % 6.0 / 4.0;
      }

      double var10 = var29;
      float var12 = var0.pose().m00();
      double var34;
      int var30 = (var34 = var10 - 1.0) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
      if (!var8) {
         if (var30 >= 0) {
            return;
         }

         float var35;
         var30 = (var35 = var12 - 0.0F) == 0.0F ? 0 : (var35 < 0.0F ? -1 : 1);
      }

      if (var30 > 0) {
         double var17;
         int var19;
         int var20;
         label133: {
            double var13 = -22.0 + var10 * (var0.guiWidth() + 44.0);
            double var15 = (var13 - var0.pose().m20()) / var12;
            var17 = 11.0 / var12;
            var19 = var1 + var5;
            var20 = var1 + var3 - var5;
            var29 = var15 + var17;
            int var10001 = var19;
            if (!var8) {
               if (var29 <= var19) {
                  return;
               }

               var29 = var15;
               if (var8) {
                  break label133;
               }

               var29 = var15 - var17;
               var10001 = var20;
            }

            if (var29 >= var10001) {
               return;
            }

            var29 = var15 - var17;
         }

         int var21 = (int)Math.round(var29);
         int var22 = Math.max(1, (int)Math.round(var17));
         int var23 = gb.b(251658239, var6);
         var0.enableScissor(var19, var2, var20, var2 + var4);

         try {
            bo.j(var0, var21, var2, var22, var4, 0.0F, var23 & 16777215, var23);
            bo.j(var0, var21 + var22, var2, var22, var4, 0.0F, var23, var23 & 16777215);
         } finally {
            var0.disableScissor();
         }
      }
   }

   public static void W(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5) {
      int var14 = 0;
      float var15;
      float var10001;
      label36: {
         label37: {
            boolean var6;
            label38: {
               boolean var10000 = mz.Y;
               xj var7 = xj.G();
               var6 = var10000;
               xj var13 = var7;
               if (!var6) {
                  if (var7 == null) {
                     break label38;
                  }

                  var13 = var7;
               }

               var14 = (var13.x() ? 1 : 0);
               if (var6) {
                  break label37;
               }

               if (var14 == 0) {
                  return;
               }
            }

            var15 = var3;
            var10001 = 0.0F;
            if (var6) {
               break label36;
            }

            float var16;
            var14 = (byte)((var16 = var3 - 0.0F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1));
         }

         if (var14 <= 0) {
            return;
         }

         var15 = var4;
         var10001 = 0.0F;
      }

      if (!(var15 <= var10001)) {
         double var8 = mk.h();
         int var10 = mk.W;
         int var11 = gb.o(mk.W, mk.x, 0.5);
         bo.j(var0, var1, var2, var3, var4, var5, gb.n(var10, 0.09 * var8), gb.n(var11, 0.0));
         int var12 = gb.n(var10, 0.12 * var8);
         bo.J(var0, var1, var2, var3, var4, var5, var12, var12);
      }
   }

   public static void g(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, boolean var5) {
      boolean var6;
      int var11;
      label52: {
         label56: {
            boolean var10000 = mz.Y;
            xj var7 = xj.G();
            var6 = var10000;
            xj var10 = var7;
            if (!var6) {
               if (var7 == null) {
                  break label56;
               }

               var10 = var7;
            }

            var11 = (var10.x() ? 1 : 0);
            if (var6) {
               break label52;
            }

            if (var11 == 0) {
               return;
            }
         }

         var11 = var3;
      }

      if (!var6) {
         if (var11 <= 0) {
            return;
         }

         var11 = var4;
      }

      if (!var6) {
         if (var11 <= 0) {
            return;
         }

         var11 = gb.n(mk.W, 0.09 * mk.h());
      }

      int var8 = var11;
      int var9 = var8 & 16777215;
      float var10001 = var1;
      float var10002 = var2;
      float var10003 = var3;
      float var10004 = var4;
      byte var10006 = (byte)(var5 ? 1 : 0);
      if (!var6) {
         var10006 = (byte)((var5 ? 1 : 0) != 0 ? var9 : var8);
      }

      byte var10007 = (byte)(var5 ? 1 : 0);
      if (!var6) {
         var10007 = (byte)((var5 ? 1 : 0) != 0 ? var8 : var9);
      }

      bo.j(var0, var10001, var10002, var10003, var10004, 0.0F, var10006, var10007);
   }

   public static int O(String var0) {
      return 12 + p3.b("XYZ " + var0, 15.0);
   }

   public static void O(GuiGraphicsExtractor var0, int var1, int var2, int var3, String var4) {
      hm.e(var0, var1, var2, var3, 27.0F, 8.0F);
      qo.g(var0, var1, var2, var3, 27.0F, 8.0F, u());
      W(var0, var1, var2, var3, 27.0F, 8.0F);
      p(var0, var1, var2, var3, 27, 8);
      double var5 = ai.I(var2, 27.0, 15.0);
      p3.w(var0, a(-17103, 7317), var1 + 6, var5, 15.0, mk.W);
      p3.w(var0, " " + var4, var1 + 6 + p3.b(a(-17103, 7317), 15.0), var5, 15.0, -1);
   }

   public static String z(double var0) {
      return String.format(Locale.ROOT, a(-17097, 5114), var0);
   }

   public static void n(GuiGraphicsExtractor var0, int var1, int var2, rf var3, boolean var4) {
      double var59 = 0;
      net.minecraft.client.gui.GuiGraphicsExtractor var60 = null;
      float var62 = 0;
      net.minecraft.client.gui.GuiGraphicsExtractor var63 = null;
      float var64 = 0;
      float var65 = 0;
      boolean var5;
      xj var6;
      byte var52;
      label161: {
         label164: {
            boolean var10000 = mz.Y;
            var6 = xj.G();
            var5 = var10000;
            Object var51 = var6;
            if (!var5) {
               if (var6 == null) {
                  break label164;
               }

               var51 = var6.K.getValue();
            }

            var52 = (Boolean)var51;
            if (var5) {
               break label161;
            }

            if (var52 == 0) {
               var52 = 0;
               break label161;
            }
         }

         var52 = 1;
      }

      byte var7 = (byte)var52;
      var52 = var7;
      if (!var5) {
         var52 = (byte)(var7 != 0 ? -267645934 : var6.V.getValue());
      }

      byte var8 = var52;
      var52 = var7;
      if (!var5) {
         var52 = (byte)(var7 != 0 ? -603321844 : var6.U.getValue());
      }

      byte var9;
      label147: {
         var9 = var52;
         Object var55 = var6;
         if (!var5) {
            if (var6 == null) {
               var52 = -1841171;
               break label147;
            }

            var55 = var6.G.getValue();
         }

         var52 = (Integer)var55;
      }

      int var10 = var52;
      var0.enableScissor(var1, var2 + 30, var1 + 172, var2 + 72);
      qo.g(var0, var1, var2, 172.0F, 72.0F, 12.0F, var9);
      var0.disableScissor();
      if (!var5) {
         var0.enableScissor(var1, var2, var1 + 172, var2 + 30);
         qo.g(var0, var1, var2, 172.0F, 72.0F, 12.0F, var8);
         var0.disableScissor();
         W(var0, var1, var2, 172.0F, 72.0F, 12.0F);
         p(var0, var1, var2, 172, 72, 12);
         if (var7 != 0) {
            bo.a(var0, var1 + 2, var2 + 30, 168.0F, 1.0F, 0.5F, 675036230);
         }

         p3.w(var0, a(-17100, 10728), var1 + 12, ai.I(var2, 30.0, 13.0), 13.0, P(var8));
      }

      label138: {
         double var11 = (var4 ? 1 : 0) != 0 ? 4.3 : var3.a();
         String var13 = String.format(Locale.ROOT, a(-17089, -511), var11);
         String var14 = a(-17098, -1224);
         double var15 = ai.I(var2, 30.0, 13.0);
         double var17 = var15 + 1.6545454263687132;
         int var19 = p3.b(var14, 10.4);
         int var20 = var1 + 172 - 12;
         p3.w(var0, var13, var20 - var19 - p3.b(var13, 13.0), var15, 13.0, P(var8));
         p3.w(var0, var14, var20 - var19, var17, 10.4, gb.b(P(var8), 0.55));
         byte var57 = (byte)(var4 ? 1 : 0);
         if (!var5) {
            if ((var4 ? 1 : 0) != 0) {
               var52 = 40;
               break label138;
            }

            var57 = 40;
         }

         var52 = Math.min(var57, var3.j());
      }

      int var21 = var52;
      double var22 = 0.0;
      int var24 = 0;

      while (true) {
         if (var24 < var21) {
            var59 = var22;
            if (var5) {
               break;
            }

            var22 = Math.max(var22, d(var3, (boolean)var4, var24, var21));
            var24++;
            if (!var5) {
               continue;
            }
         }

         var59 = c(var22, (boolean)var4);
         break;
      }

      double var46 = var59;
      int var26 = var1 + 12;
      short var27 = 148;
      int var28 = var2 + 63;
      int var29 = Math.round(l(var2, var46 / 2.0, var46));
      int var30 = 0;

      int var10001;
      int var10002;
      while (true) {
         if (var30 < var27) {
            var60 = var0;
            var10001 = var26 + var30;
            var10002 = var29;
            if (var5) {
               break;
            }

            qo.M(var0, var10001, var29, Math.min(3, var27 - var30), 1, gb.b(var10, 0.1));
            var30 += 6;
            if (!var5) {
               continue;
            }
         }

         var60 = var0;
         var10001 = var26;
         var10002 = var28;
         break;
      }

      qo.M(var60, var10001, var10002, var27, 1, gb.b(var10, 0.16));
      var52 = var21;
      if (!var5) {
         if (var21 < 2) {
            return;
         }

         var52 = 0;
      }

      var30 = var52;

      while (true) {
         if (var30 <= var27) {
            float var31 = l(var2, l(var3, (boolean)var4, var21, (double)var30 / var27), var46);
            var62 = var31;
            if (var5) {
               break;
            }

            int var32 = Math.round(var31);
            if (!var5) {
               if (var28 - var32 > 0) {
                  qo.q(var0, var26 + var30, var32, 1, var28 - var32, gb.b(var10, 0.26), gb.b(var10, 0.0));
               }

               var30++;
            }

            if (!var5) {
               continue;
            }
         }

         var62 = var26;
         break;
      }

      float var48 = var62;
      float var49 = l(var2, d(var3, (boolean)var4, 0, var21), var46);
      int var50 = 0;

      float var10003;
      label102:
      while (true) {
         if (var50 + 1 < var21) {
            double var33 = d(var3, (boolean)var4, Math.max(0, var50 - 1), var21);
            double var35 = d(var3, (boolean)var4, var50, var21);
            double var37 = d(var3, (boolean)var4, var50 + 1, var21);
            if (var5) {
               return;
            }

            double var39 = d(var3, (boolean)var4, Math.min(var21 - 1, var50 + 2), var21);
            int var41 = 1;

            while (var41 <= 4) {
               double var42 = var41 / 4.0;
               float var44 = var26 + (float)((var50 + var42) * var27 / (var21 - 1));
               float var45 = l(var2, mj.e(var33, var35, var37, var39, var42), var46);
               var0.pose().pushMatrix();
               var0.pose().translate(var48, var49).rotate((float)Math.atan2(var45 - var49, var44 - var48));
               var63 = var0;
               var64 = 0.0F;
               var65 = -0.25F;
               var10003 = var44;
               if (var5) {
                  break label102;
               }

               bo.a(var0, 0.0F, -0.25F, (float)Math.hypot(var44 - var48, var45 - var49) + 0.5F, 1.5F, 0.75F, var10);
               var0.pose().popMatrix();
               var48 = var44;
               var49 = var45;
               var41++;
               if (var5) {
                  break;
               }
            }

            var50++;
            if (!var5) {
               continue;
            }
         }

         bo.a(var0, var48 - 3.5F, var49 - 3.5F, 7.0F, 7.0F, 3.5F, gb.b(var10, 0.25));
         var63 = var0;
         var64 = var48 - 2.0F;
         var65 = var49 - 2.0F;
         var10003 = 4.0F;
         break;
      }

      bo.a(var63, var64, var65, var10003, 4.0F, 2.0F, var10);
   }

   private static double l(rf var0, boolean var1, int var2, double var3) {
      double var5 = Math.clamp(var3, 0.0, 1.0) * (var2 - 1);
      int var7 = Math.min(var2 - 2, (int)Math.floor(var5));
      return mj.e(
         d(var0, var1, Math.max(0, var7 - 1), var2),
         d(var0, var1, var7, var2),
         d(var0, var1, var7 + 1, var2),
         d(var0, var1, Math.min(var2 - 1, var7 + 2), var2),
         var5 - var7
      );
   }

   private static double c(double var0, boolean var2) {
      double var11 = 0;
      boolean var10000 = mz.Y;
      double var4 = Math.max(6.0, var0 * 1.15);
      boolean var3 = var10000;
      if (var2) {
         return var4;
      }

      long var6;
      label17: {
         var6 = System.nanoTime();
         long var10 = E;
         if (!var3) {
            if (E == 0L) {
               var11 = 1.0;
               break label17;
            }

            var10 = var6 - E;
         }

         var11 = Math.clamp(var10 / 1.0E9, 0.0, 0.25);
      }

      double var8 = var11;
      E = var6;
      p = p + (var4 - p) * (1.0 - Math.exp(-6.0 * var8));
      return Math.max(p, var0);
   }

   private static double d(rf var0, boolean var1, int var2, int var3) {
      boolean var4 = mz.Y;
      int var10000 = (var1 ? 1 : 0);
      if (!var4) {
         if ((var1 ? 1 : 0) != 0) {
            return (Math.sin(var2 * 0.18) + 1.0) * 2.2;
         }

         var10000 = var3;
      }

      return var10000 == 0 ? 0.0 : var0.n(var0.j() - var3 + var2);
   }

   public static float Z(int var0, double var1) {
      return l(var0, var1, 6.0);
   }

   public static float l(int var0, double var1, double var3) {
      return var0 + 63 - (float)(Math.clamp(var1 / Math.max(0.01, var3), 0.0, 1.0) * 25.0);
   }

   public static int P(int var0) {
      double var2 = (var0 >> 16 & 0xFF) * 0.2126 + (var0 >> 8 & 0xFF) * 0.7152 + (var0 & 0xFF) * 0.0722;
      boolean var1 = mz.Y;
      double var4;
      int var10000 = (var4 = var2 - 150.0) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
      if (!var1) {
         var10000 = var10000 > 0 ? -15197408 : -986637;
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record n(String label, r8.u kind) {
      int width() {
         int var10000 = (mz.Y ? 1 : 0);
         int var2 = p3.b(this.label, 13.0);
         boolean var1 = (boolean)(var10000 != 0);
         var10000 = this.kind.ordinal();
         if (!var1) {
            switch (var10000) {
               case 0:
                  var10000 = 22 + var2;
                  break;
               case 2:
                  var10000 = 17 + var2;
                  break;
               default:
                  var10000 = var2;
            }
         }

         return var10000;
      }
   }

   private enum u {
      B(),
      c(),
      V(),
      R();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
