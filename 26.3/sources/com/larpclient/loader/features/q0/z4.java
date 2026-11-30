package com.larpclient.loader.features.q0;

import com.larpclient.hl;
import com.larpclient.hl.g;
import com.larpclient.loader.features.q0.z4.h;
import com.larpclient.loader.features.q0.z4.z;
import net.minecraft.util.Mth;

public final class z4 {
   public static final double r = 45.0;
   public static final double j = 14.0;
   public static final double v = 0.095;
   public static final int J = 60;
   public static final int P = 90;
   public static final float n = 12.0F;
   public static final float G = 9.0F;
   private static final float[] O = new float[]{0.0F, -12.0F, 12.0F};
   private static final float[] l = new float[]{-30.0F, 30.0F, -55.0F, 55.0F, -90.0F, 90.0F, -140.0F, 140.0F};
   private static final float[] e = new float[]{-62.0F, -46.0F, -33.0F, -23.0F, -15.0F, -9.0F, -4.0F, 1.0F, 6.0F, 12.0F, 19.0F, 27.0F, 36.0F};
   private static final float[] q = new float[]{0.0F, -18.0F, 18.0F, -36.0F, 36.0F, -60.0F, 60.0F, -90.0F, 90.0F};
   private static final float[] T = new float[]{-28.0F, -18.0F, -10.0F, -4.0F, 0.0F, 4.0F, 8.0F, 12.0F, 16.0F, 21.0F, 27.0F, 34.0F};
   private static final float[] b = new float[]{-4.0F, 0.0F, 4.0F, 8.0F, 12.0F, 16.0F};
   private static final float[] E = new float[]{-28.0F, -18.0F};
   private static final int[] B = new int[]{10, 25, 45};
   private final g N = new g();
   private double K = Double.NEGATIVE_INFINITY;
   private int s;

   public double P() {
      return this.K;
   }

   public int C() {
      return this.s;
   }

   public z e(com.larpclient.loader.features.q0.z4.m var1, g var2, int var3, boolean var4, z4.d var5) {
      this.s = 0;
      float var7 = hl.C(var2.C, var2.Q, var5.o, var5.S);
      float var8 = var2.i + Mth.wrapDegrees(var7 - var2.i);
      boolean var10000 = a.bP;
      this.K = this.t(var1, var2.C, var2.Q, var7, var5) + var5.k + 4.0;
      z var9 = this.s(var1, var2, var3, var4, var5, var8, O, false, null);
      boolean var6 = var10000;
      z var10 = var9;
      if (!var6) {
         if (o(var9, var5, var2)) {
            var9 = this.s(var1, var2, var3, var4, var5, var8, l, true, var9);
         }

         var10 = var9;
      }

      return var10;
   }

   private z s(com.larpclient.loader.features.q0.z4.m var1, g var2, int var3, boolean var4, z4.d var5, float var6, float[] var7, boolean var8, z var9) {
      boolean var10;
      int var10000;
      label93: {
         label96: {
            var10 = a.bP;
            var10000 = (var4 ? 1 : 0);
            if (!var10) {
               if (var4 == false) {
                  break label96;
               }

               var10000 = (var5.F ? 1 : 0);
            }

            if (!var10) {
               if (var10000 == 0) {
                  break label96;
               }

               var10000 = var3;
            }

            if (var10) {
               break label93;
            }

            if (var10000 <= 0) {
               var10000 = 1;
               break label93;
            }
         }

         var10000 = 0;
      }

      int var11 = var10000;

      for (float var15 : var7) {
         float[] var16 = e;
         float[] var24 = var16;

         label74:
         while (true) {
            int var17 = var24.length;
            int var18 = 0;

            label71:
            while (var18 < var17) {
               var24 = var16;
               if (var10) {
                  continue label74;
               }

               float var19 = var16[var18];
               int var20 = 0;

               while (true) {
                  byte var10001;
                  if (var11 != 0) {
                     var10001 = 2;
                     if (!var10) {
                     }
                  } else {
                     var10001 = 1;
                  }

                  if (var20 < var10001) {
                     int var10004 = var20;
                     if (!var10) {
                        var10004 = var20 == 1 ? 1 : 0;
                     }

                     label63: {
                        z var21 = this.W(var1, var2, var3, (var10004 != 0), var5, var6 + var15, var19, var8);
                        double var22 = var21.cost() + Math.abs(var15) * 0.08;
                        z var25 = var9;
                        if (!var10) {
                           if (var9 != null && !(var22 < var9.cost())) {
                              break label63;
                           }

                           var25 = new z(
                              var21.yaw(), var21.pitch(), var21.rocket(), var22, var21.hitsGround(), var21.minClearance(), var21.endY(), var21.endSpeed(), var8
                           );
                        }

                        var9 = var25;
                     }

                     var20++;
                     if (!var10) {
                        continue;
                     }
                  }

                  var18++;
                  if (var10) {
                     break label71;
                  }
                  break;
               }
            }

            if (var10) {
               return var9;
            }
            break;
         }
      }

      return var9;
   }

