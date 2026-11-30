package com.larpclient;

import com.larpclient.module.Module;
import java.util.Iterator;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;

public final class px extends p_ {
   private final g0 K;
   private final sk y;
   private final sk[] c = new sk[]{new sk(0.0), new sk(0.0), new sk(0.0)};
   private final double[] E = new double[3];
   private String L = "";
   private long C;
   private long W;
   private ao B;
   private ao R;
   private ao i;
   private gs O;
   private final ao[] P = new ao[3];
   private static  String[] a;
   private static  String[] d;

   public px(Screen var1) {
      super("Menu atmosphere", var1);
      this.K = new g0(mz.c().C);
      this.y = new sk(this.K.I().ordinal());
   }

   @Override
   public hz atmosphere() {
      return this.K.I();
   }

   protected void init() {
      com.larpclient.px var7 = null;
      int var10000 = p4.J;
      this.i();
      int var1 = var10000;
      this.O = gs.calculate(this.width, this.height);
      this.O(this.O.width(), this.O.height());
      this.W = System.nanoTime();
      int var2 = 0;

      while (true) {
         if (var2 < this.P.length) {
            int var3 = var2;
            hz var4 = hz.values()[var2];
            var7 = this;
            if (var1 != 0) {
               break;
            }

            b5.r var5 = this.O.card(var2);
            ao var6 = this.P[var2] = this.w(var4.s, () -> this.K.b(var3), var5.x(), var5.y(), var5.width());
            var6.x = var5.height();
            var6.B = true;
            var6.U = var3x -> this.o(var3x, var3, var4);
            var2++;
            if (var1 == 0) {
               continue;
            }
         }

         this.B = this.w("‹", () -> this.K.N(-1), this.f + 16, this.O.statusY() - 3, 24);
         this.R = this.w("›", () -> this.K.N(1), this.f + this.b - 40, this.O.statusY() - 3, 24);
         this.B.x = this.R.x = 20;
         this.i = this.g("", this::N, this.O.motion());
         this.g("Back", this::onClose, this.O.back());
         this.g("Apply", this::X, this.O.apply());
         var7 = this;
         break;
      }

      var7.i.U = var1x -> ri.M(
         var1x,
         ri.u("Motion: " + (this.g() ? "On" : "Reduced"), this.i.y - 12),
         this.i.H + this.i.y / 2,
         this.i.p + 8,
         gb.b(mk.a, this.i.t)
      );
   }

   private ao g(String var1, Runnable var2, b5.r var3) {
      ao var4 = this.w(var1, var2, var3.x(), var3.y(), var3.width());
      var4.B = true;
      return var4;
   }

   private boolean g() {
      return mz.c().a;
   }

   private void N() {
      int var10000 = p4.J;
      kz var2 = mz.c();
      int var1 = var10000;
      boolean var10001 = var2.a;
      if (var1 == 0) {
         var10001 = !var2.a;
      }

      var2.a = var10001;
      if (!mz.u()) {
         var10001 = var2.a;
         if (var1 == 0) {
            var10001 = !var2.a;
         }

         var2.a = var10001;
         this.L = "Could not save motion preference.";
      }
   }

   private void o(GuiGraphicsExtractor var1, int var2, hz var3) {
      int var11 = 0;
      int var4;
      ao var5;
      double var10;
      label44: {
         var5 = this.P[var2];
         var4 = p4.J;
         boolean var10000 = this.g();
         if (var4 == 0) {
            if (var10000) {
               var10 = this.c[var2].L(var5.z ? 1.0 : 0.0, 280);
               break label44;
            }

            var10000 = var5.z;
         }

         var10 = var10000 ? 1.0 : 0.0;
      }

      double var6;
      label38: {
         var6 = var10;
         int var8 = var5.x - 28;
         rn.P(var1, var3, var5.H + 3, var5.p + 3, var5.y - 6, var8, var5.t, false);
         ri.M(var1, ri.u(var3.s, var5.y - 12), var5.H + var5.y / 2, var5.p + var5.x - 17, gb.b(mk.a, var5.t));
         if (var3 == this.K.M()) {
            var11 = var8;
            if (var4 != 0) {
               break label38;
            }

            if (var8 >= 24) {
               hm.O(var1, var5.H + 7, var5.p + 7, 38, 16, 3, gb.b(-535485155, var5.t));
               ri.G(var1, "Saved", var5.H + 12, var5.p + 11, gb.b(-7873104, var5.t));
            }
         }

         double var12;
         var11 = (var12 = var6 - 0.01) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
      }

      if (var4 == 0) {
         if (var11 <= 0) {
            return;
         }

         var11 = Math.max(1, (int)((var5.y - 16) * var6));
      }

      int var9 = var11;
      hm.O(var1, var5.H + (var5.y - var9) / 2, var5.p + var5.x - 3, var9, 2, 1, gb.b(mk.W, var6 * var5.t));
   }

