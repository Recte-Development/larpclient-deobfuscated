package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import java.util.Optional;
import java.util.SplittableRandom;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;

public final class jw {
   public static final int l = 288;
   static final double i = 0.85;
   static final double U = 72.25;
   static final double n = 102.0;
   public static final float f = 0.24F;
   static final double a = 0.5294117647058824;
   static final double r = 0.23529411764705885;
   static final double z = 0.7058823529411765;
   static final double m = 0.29411764705882354;
   static final double s = 0.6375;
   static final double y = 0.7224999999999999;
   static final double J = 0.255;
   static final double v = 1.1560000000000001;
   static final double S = 1.5895000000000001;
   static final double p = 0.34;
   static final double B = 0.19;
   static final double Z = 0.1;
   static final double M = 0.06;
   static final double o = 0.1;
   static final double t = 0.05;
   public static final double Y = 1.15;
   public static final double V = 1.1;
   static final double T = 0.5;
   public static final double K = 0.25;
   private final double[] D = new double[288];
   private final double[] x = new double[288];
   private final double[] b = new double[288];
   private final double[] L = new double[288];
   private final double[] e = new double[288];
   private final double[] G = new double[288];
   private final float[] X = new float[288];
   private final float[] P = new float[288];
   private final float[] O = new float[288];
   private final float[] A = new float[288];
   private final float[] I = new float[288];
   private final boolean[] H = new boolean[288];
   private final SplittableRandom j;
   private int N;
   private double u = Double.NaN;
   private double k;
   private double C;
   private double W;
   private double g;
   private double h;
   private double E;
   private double c;
   private double F;
   public final Matrix4f d = new Matrix4f();
   public long w = -1L;

   public jw(long var1) {
      this.j = new SplittableRandom(var1);
   }

   public int z() {
      return this.N;
   }

   public void n() {
      this.N = 0;
      this.u = Double.NaN;
      this.k = this.C = this.E = this.c = this.F = 0.0;
   }

   public static double R(double var0, double var2) {
      double var4 = 0.85;
      double var6 = 0.9774999999999999;
      return (var6 * var4 + 0.7947500000000001 * var4 * var4) * var2 * var0 + 0.08360000000000001 * var0;
   }