   public static boolean o(z var0, z4.d var1, g var2) {

      int var10000 = (a.bP ? 1 : 0);
      double var4 = var1.p(var1.t(var2.C, var2.Q));
      boolean var3 = (var10000 != 0);
      var10000 = var0.hitsGround();
      if (!var3) {
         if (var10000 == 0) {
            double var8;
            var10000 = (var8 = var0.minClearance() - var4 * 0.6) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
            if (var3) {
               return (var10000 != 0);
            }

            if (var10000 >= 0) {
               double var9;
               var10000 = (var9 = var0.cost() - 400.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
               if (var3) {
                  return (var10000 != 0);
               }

               if (var10000 <= 0) {
                  z var7 = var0;
                  if (!var3) {
                     if (!(var0.endSpeed() < 0.45)) {
                        return false;
                     }

                     var7 = var0;
                  }

                  double var10;
                  var10000 = (var10 = var7.minClearance() - 40.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
                  if (var3) {
                     return (var10000 != 0);
                  }

                  if (var10000 >= 0) {
                     return false;
                  }
               }
            }
         }

         var10000 = (byte)1;
      }

      return (var10000 != 0);
   }

   public z W(com.larpclient.loader.features.q0.z4.m var1, g var2, int var3, boolean var4, z4.d var5, float var6, float var7, boolean var8) {
      double var50 = 0;
      double var43 = 0;
      double var55 = 0;
      double var48 = 0;
      double var58 = 0;
      boolean var9;
      g var10;
      int var46;
      label224: {
         byte var10000 = (byte)(a.bP ? 1 : 0);
         var10 = this.N.L(var2);
         var9 = (var10000 != 0);
         var10000 = (byte)(var4 ? 1 : 0);
         if (!var9) {
            if (var4 != false) {
               var46 = hl.u(var5.T);
               break label224;
            }

            var10000 = 0;
         }

         var46 = Math.max(var10000, var3);
      }

      int var11 = var46;
      double var12 = var5.t(var10.C, var10.Q);
      double var14 = Double.MAX_VALUE;
      double var16 = 0.0;
      double var18 = 0.0;
      double var20 = 0.0;
      double var22 = 0.0;
      double var24 = 0.0;
      double var26 = 0.0;
      int var28 = -1;
      int var29 = 0;

      while (var29 < 60) {
         label214: {
            g var47 = var10;
            if (!var9) {
               var10.i = hl.Y(var10.i, var6, 12.0F);
               var10.s = Mth.clamp(hl.Y(var10.s, var7, 9.0F), -90.0F, 90.0F);
               hl.p(var10, var5.V);
               hl.h(var10);
               if (var11 <= 0) {
                  break label214;
               }

               var47 = var10;
            }

            hl.C(var47);
            var11--;
         }

         double var30;
         double var32;
         label228: {
            var30 = var5.t(var10.C, var10.Q);
            var32 = var10.I - this.s(var1, var10.C, var10.Q, var5);
            var48 = var32;
            double var10001 = 0.05;
            if (!var9) {
               if (var32 < 0.05) {
                  var28 = var29;
                  if (!var9) {
                     break;
                  }
               }

               var48 = var32;
               if (var9) {
                  break label228;
               }

               var10001 = 24.0;
            }

            label201: {
               label200:
               if (var48 < var10001) {
                  var46 = var29;
                  if (!var9) {
                     if (var29 <= 0) {
                        break label200;
                     }

                     var50 = var10.I - var10.N * 0.5;
                     var10001 = this.s(var1, var10.C - var10.D * 0.5, var10.Q - var10.k * 0.5, var5);
                     if (var9) {
                        break label201;
                     }

                     double var66;
                     var46 = (var66 = var50 - var10001 - 0.05) == 0.0 ? 0 : (var66 < 0.0 ? -1 : 1);
                  }

                  if (var46 < 0) {
                     var28 = var29;
                     if (!var9) {
                        break;
                     }
                  }
               }

               var14 = Math.min(var14, var32);
               var50 = Math.max(var5.p(var30), var10.f() * 5.0);
               var10001 = -var10.N * 25.0;
            }

            var48 = Math.max(var50, var10001);
         }

         double var34 = var48;
         double var51 = var32;
         if (!var9) {
            if (var32 < var34) {
               double var36 = var34 - var32;
               var16 += var36 * var36 * 0.5 + var36 * 2.0;
            }

            var51 = var10.N;
         }

         double var61 = -0.5;
         if (!var9) {
            if (var51 < -0.5) {
               var22 += (-var10.N - 0.5) * 25.0;
            }

            var51 = var32;
            var61 = 8.0;
         }

         label187:
         if (!var9) {
            if (var51 < var61) {
               var51 = var10.N;
               var61 = -0.5;
               if (var9) {
                  break label187;
               }

               if (var10.N < -0.5) {
                  var24 += (-var10.N - 0.5) * 30.0;
               }
            }

            var51 = var10.I;
            var61 = var5.W;
         }

         double var67;
         var46 = (var67 = var51 - var61) == 0.0 ? 0 : (var67 < 0.0 ? -1 : 1);
         if (!var9) {
            if (var46 < 0) {
               var26 += (var5.W - var10.I) * 4.0;
            }

            var46 = var29;
         }

         double var44 = var46 < 20 ? 0.4 : 1.0;
         var18 += Math.abs(this.N(var5, var10.I, var30)) * var44;
         var20 += var44;
         var29++;
         if (var9) {
            break;
         }
      }

      double var31;
      double var33;
      label169: {
         var43 = var5.t(var10.C, var10.Q);
         var31 = var10.f();
         var33 = var12 - var43;
         var46 = var28;
         if (!var9) {
            if (var28 < 0) {
               break label169;
            }

            var46 = 1000000 + (60 - var28) * 1000;
         }

         double var35 = var46;
         if (!var9) {
            return new z(var6, var7, (boolean)var4, var35, var28 >= 0, var28 >= 0 ? -1.0 : var14, var10.I, var31, var8);
         }
      }

      label232: {
         double var37 = this.N(var5, var10.I, var43);
         double var54 = var37;
         if (!var9) {
            if (var37 < 0.0) {
               var55 = -var37 * (var5.N() ? 4.0 : 2.2);
               break label232;
            }

            var54 = var37;
         }

         var55 = var54 * (var5.N() ? 1.6 : 0.6);
      }

      double var62 = var18;
      double var10002 = Math.max(1.0E-6, var20);
      if (!var9) {
         var55 += var18 / var10002 * 0.4;
         var62 = var33;
         var10002 = var5.N() ? 0.35 : 1.0;
      }

      label154: {
         var62 *= var10002;
         if (!var9) {
            var55 -= var62;
            if (var5.N()) {
               var62 = 0.0;
               break label154;
            }

            var62 = this.B(var5, var10.I, var43) - this.B(var5, var2.I, var12) + g(var31) - g(var2.f());
         }

         var62 *= 9.0;
      }

      double var56 = var55 - var62 + var16 / 60.0 * 10.0;
      var62 = var26 / 60.0;
      if (!var9) {
         var56 = var56 + var62 + var24 + var22 / 60.0 * 10.0;
         var62 = var4 != false ? var5.m : 0.0;
      }

      double var70 = var56 + var62;
      double var68;
      var46 = (var68 = var31 - 0.55) == 0.0 ? 0 : (var68 < 0.0 ? -1 : 1);
      if (!var9) {
         if (var46 < 0) {
            var70 += (0.55 - var31) * 60.0;
         }

         var46 = (var5.N() ? 1 : 0);
      }

      label145: {
         label144: {
            if (!var9) {
               if (var46 == 0) {
                  break label144;
               }

               var58 = var43;
               if (var9) {
                  break label145;
               }

               double var69;
               var46 = (var69 = var43 - 120.0) == 0.0 ? 0 : (var69 < 0.0 ? -1 : 1);
            }

            if (var46 < 0) {
               var58 = var31;
               if (var9) {
                  break label145;
               }

               if (var31 > var5.P) {
                  var70 += (var31 - var5.P) * 40.0;
               }
            }
         }

         var58 = Math.atan2(-var10.D, var10.k);
      }

      double var39 = var58;
      double var41 = Math.atan2(-(var5.o - var10.C), var5.S - var10.Q);
      double var59 = var43;
      if (!var9) {
         if (!(var43 > 8.0)) {
            return new z(var6, var7, (boolean)var4, var70, var28 >= 0, var28 >= 0 ? -1.0 : var14, var10.I, var31, var8);
         }

         var59 = var70 + Math.abs(Mth.wrapDegrees(Math.toDegrees(var39 - var41))) * 0.06;
      }

      var70 = var59;
      return new z(var6, var7, (boolean)var4, var70, var28 >= 0, var28 >= 0 ? -1.0 : var14, var10.I, var31, var8);
   }

   public double B(z4.d var1, double var2) {
      byte var10000 = (byte)(a.bP ? 1 : 0);
      double var5 = var1.C(var2);
      boolean var4 = (var10000 != 0);
      byte var10001 = (byte)(var1.N() ? 1 : 0);
      if (!var4) {
         var10001 = (byte)(var10001 != 0 ? 6 : 45);
      }

      double var7 = var5 - var10001;
      var10000 = (byte)(var1.N() ? 1 : 0);
      if (!var4) {
         if (var10000 == 0) {
            return Math.max(var7, Math.min(this.K, var5 + 400.0));
         }

         if (var4) {
            return var2;
         }

         double var11;
         var10000 = (byte)((var11 = var2 - 67.5) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1));
      }

      return var10000 < 0 ? var7 : Math.max(var7, Math.min(this.K, var5 + 400.0));
   }

   public double I(z4.d var1, double var2) {
      boolean var4 = a.bP;
      double var10000 = var1.C(var2);
      byte var10001 = (byte)(var1.N() ? 1 : 0);
      if (!var4) {
         var10001 = (byte)(var10001 != 0 ? 6 : 15);
      }

      return Math.max(var10000 + var10001, this.B(var1, var2) + 10.0);
   }

   public double N(z4.d var1, double var2, double var4) {
      boolean var10000 = a.bP;
      double var7 = this.B(var1, var4);
      boolean var6 = var10000;
      double var9 = this.I(var1, var4);
      double var11 = var2;
      if (!var6) {
         if (var2 < var7) {
            return var2 - var7;
         }

         var11 = var2;
      }

      if (!var6) {
         var11 = var11 > var9 ? var2 - var9 : 0.0;
      }

      return var11;
   }

   private double B(z4.d var1, double var2, double var4) {
      return Math.min(var2, this.I(var1, var4));
   }

   public static double g(double var0) {
      return var0 * var0 / 0.16 * 0.8;
   }

   public int s(com.larpclient.loader.features.q0.z4.m var1, double var2, double var4, z4.d var6) {
      int var8 = Integer.MIN_VALUE;
      boolean var7 = a.bP;
      byte var9 = 0;
      int var10 = Mth.floor(var2 - 0.3);

      int var13;
      label61:
      while (true) {
         var13 = var10;

         label58:
         while (true) {
            if (var13 <= Mth.floor(var2 + 0.3)) {
               if (var7) {
                  break;
               }

               int var11 = Mth.floor(var4 - 0.3);

               while (var11 <= Mth.floor(var4 + 0.3)) {
                  int var12 = var1.f(var10, var11);
                  this.s++;
                  var13 = var12;
                  if (var7) {
                     continue label58;
                  }

                  label50: {
                     if (!var7) {
                        if (var12 == Integer.MIN_VALUE) {
                           var9 = 1;
                           if (!var7) {
                              break label50;
                           }
                        }

                        var13 = Math.max(var8, var12);
                     }

                     var8 = var13;
                  }

                  var11++;
                  if (var7) {
                     break;
                  }
               }

               var10++;
               if (!var7) {
                  continue label61;
               }
            }

            var13 = var9;
            if (var7) {
               break label61;
            }

            if (var9 != 0) {
               var8 = Math.max(var8, (int)Math.ceil(var6.H - var6.k));
            }
            break;
         }

         var13 = var8;
         break;
      }

      if (!var7) {
         var13 = var13 == Integer.MIN_VALUE ? -100000 : var8;
      }

      return var13;
   }

   public double t(com.larpclient.loader.features.q0.z4.m var1, double var2, double var4, float var6, z4.d var7) {
      double var25 = 0;
      int var10000 = (a.bP ? 1 : 0);
      double var9 = var7.t(var2, var4);
      boolean var8 = (var10000 != 0);
      double var11 = Math.min(320.0, var7.N() ? Math.max(0.0, var9 - 27.0) : var9 + 24.0);
      double var13 = hl.r(var6, 0.0F);
      double var15 = hl.g(var6, 0.0F);
      double var17 = Double.NEGATIVE_INFINITY;
      double var19 = 0.0;

      label70:
      while (true) {
         double var27;
         var10000 = (var27 = var19 - var11) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1);

         label67:
         while (true) {
            if (var10000 <= 0) {
               if (var8) {
                  break;
               }

               byte var21 = -8;

               while (var21 <= 8) {
                  var10000 = var1.f(Mth.floor(var2 + var13 * var19 - var15 * var21), Mth.floor(var4 + var15 * var19 + var13 * var21));
                  if (var8) {
                     continue label67;
                  }

                  label59: {
                     int var22;
                     label58: {
                        label78: {
                           var22 = var10000;
                           this.s++;
                           var10000 = var22;
                           if (!var8) {
                              if (var22 != Integer.MIN_VALUE) {
                                 break label58;
                              }

                              var25 = var19;
                              if (var8) {
                                 break label78;
                              }

                              double var28;
                              var10000 = (var28 = var19 - 200.0) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
                           }

                           if (var10000 > 0) {
                              break label59;
                           }

                           var25 = Math.max(var17, var7.H - var7.k);
                        }

                        var17 = var25;
                        if (!var8) {
                           break label59;
                        }
                     }

                     var17 = Math.max(var17, var22);
                  }

                  var21 += 8;
                  if (var8) {
                     break;
                  }
               }

               var19 += 4.0;
               if (!var8) {
                  continue label70;
               }
            }

            if (var8) {
               return var17;
            }

            if (var17 == Double.NEGATIVE_INFINITY) {
               return -100000.0;
            }
            break;
         }

         return var17;
      }
   }

