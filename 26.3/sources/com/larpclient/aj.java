package com.larpclient;

import java.util.function.BooleanSupplier;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class aj extends ab {
   private final BooleanSupplier O;
   private final Runnable N;
   private final sk V;
   private final sk g = new sk(0.0);
   private final sk L = new sk(0.0);
   private long W;
   private am w;
   private boolean m;
   private static  String[] a;
   private static  String[] b;

   public aj(BooleanSupplier var1, Runnable var2) {
      this.O = var1;
      this.N = var2;
      this.V = new sk(var1.getAsBoolean() ? 1.0 : 0.0);
   }

   public void j(am var1) {
      this.w = var1;
      this.bounds(var1.H + var1.y - 62, var1.p + (var1.x - 22) / 2, 22);
      this.x = 22;
      this.C = var1.C;
      this.J = var1.J;
   }

   public void q(am var1) {
      this.w = var1;
      this.m = true;
      this.bounds(var1.H + 5, var1.p + (var1.x - 18) / 2, 18);
      this.x = 18;
      this.C = var1.C;
      this.J = var1.J;
   }

   public String w() {
      return this.O.getAsBoolean() ? "Remove from favorites" : "Add to favorites";
   }

   @Override
   public void render(GuiGraphicsExtractor var1, int var2, int var3) {
      com.larpclient.b0 var23 = null;
      int var28 = 0;
      int var30 = 0;
      float var25 = 0;

      double var27 = 0;
      double var32 = 0;
      boolean var4 = ab.j;
      aj var10000 = this;
      if (!var4) {
         if (!this.C) {
            return;
         }

         var10000 = this;
      }

      double var5;
      double var35;
      label307: {
         label313: {
            var5 = var10000.V.L(this.O.getAsBoolean() ? 1.0 : 0.0, 160);
            aj var10001 = this;
            if (!var4) {
               if (this.contains(var2, var3)) {
                  break label313;
               }

               var10001 = this;
            }

            label304: {
               if (!var4) {
                  if (!var10001.G) {
                     break label304;
                  }

                  var10001 = this;
               }

               if (var10001.S) {
                  break label313;
               }
            }

            var35 = 0.0;
            break label307;
         }

         var35 = 1.0;
      }

      double var7;
      double var9;
      label291: {
         var7 = this.g.L(var35, 160);
         var9 = this.L.L(System.nanoTime() < this.W ? 1.0 : 0.0, 100);
         var10000 = this;
         if (!var4) {
            if (this.w == null) {
               var23 = b0.at(0.0, 0.0, mk.W);
               break label291;
            }

            var10000 = this;
         }

         var23 = var10000.w.C();
      }

      b0 var11;
      label285: {
         var11 = var23;
         var10000 = this;
         if (!var4) {
            if (this.w == null) {
               var25 = 0.0F;
               break label285;
            }

            var10000 = this;
         }

         var25 = var10000.w.X();
      }

      float var12 = var25;
      var1.pose().pushMatrix();

      try {
         label275: {
            label274: {
               label315: {
                  label316: {
                     var1.pose().translate(0.0F, -var12);
                     byte var26 = (byte)(com.larpclient.DecompiledValues.byteValue(this.m));
                     if (!var4) {
                        if (this.m) {
                           byte var19;
                           int var20;
                           int var21;
                           label235: {
                              label234: {
                                 label233: {
                                    var19 = 10;
                                    var20 = this.H + (this.y - var19) / 2;
                                    var21 = this.p + (this.x - var19) / 2;
                                    var32 = var7;
                                    var35 = 0.001;
                                    if (!var4) {
                                       if (var7 > 0.001) {
                                          break label233;
                                       }

                                       var32 = var9;
                                       if (var4) {
                                          break label235;
                                       }

                                       var35 = 0.001;
                                    }

                                    if (!(var32 > var35)) {
                                       break label234;
                                    }
                                 }

                                 bo.a(var1, this.H, this.p, this.y, this.x, this.y / 2.0F, gb.n(mk.a, var7 * 0.06 + var9 * 0.06));
                              }

                              p9.u(var1, p9.K("star"), var20, var21, var19, gb.o(mk.d, mk.a, var7 * 0.7));
                              var32 = var5;
                           }

                           label320: {
                              double var37;
                              int var33 = (var37 = var32 - 0.001) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
                              if (!var4) {
                                 if (var33 > 0) {
                                    p9.u(var1, p9.K("star-filled"), var20, var21, var19, gb.b(mk.r(this.H, mk.xf), var5));
                                 }

                                 var10000 = this;
                                 if (var4) {
                                    break label320;
                                 }

                                 var33 = (com.larpclient.DecompiledValues.integer(this.G));
                              }

                              if (var33 == 0) {
                                 return;
                              }

                              var10000 = this;
                           }

                           if (var10000.S) {
                              hm.B(var1, this.H, this.p, this.y, this.x, this.y / 2);
                           }

                           return;
                        }

                        var27 = var7;
                        if (var4) {
                           break label316;
                        }

                        double var38;
                        var26 = (byte)((var38 = var7 - 0.001) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1));
                     }

                     if (var26 > 0) {
                        break label315;
                     }

                     var27 = var9;
                  }

                  double var39;
                  var28 = (var39 = var27 - 0.001) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
                  if (var4) {
                     break label275;
                  }

                  if (var28 <= 0) {
                     break label274;
                  }
               }

               hm.O(var1, this.H, this.p, this.y, this.x, mk.v, gb.n(var11.title(), var7 * 0.07 + var9 * 0.07));
            }

            var28 = this.H + (this.y - 11) / 2;
         }

         int var13;
         int var14;
         label253: {
            var13 = var28;
            var14 = this.p + (this.x - 11) / 2;
            int var15 = gb.o(var11.subtitle(), var11.title(), var7 * 0.5);
            p9.u(var1, p9.K("star"), var13, var14, 11, var15);
            double var29 = var5;
            if (!var4) {
               if (var5 > 0.001) {
                  var30 = mk.W;
                  if (var4) {
                     break label253;
                  }

                  if (b0.contrast(mk.W, var11.background()) < 3.0) {
                     p9.u(var1, p9.K("star"), var13 - 1, var14 - 1, 13, var15);
                  }
               }

               var29 = var5;
            }

            double var40;
            var30 = (var40 = var29 - 0.001) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
         }

         label322: {
            if (!var4) {
               if (var30 > 0) {
                  p9.u(var1, p9.K("star-filled"), var13, var14, 11, gb.b(mk.W | 0xFF000000, var5));
               }

               var10000 = this;
               if (var4) {
                  break label322;
               }

               var30 = (this.G ? 1 : 0);
            }

            if (var30 == 0) {
               return;
            }

            var10000 = this;
         }

         if (var10000.S) {
            hm.B(var1, this.H, this.p, this.y, this.x, 4);
         }
      } finally {
         var1.pose().popMatrix();
      }
   }

   public void U(GuiGraphicsExtractor var1, int var2, int var3) {
      String var4 = ri.G(this.w(), var2 - 22);
      int var5 = ri.J(var4) + 14;
      int var6 = Math.clamp(this.H + this.y / 2 - var5 / 2, 4, Math.max(4, var2 - var5 - 4));
      int var7 = Math.clamp(this.p - 23, 4, Math.max(4, var3 - 23));
      hm.O(var1, var6, var7, var5, 19, 4, mk.l);
      ri.N(var1, var4, var6 + 7, var7 + 5, mk.a);
   }

   private void v() {
      this.W = System.nanoTime() + 110000000L;
      this.N.run();
      bf.b(bf.z.x);
   }

   @Override
   public boolean click(double var1, double var3, int var5) {
      boolean var6 = ab.j;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.contains(var1, var3)));
      if (!var6) {
         label20:
         if (com.larpclient.DecompiledValues.bool(var10000)) {
            var10000 = var5;
            if (!var6) {
               if (var5 != 0) {
                  break label20;
               }

               this.v();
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
      boolean var2 = ab.j;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.C));
      if (!var2) {
         if (this.C) {
            if (var2) {
               return this.J;
            }

            if (this.J) {
               if (var2) {
                  return this.G;
               }

               label25:
               if (this.G) {
                  var10000 = var1;
                  if (!var2) {
                     if (var1 != 257) {
                        if (var2) {
                           return com.larpclient.DecompiledValues.bool(var1);
                        }

                        if (var1 != 32) {
                           break label25;
                        }
                     }

                     this.v();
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

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
