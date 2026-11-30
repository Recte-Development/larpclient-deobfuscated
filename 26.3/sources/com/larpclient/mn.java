package com.larpclient;

import java.util.Arrays;

final class mn {
   static final double S = 1.15;
   static final double yS = 0.85;
   static final float yl = 0.35F;
   private static final double[][] o = new double[][]{
      {-0.25, -0.85}, {0.25, -0.85}, {-0.5, -0.33}, {0.5, -0.33}, {-0.5, 0.38}, {0.5, 0.38}, {-0.25, 1.15}, {0.25, 1.15}
   };
   static final double n = 0.004166666666666667;
   private static final double y = 30.0;
   private static final double O = 0.6;
   private static final double U = 34.0;
   private static final double c = 22.0;
   private static final double i = 4.2;
   private static final double D = 0.75;
   private static final double P = 1.8;
   private static final double E = 60.0;
   private static final double L = 0.8;
   private static final double m = 6.0;
   private static final double K = 0.32;
   private static final double w = 0.45;
   private static final double Y = 0.6;
   private static final double y8 = 3.0;
   private static final double yg = 5.6;
   private static final double ym = 20.0;
   private static final double T = 16.0;
   private static final double yz = 0.22;
   private static final double q = 0.5;
   private static final double l = 0.55;
   private static final double k = 0.62;
   private static final double yE = 0.7;
   private static final double V = 2.2;
   private p4.b Z;
   private double J;
   private double M;
   private double j;
   private double yj;
   private double yd;
   private double yQ;
   private double p;
   private double z;
   private double yy;
   private double g;
   private double e;
   private double b;
   private double W;
   private double yc;
   private double f;
   private double B;
   private double F;
   private double u;
   private double yJ;
   private double C;
   private double r;
   private double h;
   private double R;
   private double a;
   private double y6;
   private double v;
   private double y9;
   private double Q;
   private double A;
   private double H;
   private double I;
   private double X;
   private double N;
   private double y1;
   private boolean s;
   private boolean t;
   private boolean yK;
   private boolean x;
   private float d;
   private final double[] yF = new double[10];
   private final double[] G = new double[10];

   mn(double var1, double var3, double var5) {
      this.J = var1;
      this.M = var3;
      this.v = var5;
   }

   p4.b T() {
      return this.Z;
   }

   boolean T$Z() {
      return this.Z == p4.b.F;
   }

   void S(double var1, double var3, double var5) {
      mn var16;
      label31: {
         double var8 = (var1 - this.J) / var5;
         int var7 = p4.J;
         double var10 = (var3 - this.M) / var5;
         double var12 = Math.cos(this.yd);
         double var14 = Math.sin(this.yd);
         this.p = var8 * var12 + var10 * var14;
         this.z = -var8 * var14 + var10 * var12;
         this.yy = this.e = var1;
         this.g = this.b = var3;
         this.W = this.yc = 0.0;
         p4.b var10000 = this.Z;
         if (var7 == 0) {
            label26: {
               if (this.Z != p4.b.R) {
                  var16 = this;
                  if (var7 != 0) {
                     break label26;
                  }

                  if (this.Z != p4.b.h) {
                     this.j = this.yj = this.yQ = 0.0;
                  }
               }

               var16 = this;
            }

            if (var7 != 0) {
               break label31;
            }

            var10000 = var16.Z;
         }

         if (var10000 == p4.b.h) {
            this.yj = this.yQ = 0.0;
         }

         this.C = this.yJ = 0.0;
         var16 = this;
      }

      var16.h(p4.b.F);
   }

   void z(double var1, double var3) {
      this.yy = var1;
      this.g = var3;
   }

   boolean y() {
      int var1 = p4.J;
      mn var10000 = this;
      if (var1 == 0) {
         if (this.Z != p4.b.F) {
            return false;
         }

         var10000 = this;
      }

      var10000.h(p4.b.R);
      return true;
   }