   public h h(
      com.larpclient.loader.features.q0.z4.m param1,
      com.larpclient.loader.features.q0.z4.c param2,
      g param3,
      double param4,
      double param6,
      double param8,
      int param10,
      double param11
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q0/a.bP Z
      // 003: dload 4
      // 005: aload 3
      // 006: getfield com/larpclient/hl$g.C D
      // 009: dsub
      // 00a: dload 8
      // 00c: aload 3
      // 00d: getfield com/larpclient/hl$g.Q D
      // 010: dsub
      // 011: invokestatic java/lang/Math.hypot (DD)D
      // 014: dstore 14
      // 016: istore 13
      // 018: dload 14
      // 01a: ldc2_w 2.5
      // 01d: dcmpl
      // 01e: ifle 040
      // 021: aload 3
      // 022: getfield com/larpclient/hl$g.i F
      // 025: aload 3
      // 026: getfield com/larpclient/hl$g.C D
      // 029: aload 3
      // 02a: getfield com/larpclient/hl$g.Q D
      // 02d: dload 4
      // 02f: dload 8
      // 031: invokestatic com/larpclient/hl.C (DDDD)F
      // 034: aload 3
      // 035: getfield com/larpclient/hl$g.i F
      // 038: fsub
      // 039: invokestatic net/minecraft/util/Mth.wrapDegrees (F)F
      // 03c: fadd
      // 03d: goto 044
      // 040: aload 3
      // 041: getfield com/larpclient/hl$g.i F
      // 044: fstore 16
      // 046: ldc2_w 1.7976931348623157E308
      // 049: dstore 17
      // 04b: fload 16
      // 04d: fstore 19
      // 04f: fconst_0
      // 050: fstore 20
      // 052: bipush 0
      // 053: istore 21
      // 055: getstatic com/larpclient/loader/features/q0/z4.q [F
      // 058: astore 22
      // 05a: aload 22
      // 05c: arraylength
      // 05d: istore 23
      // 05f: bipush 0
      // 060: istore 24
      // 062: iload 24
      // 064: iload 23
      // 066: if_icmpge 104
      // 069: aload 22
      // 06b: iload 24
      // 06d: faload
      // 06e: fstore 25
      // 070: getstatic com/larpclient/loader/features/q0/z4.T [F
      // 073: iload 13
      // 075: ifne 131
      // 078: astore 26
      // 07a: aload 26
      // 07c: arraylength
      // 07d: istore 27
      // 07f: bipush 0
      // 080: istore 28
      // 082: iload 28
      // 084: iload 27
      // 086: if_icmpge 0fc
      // 089: aload 26
      // 08b: iload 28
      // 08d: iload 13
      // 08f: ifne 142
      // 092: faload
      // 093: fstore 29
      // 095: iload 13
      // 097: aload 0
      // 098: aload 1
      // 099: aload 2
      // 09a: aload 3
      // 09b: fload 16
      // 09d: fload 25
      // 09f: fadd
      // 0a0: fload 29
      // 0a2: bipush -1
      // 0a3: fload 29
      // 0a5: dload 4
      // 0a7: dload 6
      // 0a9: dload 8
      // 0ab: iload 10
      // 0ad: dload 11
      // 0af: invokevirtual com/larpclient/loader/features/q0/z4.L (Lcom/larpclient/loader/features/q0/z4$m;Lcom/larpclient/loader/features/q0/z4$c;Lcom/larpclient/hl$g;FFIFDDDID)[D
      // 0b2: astore 30
      // 0b4: aload 30
      // 0b6: bipush 0
      // 0b7: daload
      // 0b8: fload 25
      // 0ba: invokestatic java/lang/Math.abs (F)F
      // 0bd: f2d
      // 0be: ldc2_w 0.15
      // 0c1: dmul
      // 0c2: dadd
      // 0c3: dstore 31
      // 0c5: ifne 0f7
      // 0c8: dload 31
      // 0ca: dload 17
      // 0cc: dcmpg
      // 0cd: ifge 0f4
      // 0d0: dload 31
      // 0d2: dstore 17
      // 0d4: fload 16
      // 0d6: fload 25
      // 0d8: fadd
      // 0d9: fstore 19
      // 0db: fload 29
      // 0dd: fstore 20
      // 0df: aload 30
      // 0e1: bipush 1
      // 0e2: daload
      // 0e3: dconst_0
      // 0e4: dcmpl
      // 0e5: iload 13
      // 0e7: ifne 0ee
      // 0ea: ifle 0f1
      // 0ed: bipush 1
      // 0ee: goto 0f2
      // 0f1: bipush 0
      // 0f2: istore 21
      // 0f4: iinc 28 1
      // 0f7: iload 13
      // 0f9: ifeq 082
      // 0fc: iinc 24 1
      // 0ff: iload 13
      // 101: ifeq 062
      // 104: dload 14
      // 106: ldc2_w 8.0
      // 109: dcmpl
      // 10a: iload 13
      // 10c: ifne 114
      // 10f: ifle 235
      // 112: iload 21
      // 114: iload 13
      // 116: ifne 135
      // 119: ifeq 12a
      // 11c: dload 17
      // 11e: ldc2_w 40.0
      // 121: dcmpl
      // 122: iload 13
      // 124: ifne 135
      // 127: iflt 235
      // 12a: getstatic com/larpclient/loader/features/q0/z4.O [F
      // 12d: astore 22
      // 12f: aload 22
      // 131: arraylength
      // 132: istore 23
      // 134: bipush 0
      // 135: istore 24
      // 137: iload 24
      // 139: iload 23
      // 13b: if_icmpge 235
      // 13e: aload 22
      // 140: iload 24
      // 142: faload
      // 143: fstore 25
      // 145: getstatic com/larpclient/loader/features/q0/z4.b [F
      // 148: astore 26
      // 14a: aload 26
      // 14c: arraylength
      // 14d: istore 27
      // 14f: bipush 0
      // 150: istore 28
      // 152: iload 28
      // 154: iload 27
      // 156: if_icmpge 22d
      // 159: aload 26
      // 15b: iload 28
      // 15d: faload
      // 15e: fstore 29
      // 160: iload 13
      // 162: getstatic com/larpclient/loader/features/q0/z4.B [I
      // 165: astore 30
      // 167: ifne 230
      // 16a: aload 30
      // 16c: arraylength
      // 16d: istore 31
      // 16f: bipush 0
      // 170: istore 32
      // 172: iload 32
      // 174: iload 31
      // 176: if_icmpge 225
      // 179: aload 30
      // 17b: iload 32
      // 17d: iaload
      // 17e: istore 33
      // 180: iload 13
      // 182: getstatic com/larpclient/loader/features/q0/z4.E [F
      // 185: astore 34
      // 187: ifne 228
      // 18a: aload 34
      // 18c: arraylength
      // 18d: istore 35
      // 18f: bipush 0
      // 190: istore 36
      // 192: iload 36
      // 194: iload 35
      // 196: if_icmpge 21d
      // 199: aload 34
      // 19b: iload 36
      // 19d: faload
      // 19e: fstore 37
      // 1a0: iload 13
      // 1a2: aload 0
      // 1a3: aload 1
      // 1a4: aload 2
      // 1a5: aload 3
      // 1a6: fload 16
      // 1a8: fload 25
      // 1aa: ldc_w 1.5
      // 1ad: fmul
      // 1ae: fadd
      // 1af: fload 29
      // 1b1: iload 33
      // 1b3: fload 37
      // 1b5: dload 4
      // 1b7: dload 6
      // 1b9: dload 8
      // 1bb: iload 10
      // 1bd: dload 11
      // 1bf: invokevirtual com/larpclient/loader/features/q0/z4.L (Lcom/larpclient/loader/features/q0/z4$m;Lcom/larpclient/loader/features/q0/z4$c;Lcom/larpclient/hl$g;FFIFDDDID)[D
      // 1c2: astore 38
      // 1c4: aload 38
      // 1c6: bipush 0
      // 1c7: daload
      // 1c8: fload 25
      // 1ca: ldc_w 1.5
      // 1cd: fmul
      // 1ce: invokestatic java/lang/Math.abs (F)F
      // 1d1: f2d
      // 1d2: ldc2_w 0.15
      // 1d5: dmul
      // 1d6: dadd
      // 1d7: ldc2_w 2.0
      // 1da: dadd
      // 1db: dstore 39
      // 1dd: ifne 218
      // 1e0: iload 13
      // 1e2: ifne 220
      // 1e5: dload 39
      // 1e7: dload 17
      // 1e9: dcmpg
      // 1ea: ifge 215
      // 1ed: dload 39
      // 1ef: dstore 17
      // 1f1: fload 16
      // 1f3: fload 25
      // 1f5: ldc_w 1.5
      // 1f8: fmul
      // 1f9: fadd
      // 1fa: fstore 19
      // 1fc: fload 29
      // 1fe: fstore 20
      // 200: aload 38
      // 202: bipush 1
      // 203: daload
      // 204: dconst_0
      // 205: dcmpl
      // 206: iload 13
      // 208: ifne 20f
      // 20b: ifle 212
      // 20e: bipush 1
      // 20f: goto 213
      // 212: bipush 0
      // 213: istore 21
      // 215: iinc 36 1
      // 218: iload 13
      // 21a: ifeq 192
      // 21d: iinc 32 1
      // 220: iload 13
      // 222: ifeq 172
      // 225: iinc 28 1
      // 228: iload 13
      // 22a: ifeq 152
      // 22d: iinc 24 1
      // 230: iload 13
      // 232: ifeq 137
      // 235: new com/larpclient/loader/features/q0/z4$h
      // 238: dup
      // 239: fload 19
      // 23b: fload 20
      // 23d: dload 17
      // 23f: iload 21
      // 241: invokespecial com/larpclient/loader/features/q0/z4$h.<init> (FFDZ)V
      // 244: areturn
   }