   private void X() {
      int var10000 = p4.J;
      kz var2 = mz.c();
      int var1 = var10000;
      hz var3 = var2.C;
      boolean var4 = var2.T;
      if (var1 == 0) {
         var2.C = this.K.t();
         var2.T = false;
         if (!mz.u()) {
            var2.C = var3;
            var2.T = var4;
            this.L = "Could not save background.";
            return;
         }

         gw.C("Menu", "Applied atmosphere {}", var2.C.s);
         this.onClose();
      }
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      com.larpclient.ao var23 = null;
      com.larpclient.ao var24 = null;
      com.larpclient.ao var25 = null;
      java.lang.String var27 = null;
      double var29 = 0;
      net.minecraft.client.gui.GuiGraphicsExtractor var30 = null;
      int var10000 = p4.J;
      this.x(var1);
      int var5 = var10000;
      var3 = this.A(var3);

      try {
         byte var6 = (byte)(this.g() ? 1 : 0);
         double var7 = (System.nanoTime() - this.W) / 1000000.0;
         double var9 = this.x();
         ri.M(var1, "Menu atmosphere", this.width / 2, this.r + 16, gb.b(mk.a, var9));
         var10000 = this.p;
         if (var5 == 0) {
            if (this.p >= 220) {
               ri.M(var1, "Preview a scene, then apply it.", this.width / 2, this.r + 35, gb.b(mk.D, var9));
            }

            var10000 = 0;
         }

         int var11 = var10000;

         while (true) {
            if (var11 < this.P.length) {
               ao var12 = this.P[var11];
               if (var5 != 0) {
                  break;
               }

               this.E[var11] = k0.F(var7, 60 + var11 * 65, 380.0, (boolean)(var6 != 0));
               int var10001 = var11;
               if (var5 == 0) {
                  var10001 = var11 == this.K.I().ordinal() ? 1 : 0;
               }

               label227: {
                  label242: {
                     var12.z = (boolean)(var10001 != 0);
                     var23 = var12;
                     double var31 = 1.0 - this.E[var11];
                     if (var5 == 0) {
                        var12.g = var31 * 7.0;
                        var23 = var12;
                        if (this.w()) {
                           break label242;
                        }

                        var31 = this.E[var11];
                     }

                     double var40;
                     var10001 = (var40 = var31 - 0.85) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
                     if (var5 != 0) {
                        break label227;
                     }

                     if (var10001 > 0) {
                        var10001 = 1;
                        break label227;
                     }
                  }

                  var10001 = 0;
               }

               var23.J = (boolean)(var10001 != 0);
               var11++;
               if (var5 == 0) {
                  continue;
               }
            }

            int var34;
            label216: {
               label243: {
                  var24 = this.B;
                  px var33 = this;
                  if (var5 == 0) {
                     if (this.w()) {
                        break label243;
                     }

                     var33 = this;
                  }

                  var34 = var33.K.I().ordinal();
                  if (var5 != 0) {
                     break label216;
                  }

                  if (var34 > 0) {
                     var34 = 1;
                     break label216;
                  }
               }

               var34 = 0;
            }

            var24.J = (boolean)(var34 != 0);
            break;
         }

         int var36;
         label201: {
            label244: {
               var25 = this.R;
               px var35 = this;
               if (var5 == 0) {
                  if (this.w()) {
                     break label244;
                  }

                  var35 = this;
               }

               var36 = var35.K.I().ordinal();
               if (var5 != 0) {
                  break label201;
               }

               if (var36 < 2) {
                  var36 = 1;
                  break label201;
               }
            }

            var36 = 0;
         }

         label190: {
            var25.J = (boolean)(var36 != 0);
            px var26 = this;
            if (var5 == 0) {
               if (this.L.isEmpty()) {
                  var27 = "Saved: " + this.K.M().s;
                  break label190;
               }

               var26 = this;
            }

            var27 = var26.L;
         }

         String var20 = var27;
         String var37 = ri.u(var20, this.b - 104);
         int var10002 = this.width / 2;
         int var10003 = this.O.statusY();
         byte var10004 = (byte)(this.L.isEmpty() ? 1 : 0);
         if (var5 == 0) {
            var10004 = (byte)(var10004 != 0 ? mk.D : -24915);
         }

         label183: {
            ri.M(var1, var37, var10002, var10003, gb.b(var10004, var9));
            var10000 = var6;
            if (var5 == 0) {
               if (var6 != 0) {
                  var29 = this.y.L(this.K.I().ordinal(), 320);
                  break label183;
               }

               var10000 = this.K.I().ordinal();
            }

            var29 = var10000;
         }

         double var21 = var29;
         int var14 = 0;

         while (true) {
            if (var14 < 3) {
               var30 = var1;
               var36 = this.width / 2 + (var14 - 1) * 10;
               var10002 = this.O.statusY() + 16;
               if (var5 != 0) {
                  break;
               }

               qo.E(var1, var36, var10002, 1, gb.b(mk.d, var9));
               var14++;
               if (var5 == 0) {
                  continue;
               }
            }

            var30 = var1;
            var36 = this.width / 2 + (int)Math.round((var21 - 1.0) * 10.0);
            var10002 = this.O.statusY() + 16;
            break;
         }

         qo.E(var30, var36, var10002, 2, gb.b(mk.W, var9));
         this.drawControls(var1, var2, var3);
      } finally {
         this.Q(var1);
      }

      if (Module.Z) {
         p4.J = ++var5;
      }
   }