   public void f(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17) {
      jw var70 = null;
      double var20 = var1 - this.u;
      int var19 = __$h.e;
      double var22 = (var3 - this.W) * (var3 - this.W) + (var5 - this.g) * (var5 - this.g) + (var7 - this.h) * (var7 - this.h);
      if (var19 == 0) {
         label157:
         if (var20 >= 0.0) {
            double var10000;
            label171: {
               var10000 = var20;
               double var10001 = 0.25;
               if (var19 == 0) {
                  if (var20 > 0.25) {
                     break label157;
                  }

                  var10000 = var22;
                  if (var19 != 0) {
                     break label171;
                  }

                  var10001 = 4.0;
               }

               if (var10000 > var10001) {
                  break label157;
               }

               var10000 = var20;
            }

            if (var19 == 0) {
               if (var10000 == 0.0) {
                  return;
               }

               var10000 = var20;
            }

            float var24 = (float)var10000;
            double var25 = 1.0 - Math.exp(-var20 * 12.0);
            this.E = this.E + ((var3 - this.W) / var20 - this.E) * var25;
            this.c = this.c + ((var5 - this.g) / var20 - this.c) * var25;
            this.F = this.F + ((var7 - this.h) / var20 - this.F) * var25;
            double var27 = Math.exp(-2.125 * var20);
            int var29 = 0;

            label147: {
               while (true) {
                  if (var29 < this.N) {
                     jw var67 = this;
                     if (var19 == 0) {
                        this.X[var29] = this.X[var29] + var24;
                        if (var19 != 0) {
                           break;
                        }

                        if (this.X[var29] >= this.P[var29]) {
                           this.N(var29);
                           if (var19 == 0) {
                              continue;
                           }
                        }

                        var67 = this;
                     }

                     double var30 = (var67.H[var29] ? 1.5895000000000001 : 1.1560000000000001) * var17 * var15 * var20;
                     double var32 = this.L[var29] * var9 + this.e[var29] * var11 + this.G[var29] * var13 + var30;
                     this.L[var29] = (this.L[var29] - var9 * (var32 - var30)) * var27 + var9 * var32;
                     this.e[var29] = (this.e[var29] - var11 * (var32 - var30)) * var27 + var11 * var32;
                     this.G[var29] = (this.G[var29] - var13 * (var32 - var30)) * var27 + var13 * var32;
                     this.D[var29] = this.D[var29] + this.L[var29] * var20;
                     this.x[var29] = this.x[var29] + this.e[var29] * var20;
                     this.b[var29] = this.b[var29] + this.G[var29] * var20;
                     this.A[var29] = this.A[var29] + this.I[var29] * var24;
                     var29++;
                     if (var19 == 0) {
                        continue;
                     }
                  }

                  var10000 = var11;
                  if (var19 != 0) {
                     break label147;
                  }

                  if (Math.abs(var11) < 0.9) {
                     var10000 = 0.0;
                     break label147;
                  }
                  break;
               }

               var10000 = 1.0;
            }

            double var63 = var10000;
            var10000 = var11;
            if (var19 == 0) {
               var10000 = Math.abs(var11) < 0.9 ? 1.0 : 0.0;
            }

            double var31 = var10000;
            double var33 = var31 * var13 - 0.0 * var11;
            double var35 = 0.0 * var9 - var63 * var13;
            double var37 = var63 * var11 - var31 * var9;
            double var39 = Math.sqrt(var33 * var33 + var35 * var35 + var37 * var37);
            var33 /= var39;
            var35 /= var39;
            var37 /= var39;
            double var41 = var11 * var37 - var13 * var35;
            double var43 = var13 * var33 - var9 * var37;
            double var45 = var9 * var35 - var11 * var33;
            this.k += 72.25 * var20;
            this.C += 102.0 * var20;

            label127: {
               while (true) {
                  double var75;
                  label124: {
                     if (!(this.k >= 1.0)) {
                        var70 = this;
                        if (var19 != 0) {
                           break label127;
                        }

                        var10000 = this.C;
                        var75 = 1.0;
                        if (var19 != 0) {
                           break label124;
                        }

                        if (!(this.C >= 1.0)) {
                           break;
                        }
                     }

                     var10000 = this.C;
                     var75 = this.k;
                  }

                  double var77;
                  int var72 = (var77 = var10000 - var75) == 0.0 ? 0 : (var77 < 0.0 ? -1 : 1);
                  if (var19 == 0) {
                     var72 = var72 >= 0 ? 1 : 0;
                  }

                  int var47;
                  label114: {
                     label113: {
                        var47 = var72;
                        if (var19 == 0) {
                           if (var47 == 0) {
                              break label113;
                           }

                           this.C--;
                        }

                        if (var19 == 0) {
                           break label114;
                        }
                     }

                     this.k--;
                  }

                  jw var73 = this;
                  if (var19 == 0) {
                     if (this.N == 288) {
                        continue;
                     }

                     var73 = this;
                  }

                  double var48 = var73.j.nextDouble();
                  double var50 = (var47 != 0 ? 0.06 : 0.1) * var15 * Math.sqrt(this.j.nextDouble());
                  double var52 = this.j.nextDouble() * Math.PI * 2.0;
                  double var54 = Math.cos(var52);
                  double var56 = Math.sin(var52);
                  double var58 = ((var47 != 0 ? 0.7224999999999999 : 0.6375) + this.j.nextDouble() * 0.255) * var17 * var15;
                  double var60 = (var47 != 0 ? 0.05 : 0.1) * var15 * this.j.nextDouble();
                  int var62 = this.N++;
                  this.H[var62] = (var47 != 0);
                  this.D[var62] = this.W + (var3 - this.W) * var48 + (var33 * var54 + var41 * var56) * var50;
                  this.x[var62] = this.g + (var5 - this.g) * var48 + (var35 * var54 + var43 * var56) * var50;
                  this.b[var62] = this.h + (var7 - this.h) * var48 + (var37 * var54 + var45 * var56) * var50;
                  this.L[var62] = var9 * var58 + (var33 * var54 + var41 * var56) * var60 + this.E * 0.5;
                  this.e[var62] = var11 * var58 + (var35 * var54 + var43 * var56) * var60 + this.c * 0.5;
                  this.G[var62] = var13 * var58 + (var37 * var54 + var45 * var56) * var60 + this.F * 0.5;
                  this.P[var62] = (float)(
                     var47 != 0
                        ? 0.7058823529411765 + this.j.nextDouble() * 0.29411764705882354
                        : 0.5294117647058824 + this.j.nextDouble() * 0.23529411764705885
                  );
                  float[] var74 = this.X;
                  int var76 = var62;
                  double var10002 = 1.0;
                  if (var19 == 0) {
                     this.X[var62] = (float)((1.0 - var48) * var20);
                     var74 = this.O;
                     var76 = var62;
                     var10002 = var47 != 0 ? 0.19 : 0.34;
                  }

                  var74[var76] = (float)(var10002 * var15 * (0.8 + this.j.nextDouble() * 0.4));
                  this.A[var62] = (float)(this.j.nextDouble() * Math.PI * 2.0);
                  this.I[var62] = (float)((this.j.nextDouble() - 0.5) * 3.0 * 0.85);
                  if (var19 != 0) {
                     break;
                  }
               }

               this.u = var1;
               this.W = var3;
               this.g = var5;
               var70 = this;
            }

            var70.h = var7;
            return;
         }

         this.n();
         this.u = var1;
         this.W = var3;
         this.g = var5;
         this.h = var7;
      }
   }