   public double[] L(
      com.larpclient.loader.features.q0.z4.m var1,
      com.larpclient.loader.features.q0.z4.c var2,
      g var3,
      float var4,
      float var5,
      int var6,
      float var7,
      double var8,
      double var10,
      double var12,
      int var14,
      double var15
   ) {
      g var58 = null;
      g var61 = null;
      byte var64 = 0;
      double var65 = 0;
      double var68 = 0;
      int var72 = 0;
      int var10000 = (a.bP ? 1 : 0);
      g var18 = this.N.L(var3);
      int var19 = Math.max(0, var14);
      double var20 = 0.0;
      double var22 = var8 - var18.C;
      boolean var17 = (var10000 != 0);
      double var24 = var12 - var18.Q;
      double var26 = Math.hypot(var22, var24);
      double var56 = var26;
      if (!var17) {
         var56 = var26 > 0.001 ? var22 / var26 : 0.0;
      }

      double var28 = var56;
      double var57 = var26;
      if (!var17) {
         var57 = var26 > 0.001 ? var24 / var26 : 0.0;
      }

      double var30 = var57;
      int var32 = 0;

      label181: {
         while (true) {
            if (var32 < 90) {
               var58 = var18;
               if (var17) {
                  break;
               }

               float var71;
               label175: {
                  label174: {
                     var18.i = hl.Y(var18.i, var4, 20.0F);
                     int var10002 = var6;
                     if (!var17) {
                        if (var6 < 0) {
                           break label174;
                        }

                        var10002 = var32;
                     }

                     if (var10002 >= var6) {
                        var71 = var7;
                        break label175;
                     }
                  }

                  var71 = var5;
               }

               double var35;
               double var37;
               double var39;
               var18.s = Mth.clamp(hl.Y(var18.s, var71, 13.0F), -90.0F, 90.0F);
               double var33 = var18.f();
               hl.p(var18, var15);
               var35 = var18.C + var18.D;
               var37 = var18.Q + var18.k;
               var39 = var18.I + var18.N;
               int var41 = this.k(var1, var35, var37);
               var10000 = var41;
               label165:
               if (!var17) {
                  if (var41 != Integer.MIN_VALUE) {
                     var10000 = var41;
                     if (var17) {
                        break label165;
                     }

                     if (var41 > var18.I + 0.6) {
                        double var42 = var33 * 10.0 - 3.0;
                        if (!var17) {
                           if (var42 > 0.0) {
                              return new double[]{1000.0 + var42 * 60.0, 0.0};
                           }

                           var20 += 12.0;
                           var18.D = var18.k = 0.0;
                           var35 = var18.C;
                        }

                        var37 = var18.Q;
                     }
                  }

                  var10000 = this.k(var1, var35, var37);
               }

               label187: {
                  label157: {
                     int var55 = var10000;
                     if (!var17) {
                        if (var55 != Integer.MIN_VALUE) {
                           double var73;
                           var10000 = (var73 = var39 - var55) == 0.0 ? 0 : (var73 < 0.0 ? -1 : 1);
                           if (var17) {
                              break label157;
                           }

                           if (var10000 <= 0) {
                              double var43 = var18.N;
                              g var62 = var18;
                              if (!var17) {
                                 var18.C = var35;
                                 var18.Q = var37;
                                 var18.I = var55;
                                 if (var43 > 0.0) {
                                    return new double[]{600 + var32, 0.0};
                                 }

                                 var62 = var18;
                              }

                              double var47;
                              label135: {
                                 label190: {
                                    label191: {
                                       label192: {
                                          label193: {
                                             int var45 = Mth.floor(var62.C);
                                             int var46 = Mth.floor(var18.Q);
                                             var47 = Math.hypot(var18.C - var8, var18.Q - var12);
                                             com.larpclient.loader.features.q0.z4.c var63 = var2;
                                             if (!var17) {
                                                if (var2 == null) {
                                                   break label193;
                                                }

                                                var63 = var2;
                                             }

                                             var64 = var63.d(var45, var55, var46);
                                             if (var17) {
                                                break label192;
                                             }

                                             if (var64 == 0) {
                                                return new double[]{850.0 + var47, 0.0};
                                             }
                                          }

                                          var65 = var18.I;
                                          if (var17) {
                                             break label191;
                                          }

                                          double var74;
                                          var64 = (byte)((var74 = Math.abs(var18.I - var10) - 1.2) == 0.0 ? 0 : (var74 < 0.0 ? -1 : 1));
                                       }

                                       if (var64 >= 0) {
                                          break label190;
                                       }

                                       var65 = var47;
                                    }

                                    double var75;
                                    var10000 = (var75 = var65 - 7.0) == 0.0 ? 0 : (var75 < 0.0 ? -1 : 1);
                                    if (var17) {
                                       break label135;
                                    }

                                    if (var10000 < 0) {
                                       var10000 = 1;
                                       break label135;
                                    }
                                 }

                                 var10000 = 0;
                              }

                              int var49 = var10000;
                              double var50 = this.z(var1, var18.C, var18.I, var18.Q, var18.D, var18.k);
                              var10000 = var49;
                              if (!var17) {
                                 var10000 = var49 != 0 ? 0 : 150;
                              }

                              double[] var10001;
                              double var10003;
                              label111: {
                                 label194: {
                                    double var52 = var10000 + var50 + var47 * 0.6 + var18.f() * 7.0 + Math.max(0.0, -var43 - 0.5) * 45.0 + var20;
                                    var68 = new double[2];
                                    var10001 = var68;
                                    var72 = 0;
                                    var10003 = var52;
                                    if (!var17) {
                                       var68[0] = var52;
                                       var10001 = var68;
                                       var72 = 1;
                                       if (var49 == 0) {
                                          break label194;
                                       }

                                       var10003 = var50;
                                    }

                                    if (var17) {
                                       break label111;
                                    }

                                    if (var10003 == 0.0) {
                                       var10003 = 1.0;
                                       break label111;
                                    }
                                 }

                                 var10003 = 0.0;
                              }

                              var10001[var72] = var10003;
                              return var68;
                           }
                        }

                        var61 = var18;
                        if (var17) {
                           break label187;
                        }

                        var18.C = var35;
                        var18.I = var39;
                        var18.Q = var37;
                     }

                     var10000 = var19;
                  }

                  if (var10000 > 0) {
                     hl.C(var18);
                     var19--;
                  }

                  var61 = var18;
               }

               double var76;
               var10000 = (var76 = var61.I - (var10 - 6.0)) == 0.0 ? 0 : (var76 < 0.0 ? -1 : 1);
               if (var17) {
                  break label181;
               }

               if (var10000 < 0) {
                  var10000 = 2;
                  break label181;
               }

               var32++;
               if (!var17) {
                  continue;
               }
            }

            var58 = var18;
            break;
         }

         double var54 = Math.hypot(var58.C - var8, var18.Q - var12);
         double var34 = var18.I - var10;
         double var36 = Math.max(0.0, -((var8 - var18.C) * var28 + (var12 - var18.Q) * var30));
         return new double[]{
            Math.min(280.0, 120.0 + Math.abs(var34 - var54 * 0.22) * 4.0 + var54 * 0.4 + Math.max(0.0, var18.f() - 1.15) * 25.0 + var36 * 1.5 + var20), 0.0
         };
      }

      double[] var70 = new double[var10000];
      var70[0] = 800.0;
      var70[1] = 0.0;
      return var70;
   }