   boolean m(double var1, double var3, double var5) {
      double var8 = (var1 - this.J) / var5;
      int var7 = p4.J;
      double var10 = (var3 - this.M) / var5;
      double var12 = Math.cos(this.yd);
      double var14 = Math.sin(this.yd);
      double var10000 = var8 * var12 + var10 * var14;
      double var10001 = -var8 * var14 + var10 * var12;
      double var16;
      int var10002 = (var16 = Math.abs(this.v) - 45.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
      if (var7 == 0) {
         var10002 = var10002 > 0 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(G(var10000, var10001, (var10002 != 0)));
   }

   static boolean G(double var0, double var2, boolean var4) {
      double var10 = 0;
      double var6 = 0.06;
      int var5 = p4.J;
      double var13;
      int var10000 = (var13 = var2 - (-0.85 - var6)) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
      if (var5 == 0) {
         label45:
         if (var10000 >= 0) {
            label69: {
               var10 = var2;
               double var10001 = 1.15;
               if (var5 == 0) {
                  if (var2 > 1.15 + var6) {
                     break label45;
                  }

                  var10 = var2;
                  if (var5 != 0) {
                     break label69;
                  }

                  var10001 = -0.35;
               }

               label37:
               if (!(var10 < var10001)) {
                  double var14;
                  var10000 = (var14 = var2 - 0.4) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
                  if (var5 == 0) {
                     if (var10000 > 0) {
                        break label37;
                     }

                     var10000 = (com.larpclient.DecompiledValues.integer(var4));
                  }

                  var10 = var10000 != 0 ? 0.3 : 0.5;
                  break label69;
               }

               var10 = 0.27;
            }

            double var8 = var10;
            double var15;
            var10000 = (var15 = Math.abs(var0) - (var8 + var6)) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
            if (var5 == 0) {
               var10000 = var10000 <= 0 ? 1 : 0;
            }

            return com.larpclient.DecompiledValues.bool(var10000);
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   p4.z O(double var1, double var3, double var5, double var7, double var9, float var11, float var12, float var13, float var14) {
      float var34 = 0;
      mn var38 = null;
      int var15 = p4.J;
      double var10000 = Math.min(var1, 0.05);
      if (var15 == 0) {
         var1 = var10000;
         this.d = 0.0F;
         if (var1 > 0.0) {
            double var16 = -Math.expm1(-var1 / 0.035);
            this.W = this.W + ((this.yy - this.e) / var1 - this.W) * var16;
            this.yc = this.yc + ((this.g - this.b) / var1 - this.yc) * var16;
         }

         var10000 = this.e;
      }

      double var33 = var10000;
      double var18 = this.b;
      this.e = this.yy;
      this.b = this.g;
      this.f = Math.min(this.f + var1, 0.05);
      int var20 = (int)(this.f / 0.004166666666666667);
      this.f -= var20 * 0.004166666666666667;
      int var21 = 0;

      while (true) {
         if (var21 < var20) {
            var38 = this;
            if (var15 != 0 || var15 != 0) {
               break;
            }

            if (this.Z != null) {
               double var22 = (var21 + 1.0) / var20;
               this.y(var3, var5, var7, var9, var33 + (this.yy - var33) * var22, var18 + (this.g - var18) * var22, var11);
               var21++;
               if (var15 == 0) {
                  continue;
               }
            }
         }

         var38 = this;
         break;
      }

      if (var15 == 0) {
         if (var38.Z == null) {
            return null;
         }

         var38 = this;
      }

      float var23;
      float var35;
      label63: {
         var34 = (float)var38.v;
         var35 = (float)this.y9;
         var23 = (float)this.Q;
         mn var39 = this;
         if (var15 == 0) {
            if (this.Z != p4.b.n) {
               break label63;
            }

            var39 = this;
         }

         double var24 = x(var39.B / 0.48);
         double var26 = x(this.B / 0.33599999999999997);
         var34 = (float)(this.A + (var11 - this.A) * var24);
         var35 = (float)(Math.clamp(Math.toRadians(var34 - var11) + var12, -0.75, 0.75) * var26);
         var23 = (float)(var13 * var26);
      }

      double var37;
      label80: {
         double var36 = 1.0 - Math.clamp(Math.hypot(this.W, this.yc) / (4.0 * var3), 0.0, 1.0);
         var37 = this.Z == p4.b.F ? 0.014 * Math.sin(this.u * 53.0) * this.y6 * var36 : 0.0;
         mn var40 = this;
         if (var15 == 0) {
            if (!this.yK) {
               var10000 = 0.0;
               break label80;
            }

            var40 = this;
         }

         p4.b var41 = var40.Z;
         if (var15 == 0) {
            if (var40.Z == p4.b.t) {
               var10000 = 1.0;
               break label80;
            }

            var41 = this.Z;
         }

         var10000 = var41 == p4.b.J ? 1.0 - x(this.B / 0.45) : 0.0;
      }

      double var28 = var10000;
      double var30 = (var5 - (this.M + y(this.yd) * var3)) / var3;
      p4.a var32 = new p4.a(
         (float)this.yF[0],
         (float)this.yF[1],
         (float)this.yF[2],
         (float)this.yF[3],
         (float)this.yF[4],
         (float)this.yF[5],
         (float)this.yF[6],
         (float)this.yF[7],
         (float)this.yF[8],
         (float)Math.clamp(this.yF[9], 0.0, 1.0),
         this.x
      );
      return new p4.z(
         this.Z,
         this.J - var9,
         0.0,
         new p4.q(var34, var35, var23, (float)this.h, (float)this.R, var14),
         new p4.c(this.J, this.M, (float)(this.yd + var37), Math.max(0.0, var30), var32, (float)var28, this.d, this.j / var3, this.yj / var3, (float)this.yQ)
      );
   }

   private void y(double var1, double var3, double var5, double var7, double var9, double var11, float var13) {
      double var15 = 0.004166666666666667;
      int var14 = p4.J;
      this.B += var15;
      mn var10000 = this;
      double var10001 = this.u + var15;
      if (var14 == 0) {
         label35: {
            this.u = var10001;
            switch (this.Z) {
               case F:
               case R:
                  this.x(var15, var1, var3, var5, var9, var11);
                  if (var14 == 0) {
                     break;
                  }
               case t:
                  var10000 = this;
                  if (var14 != 0) {
                     break label35;
                  }

                  if (!(this.B >= this.N)) {
                     break;
                  }

                  this.H = n(this.yd);
                  this.I = this.J;
                  this.X = this.M;
                  this.h(p4.b.J);
                  if (var14 == 0) {
                     break;
                  }
               case J:
                  this.q(var1, var3, var5);
                  if (var14 == 0) {
                     break;
                  }
               case e:
                  this.X(var1, var3, var7);
                  if (var14 == 0) {
                     break;
                  }
               case h:
                  this.m(var15, var1, var3, var7);
                  if (var14 == 0) {
                     break;
                  }
               case n:
                  var10000 = this;
                  if (var14 != 0) {
                     break label35;
                  }

                  if (this.B >= 0.48) {
                     this.Z = null;
                     return;
                  }
            }

            var10000 = this;
         }

         var10001 = var15;
      }

      var10000.n(var10001, var1);
   }

   private void x(double var1, double var3, double var5, double var7, double var9, double var11) {
      int var58 = 0;
      int var61 = 0;
      int var13;
      double var16;
      mn var54;
      label131: {
         double var14 = 30.0 * var3;
         var16 = 0.36 * var3 * var3;
         double var18 = 0.0;
         var13 = p4.J;
         double var20 = var14;
         double var22 = 0.0;
         if (var13 == 0) {
            double var10001;
            double var10002;
            label132: {
               if (this.Z == p4.b.F) {
                  double var24 = Math.cos(this.yd);
                  double var26 = Math.sin(this.yd);
                  double var28 = (this.p * var24 - this.z * var26) * var3;
                  double var30 = (this.p * var26 + this.z * var24) * var3;
                  double var32 = this.j - this.yQ * var30;
                  double var34 = this.yj + this.yQ * var28;
                  double var36 = 26.389378290154262;
                  double var38 = var36 * var36 * (var9 - this.J - var28) + 1.5 * var36 * (this.W - var32);
                  double var40 = var36 * var36 * (var11 - this.M - var30) + 1.5 * var36 * (this.yc - var34);
                  double var42 = Math.hypot(var38, var40);
                  double var44 = 60.0 * var14;
                  double var10000 = var42;
                  if (var13 == 0) {
                     if (var42 > var44) {
                        var38 *= var44 / var42;
                        var40 *= var44 / var42;
                     }

                     var18 += var38;
                     var20 += var40;
                     var22 += var28 * var40 - var30 * var38;
                     var10000 = this.yQ * Math.exp(-1.8 * var1) - this.yQ;
                  }

                  double var46 = var10000;
                  this.yQ += var46;
                  var54 = this;
                  var10001 = this.j;
                  var10002 = var46;
                  if (var13 != 0) {
                     break label132;
                  }

                  this.j += var46 * var30;
                  this.yj -= var46 * var28;
                  var22 += this.y6 * 0.8 * Math.sin(this.r * 0.5) * var16;
                  if (var30 > 0.2 * var3) {
                     var10001 = this.y6 * 6.0;
                     double var66;
                     int var65 = (var66 = var28 - 0.0) == 0.0 ? 0 : (var66 < 0.0 ? -1 : 1);
                     if (var13 == 0) {
                        var65 = var65 > 0 ? -1 : 1;
                     }

                     var22 += var10001 * var65 * var16;
                  }
               }

               var54 = this;
               if (var13 != 0) {
                  break label131;
               }

               this.j += var18 * var1;
               this.yj += var20 * var1;
               this.yQ += var22 / var16 * var1;
               this.j = this.j * Math.exp(-0.12 * var1);
               this.yj = this.yj * Math.exp(-0.12 * var1);
               var54 = this;
               var10001 = this.yQ;
               var10002 = Math.exp(-0.35 * var1);
            }

            var54.yQ = var10001 * var10002;
         }

         if (this.s) {
            this.j = this.j * Math.exp(-2.5 * var1);
            this.yQ = this.yQ * Math.exp(-4.0 * var1);
         }

         var54 = this;
      }

      double var48 = Math.hypot(var54.j, this.yj);
      double var49 = 34.0 * var3;
      double var55 = var48;
      if (var13 == 0) {
         if (var48 > var49) {
            this.j *= var49 / var48;
            this.yj *= var49 / var48;
         }

         this.yQ = Math.clamp(this.yQ, -22.0, 22.0);
         this.J = this.J + this.j * var1;
         this.M = this.M + this.yj * var1;
         this.yd = n(this.yd + this.yQ * var1);
         this.f(var3, var5, var7, var16);
         var55 = (var5 - (this.M + y(this.yd) * var3)) / var3;
      }

      label134: {
         double var50 = var55;
         var54 = this;
         if (var13 == 0) {
            if (this.Z != p4.b.R) {
               var58 = x((var50 - 0.04) / 0.46);
               break label134;
            }

            var54 = this;
         }

         int var57 = (com.larpclient.DecompiledValues.integer(var54.s));
         if (var13 == 0) {
            var57 = var54.s != false ? 0 : 1;
         }

         var58 = var57;
      }

      double var51 = var58;
      var54 = this;
      if (var13 == 0) {
         this.y6 = this.y6 + (var51 - this.y6) * -Math.expm1(-var1 * 10.0);
         if (this.Z != p4.b.R) {
            return;
         }

         var54 = this;
      }

      label102: {
         label136: {
            if (var13 == 0) {
               if (!var54.s) {
                  break label136;
               }

               var54 = this;
            }

            double var60 = Math.hypot(var54.j, this.yj);
            double var64 = 0.8;
            if (var13 == 0) {
               if (!(var60 < 0.8 * var3)) {
                  break label136;
               }

               var60 = Math.abs(this.yQ);
               var64 = 1.2;
            }

            double var67;
            var61 = (var67 = var60 - var64) == 0.0 ? 0 : (var67 < 0.0 ? -1 : 1);
            if (var13 != 0) {
               break label102;
            }

            if (var61 < 0) {
               var61 = 1;
               break label102;
            }
         }

         var61 = 0;
      }

      int var52 = var61;
      this.yJ = var52 != 0 ? this.yJ + var1 : 0.0;
      var54 = this;
      label85:
      if (var13 == 0) {
         if (!(this.yJ > 0.16)) {
            var54 = this;
            if (var13 != 0) {
               break label85;
            }

            if (!(this.B > 8.0)) {
               return;
            }
         }

         var54 = this;
      }

      var54.O();
   }

   private void f(double var1, double var3, double var5, double var7) {
      double var57 = 0;
      double var53 = 0;
      double var55 = 0;

      double var56 = 0;
      double var59 = 0;
      int var10000 = p4.J;
      this.s = false;
      double var10 = Math.cos(this.yd);
      double var12 = Math.sin(this.yd);
      int var14 = 0;
      int var9 = var10000;

      while (var14 < 4) {
         label143: {
            var10000 = var14;
            if (var9 == 0) {
               if (var14 != 0 && this.Z == p4.b.F) {
                  break label143;
               }

               var10000 = var14;
            }

            label128: {
               if (var9 == 0) {
                  if (var10000 == 2) {
                     var53 = 1.0;
                     break label128;
                  }

                  var10000 = var14;
               }

               var53 = var10000 == 3 ? -1.0 : 0.0;
            }

            double var15;
            label122: {
               var15 = var53;
               var10000 = var14;
               if (var9 == 0) {
                  if (var14 == 0) {
                     var55 = -1.0;
                     break label122;
                  }

                  var10000 = var14;
               }

               var55 = var10000 == 1 ? 1.0 : 0.0;
            }

            double var17 = var55;
            double var19 = 0.0;
            double[][] var21 = o;
            int var22 = var21.length;
            int var23 = 0;

            label115: {
               while (true) {
                  if (var23 < var22) {
                     double[] var24 = var21[var23];
                     var19 = Math.max(var19, this.M(var14, var24, var10, var12, var1, var3, var5));
                     if (var9 != 0) {
                        break;
                     }

                     var23++;
                     if (var9 == 0) {
                        continue;
                     }
                  }

                  var56 = var19;
                  if (var9 != 0) {
                     break label115;
                  }

                  if (var19 <= 0.0) {
                     break label143;
                  }
                  break;
               }

               var56 = 0.0;
            }

            double var46 = var56;
            double var47 = 0.0;
            int var25 = 0;
            double[][] var26 = o;
            int var27 = var26.length;
            int var28 = 0;

            label145: {
               while (true) {
                  if (var28 < var27) {
                     label95: {
                        double[] var29 = var26[var28];
                        if (var9 == 0) {
                           if (var9 != 0) {
                              break;
                           }

                           if (this.M(var14, var29, var10, var12, var1, var3, var5) < var19 - 0.015 * var1) {
                              break label95;
                           }

                           var46 += (var29[0] * var10 - var29[1] * var12) * var1;
                           var47 += (var29[0] * var12 + var29[1] * var10) * var1;
                        }

                        var25++;
                     }

                     var28++;
                     if (var9 == 0) {
                        continue;
                     }
                  }

                  var57 = var46 / var25;
                  if (var9 != 0) {
                     break label145;
                  }

                  var46 = var57;
                  var47 /= var25;
                  break;
               }

               if (var14 == 0) {
                  this.M -= var19;
                  this.s = true;
               }

               var57 = this.j - this.yQ * var47;
            }

            double var48 = var57;
            double var50 = this.yj + this.yQ * var46;
            double var30 = var48 * var15 + var50 * var17;
            double var60;
            var10000 = (var60 = var30 - 0.0) == 0.0 ? 0 : (var60 < 0.0 ? -1 : 1);
            if (var9 == 0) {
               if (var10000 >= 0) {
                  break label143;
               }

               var10000 = var14;
            }

            label77: {
               if (var9 == 0) {
                  if (var10000 != 0) {
                     var59 = 0.45;
                     break label77;
                  }

                  var59 = var30;
                  if (var9 != 0) {
                     break label77;
                  }

                  double var61;
                  var10000 = (var61 = -var30 - 3.0 * var1) == 0.0 ? 0 : (var61 < 0.0 ? -1 : 1);
               }

               var59 = var10000 > 0 ? 0.32 : 0.0;
            }

            double var32 = var59;
            double var34 = var46 * var17 - var47 * var15;
            double var36 = -(1.0 + var32) * var30 / (1.0 + var34 * var34 / var7);
            this.j += var36 * var15;
            this.yj += var36 * var17;
            this.yQ += var34 * var36 / var7;
            double var38 = -var17;
            double var40 = var15;
            double var49 = this.j - this.yQ * var47;
            double var51 = this.yj + this.yQ * var46;
            double var42 = var46 * var40 - var47 * var38;
            double var44 = Math.clamp(-(var49 * var38 + var51 * var40) / (1.0 + var42 * var42 / var7), -0.6 * var36, 0.6 * var36);
            this.j += var44 * var38;
            this.yj += var44 * var40;
            this.yQ += var42 * var44 / var7;
            this.d = (float)Math.max(this.d, -var30 / var1);
            this.C = Math.max(this.C, -var30 / var1);
         }

         var14++;
         if (var9 != 0) {
            break;
         }
      }
   }

   private double M(int var1, double[] var2, double var3, double var5, double var7, double var9, double var11) {
      double var13 = this.J + (var2[0] * var3 - var2[1] * var5) * var7;
      double var15 = this.M + (var2[0] * var5 + var2[1] * var3) * var7;

      return switch (var1) {
         case 0 -> var15 - var9;
         case 1 -> -var15;
         case 2 -> -var13;
         default -> var13 - var11;
      };
   }

   private void O() {
      int var10000 = p4.J;
      this.yd = n(this.yd);
      int var1 = var10000;
      this.j = this.yj = this.yQ = 0.0;
      double var6;
      int var10001 = (var6 = Math.abs(this.yd) - 0.5) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
      if (var1 == 0) {
         var10001 = var10001 < 0 ? 1 : 0;
      }

      label41: {
         label45: {
            this.t = com.larpclient.DecompiledValues.bool(var10001);
            mn var3 = this;
            if (var1 == 0) {
               if (this.t) {
                  break label45;
               }

               var3 = this;
            }

            double var7;
            var10001 = (var7 = var3.C - 9.0) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
            if (var1 != 0) {
               break label41;
            }

            if (var10001 > 0) {
               var10001 = 1;
               break label41;
            }
         }

         var10001 = 0;
      }

      this.yK = com.larpclient.DecompiledValues.bool(var10001);
      this.H = this.yd;
      mn var2 = this;
      double var5 = this.J;
      if (var1 == 0) {
         this.I = this.J;
         this.X = this.M;
         if (this.t) {
            this.h(p4.b.e);
            if (var1 == 0) {
               return;
            }
         }

         var2 = this;
         var5 = 0.5 + Math.min(0.5, this.C / 30.0);
      }

      var2.N = var5;
      this.h(p4.b.t);
   }

   private void q(double var1, double var3, double var5) {
      int var7 = p4.J;
      double var18;
      int var10000 = (var18 = Math.abs(this.H) - 2.2) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
      if (var7 == 0) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      double var9;
      label40: {
         int var8 = var10000;
         var9 = Math.min(1.0, this.B / (var8 != 0 ? 0.7 : 0.62));
         double var11 = var8 != 0 ? x(var9) : x((var9 - 0.14) / 0.86);
         this.yd = this.H * (1.0 - var11);
         double var13 = (this.X - (var3 - y(this.H) * var1)) * (1.0 - var11);
         double var15 = var3 - y(this.yd) * var1 + var13;
         if (var7 == 0) {
            if (var8 != 0) {
               this.J = this.I;
               this.M = var15 - Math.sin(Math.PI * var11) * 0.9 * var1;
               if (var7 == 0) {
                  break label40;
               }
            }

            this.J = this.I - 1.15 * var1 * (Math.sin(this.H) - Math.sin(this.yd));
         }

         this.M = var15;
      }

      mn var17 = this;
      mn var10001 = this;
      if (var7 == 0) {
         this.J = Q(this.J, this.yd, var1, var5);
         if (!(var9 >= 1.0)) {
            return;
         }

         this.yd = this.H = 0.0;
         this.M = var3 - 1.15 * var1;
         var17 = this;
         var10001 = this;
      }

      var17.I = var10001.J;
      this.h(p4.b.e);
   }

   private void X(double var1, double var3, double var5) {
      mn var14 = null;
      int var16 = 0;
      double var8 = this.B;
      int var7 = p4.J;
      double var10000 = this.H;
      double var10001 = 1.0;
      if (var7 == 0) {
         var10000 = this.H * (1.0 - x(var8 / 0.22));
         var10001 = this.t ? 0.07 : 0.1;
      }

      double var12;
      label51: {
         label55: {
            label56: {
               double var10 = var10000 + var10001 * Math.sin(var8 * 13.0) * Math.exp(-var8 * 5.5);
               var12 = this.I - 1.15 * var1 * Math.sin(this.H);
               this.yd = var10;
               var14 = this;
               var10001 = var12;
               double var10002 = 1.15 * var1 * Math.sin(var10);
               if (var7 == 0) {
                  this.J = var12 + var10002;
                  this.M = var3 - y(var10) * var1;
                  var14 = this;
                  if (!this.t) {
                     break label55;
                  }

                  var10001 = this.C;
                  if (var7 != 0) {
                     break label56;
                  }

                  var10002 = 7.0;
               }

               if (!(var10001 > var10002)) {
                  break label55;
               }

               var10001 = var8;
            }

            double var17;
            var16 = (var17 = var10001 - 0.16) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
            if (var7 != 0) {
               break label51;
            }

            if (var16 < 0) {
               var16 = 1;
               break label51;
            }
         }

         var16 = 0;
      }

      var14.x = (var16 != 0);
      if (var7 == 0) {
         if (var8 < 0.55) {
            return;
         }

         this.yd = 0.0;
         this.J = var12;
         this.M = var3 - 1.15 * var1;
         this.x = false;
         this.A = this.v;
         this.a = 0.0;
         this.y1 = Math.signum(var5 - this.J);
      }

      this.h(Math.abs(var5 - this.J) > 0.12 * var1 ? p4.b.h : p4.b.n);
   }

   private void m(double var1, double var3, double var5, double var7) {
      int var9;
      double var12;
      double var14;
      double var20;
      double var10 = var7 - this.J;
      var12 = Math.abs(var10);
      int var10000 = p4.J;
      var14 = Math.signum(var10);
      var9 = var10000;
      var20 = var14;
      label39:
      if (var9 == 0) {
         if (var14 != 0.0) {
            var20 = var14;
            if (var9 != 0) {
               break label39;
            }

            if (var14 != this.y1) {
               this.y1 = var14;
               this.A = this.v;
               this.F = 0.0;
            }
         }

         var20 = 16.0 * var3;
      }

      label32: {
         label31: {
            double var16 = var20;
            if (var9 == 0) {
               if (!(var12 <= this.a * this.a / (2.0 * var16))) {
                  break label31;
               }

               this.a = Math.max(0.5 * var3, this.a - var16 * var1);
            }

            if (var9 == 0) {
               break label32;
            }
         }

         this.a = Math.min(5.6 * var3, this.a + 20.0 * var3 * var1);
      }

      double var18 = Math.min(var12, this.a * var1);
      mn var21 = this;
      if (var9 == 0) {
         this.J += var14 * var18;
         this.M = var5 - 1.15 * var3;
         this.yd = 0.0;
         this.j = var14 * this.a;
         this.h += var18 / var3 * 4.0;
         this.R = Math.min(1.0, this.a / var3 / 5.0);
         if (var12 - var18 > 1.0E-6) {
            return;
         }

         this.J = var7;
         this.j = this.a = this.R = 0.0;
         this.A = this.v;
         var21 = this;
      }

      var21.h(p4.b.n);
   }

   private void n(double var1, double var3) {
      com.larpclient.p4.b var40 = null;
      double var6 = this.B;
      int var5 = p4.J;
      double var8 = Math.hypot(this.j, this.yj) / var3;
      double var10 = this.v;
      double var12 = 0.0;
      double var14 = 0.0;
      double var16 = 0.0;
      if (var5 == 0) {
         Arrays.fill(this.G, 0, 9, 0.0);
         switch (this.Z) {
            case F:
               double var18 = Math.clamp(Math.hypot(this.W, this.yc) / var3 / 5.0, 0.0, 1.0);
               this.r = this.r + var1 * (9.0 + 9.0 * var18) * (0.4 + 0.6 * this.y6);
               var10 = -10.0 - Math.clamp(this.j / var3 * 4.0, -28.0, 28.0);
               var12 = this.y6 * (0.42 * Math.sin(this.u * 2.2) + 0.14 * Math.sin(this.u * 5.7));
               var14 = 0.2 + 0.35 * this.y6;
               double var20 = -0.9 - 1.65 * this.y6;
               double var22 = 0.25 + 0.35 * this.y6;
               double var24 = 0.15 + 0.65 * this.y6;
               this.p(
                  var20 + var22 * Math.sin(this.r * 1.3),
                  0.25 + 0.35 * this.y6 + 0.25 * Math.sin(this.r * 0.9 + 1.0),
                  var20 + var22 * Math.sin(this.r * 1.3 + 2.7),
                  -(0.25 + 0.35 * this.y6 + 0.25 * Math.sin(this.r * 0.9 + 2.4)),
                  var24 * Math.sin(this.r),
                  0.06 + 0.1 * this.y6,
                  -var24 * Math.sin(this.r + 0.3),
                  -(0.06 + 0.1 * this.y6)
               );
               this.G[8] = Math.clamp(-n(this.yd) * 0.45, -0.6, 0.6) * this.y6;
               var16 = 1.0;
               if (var5 == 0) {
                  break;
               }
            case R:
               int var10003 = (com.larpclient.DecompiledValues.integer(this.s));
               if (var5 == 0) {
                  var10003 = this.s ? 8 : 18;
               }

               this.r += var1 * var10003;
               var10 = -6.0 - Math.clamp(this.j / var3 * 2.5, -35.0, 35.0);
               var12 = 0.2 * Math.sin(this.u * 3.0);
               var14 = 0.45 * this.y6;
               double var28 = 0.4 + 0.6 * this.y6;
               this.p(
                  -1.5 + 1.25 * var28 * Math.sin(this.r),
                  0.55 + 0.4 * Math.cos(this.r),
                  -1.5 + 1.25 * var28 * Math.sin(this.r + Math.PI),
                  -(0.55 + 0.4 * Math.cos(this.r + Math.PI)),
                  0.9 * var28 * Math.sin(this.r * 0.85),
                  0.12,
                  -0.9 * var28 * Math.sin(this.r * 0.85),
                  -0.12
               );
               var16 = 1.0;
               if (var5 == 0) {
                  break;
               }
            case t:
               double var10000 = 0.0;
               if (var5 == 0) {
                  var10 = 0.0;
                  var10000 = this.yK ? 0.4 * Math.sin(this.u * 3.2) : 0.12;
               }

               var12 = var10000;
               var14 = -0.1;
               double var29 = 0.25 * Math.sin(var6 * 30.0) * Math.exp(-var6 * 7.0);
               double var32 = Math.clamp(Math.sin(this.yd) * 1.4, -1.0, 1.0);
               double var34 = 1.0 - Math.abs(var32);
               double var36 = Math.max(0.0, var32);
               double var26 = Math.max(0.0, -var32);
               this.p(
                  0.15 + var29,
                  0.65 * var34 - 1.25 * var36 + 0.1 * var26,
                  0.15 - var29,
                  -0.65 * var34 + 1.25 * var26 - 0.1 * var36,
                  var29,
                  0.25 * var34 - 0.3 * var36 + 0.08 * var26,
                  -var29,
                  -0.25 * var34 + 0.3 * var26 - 0.08 * var36
               );
               this.G[8] = this.yK ? 0.2 * Math.sin(this.u * 3.2 + 1.0) : 0.0;
               var16 = 1.0;
               if (var5 == 0) {
                  break;
               }
            case J:
               var10 = 0.0;
               var14 = 0.1;
               this.p(-0.5, 0.3, -0.5, -0.3, -0.2, 0.12, 0.2, -0.12);
               double var10002 = this.H;
               if (var5 == 0) {
                  var10002 = Math.abs(this.H) > 2.2 ? 0.7 : 0.62;
               }

               var16 = 1.0 - x(this.B / var10002);
               if (var5 == 0) {
                  break;
               }
            case e:
               var10 = -12.0;
               var12 = 0.55 * Math.sin(var6 * 17.0) * Math.exp(-var6 * 4.5);
               var14 = 0.1 * (1.0 - x(var6 / 0.55));
               double var30 = 1.2 + 0.35 * Math.sin(var6 * 11.0) * Math.exp(-var6 * 2.5);
               this.p(-0.1, var30, -0.1, -var30, 0.0, 0.12, 0.0, -0.12);
               var16 = 1.0 - x((var6 - 0.2) / 0.3);
               if (var5 == 0) {
                  break;
               }
            case h:
               this.F += var1;
               double var43;
               int var42 = (var43 = this.y1 - 0.0) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
               if (var5 == 0) {
                  var42 = var42 < 0 ? -90 : 90;
               }

               this.v = this.A + (var42 - this.A) * x(this.F / 0.22);
               var10 = this.v;
         }

         this.G[9] = var16;
      }

      label108: {
         mn var38;
         label128: {
            p4.b var37 = this.Z;
            if (var5 == 0) {
               if (this.Z == p4.b.h) {
                  break label108;
               }

               var38 = this;
               if (var5 != 0) {
                  break label128;
               }

               var37 = this.Z;
            }

            if (var37 == p4.b.n) {
               break label108;
            }

            var38 = this;
         }

         var38.v = var38.v + (var10 - this.v) * -Math.expm1(-var1 * 9.0);
      }

      double var31 = -Math.expm1(-var1 * 14.0);
      this.y9 = this.y9 + (var12 - this.y9) * var31;
      this.Q = this.Q + (var14 - this.Q) * var31;
      double var33 = -Math.expm1(-var1 * 22.0);
      int var35 = 0;

      mn var41;
      label130: {
         label131: {
            label92: {
               while (true) {
                  if (var35 < this.yF.length) {
                     this.yF[var35] = this.yF[var35] + (this.G[var35] - this.yF[var35]) * var33;
                     if (var5 != 0) {
                        break;
                     }

                     var35++;
                     if (var5 == 0) {
                        continue;
                     }
                  }

                  var41 = this;
                  if (var5 == 0) {
                     if (this.Z != p4.b.F) {
                        var40 = this.Z;
                        if (var5 != 0) {
                           break label131;
                        }

                        if (this.Z != p4.b.R) {
                           break label92;
                        }
                     }

                     this.R = this.R + (Math.min(1.0, var8 / 6.0) - this.R) * var31;
                     var41 = this;
                  }

                  var41.h += var8 * var1 * 2.0;
                  break;
               }

               if (var5 == 0) {
                  return;
               }
            }

            var41 = this;
            if (var5 != 0) {
               break label130;
            }

            var40 = this.Z;
         }

         if (var40 == p4.b.h) {
            return;
         }

         var41 = this;
      }

      var41.R = var41.R + (0.0 - this.R) * var31;
   }

   private void p(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15) {
      this.G[0] = var1;
      this.G[1] = var3;
      this.G[2] = var5;
      this.G[3] = var7;
      this.G[4] = var9;
      this.G[5] = var11;
      this.G[6] = var13;
      this.G[7] = var15;
   }

   private void h(p4.b var1) {
      this.Z = var1;
      this.B = this.F = 0.0;
      this.yJ = 0.0;
   }

   static double y(double var0) {
      double var13 = 0;
      int var10000 = p4.J;
      double var3 = Math.cos(var0);
      int var2 = var10000;
      double var5 = Math.sin(var0);
      double var7 = -Double.MAX_VALUE;
      double[][] var9 = o;
      int var10 = var9.length;
      int var11 = 0;

      while (true) {
         if (var11 < var10) {
            double[] var12 = var9[var11];
            var13 = var7;
            if (var2 != 0) {
               break;
            }

            var7 = Math.max(var7, var12[0] * var5 + var12[1] * var3);
            var11++;
            if (var2 == 0) {
               continue;
            }
         }

         var13 = var7;
         break;
      }

      return var13;
   }

   private static double Q(double var0, double var2, double var4, double var6) {
      double var9 = Math.cos(var2);
      double var11 = Math.sin(var2);
      double var13 = Double.MAX_VALUE;
      double var15 = -Double.MAX_VALUE;
      double[][] var17 = o;
      int var8 = p4.J;
      int var18 = var17.length;
      int var19 = 0;

      double var10000;
      double var10001;
      while (true) {
         if (var19 < var18) {
            double[] var20 = var17[var19];
            var10000 = var20[0];
            var10001 = var9;
            if (var8 != 0) {
               break;
            }

            double var21 = (var10000 * var9 - var20[1] * var11) * var4;
            var13 = Math.min(var13, var21);
            var15 = Math.max(var15, var21);
            var19++;
            if (var8 == 0) {
               continue;
            }
         }

         var10000 = var0;
         var10001 = -var13;
         break;
      }

      return Math.clamp(var10000, var10001, Math.max(-var13, var6 - var15));
   }

   double[][] E(double var1) {
      double var4 = Math.cos(this.yd);
      double var6 = Math.sin(this.yd);
      double[][] var8 = new double[o.length][];
      int var3 = p4.J;
      int var9 = 0;

      double[][] var10000;
      while (true) {
         if (var9 < o.length) {
            var10000 = var8;
            if (var3 != 0) {
               break;
            }

            var8[var9] = new double[]{this.J + (o[var9][0] * var4 - o[var9][1] * var6) * var1, this.M + (o[var9][0] * var6 + o[var9][1] * var4) * var1};
            var9++;
            if (var3 == 0) {
               continue;
            }
         }

         var10000 = var8;
         break;
      }

      return var10000;
   }

   private static double n(double var0) {
      return Math.IEEEremainder(var0, Math.PI * 2);
   }

   private static double x(double var0) {
      var0 = Math.clamp(var0, 0.0, 1.0);
      return var0 * var0 * var0 * (var0 * (var0 * 6.0 - 15.0) + 10.0);
   }
}
