package com.larpclient;

import com.larpclient.module.x1;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;

public final class kb extends Screen implements ed {
   private static final int I = 50;
   private static final int n = 48;
   private static final int Y = 7;
   private static final int T = 420;
   private static  int[] M;
   private static final double t = 0.06;
   private static final double D = 0.045;
   private static final double G = 0.5;
   private static final double m = 0.1;
   private static final double C = 0.4;
   private static final double p = 36.0;
   private static final double r = 0.5;
   private static final double S = 0.7;
   private static final double u = 0.045;
   private static final int X = 12;
   private static final int Z = 11;
   private final x1 V;
   private final sk o;
   private final sk[] L;
   private final sk[] O;
   private final sk c;
   private int W;
   private double R;
   private double P;
   private long Q;
   private float q;
   private boolean h;
   private static  String[] a;
   private static  String[] b;

   public kb(x1 var1) {
      boolean var10000 = mz.Y;
      super(Component.literal("Emotes"));
      this.o = new sk(0.0);
      this.L = new sk[8];
      boolean var2 = var10000;
      this.O = new sk[8];
      this.c = new sk(0.0);
      this.W = -1;
      this.R = Double.NaN;
      this.P = Double.NaN;
      this.q = 1.0F;
      this.V = var1;
      int var3 = 0;

      while (true) {
         if (var3 < 8) {
            this.L[var3] = new sk(0.0);
            this.O[var3] = new sk(0.0);
            if (var2) {
               break;
            }

            var3++;
            if (!var2) {
               continue;
            }
         }

         this.o.f(1.0, 420, sk.y.Q);
         break;
      }
   }

   public static int b(double var0, double var2, double var4) {
      boolean var6 = mz.Y;
      double var10000 = var0 * var0 + var2 * var2;
      if (!var6) {
         if (var10000 < var4 * var4) {
            return -1;
         }

         var10000 = Math.atan2(var0, -var2);
      }

      double var7 = var10000;
      return Math.floorMod((int)Math.round(var7 / (Math.PI / 4)), 8);
   }

   public static int H(double var0, double var2, double var4) {
      int var10000 = (mz.Y ? 1 : 0);
      int var7 = b(var0, var2, var4);
      boolean var6 = (var10000 != 0);
      var10000 = var7;
      if (!var6) {
         var10000 = var7 < 0 ? -1 : M[var7];
      }

      return var10000;
   }

   public static int f(int var0) {
      int var2 = 0;
      boolean var1 = mz.Y;

      int var10000;
      while (true) {
         if (var2 < 8) {
            var10000 = M[var2];
            if (var1) {
               break;
            }

            if (var10000 == var0) {
               var10000 = var2;
               break;
            }

            var2++;
            if (!var1) {
               continue;
            }
         }

         throw new IllegalArgumentException("No wheel place for slot " + var0);
      }

      return var10000;
   }

   private void d(double var1, double var3) {
      double var10;
      kb var10000;
      label14: {
         double var6 = var1 - this.width / 2.0;
         double var8 = var3 - this.height / 2.0;
         boolean var5 = mz.Y;
         var10000 = this;
         var10 = var6;
         if (!var5) {
            this.W = H(var6, var8, 54.0F * this.q);
            var10000 = this;
            if (this.W < 0) {
               var10 = Double.NaN;
               break label14;
            }

            var10 = var8;
         }

         var10 = Math.atan2(var10, var6);
      }

      var10000.R = var10;
   }

   private void b() {
      String var4 = null;
      String var5 = null;
      boolean var1 = mz.Y;
      kb var10000 = this;
      if (!var1) {
         if (this.h) {
            return;
         }

         this.h = true;
         var10000 = this;
      }

      label66: {
         label67: {
            label68: {
               label69: {
                  List var2 = var10000.V.I();
                  var10000 = this;
                  if (!var1) {
                     if (this.W >= 0) {
                        var4 = "Empty".equals(var2.get(this.W));
                        if (var1) {
                           break label69;
                        }

                        if (var4 == 0) {
                           this.V.C(this.W);
                           if (!var1) {
                              break label66;
                           }
                        }
                     }

                     var10000 = this;
                  }

                  if (var1) {
                     break label68;
                  }

                  var4 = var10000.W;
               }

               if (var4 >= 0) {
                  break label67;
               }

               var10000 = this;
            }

            if (!var1) {
               if (!var10000.V.K()) {
                  break label67;
               }

               var10000 = this;
            }

            var10000.V.K("stopped from the wheel");
            if (!var1) {
               break label66;
            }
         }

         String var6;
         String var10001;
         Object[] var10002;
         label36: {
            var5 = "Emotes";
            var10001 = "Wheel closed without an emote ({})";
            var10002 = new Object[1];
            kb var10005 = this;
            if (!var1) {
               if (this.W < 0) {
                  var6 = "hub";
                  break label36;
               }

               var10005 = this;
            }

            var6 = "empty slot " + (var10005.W + 1);
         }

         var10002[0] = var6;
         gw.a(var5, var10001, var10002);
      }

      this.onClose();
   }

