package com.larpclient;

import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public final class bj {
   private static  Identifier q;
   private boolean u;
   private boolean l;
   private boolean v;
   private long e;
   private double h;
   private double o;
   private double j;
   private static  String[] a;
   private static  String[] b;

   public bj(boolean var1) {
      int var10000 = gw.v;
      super();
      int var2 = var10000;
      this.e = -1L;
      boolean var10001 = var1;
      if (var2 == 0) {
         var10001 = !var1;
      }

      this.u = var10001;
   }

   public boolean y() {
      int var1 = gw.v;
      boolean var10000 = this.u;
      if (var1 == 0) {
         var10000 = !this.u;
      }

      return var10000;
   }

   public boolean e() {
      int var1 = gw.v;
      bj var10000 = this;
      if (var1 == 0) {
         if (this.u) {
            return false;
         }

         var10000 = this;
      }

      return var1 != 0 ? var10000.l : !var10000.l;
   }

   public void d(boolean var1) {
      int var2 = gw.v;
      bj var10000 = this;
      if (var2 == 0) {
         if (this.u) {
            return;
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (!var10000.l && var1) {
            this.j = this.h;
            this.l = true;
            gw.a("Menu", "ASCII launch entry accepted at {}s; folding into the spiral exit and revealing native navigation", String.format(Locale.ROOT, "%.2f", this.h));
            return;
         }

         var10000 = this;
      }

      var10000.u = true;
      gw.a("Menu", this.l ? "ASCII launch exit skipped by a second entry gesture" : "ASCII launch entry accepted with reduced motion; native navigation shown at once");
   }

   public void C() {
      this.u = true;
      this.l = false;
   }

   public void m() {
      this.u = false;
      this.l = false;
      this.v = false;
      this.e = -1L;
      this.h = 0.0;
      this.o = 0.0;
      this.j = 0.0;
   }

   public void g(GuiGraphicsExtractor var1, int var2, int var3, boolean var4) {
      long var10000 = 0;
      boolean var21 = false;
      bj var22 = null;
      int var5 = gw.v;
      if (!this.u) {
         Minecraft var6;
         long var7;
         double var19;
         label216: {
            label220: {
               bj var26;
               label221: {
                  var6 = Minecraft.getInstance();
                  var7 = System.nanoTime();
                  var10000 = this.e;
                  long var10001 = 0L;
                  if (var5 == 0) {
                     if (this.e < 0L) {
                        break label220;
                     }

                     var10000 = var7;
                     var26 = this;
                     if (var5 != 0) {
                        break label221;
                     }

                     var10001 = this.e;
                  }

                  if (var10000 < var10001) {
                     break label220;
                  }

                  var10000 = var7;
                  var26 = this;
               }

               if (var5 == 0) {
                  if (var10000 - var26.e > 500000000L) {
                     break label220;
                  }

                  var10000 = var7;
                  var26 = this;
               }

               var19 = (var10000 - var26.e) / 1.0E9;
               break label216;
            }

            var19 = 0.0;
         }

         double var9;
         label198: {
            label223: {
               var9 = var19;
               this.e = var7;
               Minecraft var20 = var6;
               if (var5 == 0) {
                  if (var6.gui.overlay() != null) {
                     break label223;
                  }

                  var20 = var6;
               }

               var21 = var20.isWindowActive();
               if (var5 != 0) {
                  break label198;
               }

               if (var21) {
                  var21 = true;
                  break label198;
               }
            }

            var21 = false;
         }

         label187: {
            boolean var11 = var21;
            if (var5 == 0) {
               if (var11) {
                  var22 = this;
                  if (var5 != 0) {
                     break label187;
                  }

                  if (this.v) {
                     var22 = this;
                     if (var5 != 0) {
                        break label187;
                     }

                     this.h += var9;
                     if (this.l) {
                        this.o += var9;
                     }
                  }
               }

               this.v = var11;
            }

            var22 = this;
         }

         label229: {
            label174:
            if (var5 == 0) {
               if (var22.l) {
                  byte var23 = (byte)(com.larpclient.DecompiledValues.byteValue(var4));
                  if (var5 == 0) {
                     if (var4 == false) {
                        break label229;
                     }

                     var22 = this;
                     if (var5 != 0) {
                        break label174;
                     }

                     double var27;
                     var23 = (byte)((var27 = this.o - 1.16) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1));
                  }

                  if (var23 >= 0) {
                     break label229;
                  }
               }

               var22 = this;
            }

            label160: {
               if (var5 == 0) {
                  if (!var22.l) {
                     var19 = 1.0;
                     break label160;
                  }

                  var22 = this;
               }

               var19 = s5.v(var22.o, (boolean)var4);
            }

            double var12 = var19;
            var1.nextStratum();
            var1.fill(0, 0, var2, var3, (int)Math.round(var12 * 255.0) << 24);
            var1.nextStratum();
            float var14 = (float)Math.min(var2 / 960.0, var3 / 600.0);
            var1.pose().pushMatrix();

            try {
               var1.pose().translate((var2 - 960.0F * var14) / 2.0F, (var3 - 600.0F * var14) / 2.0F);
               var1.pose().scale(var14, var14);
               s5.k var15 = (var1x, var2x, var4x, var6x, var8, var10, var11x) -> {
                  int var12x;
                  int var17;
                  byte var10001x;
                  label91: {
                     var12x = gw.v;
                     var17 = var1x;
                     if (var12x == 0) {
                        if (var1x == ' ') {
                           return;
                        }

                        var17 = var10;
                        var10001x = 24;
                        if (var12x != 0) {
                           break label91;
                        }

                        var17 = var10 >>> 24;
                     }

                     if (var17 == 0) {
                        return;
                     }

                     var17 = var1x;
                     var10001x = 32;
                  }

                  int var13 = var17 - var10001x;
                  var17 = var13;
                  if (var12x == 0) {
                     if (var13 < 0) {
                        return;
                     }

                     var17 = var13;
                  }

                  if (var17 < 95) {
                     var1.pose().pushMatrix();

                     try {
                        var1.pose().translate((float)(var2x - var6x / 2.0), (float)(var4x - var8 / 2.0));
                        var1.pose().scale((float)(var6x / 24.0), (float)(var8 / 40.0));
                        float var10005 = var13 % 16 * 24;
                        int var10006 = var13 / 16;
                        byte var10007 = 40;
                        if (var12x == 0) {
                           var10006 *= 40;
                           var10007 = (byte)(var11x ? 240 : 0);
                        }

                        var1.blit(RenderPipelines.GUI_TEXTURED, q, 0, 0, var10005, var10006 + var10007, 24, 40, 24, 40, 384, 480, var10);
                     } finally {
                        var1.pose().popMatrix();
                     }
                  }
               };
               bj var25 = this;
               if (var5 == 0) {
                  if (this.l) {
                     s5.t(this.j, this.o, (boolean)var4, 1.0, var15);
                     if (var5 == 0) {
                        return;
                     }
                  }

                  var25 = this;
               }

               s5.V(var25.h, (boolean)var4, 1.0, var15);
            } finally {
               var1.pose().popMatrix();
            }

            return;
         }

         this.u = true;
         gw.a("Menu", "ASCII launch exit finished; native navigation uncovered");
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
