package com.larpclient;

import com.larpclient.module.xj;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class bs {
   public static final int w = 21;
   public static final int i = 4;
   public static final int f = 13;
   public static final int o = 4;
   public static final int M = 10;
   public static final int I = 7;
   public static final double z = 34.0;
   public static final double X = 12.0;
   public static final long B = 90000000L;
   private static Map<String, Float> T;
   private static  bs.m Y;
   private static  bs.m c;
   private static Object u;
   private static long x;
   private static long r;
   private static long h;
   private static  String[] a;
   private static  String[] b;

   private bs() {
   }

   public static boolean s() {
      boolean var10000 = mz.Y;
      xj var1 = xj.G();
      boolean var0 = var10000;
      xj var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      var10000 = var2.t("keystrokes");
      return var0 ? var10000 : var10000;
   }

   public static void F(int var0) {
      boolean var1 = mz.Y;
      if (s() && Minecraft.getInstance().gui.screen() == null) {
         int var10000 = var0;
         if (!var1) {
            if (var0 > 1) {
               return;
            }

            var10000 = var0;
         }

         if (!var1) {
            if (var10000 < 0) {
               return;
            }

            var10000 = var0;
         }

         (var10000 == 0 ? Y : c).Q(System.nanoTime());
      }
   }

   public static void w() {
      if (s()) {
         long var0 = System.nanoTime();
         Y.Q(var0);
         r = var0;
      }
   }

   public static void P() {
      if (s()) {
         h = System.nanoTime();
      }
   }

   public static boolean S(long var0, long var2) {
      boolean var4;
      long var10000;
      label34: {
         var4 = mz.Y;
         var10000 = var2;
         long var10001 = 0L;
         if (!var4) {
            if (var2 == 0L) {
               return false;
            }

            var10000 = var0 - var2;
            if (var4) {
               break label34;
            }

            var10001 = 0L;
         }

         if (var10000 < var10001) {
            return false;
         }

         var10000 = var0 - var2;
      }

      long var6;
      int var5 = (var6 = var10000 - 90000000L) == 0L ? 0 : (var6 < 0L ? -1 : 1);
      return (boolean)(var4 ? (var5 != 0) : var5 < 0);
   }

   public static int F(boolean var0) {
      return (var0 ? Y : c).j(System.nanoTime());
   }

   public static int r(xj var0) {
      return u(var0) * 2 + 63 + 8;
   }

   public static int t(xj var0) {
      boolean var10000 = mz.Y;
      int var2 = u(var0) * 2 + 42 + 4;
      boolean var1 = var10000;
      Object var3 = var0;
      if (!var1) {
         if (var0.z.getValue()) {
            var2 += 25;
         }

         var3 = var0.y.getValue();
      }

      int var4 = (Boolean)var3;
      if (!var1) {
         if (var4 != 0) {
            var2 += 17;
         }

         var4 = var2;
      }

      return var4;
   }

   private static int u(xj var0) {
      return var0.w.getValue().intValue();
   }

   public static float C(float var0, boolean var1, double var2) {
      boolean var4 = mz.Y;
      double var5 = 1.0 - Math.exp(-(var1 != false ? 34.0 : 12.0) * Math.clamp(var2, 0.0, 0.1));
      double var10000 = var0;
      byte var10001 = (byte)(com.larpclient.DecompiledValues.byteValue(var1));
      if (!var4) {
         var10001 = (byte)(var1 != false ? 1 : 0);
      }

      return (float)(var10000 + (var10001 - var0) * var5);
   }

   public static void i(GuiGraphicsExtractor var0, xj var1, int var2, int var3, boolean var4) {

      boolean var30 = false;
      boolean var32 = false;
      boolean var5;
      Minecraft var6;
      long var7;
      double var28;
      label125: {
         var6 = Minecraft.getInstance();
         boolean var10000 = mz.Y;
         var7 = System.nanoTime();
         var5 = var10000;
         long var27 = x;
         if (!var5) {
            if (x == 0L) {
               var28 = 0.016666666666666666;
               break label125;
            }

            var27 = var7 - x;
         }

         var28 = var27 / 1.0E9;
      }

      double var9;
      label119: {
         var9 = var28;
         long var29 = var7;
         if (!var5) {
            x = var7;
            if (u == var6.level) {
               break label119;
            }

            T.clear();
            Y.V();
            c.V();
            var29 = h = 0L;
         }

         r = var29;
         u = var6.level;
      }

      Options var13;
      boolean var14;
      int var15;
      int var16;
      byte var17;
      label113: {
         label128: {
            int var11 = r(var1);
            int var12 = t(var1);
            hm.e(var0, var2, var3, var11, var12, 8.0F);
            qo.g(var0, var2, var3, var11, var12, 8.0F, gb.n(-16119284, var1.h.getValue() / 255.0));
            r8.W(var0, var2, var3, var11, var12, 8.0F);
            r8.p(var0, var2, var3, var11, var12, 8);
            var13 = var6.options;
            var14 = var1.j.getValue();
            var15 = var2 + u(var1);
            var16 = var3 + u(var1);
            var17 = 25;
            var30 = Y(var13.keyUp, var4);
            if (!var5) {
               if (!var30) {
                  break label128;
               }

               var30 = S(var7, h);
            }

            if (var5) {
               break label113;
            }

            if (!var30) {
               var30 = true;
               break label113;
            }
         }

         var30 = false;
      }

      boolean var18 = var30;
      o(var0, var14 ? "↑" : "W", null, var18, var15 + var17, var16, 21, 21, var9);
      var16 += var17;
      o(var0, var14 ? "←" : "A", null, Y(var13.keyLeft, var4), var15, var16, 21, 21, var9);
      o(var0, var14 ? "↓" : "S", null, Y(var13.keyDown, var4), var15 + var17, var16, 21, 21, var9);
      o(var0, var14 ? "→" : "D", null, Y(var13.keyRight, var4), var15 + var17 * 2, var16, 21, 21, var9);
      var16 += var17;
      byte var19 = 71;
      Object var31 = var1.z;
      if (!var5) {
         if (var1.z.getValue()) {
            int var20;
            byte var21;
            var20 = (var19 - 4) / 2;
            var21 = var1.L.getValue();
            var32 = Y(var13.keyAttack, var4);
            label97:
            if (!var5) {
               label88:
               if (!var32) {
                  label131: {
                     var32 = var4;
                     if (!var5) {
                        if (var4) {
                           break label131;
                        }

                        var32 = S(var7, r);
                     }

                     if (var5) {
                        break label97;
                     }

                     if (var32) {
                        break label88;
                     }
                  }

                  var32 = false;
                  break label97;
               }

               var32 = true;
            }

            boolean var22;
            String var34;
            String var10001;
            label81: {
               var22 = var32;
               var10001 = "LMB";
               int var10002 = var21;
               if (!var5) {
                  if (var21 == 0) {
                     var34 = null;
                     break label81;
                  }

                  var10002 = F(true);
               }

               var34 = var10002 + " CPS";
            }

            label75: {
               o(var0, var10001, var34, var22, var15, var16, var20, 21, var9);
               var10001 = "RMB";
               int var35 = var21;
               if (!var5) {
                  if (var21 == 0) {
                     var34 = null;
                     break label75;
                  }

                  var35 = F(false);
               }

               var34 = var35 + " CPS";
            }

            o(var0, var10001, var34, Y(var13.keyUse, var4), var15 + var19 - var20, var16, var20, 21, var9);
            var16 += var17;
         }

         var31 = var1.y.getValue();
      }

      if ((Boolean)var31) {
         float var25 = X("Space", Y(var13.keyJump, var4), var9);
         e(var0, var15, var16, var19, 13, var25);
         int var26 = Math.round(var19 * 0.3F);
         qo.g(var0, var15 + (var19 - var26) / 2, var16 + 6 - 1, var26, 2.0F, 1.0F, gb.o(-7697772, -1, var25));
      }
   }

   private static boolean Y(KeyMapping var0, boolean var1) {
      boolean var2 = mz.Y;
      boolean var10000 = var1;
      if (!var2) {
         if (var1) {
            return false;
         }

         var10000 = var0.isDown();
      }

      return var2 ? var10000 : var10000;
   }

   private static float X(String var0, boolean var1, double var2) {
      float var4 = C(T.getOrDefault(var0, 0.0F), var1, var2);
      T.put(var0, var4);
      return var4;
   }

   private static void e(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, float var5) {
      boolean var6 = mz.Y;
      GuiGraphicsExtractor var10000 = var0;
      float var10001 = var1;
      float var10002 = var2;
      float var10003 = var3;
      if (!var6) {
         qo.g(var0, var10001, var10002, var10003, var4, 4.0F, gb.n(-1, 0.055 * (1.0F - var5)));
         if (var5 <= 0.01F) {
            return;
         }

         bo.g(var0, var1, var2, var3, var4, 4.0F, 6.0F * var5, gb.b(mk.W, 0.45 * var5), gb.b(mk.W, 0.45 * var5));
         var10000 = var0;
         var10001 = var1;
         var10002 = var2;
         var10003 = var3;
      }

      qo.g(var10000, var10001, var10002, var10003, var4, 4.0F, gb.b(mk.W, 0.9 * var5));
   }

   private static void o(GuiGraphicsExtractor var0, String var1, String var2, boolean var3, int var4, int var5, int var6, int var7, double var8) {
      float var11 = X(var1, var3, var8);
      boolean var10000 = mz.Y;
      e(var0, var4, var5, var6, var7, var11);
      int var12 = gb.o(mk.D, -1, var11);
      boolean var10 = var10000;
      double var13 = var4 + var6 / 2.0;
      if (!var10) {
         if (var2 != null) {
            double var15 = var5 + var7 / 2.0 - 6.7640915F;
            p3.w(var0, var1, var13 - p3.b(var1, 10.0) / 2.0, var15, 10.0, var12);
            p3.w(var0, var2, var13 - p3.b(var2, 7.0) / 2.0, var15 + 10.0, 7.0, gb.o(-7697772, -1, var11));
            return;
         }

         p3.w(var0, var1, var13 - p3.b(var1, 10.0) / 2.0, ai.I(var5, var7, 10.0), 10.0, var12);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static final class m {
      public static final long S = 1000000000L;
      private final ArrayDeque<Long> B = new ArrayDeque<>();

      public void Q(long var1) {
         this.B.addLast(var1);
         this.T(var1);
      }

      public int j(long var1) {
         this.T(var1);
         return this.B.size();
      }

      public void V() {
         this.B.clear();
      }

      private void T(long var1) {
         boolean var3 = mz.Y;

         while (!this.B.isEmpty() && var1 - this.B.peekFirst() > 1000000000L) {
            this.B.removeFirst();
            if (var3) {
               break;
            }
         }
      }
   }
}