   private int k(com.larpclient.loader.features.q0.z4.m var1, double var2, double var4) {
      this.s++;
      return var1.f(Mth.floor(var2), Mth.floor(var4));
   }

   public double z(com.larpclient.loader.features.q0.z4.m var1, double var2, double var4, double var6, double var8, double var10) {
      int var17 = 0;
      int var13 = 0;
      boolean var12 = a.bP;

      double var10000;
      while (true) {
         if (var13 < 14) {
            var2 += var8;
            var10000 = var6;
            if (var12) {
               break;
            }

            label61: {
               label62: {
                  label63: {
                     var6 += var10;
                     int var14 = this.k(var1, var2, var6);
                     int var15 = var14;
                     if (!var12) {
                        if (var14 == Integer.MIN_VALUE) {
                           return 400.0;
                        }

                        var10000 = var4;
                        if (var12) {
                           break label63;
                        }

                        double var18;
                        var15 = (var18 = var4 - var14 - 1.2) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
                     }

                     if (var15 > 0) {
                        return 400.0;
                     }

                     var17 = var14;
                     if (var12) {
                        break label62;
                     }

                     var10000 = var14;
                  }

                  if (var10000 > var4 + 0.6) {
                     return 0.0;
                  }

                  var8 *= 0.546;
                  if (var12) {
                     break label61;
                  }

                  var10 *= 0.546;
                  double var19;
                  var17 = (var19 = Math.hypot(var8, var10) - 0.02) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
               }

               if (var17 < 0) {
                  return 0.0;
               }

               var13++;
            }

            if (!var12) {
               continue;
            }
         }

         var10000 = 0.0;
         break;
      }

      return var10000;
   }

