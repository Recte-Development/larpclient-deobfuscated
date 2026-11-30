package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.joml.Matrix4f;

public final class j8 {
   public static final int b = 16;
   public static final double X = 0.25;
   public static final double T = 0.0315;
   public static final double C = 0.085;
   private static final double U = 0.028;
   private static final int e = 48;
   private static final int q = 12;
   private static final int w = 8;
   private static final int d = 10;
   private static j8.b Z;

   private j8() {
   }

   public static List<j8.j> g(double var0, double var2, double var4) {
      double var9;
      label31: {
         label33: {
            j8.b var7 = Z;
            int var6 = __$h.e;
            j8.b var10000 = var7;
            if (var6 == 0) {
               if (var7 == null) {
                  break label33;
               }

               var10000 = var7;
            }

            var9 = var10000.radius;
            if (var6 != 0) {
               break label31;
            }

            if (var10000.radius == var0) {
               var9 = var7.height;
               if (var6 != 0) {
                  break label31;
               }

               if (var7.height == var2) {
                  var9 = var7.offset;
                  if (var6 != 0) {
                     break label31;
                  }

                  if (var7.offset == var4) {
                     return var7.quads;
                  }
               }
            }
         }

         var9 = var0;
      }

      List var8 = Y(var9, var2, var4);
      Z = new j8.b(var0, var2, var4, var8);
      return var8;
   }

   private static double[] l(double var0) {
      int var10000 = __$h.e;
      double var3 = Math.signum(var0);
      double var5 = Math.abs(var0);
      double var7 = 0.222;
      int var2 = var10000;
      double var15 = var5;
      if (var2 == 0) {
         if (var5 <= var7) {
            return new double[]{var0, 0.0, 0.0, 1.0};
         }

         var15 = var5 - var7;
      }

      double var9 = var15;
      double var11 = 0.0439822971502571;
      double var18;
      var10000 = (var18 = var9 - var11) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
      if (var2 == 0) {
         if (var10000 <= 0) {
            double var13 = var9 / 0.028;
            return new double[]{var3 * (var7 + 0.028 * Math.sin(var13)), 0.028 * (Math.cos(var13) - 1.0), var3 * Math.sin(var13), Math.cos(var13)};
         }

         var10000 = 4;
      }

      double[] var17 = new double[var10000];
      var17[0] = var3 * 0.25;
      var17[1] = -0.028 - (var9 - var11);
      var17[2] = var3;
      var17[3] = 0.0;
      return var17;
   }

   private static double[] l(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = Math.min(1.0, Math.hypot(var0, var2));
      double[] var14 = l(var0 * var4);
      double[] var15 = l(0.085 + var2 * var4);
      double var16 = var14[2];
      double var18 = var14[3] * var15[3];
      double var20 = var15[2];
      double var22 = Math.sqrt(var16 * var16 + var18 * var18 + var20 * var20);
      var16 /= var22;
      var18 /= var22;
      var20 /= var22;
      double var24 = var6 * Math.max(0.0, 1.0 - var12 * var12) * var14[3] * var15[3];
      double var26 = 0.0315 + var8 + var24 + var10;
      return new double[]{var14[0] + var16 * var26, var14[1] + var15[1] + var18 * var26, var15[0] + var20 * var26, var16, var18, var20, var12};
   }

   private static double E(double var0, double var2, double var4) {
      return 0.66 + 0.3 * Math.max(0.0, var2) + 0.14 * Math.max(0.0, var0 * -0.5 + var4 * -0.3 + var2 * 0.6);
   }

   private static j8.k y(double var0, double var2, double var4, double var6, double var8, double var10) {
      double[] var12 = l(var2 * Math.cos(var0), var2 * Math.sin(var0), var4, var6, var8, 0.0);
      return new j8.k(var12[0], var12[1], var12[2], E(var12[3], var12[4], var12[5]) * var10);
   }

