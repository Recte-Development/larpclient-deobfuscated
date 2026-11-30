package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import java.util.Arrays;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class bu {
   public static final int e = 9;
   static final double s = 0.004166666666666667;
   static final double S = 20.0;
   static final double o = 3.2;
   static final int q = 30;
   static final int N = 8;
   static final double u = 0.6;
   static final double Q = 0.8;
   static final double P = 0.5;
   static final double D = 0.9;
   static final double U = 0.2875;
   static final double W = -0.5375;
   static final double M = 0.03749999999999998;
   private final double[] O = new double[54];
   private final double[] l = new double[54];
   private final boolean[] m = new boolean[18];
   private final float[] h = new float[54];
   private final double[] X = new double[12];
   private final double[] d = new double[12];
   private final double[] A = new double[12];
   private final double[] L = new double[]{0.0, 1.7};
   private final Matrix4f n = new Matrix4f();
   private final Matrix4f y = new Matrix4f();
   private final Matrix4f V = new Matrix4f();
   private final Matrix4f a = new Matrix4f();
   private final Matrix4f f = new Matrix4f();
   private final Matrix4f E = new Matrix4f();
   private final Vector3f I = new Vector3f();
   private double j = Double.NaN;
   private double T;
   private double i;
   private double H;
   private double C;
   private double R;
   private double Z;
   private double x;
   private double B;
   private double p;
   private double t;
   private double F;
   private double J;
   private double G;
   private boolean r;
   private int k;
   private static  String[] b;
   private static  String[] c;

   public void u() {
      this.r = false;
      this.j = Double.NaN;
   }

   public int k() {
      return this.k;
   }

   public boolean e() {
      return this.r;
   }

   static double G(int var0, double var1) {
      return var1 * (var0 == 0 ? 1.0 : 0.9) / 8.0;
   }

   static void S(int var0, int var1, double var2, Vector3f var4) {
      double var5 = var0 == 0 ? 1.0 : -1.0;
      var4.set((float)(var5 * 0.012), -0.357F, (float)(0.3105 + var0 * 0.004));
      if (var1 != 0) {
         double var7 = var5 * 0.45;
         double var9 = 0.45;
         double var11 = 0.84;
         double var13 = G(var0, var2) / Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
         var4.add((float)(var7 * var13), (float)(var9 * var13), (float)(var11 * var13));
      }
   }

   public void e(double var1, Matrix4f var3, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
      double var44 = 0;
      double var45 = 0;
      bu var47 = null;
      bu var48 = null;
      int var10000 = __$h.e;
      double var19 = var3.transformDirection(1.0F, 0.0F, 0.0F, this.I).length();
      int var18 = var10000;
      double var21 = Math.sqrt(var10 * var10 + var12 * var12 + var14 * var14);
      double var43 = var19;
      if (var18 == 0) {
         if (!(var19 > 1.0E-6)) {
            return;
         }

         var43 = var19;
      }

      if (var18 == 0) {
         if (!Double.isFinite(var43)) {
            return;
         }

         var43 = var21;
      }

      label135: {
         double var10001 = 1.0E-9;
         if (var18 == 0) {
            if (!(var43 > 1.0E-9)) {
               return;
            }

            var43 = Math.abs(var3.determinant());
            if (var18 != 0) {
               break label135;
            }

            var10001 = 1.0E-18;
         }

         if (!(var43 > var10001)) {
            return;
         }

         var10 /= var21;
         var12 /= var21;
         var14 /= var21;
         this.n.set(var3);
         this.n.invert(this.y);
         this.i = var4;
         this.H = var6;
         this.C = var8;
         this.Y(this.n, var4, var6, var8, var16, this.d);
         var43 = var1 - this.j;
      }

      double var23 = var43;
      double var25 = this.d[0] - this.X[0];
      double var27 = this.d[1] - this.X[1];
      double var29 = this.d[2] - this.X[2];
      if (var18 == 0) {
         label88:
         if (this.r) {
            label139: {
               label140: {
                  double var50;
                  label141: {
                     label142: {
                        var44 = var23;
                        var50 = -0.25;
                        if (var18 == 0) {
                           if (!(var23 > -0.25)) {
                              break label88;
                           }

                           var44 = var23;
                           if (var18 != 0) {
                              break label142;
                           }

                           var50 = 0.25;
                        }

                        if (var44 > var50) {
                           break label88;
                        }

                        var45 = var25 * var25 + var27 * var27;
                        var50 = var29 * var29;
                        if (var18 != 0) {
                           break label141;
                        }

                        var44 = var45 + var50;
                     }

                     if (var44 > 4.0 * var19 * var19) {
                        break label88;
                     }

                     var45 = var23;
                     if (var18 != 0) {
                        break label140;
                     }

                     var50 = 0.0;
                  }

                  if (!(var45 > var50)) {
                     break label139;
                  }

                  this.n.transformDirection(1.0F, 0.0F, 0.0F, this.I).normalize();
                  var45 = this.I.x;
               }

               double var31 = var45;
               double var33 = this.I.y;
               double var35 = this.I.z;
               int var37 = 0;

               label144: {
                  while (true) {
                     if (this.T + 0.004166666666666667 <= var1) {
                        var10000 = var37;
                        if (var18 != 0 || var18 != 0) {
                           break;
                        }

                        if (var37 < 30) {
                           double var38 = this.T + 0.004166666666666667;
                           double var40 = Math.clamp((var38 - this.j) / var23, 0.0, 1.0);
                           this.E.set(this.f);
                           this.F = this.B;
                           this.J = this.p;
                           this.G = this.t;
                           this.V.lerp(this.n, (float)var40, this.a);
                           this.a.invert(this.f);
                           this.B = this.R + (this.i - this.R) * var40;
                           this.p = this.Z + (this.H - this.Z) * var40;
                           this.t = this.x + (this.C - this.x) * var40;
                           this.d(var16);
                           this.F(var10, var12, var14, var19, var31, var33, var35);
                           int var42 = 0;

                           double var51;
                           label69: {
                              while (var42 < 8) {
                                 var47 = this;
                                 var51 = var19;
                                 if (var18 != 0) {
                                    break label69;
                                 }

                                 this.l(var19, var16);
                                 this.T();
                                 var42++;
                                 if (var18 != 0) {
                                    break;
                                 }
                              }

                              this.f();
                              var47 = this;
                              var51 = var38;
                           }

                           var47.T = var51;
                           var37++;
                           if (var18 == 0) {
                              continue;
                           }
                        }
                     }

                     var48 = this;
                     if (var18 != 0) {
                        break label144;
                     }

                     double var52;
                     var10000 = (var52 = this.T + 0.004166666666666667 - var1) == 0.0 ? 0 : (var52 < 0.0 ? -1 : 1);
                     break;
                  }

                  if (var10000 <= 0) {
                     this.T = var1;
                  }

                  this.j = var1;
                  var48 = this;
               }

               var48.K();
            }

            this.M(Math.clamp((var1 - this.T) / 0.004166666666666667, 0.0, 1.0));
            return;
         }

         this.m(var10, var12, var14, var19, var16);
         this.j = this.T = var1;
         this.K();
         this.M(0.0);
      }
   }

   private void Y(Matrix4f var1, double var2, double var4, double var6, double var8, double[] var10) {
      int var12 = 0;
      int var11 = __$h.e;

      while (var12 < 2) {
         int var13 = 0;

         while (true) {
            if (var13 < 2) {
               S(var12, var13, var8, this.I);
               var1.transformPosition(this.I);
               if (var11 != 0) {
                  break;
               }

               int var14 = (var12 * 2 + var13) * 3;
               var10[var14] = this.I.x + var2;
               var10[var14 + 1] = this.I.y + var4;
               var10[var14 + 2] = this.I.z + var6;
               var13++;
               if (var11 == 0) {
                  continue;
               }
            }

            var12++;
            break;
         }

         if (var11 != 0) {
            break;
         }
      }
   }

   private void K() {
      this.V.set(this.n);
      this.R = this.i;
      this.Z = this.H;
      this.x = this.C;
      System.arraycopy(this.d, 0, this.X, 0, this.d.length);
   }

   private void d(double var1) {
      this.Y(this.a, this.B, this.p, this.t, var1, this.A);
      int var4 = 0;
      int var3 = __$h.e;

      while (var4 < 2) {
         System.arraycopy(this.A, var4 * 6, this.O, var4 * 9 * 3, 6);
         System.arraycopy(this.A, var4 * 6, this.l, var4 * 9 * 3, 6);
         var4++;
         if (var3 != 0) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void F(double var1, double var3, double var5, double var7, double var9, double var11, double var13) {
      int var10000 = __$h.e;
      double var16 = Math.exp(-0.013333333333333334);
      double var18 = 20.0 * var7 * 0.004166666666666667 * 0.004166666666666667;
      int var20 = 0;
      int var15 = var10000;

      while (var20 < 2) {
         double var55 = 0.0;

         label91:
         while (true) {
            double var21 = var55;
            int var48 = 2;

            label88:
            while (true) {
               if (var48 < 9) {
                  int var24 = (var20 * 9 + var48) * 3;
                  if (var15 == 0) {
                     double var25 = this.O[var24] - this.l[var24];
                     double var27 = this.O[var24 + 1] - this.l[var24 + 1];
                     double var29 = this.O[var24 + 2] - this.l[var24 + 2];
                     var21 += Math.sqrt(var25 * var25 + var27 * var27 + var29 * var29);
                     var48++;
                     if (var15 == 0) {
                        continue;
                     }

                     var21 = Math.min(var21 / 7.0 / 0.004166666666666667 / var7, 8.0);
                     this.L[var20] = this.L[var20] + 0.004166666666666667 * (8.0 + 2.5 * var21);
                     var48 = 2;
                  } else {
                     var48 = 2;
                  }
               } else {
                  var21 = Math.min(var21 / 7.0 / 0.004166666666666667 / var7, 8.0);
                  this.L[var20] = this.L[var20] + 0.004166666666666667 * (8.0 + 2.5 * var21);
                  var48 = 2;
               }

               label86:
               while (true) {
                  if (var48 >= 9) {
                     break label88;
                  }

                  int var49 = (var20 * 9 + var48) * 3;
                  double var50 = var1 * var18;
                  double var51 = var3 * var18;
                  double var52 = var5 * var18;
                  double var31 = this.O[var49] - this.O[var49 - 3];
                  double var33 = this.O[var49 + 1] - this.O[var49 - 2];
                  double var35 = this.O[var49 + 2] - this.O[var49 - 1];
                  double var37 = var33 * var13 - var35 * var11;
                  var55 = var35;
                  if (var15 != 0) {
                     continue label91;
                  }

                  double var39 = var35 * var9 - var31 * var13;
                  double var41 = var31 * var11 - var33 * var9;
                  double var43 = Math.sqrt(var37 * var37 + var39 * var39 + var41 * var41);
                  double var57;
                  var10000 = (var57 = var43 - 1.0E-12) == 0.0 ? 0 : (var57 < 0.0 ? -1 : 1);
                  if (var15 == 0) {
                     if (var10000 > 0) {
                        double var45 = (0.6 + 0.8 * var21)
                           * var7
                           * var48
                           / 8.0
                           * Math.sin(this.L[var20] - var48 * 1.1)
                           * 0.004166666666666667
                           * 0.004166666666666667
                           / var43;
                        var50 += var37 * var45;
                        var51 += var39 * var45;
                        var52 += var41 * var45;
                     }

                     var10000 = 0;
                  }

                  int var54 = var10000;

                  while (var54 < 3) {
                     double var46 = (this.O[var49 + var54] - this.l[var49 + var54]) * var16;
                     if (var15 != 0) {
                        var52 = this.l[var49 + var54] - this.l[var49 + 2];
                        var21 += Math.sqrt(var50 * var50 + var51 * var51 + var52 * var52);
                        var48++;
                        if (var15 == 0) {
                           continue label88;
                        }

                        var21 = Math.min(var21 / 7.0 / 0.004166666666666667 / var7, 8.0);
                        this.L[var20] = this.L[var20] + 0.004166666666666667 * (8.0 + 2.5 * var21);
                        var48 = 2;
                        continue label86;
                     }

                     this.l[var49 + var54] = this.O[var49 + var54];
                     this.O[var49 + var54] = this.O[var49 + var54]
                        + (var46 + (var15 == 0 ? (var54 == 0 ? var50 : (var54 == 1 ? var51 : var52)) : (var54 == 1 ? var51 : var52)));
                     var54++;
                     if (var15 != 0) {
                        var48++;
                        if (var15 != 0) {
                           break label88;
                        }
                        continue label86;
                     }
                  }

                  var48++;
                  if (var15 != 0) {
                     break label88;
                  }
               }
            }

            var20++;
            if (var15 != 0) {
               return;
            }
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void l(double var1, double var3) {
      int var6 = 0;
      int var5 = __$h.e;

      while (var6 < 2) {
         double var7 = G(var6, var3) * var1;
         double var9 = var7 * 1.4;
         int var11 = 2;

         label60:
         while (true) {
            if (var11 < 9) {
               int var10002 = var11 - 1;
               if (var5 == 0) {
                  this.z(var6, var10002, var11, var7, false);
                  var11++;
                  if (var5 == 0) {
                     continue;
                  }

                  var11 = 3;
               } else {
                  this.z(var6, var10002, var11, var7, false);
                  var11++;
                  if (var5 != 0) {
                     break;
                  }
               }

               if (var11 >= 9) {
                  break;
               }
            } else {
               var11 = 3;
               if (var11 >= 9) {
                  break;
               }
            }

            while (true) {
               int var13 = var11 - 2;
               if (var5 == 0) {
                  this.z(var6, var13, var11, var9, true);
                  if (var5 != 0 || ++var11 >= 9) {
                     break label60;
                  }
               } else {
                  if (var5 == 0) {
                     this.z(var6, var13, var11, var7, false);
                     var11++;
                     if (var5 == 0) {
                        break;
                     }

                     var11 = 3;
                  } else {
                     this.z(var6, var13, var11, var7, false);
                     var11++;
                     if (var5 != 0) {
                        break label60;
                     }
                  }

                  if (var11 >= 9) {
                     break label60;
                  }
               }
            }
         }

         var6++;
         if (var5 != 0) {
            break;
         }
      }
   }

   private void z(int var1, int var2, int var3, double var4, boolean var6) {
      double var21 = 0;
      int var8 = (var1 * 9 + var2) * 3;
      int var9 = (var1 * 9 + var3) * 3;
      double var10 = this.O[var9] - this.O[var8];
      double var12 = this.O[var9 + 1] - this.O[var8 + 1];
      int var7 = __$h.e;
      double var14 = this.O[var9 + 2] - this.O[var8 + 2];
      double var16 = Math.sqrt(var10 * var10 + var12 * var12 + var14 * var14);
      double var22;
      int var10000 = (var22 = var16 - 1.0E-12) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
      if (var7 == 0) {
         if (var10000 < 0) {
            return;
         }

         var10000 = (var6 ? 1 : 0);
      }

      double var10001;
      label46: {
         label51: {
            label44: {
               if (var7 == 0) {
                  if (var10000 == 0) {
                     break label44;
                  }

                  var21 = var16;
                  if (var7 != 0) {
                     break label51;
                  }

                  double var23;
                  var10000 = (var23 = var16 - var4) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
               }

               if (var10000 >= 0) {
                  return;
               }
            }

            var21 = var16;
            var10001 = var4;
            if (var7 != 0) {
               break label46;
            }

            var21 = (var16 - var4) / var16;
         }

         var10001 = var6 != false ? 0.5 : 1.0;
      }

      double var18 = var21 * var10001;
      if (var7 == 0) {
         if (var2 <= 1) {
            this.O[var9] = this.O[var9] - var10 * var18;
            this.O[var9 + 1] = this.O[var9 + 1] - var12 * var18;
            this.O[var9 + 2] = this.O[var9 + 2] - var14 * var18;
            return;
         }

         var18 *= 0.5;
         this.O[var9] = this.O[var9] - var10 * var18;
         this.O[var9 + 1] = this.O[var9 + 1] - var12 * var18;
         this.O[var9 + 2] = this.O[var9 + 2] - var14 * var18;
         this.O[var8] = this.O[var8] + var10 * var18;
         this.O[var8 + 1] = this.O[var8 + 1] + var12 * var18;
         this.O[var8 + 2] = this.O[var8 + 2] + var14 * var18;
      }
   }

   private void T() {
      double var28 = 0;
      int var2 = 0;
      int var1 = __$h.e;

      while (var2 < 2) {
         int var3 = 2;

         while (true) {
            if (var3 < 9) {
               int var4 = (var2 * 9 + var3) * 3;
               if (var1 == 0) {
                  this.I.set((float)(this.O[var4] - this.B), (float)(this.O[var4 + 1] - this.p), (float)(this.O[var4 + 2] - this.t));
                  this.f.transformPosition(this.I);
                  if (var1 != 0) {
                     break;
                  }

                  label114:
                  if (Math.abs(this.I.x) < 0.2875) {
                     Vector3f var26;
                     label130: {
                        double var10000 = Math.abs(this.I.z);
                        double var10001 = 0.2875;
                        if (var1 == 0) {
                           if (!(var10000 < 0.2875)) {
                              break label114;
                           }

                           var26 = this.I;
                           if (var1 != 0) {
                              break label130;
                           }

                           var10000 = this.I.y;
                           var10001 = -0.5375;
                        }

                        if (!(var10000 > var10001)) {
                           break label114;
                        }

                        var26 = this.I;
                     }

                     float var27 = var26.y;
                     if (var1 == 0) {
                        if (!(var26.y < 0.03749999999999998)) {
                           break label114;
                        }

                        var27 = this.I.x;
                     }

                     double var5;
                     double var7;
                     double var9;
                     label132: {
                        double var13;
                        double var15;
                        double var17;
                        double var19;
                        double var23;
                        label133: {
                           var5 = var27;
                           var7 = this.I.y;
                           var9 = this.I.z;
                           this.I.set((float)(this.l[var4] - this.F), (float)(this.l[var4 + 1] - this.J), (float)(this.l[var4 + 2] - this.G));
                           this.E.transformPosition(this.I);
                           double var11 = this.I.x - 0.2875;
                           var13 = -0.2875 - this.I.x;
                           var15 = this.I.z - 0.2875;
                           var17 = -0.2875 - this.I.z;
                           var19 = this.I.y - 0.03749999999999998;
                           double var21 = -0.5375 - this.I.y;
                           var23 = Math.max(Math.max(Math.max(var11, var13), Math.max(var15, var17)), Math.max(var19, var21));
                           var28 = var23;
                           double var29 = 0.0;
                           if (var1 == 0) {
                              if (!(var23 > 0.0)) {
                                 var11 = -(0.2875 - var5);
                                 var13 = -(var5 + 0.2875);
                                 var15 = -(0.2875 - var9);
                                 var17 = -(var9 + 0.2875);
                                 var19 = -(0.03749999999999998 - var7);
                                 var21 = -(var7 - -0.5375);
                                 var23 = Math.max(Math.max(Math.max(var11, var13), Math.max(var15, var17)), Math.max(var19, var21));
                              }

                              var28 = var23;
                              if (var1 != 0) {
                                 break label133;
                              }

                              var29 = var11;
                           }

                           if (var28 == var29) {
                              var5 = 0.2875;
                              if (var1 == 0) {
                                 break label132;
                              }
                           }

                           var28 = var23;
                        }

                        if (var1 == 0) {
                           if (var28 == var13) {
                              var5 = -0.2875;
                              if (var1 == 0) {
                                 break label132;
                              }
                           }

                           var28 = var23;
                        }

                        if (var1 == 0) {
                           if (var28 == var15) {
                              var9 = 0.2875;
                              if (var1 == 0) {
                                 break label132;
                              }
                           }

                           var28 = var23;
                        }

                        label135: {
                           double var30 = var17;
                           if (var1 == 0) {
                              if (var28 == var17) {
                                 var9 = -0.2875;
                                 if (var1 == 0) {
                                    break label132;
                                 }
                              }

                              var28 = var23;
                              if (var1 != 0) {
                                 break label135;
                              }

                              var30 = var19;
                           }

                           if (var28 == var30) {
                              var7 = 0.03749999999999998;
                              if (var1 == 0) {
                                 break label132;
                              }
                           }

                           var28 = -0.5375;
                        }

                        var7 = var28;
                     }

                     this.I.set((float)var5, (float)var7, (float)var9);
                     this.a.transformPosition(this.I);
                     this.O[var4] = this.I.x + this.B;
                     this.O[var4 + 1] = this.I.y + this.p;
                     this.O[var4 + 2] = this.I.z + this.t;
                     this.m[var4 / 3] = true;
                  }

                  var3++;
               }

               if (var1 == 0) {
                  continue;
               }
            }

            var2++;
            break;
         }

         if (var1 != 0) {
            break;
         }
      }
   }

   private void f() {
      int var2 = 0;
      int var1 = __$h.e;

      while (var2 < this.m.length) {
         label34: {
            label42: {
               boolean[] var10000 = this.m;
               if (var1 == 0) {
                  if (!this.m[var2]) {
                     break label42;
                  }

                  var10000 = this.m;
               }

               var10000[var2] = false;
               int var3 = var2 * 3;
               int var4 = 0;

               while (var4 < 3) {
                  this.l[var3 + var4] = this.l[var3 + var4] + (this.O[var3 + var4] - this.l[var3 + var4]) * 0.5;
                  if (var1 != 0) {
                     break label34;
                  }

                  var4++;
                  if (var1 != 0) {
                     break;
                  }
               }
            }

            var2++;
         }

         if (var1 != 0) {
            break;
         }
      }
   }

   private void m(double var1, double var3, double var5, double var7, double var9) {
      double[] var20 = null;
      bu var21 = null;
      int var10000 = __$h.e;
      this.k++;
      this.a.set(this.n);
      int var11 = var10000;
      this.f.set(this.y);
      this.E.set(this.y);
      this.B = this.F = this.i;
      this.p = this.J = this.H;
      this.t = this.G = this.C;
      int var12 = 0;

      label48: {
         int var10001;
         double[] var10002;
         label52: {
            while (true) {
               if (var12 < 2) {
                  var10000 = var12 * 9 * 3;
                  if (var11 != 0) {
                     break;
                  }

                  int var13 = var10000;
                  System.arraycopy(this.d, var12 * 6, this.O, var13, 6);
                  double var14 = G(var12, var9) * var7;
                  int var16 = 2;

                  while (var16 < 9) {
                     int var17 = var13 + var16 * 3;
                     this.O[var17] = this.O[var13 + 3] + var1 * var14 * (var16 - 1);
                     this.O[var17 + 1] = this.O[var13 + 4] + var3 * var14 * (var16 - 1);
                     var20 = this.O;
                     var10001 = var17 + 2;
                     var10002 = this.O;
                     if (var11 != 0) {
                        break label52;
                     }

                     this.O[var10001] = this.O[var13 + 5] + var5 * var14 * (var16 - 1);
                     var16++;
                     if (var11 != 0) {
                        break;
                     }
                  }

                  var12++;
                  if (var11 == 0) {
                     continue;
                  }
               }

               var10000 = 0;
               break;
            }

            var12 = var10000;

            while (var12 < 8) {
               System.arraycopy(this.O, 0, this.l, 0, this.O.length);
               var21 = this;
               if (var11 != 0) {
                  break label48;
               }

               this.T();
               this.l(var7, var9);
               var12++;
               if (var11 != 0) {
                  break;
               }
            }

            Arrays.fill(this.m, false);
            var20 = this.O;
            var10001 = 0;
            var10002 = this.l;
         }

         System.arraycopy(var20, var10001, var10002, 0, this.O.length);
         var21 = this;
      }

      var21.r = true;
   }

   private void M(double var1) {
      byte var4 = 0;
      int var3 = __$h.e;

      while (var4 < this.O.length) {
         double var6;
         double var8;
         double var10;
         label31: {
            label30: {
               int var5 = var4 / 3 % 9;
               int var10000 = var5;
               if (var3 == 0) {
                  if (var5 >= 2) {
                     break label30;
                  }

                  var10000 = (var4 / 3 / 9 * 2 + var5) * 3;
               }

               int var12 = var10000;
               var6 = this.d[var12];
               var8 = this.d[var12 + 1];
               var10 = this.d[var12 + 2];
               if (var3 == 0) {
                  break label31;
               }
            }

            var6 = this.O[var4] + (this.O[var4] - this.l[var4]) * var1;
            var8 = this.O[var4 + 1] + (this.O[var4 + 1] - this.l[var4 + 1]) * var1;
            var10 = this.O[var4 + 2] + (this.O[var4 + 2] - this.l[var4 + 2]) * var1;
         }

         this.I.set((float)(var6 - this.i), (float)(var8 - this.H), (float)(var10 - this.C));
         this.y.transformPosition(this.I);
         if (var3 == 0) {
            if (!Float.isFinite(this.I.x + this.I.y + this.I.z)) {
               this.r = false;
               gw.b("ChinaHat", "Headband tails lost their place; restarting them", new Object[0]);
               return;
            }

            this.h[var4] = this.I.x;
            this.h[var4 + 1] = this.I.y;
            this.h[var4 + 2] = this.I.z;
            var4 += 3;
         }

         if (var3 != 0) {
            break;
         }
      }
   }

   float[] M() {
      return this.h;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