   public void tick() {
      kb var4 = null;
      boolean var3;
      label26: {
         boolean var10000 = mz.Y;
         int var2 = this.V.n();
         boolean var1 = var10000;
         var3 = q_.i(this.minecraft.getWindow().handle(), var2);
         if (!var1) {
            label23: {
               if (this.V.isRuntimeActive()) {
                  var4 = this;
                  if (var1) {
                     break label23;
                  }

                  if (this.minecraft.player != null) {
                     break label26;
                  }
               }

               var4 = this;
            }

            var4.onClose();
         }

         if (!var1) {
            return;
         }
      }

      if (!var3) {
         this.b();
      }
   }

   public boolean keyReleased(KeyEvent var1) {
      boolean var2 = mz.Y;
      int var10000 = gk.t(var1);
      if (!var2) {
         if (var10000 == this.V.n()) {
            this.b();
            return true;
         }

         var10000 = (super.keyReleased(var1) ? 1 : 0);
      }

      return (var10000 != 0);
   }

   public void mouseMoved(double var1, double var3) {
      this.d(var1, var3);
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      boolean var3 = mz.Y;
      kb var10000 = this;
      if (!var3) {
         this.d(var1.x(), var1.y());
         if (gk.z(var1) == 0) {
            this.b();
            if (!var3) {
               return true;
            }
         }

         var10000 = this;
      }

      var10000.onClose();
      return true;
   }

   public boolean isPauseScreen() {
      return false;
   }

   private static double w(double var0, double var2, double var4) {
      return Math.clamp((var0 - var2) / var4, 0.0, 1.0);
   }

   public void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      double var5 = sk.y.t.p(w(this.o.r(), 0.0, 0.5));
      qo.M(var1, 0, 0, this.width, this.height, gb.n(-16777216, 0.28 * var5));
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      boolean var10000 = mz.Y;
      super.extractRenderState(var1, var2, var3, var4);
      boolean var5 = var10000;
      List var6 = this.V.I();
      double var7 = this.o.r();
      int var9 = this.width / 2;
      int var10 = this.height / 2;
      this.q = (float)Math.min(1.0, (Math.min(this.width, this.height) - 24) / 328.0);
      this.d(var2, var3);
      this.e();
      var1.pose().pushMatrix();
      boolean var19 = false /* VF: Semaphore variable */;

      label87: {
         try {
            var19 = true;
            var1.pose().translate(var9, var10);
            var1.pose().scale(this.q, this.q);
            int var11 = 0;

            while (var11 < 8) {
               this.k(var1, var11, (String)var6.get(M[var11]), var7);
               if (var5) {
                  var19 = false;
                  break label87;
               }

               var11++;
               if (var5) {
                  break;
               }
            }

            this.t(var1, var6, var7);
            this.T(var1, var6, var7);
            var19 = false;
         } finally {
            if (var19) {
               var1.pose().popMatrix();
            }
         }

         var1.pose().popMatrix();
      }

      double var23 = sk.y.G.p(w(var7, 0.45, 0.4));
      g5 var13 = g5.C(var23);

      try {
         this.u(var1, var9, var10 + Math.round(154.0F * this.q) + (int)Math.round((1.0 - var23) * 6.0));
         if (var5) {
            return;
         }
      } catch (Throwable var21) {
         if (!var5 && var13 != null) {
            try {
               var13.close();
            } catch (Throwable var20) {
               var21.addSuppressed(var20);
            }
         }

         throw var21;
      }

