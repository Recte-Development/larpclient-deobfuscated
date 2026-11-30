package com.larpclient;

import java.util.function.Consumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

public final class ao extends ab {
   public final String K;
   public final String v;
   private final Runnable F;
   private final sk l = new sk(0.0);
   private final sk c = new sk(0.0);
   private final sk D = new sk(0.0);
   private final sk Z = new sk(0.0);
   private k0.h L = new k0.h(1.0, 0.0);
   public boolean B;
   public double g;
   public Consumer<GuiGraphicsExtractor> U;
   public boolean z;
   public boolean E;
   public double t = 1.0;
   private long d;

   public ao(String var1, String var2, Runnable var3) {
      this.K = var1;
      this.v = var2;
      this.F = var3;
   }

   @Override
   public void render(GuiGraphicsExtractor var1, int var2, int var3) {
      double var20 = 0;
      double var18 = 0;

      ao var17 = null;
      ao var22 = null;
      int var4 = p4.J;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.C));
      if (var4 == 0) {
         if (!this.C) {
            return;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(mz.c().a));
      }

      boolean var5;
      label267: {
         label271: {
            label272: {
               var5 = com.larpclient.DecompiledValues.bool(var10000);
               var10000 = (com.larpclient.DecompiledValues.integer(var5));
               if (var4 == 0) {
                  if (var5) {
                     double var23;
                     label246: {
                        label274: {
                           ao var10001 = this;
                           if (var4 == 0) {
                              if (this.contains(var2, var3)) {
                                 break label274;
                              }

                              var10001 = this;
                           }

                           label243: {
                              if (var4 == 0) {
                                 if (!var10001.G) {
                                    break label243;
                                 }

                                 var10001 = this;
                              }

                              if (var10001.S) {
                                 break label274;
                              }
                           }

                           var23 = 0.0;
                           break label246;
                        }

                        var23 = 1.0;
                     }

                     var18 = this.l.L(var23, 140);
                     break label267;
                  }

                  var17 = this;
                  if (var4 != 0) {
                     break label272;
                  }

                  var10000 = (com.larpclient.DecompiledValues.integer(this.contains(var2, var3)));
               }

               if (com.larpclient.DecompiledValues.bool(var10000)) {
                  break label271;
               }

               var17 = this;
            }

            label258: {
               if (var4 == 0) {
                  if (!var17.G) {
                     break label258;
                  }

                  var17 = this;
               }

               if (var17.S) {
                  break label271;
               }
            }

            var18 = 0.0;
            break label267;
         }

         var18 = 1.0;
      }

      double var6;
      double var8;
      label230: {
         var6 = var18;
         var8 = var5 ? this.c.L(System.nanoTime() < this.d ? 1.0 : 0.0, 90) : 0.0;
         var10000 = (com.larpclient.DecompiledValues.integer(var5));
         if (var4 == 0) {
            if (var5) {
               var20 = this.D.L(this.z ? 1.0 : 0.0, 220);
               break label230;
            }

            var10000 = (com.larpclient.DecompiledValues.integer(this.z));
         }

         var20 = com.larpclient.DecompiledValues.bool(var10000 ? 1.0 : 0.0);
      }

      double var10 = var20;
      this.L = k0.L(var6, var8, this.g, var5, this.B);
      var10000 = (com.larpclient.DecompiledValues.integer(this.E));
      if (var4 == 0) {
         var10000 = this.E ? -24915 : mk.a;
      }

      int var12 = var10000;
      var1.pose().pushMatrix();

      try {
         var1.pose().translate(this.H + this.y / 2.0F, (float)(this.p + this.x / 2.0 + this.L.offsetY()));
         var1.pose().scale((float)this.L.scale(), (float)this.L.scale());
         var1.pose().translate(-this.H - this.y / 2.0F, -this.p - this.x / 2.0F);
         int var10007 = (com.larpclient.DecompiledValues.integer(this.E));
         if (var4 == 0) {
            var10007 = this.E ? -24915 : mk.W;
         }

         hm.O(var1, this.H, this.p, this.y, this.x, 5, gb.b(gb.o(-987684056, gb.n(var10007, 0.45), Math.max(var10 * 0.55, var6 * 0.6 + var8 * 0.2)), this.t));
         var22 = this;
         label217:
         if (var4 == 0) {
            if (this.G) {
               var22 = this;
               if (var4 != 0) {
                  break label217;
               }

               if (this.S) {
                  hm.H(var1, this.H, this.p, this.y, this.x, gb.b(mk.W, this.t));
               }
            }

            var22 = this;
         }

         if (var4 == 0) {
            if (var22.U != null) {
               this.U.accept(var1);
               if (var4 == 0) {
                  return;
               }
            }

            var22 = this;
         }

         if (!var22.v.isEmpty()) {
            Identifier var24 = p9.K(this.v);
            int var10002 = this.H + (this.y - 14) / 2;
            int var10003 = this.p;
            int var10004 = this.x - 14;
            byte var10005 = 2;
            if (var4 == 0) {
               var10003 = this.p + var10004 / 2;
               var10004 = 14;
               var10005 = (byte)(this.J ? var12 : mk.d);
            }

            p9.u(var1, var24, var10002, var10003, var10004, gb.b(var10005, this.t));
            if (var4 == 0) {
               return;
            }
         }

         String var25 = ri.u(this.K, this.y - 12);
         int var26 = this.H;
         int var27 = this.y;
         byte var28 = 2;
         if (var4 == 0) {
            var26 = this.H + this.y / 2;
            var27 = this.p + (this.x - 9) / 2;
            var28 = (byte)(this.J ? var12 : mk.d);
         }

         ri.M(var1, var25, var26, var27, gb.b(var28, this.t));
      } finally {
         var1.pose().popMatrix();
      }
   }

   @Override
   public boolean contains(double var1, double var3) {
      return super.contains(this.L.localX(var1, this.H + this.y / 2.0), this.L.localY(var3, this.p + this.x / 2.0));
   }

   public void j(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
      double var18 = 0;
      int var6 = p4.J;
      byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(this.C));
      if (var6 == 0) {
         if (!this.C) {
            return;
         }

         var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(mz.c().a));
      }

      byte var7;
      var7 = var10000;
      var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(this.contains(var2, var3)));
      label67:
      if (var6 == 0) {
         label58:
         if (var10000 == 0) {
            label72: {
               ao var16 = this;
               if (var6 == 0) {
                  if (!this.G) {
                     break label72;
                  }

                  var16 = this;
               }

               var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(var16.S));
               if (var6 != 0) {
                  break label67;
               }

               if (var16.S) {
                  break label58;
               }
            }

            var10000 = 0;
            break label67;
         }

         var10000 = 1;
      }

      label51: {
         byte var8 = var10000;
         var10000 = var7;
         if (var6 == 0) {
            if (var7 != 0) {
               double var10001 = var8 != 0 ? 1.0 : 0.0;
               byte var10002 = var8;
               if (var6 == 0) {
                  var10002 = (byte)(var8 != 0 ? 160 : 100);
               }

               var18 = this.Z.L(var10001, var10002);
               break label51;
            }

            var10000 = var8;
         }

         var18 = var10000 != 0 ? 1.0 : 0.0;
      }

      double var9 = var18;
      if (!(var9 < 0.01)) {
         String var11 = ri.u(this.K, var4 - 20);
         int var12 = ri.a(var11) + 14;
         int var13 = Math.clamp(this.H + this.y / 2 - var12 / 2, 4, Math.max(4, var4 - var12 - 4));
         int var14 = Math.clamp(this.p - 23 + (int)Math.round(this.L.offsetY() + (1.0 - var9) * 4.0), 4, Math.max(4, var5 - 24));
         hm.O(var1, var13, var14, var12, 19, 4, gb.b(-283567328, var9));
         ri.G(var1, var11, var13 + 7, var14 + 5, gb.b(mk.a, var9));
      }
   }

   @Override
   public boolean click(double var1, double var3, int var5) {
      int var6 = p4.J;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.contains(var1, var3)));
      if (var6 == 0) {
         label20:
         if (com.larpclient.DecompiledValues.bool(var10000)) {
            var10000 = var5;
            if (var6 == 0) {
               if (var5 != 0) {
                  break label20;
               }

               this.d = System.nanoTime() + 90000000L;
               this.F.run();
               var10000 = 1;
            }

            return com.larpclient.DecompiledValues.bool(var10000);
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   @Override
   public boolean key(int var1) {
      int var2 = p4.J;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.C));
      if (var2 == 0) {
         if (this.C) {
            if (var2 != 0) {
               return this.J;
            }

            if (this.J) {
               if (var2 != 0) {
                  return this.G;
               }

               label25:
               if (this.G) {
                  var10000 = var1;
                  if (var2 == 0) {
                     if (var1 != 257) {
                        if (var2 != 0) {
                           return com.larpclient.DecompiledValues.bool(var1);
                        }

                        if (var1 != 32) {
                           break label25;
                        }
                     }

                     this.d = System.nanoTime() + 90000000L;
                     this.F.run();
                     var10000 = 1;
                  }

                  return com.larpclient.DecompiledValues.bool(var10000);
               }
            }
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }
}