   private static List<j8.j> Y(double var0, double var2, double var4) {
      int var24 = 0;
      ArrayList var7 = new ArrayList(816);
      double var8 = 0.1308996938995747;
      int var6 = __$h.e;
      int var10 = 0;

      double var10000;
      double var10001;
      while (true) {
         if (var10 < 12) {
            var10000 = var10;
            var10001 = 12.0;
            if (var6 != 0) {
               break;
            }

            double var11 = var10000 / 12.0;
            double var13 = (var10 + 1) / 12.0;
            int var15 = 0;

            label56: {
               while (var15 < 48) {
                  var7.add(
                     new j8.j(
                        y(var15 * var8, var11, var0, var2, var4, L(var15, var10)),
                        y(var15 * var8, var13, var0, var2, var4, L(var15, var10 + 1)),
                        y((var15 + 1) * var8, var13, var0, var2, var4, L(var15 + 1, var10 + 1)),
                        y((var15 + 1) * var8, var11, var0, var2, var4, L(var15 + 1, var10)),
                        false,
                        false
                     )
                  );
                  if (var6 != 0) {
                     break label56;
                  }

                  var15++;
                  if (var6 != 0) {
                     break;
                  }
               }

               var10++;
            }

            if (var6 == 0) {
               continue;
            }
         }

         var10000 = 0.0315 + var4;
         var10001 = 0.001;
         break;
      }

      double var19 = var10000 - var10001;
      int var12 = 0;

      while (true) {
         if (var12 < 48) {
            var24 = var12;
            if (var6 != 0) {
               break;
            }

            j8.k var21 = y(var12 * var8, 1.0, var0, var2, var4, 0.7);
            j8.k var14 = y((var12 + 1) * var8, 1.0, var0, var2, var4, 0.7);
            var7.add(
               new j8.j(var21, v(var21, var12 * var8, var0, var2, var4, var19), v(var14, (var12 + 1) * var8, var0, var2, var4, var19), var14, false, false)
            );
            var12++;
            if (var6 == 0) {
               continue;
            }
         }

         X(var7, var0, var2, var4);
         var24 = 0;
         break;
      }

      var12 = var24;

      while (var12 < 96) {
         double var22 = var12 * var8 / 2.0;
         double var23 = (var12 + 1) * var8 / 2.0;
         double var17 = var12 % 2 == 0 ? 1.06 : 0.88;
         var7.add(
            new j8.j(
               u(var22, 0.875, var0, var2, var4, var17),
               u(var22, 0.965, var0, var2, var4, var17),
               u(var23, 0.965, var0, var2, var4, var17),
               u(var23, 0.875, var0, var2, var4, var17),
               false,
               true
            )
         );
         var12++;
         if (var6 != 0) {
            break;
         }
      }

      return List.copyOf(var7);
   }

   private static double L(int var0, int var1) {
      double var5;
      label23: {
         label22: {
            int var2 = __$h.e;
            int var10000 = var0;
            if (var2 == 0) {
               if (Math.floorMod(var0, 6) != 0) {
                  break label22;
               }

               var10000 = var1;
            }

            if (var10000 > 0) {
               var5 = 0.78;
               break label23;
            }
         }

         var5 = 1.0;
      }

      double var3 = var5;
      return var3 * (var1 % 2 == 0 ? 1.02 : 0.97);
   }

   private static j8.k v(j8.k var0, double var1, double var3, double var5, double var7, double var9) {
      double[] var11 = l(Math.cos(var1), Math.sin(var1), var3, var5, var7, -var9);
      return new j8.k(var11[0], var11[1], var11[2], var0.light * 0.75);
   }

   private static j8.k u(double var0, double var2, double var4, double var6, double var8, double var10) {
      double[] var12 = l(var2 * Math.cos(var0), var2 * Math.sin(var0), var4, var6, var8, 0.0035);
      return new j8.k(var12[0], var12[1], var12[2], E(var12[3], var12[4], var12[5]) * var10);
   }

