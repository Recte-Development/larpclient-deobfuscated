package com.larpclient;

import java.util.Iterator;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;

public abstract class p_ extends pa implements qd {
   protected final Screen X;
   protected int f;
   protected int r;
   protected int b;
   protected int p;
   private final sk g = new sk(0.0);
   private boolean x;
   private boolean H;
   private long V;
   private double I = 1.0;
   private double D;
   private double A = 1.0;

   protected p_(String var1, Screen var2) {
      super(var1);
      this.X = var2;
   }

   @Override
   public boolean dimAtmosphere() {
      return true;
   }

   protected ao w(String var1, Runnable var2, int var3, int var4, int var5) {
      ao var6 = new ao(var1, "", var2);
      var6.bounds(var3, var4, var5);
      var6.x = 24;
      this.s.add(var6);
      return var6;
   }

   protected void O(int var1, int var2) {
      this.b = Math.min(var1, this.width - 24);
      this.p = Math.min(var2, this.height - 24);
      this.f = (this.width - this.b) / 2;
      this.r = (this.height - this.p) / 2;
   }

   protected void x(GuiGraphicsExtractor var1) {
      com.larpclient.p_ var5 = null;
      int var2 = p4.J;
      boolean var10000 = this.x;
      if (var2 == 0) {
         if (!this.x) {
            this.x = true;
            this.g.r(0.0);
         }

         var10000 = mz.c().a;
      }

      double var3;
      double var10001;
      label31: {
         var3 = var10000 ? this.g.L(1.0, 260) : 1.0;
         if (var2 == 0) {
            if (this.H) {
               var3 = this.A * (1.0 - sk.y.Y.p((System.nanoTime() - this.V) / 1.6E8));
            }

            var5 = this;
            var10001 = var3;
            if (var2 != 0) {
               break label31;
            }

            this.I = var3;
         }

         var5 = this;
         var10001 = mz.c().a ? (1.0 - var3) * 12.0 : 0.0;
      }

      var5.D = var10001;
      var1.pose().pushMatrix();
      var1.pose().translate(0.0F, (float)this.D);
      hm.D(var1, this.f, this.r, this.b, this.p);
      hm.O(var1, this.f, this.r, this.b, this.p, 7, gb.b(-451076058, var3));
   }

   protected void drawControls(GuiGraphicsExtractor var1, int var2, int var3) {
      int var10000 = p4.J;
      Iterator var5 = this.s.iterator();
      int var4 = var10000;

      while (var5.hasNext()) {
         label39: {
            ab var6 = (ab)var5.next();
            ab var8 = var6;
            if (var4 == 0) {
               if (!var6.C) {
                  break label39;
               }

               var8 = var6;
            }

            boolean var9 = var8 instanceof ao;
            if (var4 == 0) {
               if (var9) {
                  ao var7 = (ao)var6;
                  var7.t = this.I;
               }

               var9 = this.H;
            }

            if (var9) {
               var6.J = false;
            }

            var6.render(var1, var2, var3);
         }

         if (var4 != 0) {
            break;
         }
      }
   }

   public void onClose() {
      int var1 = p4.J;
      boolean var10000 = this.H;
      if (var1 == 0) {
         if (this.H) {
            return;
         }

         var10000 = mz.c().a;
      }

      if (!var10000) {
         this.minecraft.gui.setScreen(this.X);
      } else {
         this.H = true;
         this.A = this.I;
         this.V = System.nanoTime();

         for (ab var3 : this.s) {
            var3.J = false;
            if (var1 != 0) {
               break;
            }
         }
      }
   }

   public void tick() {
      int var1 = p4.J;
      byte var10000 = (byte)(this.H ? 1 : 0);
      if (var1 == 0) {
         if (!this.H) {
            return;
         }

         long var2;
         var10000 = (byte)((var2 = System.nanoTime() - this.V - 160000000L) == 0L ? 0 : (var2 < 0L ? -1 : 1));
      }

      if (var10000 >= 0) {
         this.minecraft.gui.setScreen(this.X);
      }
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      int var2 = p4.J;
      int var10000 = (this.x ? 1 : 0);
      if (var2 == 0) {
         if (this.x) {
            double var3;
            var10000 = (var3 = this.I - 0.15) == 0.0 ? 0 : (var3 < 0.0 ? -1 : 1);
            if (var2 != 0) {
               return (boolean)(var10000 != 0);
            }

            if (var10000 > 0) {
               if (var2 != 0) {
                  return this.H;
               }

               if (!this.H) {
                  byte var5 = (byte)(super.keyPressed(var1) ? 1 : 0);
                  if (var2 != 0) {
                     return (boolean)(var5 != 0);
                  }

                  if (var5 == 0) {
                     return false;
                  }
               }
            }
         }

         var10000 = 1;
      }

      return (boolean)(var10000 != 0);
   }

   @Override
   public boolean charTyped(CharacterEvent var1) {
      int var2 = p4.J;
      int var10000 = (this.x ? 1 : 0);
      if (var2 == 0) {
         if (this.x) {
            double var3;
            var10000 = (var3 = this.I - 0.15) == 0.0 ? 0 : (var3 < 0.0 ? -1 : 1);
            if (var2 != 0) {
               return (boolean)(var10000 != 0);
            }

            if (var10000 > 0) {
               if (var2 != 0) {
                  return this.H;
               }

               if (!this.H) {
                  byte var5 = (byte)(super.charTyped(var1) ? 1 : 0);
                  if (var2 != 0) {
                     return (boolean)(var5 != 0);
                  }

                  if (var5 == 0) {
                     return false;
                  }
               }
            }
         }

         var10000 = 1;
      }

      return (boolean)(var10000 != 0);
   }

   private MouseButtonEvent Z(MouseButtonEvent var1) {
      return new MouseButtonEvent(var1.x(), var1.y() - this.D, var1.buttonInfo());
   }

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      int var3 = p4.J;
      int var10000 = (this.x ? 1 : 0);
      if (var3 == 0) {
         if (this.x) {
            double var4;
            var10000 = (var4 = this.I - 0.15) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
            if (var3 != 0) {
               return (boolean)(var10000 != 0);
            }

            if (var10000 > 0) {
               if (var3 != 0) {
                  return this.H;
               }

               if (!this.H) {
                  byte var6 = (byte)(super.mouseClicked(this.Z(var1), var2) ? 1 : 0);
                  if (var3 != 0) {
                     return (boolean)(var6 != 0);
                  }

                  if (var6 == 0) {
                     return false;
                  }
               }
            }
         }

         var10000 = 1;
      }

      return (boolean)(var10000 != 0);
   }

   @Override
   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      int var6 = p4.J;
      boolean var10000 = this.H;
      if (var6 == 0) {
         if (!this.H) {
            var10000 = super.mouseDragged(this.Z(var1), var2, var4);
            if (var6 != 0) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   @Override
   public boolean mouseReleased(MouseButtonEvent var1) {
      return super.mouseReleased(this.Z(var1));
   }

   protected int A(int var1) {
      return (int)Math.round(var1 - this.D);
   }

   protected double K(double var1) {
      return var1 - this.D;
   }

   protected void Q(GuiGraphicsExtractor var1) {
      var1.pose().popMatrix();
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      return this.H;
   }

   protected boolean w() {
      return this.H;
   }

   protected double x() {
      return this.I;
   }
}