   private void N(int var1) {
      int var2 = --this.N;
      this.D[var1] = this.D[var2];
      this.x[var1] = this.x[var2];
      this.b[var1] = this.b[var2];
      this.L[var1] = this.L[var2];
      this.e[var1] = this.e[var2];
      this.G[var1] = this.G[var2];
      this.X[var1] = this.X[var2];
      this.P[var1] = this.P[var2];
      this.O[var1] = this.O[var2];
      this.A[var1] = this.A[var2];
      this.I[var1] = this.I[var2];
      this.H[var1] = this.H[var2];
   }

   public void O(jw.b var1, boolean var2, int var3, int var4, double var5) {
      this.w(var1, var2, var3, var4, com.larpclient.loader.u0.b.k.e, var5);
   }

   public void w(jw.b var1, boolean var2, int var3, int var4, int var5, double var6) {
      double var26 = 0;
      double var25 = 0;
      int var10000 = __$h.e;
      int var9 = gb.o(var3, var5, 0.45);
      int var8 = var10000;
      int var10 = gb.o(var4, -1, 0.4);
      int var11 = gb.o(var4, var3, 0.55);
      int var12 = 0;

      while (var12 < this.N) {
         label88: {
            jw var21 = this;
            if (var8 == 0) {
               if (this.H[var12] != var2) {
                  break label88;
               }

               var21 = this;
            }

            double var15;
            double var17;
            int var19;
            label89: {
               double var13;
               label73: {
                  label90: {
                     var13 = Math.clamp(var21.X[var12] / this.P[var12], 0.0F, 1.0F);
                     int var22 = (var2 ? 1 : 0);
                     if (var8 == 0) {
                        if (var2 != false) {
                           label67: {
                              var15 = 1.0 - 0.65 * var13;
                              var17 = t(var13, 0.12) * (1.0 - t(var13 - 0.35, 0.65)) * 0.55;
                              double var29;
                              var22 = (var29 = var13 - 0.45) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
                              if (var8 == 0) {
                                 if (var22 < 0) {
                                    var22 = gb.o(var10, var4, var13 / 0.45);
                                    break label67;
                                 }

                                 var22 = var4;
                              }

                              var22 = gb.o(var22, var11, (var13 - 0.45) / 0.55);
                           }

                           var19 = var22;
                           if (var8 == 0) {
                              break label89;
                           }
                        }

                        var25 = var13;
                        if (var8 != 0) {
                           break label90;
                        }

                        double var30;
                        var22 = (var30 = var13 - 0.15) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
                     }

                     if (var22 < 0) {
                        var26 = 0.55 + 0.45 * var13 / 0.15;
                        break label73;
                     }

                     var25 = 1.0;
                  }

                  var26 = var25 - 0.7 * (var13 - 0.15) / 0.85;
               }

               label53: {
                  var15 = var26;
                  var17 = t(var13, 0.14) * (1.0 - t(var13 - 0.5, 0.5)) * 0.9;
                  double var31;
                  var10000 = (var31 = var13 - 0.5) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
                  if (var8 == 0) {
                     if (var10000 < 0) {
                        var10000 = var3;
                        break label53;
                     }

                     var10000 = var3;
                  }

                  var10000 = gb.o(var10000, var9, (var13 - 0.5) / 0.5);
               }

               var19 = var10000;
            }

            int var20 = (int)Math.round(Math.clamp(var17 * var6, 0.0, 1.0) * 255.0);
            if (var20 != 0) {
               double var10001 = this.D[var12];
               double var10002 = this.x[var12];
               double var10003 = this.b[var12];
               double var10004 = this.O[var12];
               double var10005 = var15;
               if (var8 == 0) {
                  var10004 *= var15;
                  var10005 = var2 != false ? 1.1 : 1.15;
               }

               var1.m(var10001, var10002, var10003, var10004, var10005, this.A[var12], var20 << 24 | var19 & 16777215);
            }
         }

         var12++;
         if (var8 != 0) {
            break;
         }
      }
   }