      if (var13 != null) {
         var13.close();
      }
   }

   private void e() {
      boolean var10000 = mz.Y;
      long var2 = System.nanoTime();
      boolean var1 = var10000;
      double var4 = this.Q == 0L ? 0.0 : Math.min(0.1, (var2 - this.Q) / 1.0E9);
      this.Q = var2;
      double var10 = this.c.L(this.W >= 0 ? 1.0 : 0.0, 160);
      if (!var1) {
         if (this.W < 0) {
            return;
         }

         var10 = f(this.W) * (Math.PI / 4);
      }

      double var6 = var10;
      if (!var1) {
         label49:
         if (!Double.isNaN(this.P)) {
            double var11 = this.c.r();
            if (!var1) {
               if (var11 <= 0.02) {
                  break label49;
               }

               var11 = Math.IEEEremainder(var6 - this.P, Math.PI * 2);
            }

            double var12;
            label38: {
               double var8 = var11;
               var12 = var8;
               if (!var1) {
                  if (Math.abs(var8) < 1.0E-4) {
                     var12 = var6;
                     break label38;
                  }

                  var12 = this.P;
               }

               var12 += var8 * (1.0 - Math.exp(-var4 / 0.045));
            }

            this.P = var12;
            return;
         }

         this.P = var6;
      }
   }

   private void k(GuiGraphicsExtractor var1, int var2, String var3, double var4) {
      com.larpclient.sk var55 = null;
      g5 var58 = null;
      boolean var6;
      int var7;
      byte var8;
      p.a var9;
      boolean var10000;
      label227: {
         label230: {
            var7 = M[var2];
            var6 = mz.Y;
            var8 = (byte)("Empty".equals(var3) ? 1 : 0);
            var9 = com.larpclient.p.H(var3);
            var10000 = this.V.K();
            if (!var6) {
               if (!var10000) {
                  break label230;
               }

               var10000 = var3.equals(this.V.J());
            }

            if (var6) {
               break label227;
            }

            if (var10000) {
               var10000 = (1 != 0);
               break label227;
            }
         }

         var10000 = (0 != 0);
      }

      boolean var10;
      double var11;
      double var59;
      label215: {
         label214: {
            var10 = (boolean)var10000;
            var11 = this.L[var7].L(var7 == this.W ? 1.0 : 0.0, 160);
            var55 = this.O[var7];
            int var10001 = this.W;
            if (!var6) {
               if (this.W < 0) {
                  break label214;
               }

               var10001 = var7;
            }

            if (var10001 != this.W) {
               var59 = 1.0;
               break label215;
            }
         }

         var59 = 0.0;
      }

      double var13 = var55.L(var59, 160);
      double var15 = w(var4, 0.06 + var2 * 0.045, 0.5);
      double var17 = sk.y.j.p(var15);
      double var19 = sk.y.G.p(var15);
      double var21 = var2 * (Math.PI / 4) - (1.0 - var19) * 0.5;
      double var23 = var11 * 7.0 - (1.0 - var17) * 36.0;
      double var25 = 0.7 + 0.30000000000000004 * var17;
      double var27 = var8 != 0 ? var11 * 0.4 : var11;
      int var29 = gb.n(mk.l, var8 != 0 ? 0.7 : 0.92 - 0.08 * var13);
      int var30 = gb.o(var29, gb.n(gb.o(mk.l, mk.W, 0.3), 0.96), var27);
      var10000 = gb.n(-1381654, 0.09);
      byte var60 = var8;
      if (!var6) {
         var60 = (byte)(var8 != 0 ? gb.n(-1381654, 0.3) : mk.W);
      }

      int var31 = ((((((((((gb.o(var10000, var60, Math.max(var11, var10 ? 0.7 : 0.0)) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0) ? 1 : 0);
      g5 var32 = g5.C(Math.min(1.0, var15 * 3.0));

      label202: {
         try {
            bw.E(var1, var21, var23, var25, var30, var31, 0);
            double var33 = 98.0 + var23;
            int var35 = (int)Math.round(Math.sin(var21) * var33);
            int var36 = (int)Math.round(-Math.cos(var21) * var33);
            double var37 = w(var4, 0.06 + var2 * 0.045 + 0.1, 0.4);
            double var39 = (0.4 + 0.6 * sk.y.j.p(var37)) * (1.0 + 0.1 * var11);
            g5 var41 = g5.C(Math.min(1.0, var37 * 3.0));

            try {
               var1.pose().pushMatrix();

               try {
                  label189: {
                     label188: {
                        var1.pose().translate(var35, var36);
                        GuiGraphicsExtractor var57 = var1;
                        if (!var6) {
                           var1.pose().scale((float)var39, (float)var39);
                           if (var8 == 0 && var9 != null) {
                              break label188;
                           }

                           var57 = var1;
                        }

                        E(var57, var11, var13);
                        if (!var6) {
                           break label189;
                        }
                     }

                     int var42 = gb.o(gb.o(-1184275, -1, var11), -5855578, var13);
                     short var43 = 192;
                     var1.blit(RenderPipelines.GUI_TEXTURED, var9.icon(), -25, -25, 0.0F, 0.0F, 50, 50, var43, var43, var43, var43, g5.q(var42));
                  }
               } finally {
                  var1.pose().popMatrix();
               }
            } catch (Throwable var53) {
               if (!var6 && var41 != null) {
                  try {
                     var41.close();
                  } catch (Throwable var51) {
                     var53.addSuppressed(var51);
                  }
               }

               throw var53;
            }

            var58 = var41;
            if (var6) {
               break label202;
            }

            if (var41 != null) {
               var41.close();
            }
         } catch (Throwable var54) {
            if (!var6 && var32 != null) {
               try {
                  var32.close();
               } catch (Throwable var50) {
                  var54.addSuppressed(var50);
               }
            }

            throw var54;
         }

         var58 = var32;
      }

      if (!var6) {
         if (var58 == null) {
            return;
         }

         var58 = var32;
      }

      var58.close();
   }

   private static void E(GuiGraphicsExtractor var0, double var1, double var3) {
      int var5 = gb.o(gb.o(mk.d, mk.D, var1), mk.l, 0.25 * var3);
      ri.r var6 = ri.r.S;
      qo.M(var0, -5, -9, 11, 1, var5);
      qo.M(var0, 0, -14, 1, 11, var5);
      ri.W(var0, "Empty", -ri.p("Empty", var6) / 2, 4, var5, var6);
   }

   private void t(GuiGraphicsExtractor var1, List<String> var2, double var3) {
      int var10000 = (mz.Y ? 1 : 0);
      double var6 = this.c.r();
      boolean var5 = (var10000 != 0);
      double var12 = this.P;
      if (!var5) {
         if (Double.isNaN(this.P)) {
            return;
         }

         var12 = var6;
      }

      double var15;
      var10000 = (var15 = var12 - 0.0) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      if (!var5) {
         if (var10000 <= 0) {
            return;
         }

         var10000 = this.W;
      }

      label42: {
         label55: {
            if (!var5) {
               if (var10000 < 0) {
                  break label55;
               }

               var10000 = ("Empty".equals(var2.get(this.W)) ? 1 : 0);
            }

            if (var5) {
               break label42;
            }

            if (var10000 != 0) {
               var10000 = 1;
               break label42;
            }
         }

         var10000 = 0;
      }

      int var8 = var10000;
      double var9 = this.W < 0 ? 1.0 : w(var3, 0.06 + f(this.W) * 0.045, 0.5);
      var10000 = var8;
      if (!var5) {
         var10000 = var8 != 0 ? mk.d : mk.W;
      }

      int var11 = gb.n(var10000, var6 * var9);
      bw.C(var1, this.P, 7.0 * var6, var11);
   }

   private void T(GuiGraphicsExtractor var1, List<String> var2, double var3) {
      boolean var10000 = mz.Y;
      double var6 = w(var3, 0.0, 0.4);
      double var8 = 0.55 + 0.45 * sk.y.j.p(var6);
      boolean var5 = var10000;
      g5 var10 = g5.C(Math.min(1.0, var6 * 2.5));

      try {
         var1.pose().pushMatrix();

         try {
            var1.pose().scale((float)var8, (float)var8);
            this.N(var1, var2);
         } finally {
            var1.pose().popMatrix();
         }
      } catch (Throwable var18) {
         if (!var5 && var10 != null) {
            try {
               var10.close();
            } catch (Throwable var16) {
               var18.addSuppressed(var16);
            }
         }

         throw var18;
      }

      g5 var19 = var10;
      if (!var5) {
         if (var10 == null) {
            return;
         }

         var19 = var10;
      }

      var19.close();
   }

   private void N(GuiGraphicsExtractor var1, List<String> var2) {
      String var19 = null;
      String var22 = null;
      boolean var3;
      String var4;
      String var5;
      int var6;
      label94: {
         qo.E(var1, 0, 0, 48, gb.n(mk.l, 0.9));
         int var10000 = (mz.Y ? 1 : 0);
         hm.U(var1, -48, -48, 97, 97, 48, gb.n(-1381654, 0.12));
         var3 = (var10000 != 0);
         var6 = -1381654;
         kb var17 = this;
         if (!var3) {
            if (this.W >= 0) {
               byte var7;
               label96: {
                  var4 = (String)var2.get(this.W);
                  var7 = (byte)("Empty".equals(var4) ? 1 : 0);
                  var10000 = var7;
                  if (!var3) {
                     if (var7 != 0) {
                        var19 = "No emote";
                        break label96;
                     }

                     var10000 = (this.V.K() ? 1 : 0);
                  }

                  label80: {
                     if (!var3) {
                        if (var10000 == 0) {
                           break label80;
                        }

                        var19 = var4;
                        if (var3) {
                           break label96;
                        }

                        var10000 = (var4.equals(this.V.J()) ? 1 : 0);
                     }

                     if (var10000 != 0) {
                        var19 = "Replay";
                        break label96;
                     }
                  }

                  var19 = "Play";
               }

               label70: {
                  var5 = var19;
                  var10000 = var7;
                  if (!var3) {
                     if (var7 == 0) {
                        break label70;
                     }

                     var10000 = mk.d;
                  }

                  var6 = var10000;
               }

               if (!var3) {
                  break label94;
               }
            }

            var17 = this;
         }

         label59: {
            var4 = var17.V.K() ? "Stop" : "Cancel";
            kb var21 = this;
            if (!var3) {
               if (!this.V.K()) {
                  var22 = "Emotes";
                  break label59;
               }

               var21 = this;
            }

            var22 = var21.V.J();
         }

         var5 = var22;
         var6 = mk.D;
      }

      ri.r var14 = ri.r.x;
      List var8 = A(var4, var14, 84);
      int var9 = -(var8.size() * 12 + 11) / 2;

      for (String var11 : var8) {
         ri.W(var1, var11, -ri.p(var11, var14) / 2, var9, var6, var14);
         var9 += 12;
         if (var3) {
            break;
         }
      }

      ri.r var15 = ri.r.T;
      var5 = l(var5, var15, 78);
      ri.W(var1, var5, -ri.p(var5, var15) / 2, var9 + 2, mk.D, var15);
      double var23 = this.R;
      if (!var3) {
         if (Double.isNaN(this.R)) {
            return;
         }

         var23 = Math.cos(this.R) * 51.0;
      }

      int var16 = (int)Math.round(var23);
      int var12 = (int)Math.round(Math.sin(this.R) * 51.0);
      qo.E(var1, var16, var12, 2, mk.W);
   }

   private void u(GuiGraphicsExtractor var1, int var2, int var3) {
      String var4 = q_.R(this.V.n());
      String var5 = "Release " + var4 + " to play  ·  Esc to cancel";
      ri.r var6 = ri.r.d;
      ri.W(var1, var5, var2 - ri.p(var5, var6) / 2, var3, mk.D, var6);
   }

   private static List<String> A(String var0, ri.r var1, int var2) {
      boolean var3 = mz.Y;
      String var10000 = var0;
      if (!var3) {
         if (ri.p(var0, var1) <= var2) {
            return List.of(var0);
         }

         var10000 = var0;
      }

      int var4 = var10000.indexOf(32);

      while (true) {
         if (var4 >= 0) {
            String var5 = var0.substring(0, var4);
            var10000 = var0.substring(var4 + 1);
            if (var3) {
               break;
            }

            String var6 = var10000;
            var10000 = var5;
            label33:
            if (!var3) {
               if (ri.p(var5, var1) <= var2) {
                  var10000 = var6;
                  if (var3) {
                     break label33;
                  }

                  if (ri.p(var6, var1) <= var2) {
                     return List.of(var5, var6);
                  }
               }

               var10000 = var0;
            }

            var4 = var10000.indexOf(32, var4 + 1);
            if (!var3) {
               continue;
            }
         }

         var10000 = l(var0, var1, var2);
         break;
      }

      return List.of(var10000);
   }

   private static String l(String var0, ri.r var1, int var2) {
      boolean var3 = mz.Y;
      String var10000 = var0;
      if (!var3) {
         if (ri.p(var0, var1) <= var2) {
            return var0;
         }

         var10000 = var0;
      }

      String var4 = var10000;

      while (true) {
         if (var4.length() > 1) {
            var10000 = var4;
            if (var3 || var3) {
               break;
            }

            if (ri.p(var4 + "...", var1) > var2) {
               var4 = var4.substring(0, var4.length() - 1);
               if (!var3) {
                  continue;
               }
            }
         }

         var10000 = var4.strip() + "...";
         break;
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