   @Override
   protected void drawControls(GuiGraphicsExtractor var1, int var2, int var3) {
      com.larpclient.ao var11 = null;
      int var10000 = p4.J;
      Iterator var5 = this.s.iterator();
      int var4 = var10000;

      while (var5.hasNext()) {
         ab var6 = (ab)var5.next();
         ao var7 = (ao)var6;
         double var8 = 1.0;
         int var10 = 0;

         while (true) {
            if (var10 < this.P.length) {
               var11 = var7;
               if (var4 != 0) {
                  break;
               }

               if (var7 == this.P[var10]) {
                  var8 = this.E[var10];
               }

               var10++;
               if (var4 == 0) {
                  continue;
               }
            }

            var11 = var7;
            break;
         }

         if (var4 == 0) {
            var11.t = this.x() * var8;
            if (this.w()) {
               var7.J = false;
            }

            var11 = var7;
         }

         var11.render(var1, var2, var3);
         if (var4 != 0) {
            break;
         }
      }
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      int var9 = p4.J;
      int var10000 = (this.w() ? 1 : 0);
      if (var9 == 0) {
         if (!(var10000 != 0)) {
            double var13;
            var10000 = (var13 = this.x() - 0.15) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
            if (var9 != 0) {
               return (boolean)(var10000 != 0);
            }

            if (var10000 > 0) {
               long var10 = System.nanoTime();
               double var14;
               var10000 = (var14 = var7 - 0.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
               if (var9 == 0) {
                  if (var10000 != 0) {
                     long var15;
                     var10000 = (var15 = var10 - this.C - 150000000L) == 0L ? 0 : (var15 < 0L ? -1 : 1);
                     if (var9 != 0) {
                        return (boolean)(var10000 != 0);
                     }

                     if (var10000 >= 0) {
                        this.C = var10;
                        double var16;
                        int var10001 = (var16 = var7 - 0.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
                        if (var9 == 0) {
                           var10001 = var10001 > 0 ? -1 : 1;
                        }

                        this.K.N(var10001);
                     }
                  }

                  var10000 = 1;
               }

               return (boolean)(var10000 != 0);
            }
         }

         var10000 = 1;
      }

      return (boolean)(var10000 != 0);
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      net.minecraft.client.input.KeyEvent var4 = null;
      int var2 = p4.J;
      int var10000 = (this.w() ? 1 : 0);
      if (var2 == 0) {
         label32:
         if (!(var10000 != 0)) {
            label57: {
               label58: {
                  double var7;
                  var10000 = (var7 = this.x() - 0.15) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
                  if (var2 == 0) {
                     if (var10000 <= 0) {
                        break label32;
                     }

                     var4 = var1;
                     if (var2 != 0) {
                        break label58;
                     }

                     var10000 = gk.t(var1);
                  }

                  if (var10000 == 263) {
                     break label57;
                  }

                  var4 = var1;
               }

               var10000 = gk.t(var4);
               if (var2 != 0) {
                  return (boolean)(var10000 != 0);
               }

               if (var10000 != 262) {
                  return super.keyPressed(var1);
               }
            }

            g0 var6 = this.K;
            int var10001 = gk.t(var1);
            if (var2 == 0) {
               var10001 = var10001 == 263 ? -1 : 1;
            }

            var6.N(var10001);
            return true;
         }

         var10000 = 1;
      }

      return (boolean)(var10000 != 0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