   static double t(double var0, double var2) {
      double var4 = Math.clamp(var0 / var2, 0.0, 1.0);
      return var4 * var4 * (3.0 - 2.0 * var4);
   }

   public static RenderType N(boolean var0) {
      E();
      return var0 ? ((jw.e)null).I : ((jw.e)null).w;
   }

   public static RenderType S() {
      E();
      return ((jw.e)null).D;
   }

   private static void E() {
      int var0 = __$h.e;
      long var10000 = ((jw.e)null).i;
      if (var0 == 0) {
         if (((jw.e)null).i == com.larpclient.bk.U) {
            return;
         }

         com.larpclient.bg.V(((jw.e)null).U);
         com.larpclient.bg.V(((jw.e)null).j);
         com.larpclient.bg.V(((jw.e)null).s);
         var10000 = com.larpclient.bk.U;
      }

      ((jw.e)null).i = var10000;
   }

   @FunctionalInterface
   public interface b {
      void m(double var1, double var3, double var5, double var7, double var9, double var11, int var13);
   }

   private static final class e {
      static Identifier W;
      static RenderPipeline U;
      static RenderPipeline j;
      static RenderType w;
      static RenderType I;
      static RenderPipeline s;
      static RenderType D;
      private static long i;
      private static  String[] a;
      private static  String[] b;

      private static RenderPipeline b(String var0, BlendFunction var1) {
         return RenderPipeline.builder(new Snippet[]{RenderPipelines.GUI_TEXTURED_SNIPPET})
            .withLocation(Identifier.fromNamespaceAndPath(a(10604, 11132), var0))
            .withFragmentShader(Identifier.fromNamespaceAndPath(a(10604, 11132), a(10602, -2710)))
            .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
            .withColorTargetState(new ColorTargetState(var1))
            .withCull(false)
            .build();
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