   public static final class d {
      public double o;
      public double S;
      public double j = 290.0;
      public double g = Double.NaN;
      public double k = 14.0;
      public double H = 262.0;
      public double W = Double.NEGATIVE_INFINITY;
      public double V = 0.08;
      public boolean F = true;
      public double m = 70.0;
      public int T = 3;
      public double P = 1.45;

      public boolean N() {
         boolean var1 = a.bP;
         boolean var10000 = Double.isNaN(this.g);
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      }

      public double C(double var1) {
         boolean var3 = a.bP;
         z4.d var10000 = this;
         if (!var3) {
            if (!this.N()) {
               return this.j;
            }

            var10000 = this;
         }

         return Math.min(var10000.j, this.g + 14.0 + Math.max(0.0, var1 - 45.0) * 0.095);
      }

      public double p(double var1) {
         boolean var3 = a.bP;
         z4.d var10000 = this;
         if (!var3) {
            if (this.N()) {
               return Math.max(3.0, Math.min(this.k, (var1 - 45.0) * 0.25 + 4.0));
            }

            var10000 = this;
         }

         return var10000.k;
      }

      public double t(double var1, double var3) {
         return Math.hypot(this.o - var1, this.S - var3);
      }
   }

   public static class c { public c(Object... args) {} 
    public static byte d(Object... args) { return 0; }
}

   public static class h { public h(Object... args) {} 
    public static float cost(Object... args) { return 0; }

    public static float yaw(Object... args) { return 0; }

    public static float pitch(Object... args) { return 0; }
}

   public static class m { public m(Object... args) {} 
    public static int f(Object... args) { return 0; }
}

   public static class z { public z(Object... args) {} 
    public static float cost(Object... args) { return 0; }

    public static float yaw(Object... args) { return 0; }

    public static float pitch(Object... args) { return 0; }

    public static <T> T rocket(Object... args) { return null; }

    public static <T> T hitsGround(Object... args) { return null; }

    public static <T> T minClearance(Object... args) { return null; }

    public static <T> T endY(Object... args) { return null; }

    public static <T> T endSpeed(Object... args) { return null; }

    public static boolean wide(Object... args) { return false; }
}
}