   private static void X(List<j8.j> var0, double var1, double var3, double var5) {
      double var8 = 0.58;
      double var10 = 0.04;
      int var7 = __$h.e;
      int var12 = 0;

      while (var12 < 2) {
         int var13 = 0;

         while (true) {
            if (var13 < 3) {
               double var14 = (var12 + var13 * 2) * Math.PI / 3.0 + (Math.PI / 2);
               double var16 = var14 + (Math.PI * 2.0 / 3.0);
               double var18 = var8 * Math.cos(var14);
               double var20 = var8 * Math.sin(var14);
               double var22 = var8 * Math.cos(var16);
               double var24 = var8 * Math.sin(var16);
               double var26 = Math.hypot(var22 - var18, var24 - var20);
               if (var7 != 0) {
                  break;
               }

               double var28 = -(var24 - var20) / var26 * var10;
               double var30 = (var22 - var18) / var26 * var10;
               double var32 = (var22 - var18) / var26 * var10 * 0.6;
               double var34 = (var24 - var20) / var26 * var10 * 0.6;
               var18 -= var32;
               var20 -= var34;
               var22 += var32;
               double var10000 = var24;
               double var10001 = var34;

               label36:
               while (true) {
                  var24 = var10000 + var10001;
                  int var36 = 0;

                  while (true) {
                     if (var36 >= 10) {
                        break label36;
                     }

                     double var37 = var36 / 10.0;
                     double var39 = (var36 + 1) / 10.0;
                     double var41 = var18 + (var22 - var18) * var37;
                     double var43 = var20 + (var24 - var20) * var37;
                     double var45 = var18 + (var22 - var18) * var39;
                     var10000 = var20;
                     var10001 = var24;
                     if (var7 != 0) {
                        break;
                     }

                     double var47 = var20 + (var24 - var20) * var39;
                     double var49 = 0.0045 + var12 * 0.0015;
                     var0.add(
                        new j8.j(
                           c(var41 + var28, var43 + var30, var1, var3, var5, var49),
                           c(var45 + var28, var47 + var30, var1, var3, var5, var49),
                           c(var45 - var28, var47 - var30, var1, var3, var5, var49),
                           c(var41 - var28, var43 - var30, var1, var3, var5, var49),
                           true,
                           false
                        )
                     );
                     var36++;
                     if (var7 != 0) {
                        break label36;
                     }
                  }
               }

               var13++;
               if (var7 == 0) {
                  continue;
               }
            }

            var12++;
            break;
         }

         if (var7 != 0) {
            break;
         }
      }
   }

   private static j8.k c(double var0, double var2, double var4, double var6, double var8, double var10) {
      double[] var12 = l(var0, var2, var4, var6, var8, var10);
      return new j8.k(var12[0], var12[1], var12[2], E(var12[3], var12[4], var12[5]) * 1.1);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void V(com.larpclient.bh var0, Matrix4f var1, double var2, double var4, double var6, int var8, int var9, boolean var10, double var11) {
      j8.j var27 = null;
      boolean var28 = false;
      int var10000 = __$h.e;
      List var14 = g(var2, var4, var6);
      int var13 = var10000;
      int var15 = gb.o(var8, var9, 0.72);
      var0.blend(((com.larpclient.h0.q)null).m);
      int var10001 = var8 >>> 24;
      if (var13 == 0) {
         var10001 = var10001 / 255.0 >= 0.995 ? 1 : 0;
      }

      var0.solid((var10001 != 0));
      boolean var21 = false /* VF: Semaphore variable */;

      try {
         var21 = true;
         Iterator var16 = var14.iterator();

         while (true) {
            if (var16.hasNext()) {
               j8.j var17 = (j8.j)var16.next();
               if (var13 != 0) {
                  var21 = false;
                  return;
               }

               label102: {
                  label117: {
                     label118: {
                        var27 = var17;
                        if (var13 == 0) {
                           if (var17.hem) {
                              var28 = var10;
                              if (var13 != 0) {
                                 break label118;
                              }

                              if (!var10) {
                                 continue;
                              }
                           }

                           var27 = var17;
                        }

                        if (var13 != 0) {
                           break label117;
                        }

                        var28 = var27.symbol;
                     }

                     if (var28) {
                        var10000 = var9;
                        break label102;
                     }

                     var27 = var17;
                  }

                  var10000 = (var27.hem ? 1 : 0);
                  if (var13 == 0) {
                     var10000 = var27.hem != false ? var15 : var8;
                  }
               }

               int var18 = var10000;
               H(var0, var1, var17.a, var18, var11);
               H(var0, var1, var17.b, var18, var11);
               H(var0, var1, var17.c, var18, var11);
               H(var0, var1, var17.d, var18, var11);
               if (var13 == 0) {
                  continue;
               }

               var21 = false;
               break;
            }

            var21 = false;
            break;
         }
      } finally {
         if (var21) {
            var0.solid(false);
         }
      }

      var0.solid(false);
   }

   private static void H(com.larpclient.bh var0, Matrix4f var1, j8.k var2, int var3, double var4) {
      var0.modelVertex(var1, (float)var2.x, (float)(-0.5 - var2.rise), (float)var2.z, Y(var3, var2.light * var4));
   }

   static int Y(int var0, double var1) {
      return var0 & 0xFF000000 | m(var0 >> 16, var1) << 16 | m(var0 >> 8, var1) << 8 | m(var0, var1);
   }

   private static int m(int var0, double var1) {
      return Math.min((int)((var0 & 0xFF) * var1), 255);
   }

   private record b(double radius, double height, double offset, List<j8.j> quads) {
   }

   public record j(j8.k a, j8.k b, j8.k c, j8.k d, boolean symbol, boolean hem) {
   }

   public record k(double x, double rise, double z, double light) {
   }
}
