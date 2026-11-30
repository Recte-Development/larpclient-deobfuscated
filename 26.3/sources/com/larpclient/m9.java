package com.larpclient;

import java.util.HashSet;
import java.util.Set;
import java.util.function.IntPredicate;

public final class m9 {
   public static final double C = 1420.0;
   private static final double P = 150.0;
   private static final double i = 610.0;
   private static final double b = 720.0;
   private static final double l = 600.0;
   private static final double t = 0.28;
   public static final int R = 12;
   private static final double p = 1.4;
   private final m9.i k;
   private m9.l E;
   private long m = -1L;
   private double G;
   private double W;
   private boolean I;
   private final Set<Integer> y = new HashSet<>();

   private m9(m9.i var1, boolean var2) {
      this.k = var1;
      this.E = var2 ? ((m9.l)null).T : ((m9.l)null).h;
   }

   public m9.l F() {
      return this.E;
   }

   public boolean y() {
      return this.E == ((m9.l)null).T;
   }

   public boolean V() {
      return this.E == ((m9.l)null).h;
   }

   public double T() {
      return this.W;
   }

   public void D(long var1, boolean var3, boolean var4) {
      com.larpclient.m9.l var12 = null;
      m9 var10 = null;
      m9 var15 = null;
      long var8 = 0;
      int var5;
      double var9;
      label125: {
         label128: {
            var5 = p4.J;
            long var10000 = this.m;
            long var10001 = 0L;
            if (var5 == 0) {
               if (this.m < 0L) {
                  break label128;
               }

               var10000 = var1;
               var10001 = this.m;
            }

            label129: {
               if (var5 == 0) {
                  if (var10000 < var10001) {
                     break label128;
                  }

                  var8 = var1;
                  var10001 = this.m;
                  if (var5 != 0) {
                     break label129;
                  }

                  var10000 = var1 - this.m;
                  var10001 = 500000000L;
               }

               if (var10000 > var10001) {
                  break label128;
               }

               var8 = var1;
               var10001 = this.m;
            }

            var9 = (var8 - var10001) / 1000000.0;
            break label125;
         }

         var9 = 0.0;
      }

      label131: {
         label132: {
            label105: {
               double var6 = var9;
               if (var5 == 0) {
                  this.m = var1;
                  if (var3) {
                     var10 = this;
                     if (var5 != 0) {
                        break label105;
                     }

                     label98:
                     if (this.I) {
                        m9 var11 = this;
                        if (var5 == 0) {
                           if (this.y()) {
                              this.G += var6;
                              if (var5 == 0) {
                                 break label98;
                              }
                           }

                           var11 = this;
                        }

                        if (var5 == 0) {
                           if (var11.E == ((m9.l)null).w) {
                              this.W += var6;
                              if (var5 == 0) {
                                 break label98;
                              }
                           }

                           var11 = this;
                        }

                        var12 = var11.E;
                        if (var5 != 0) {
                           break label132;
                        }

                        if (var11.E == ((m9.l)null).L) {
                           this.W -= var6 * 1.4;
                        }
                     }
                  }

                  this.I = var3;
               }

               var10 = this;
            }

            if (var5 != 0) {
               break label131;
            }

            var12 = var10.E;
         }

         label77:
         if (var12 == ((m9.l)null).w) {
            label75: {
               byte var13 = (byte)(com.larpclient.DecompiledValues.byteValue(var4));
               if (var5 == 0) {
                  if (var4 == false) {
                     break label75;
                  }

                  var10 = this;
                  if (var5 != 0) {
                     break label131;
                  }

                  double var17;
                  var13 = (byte)((var17 = this.W - 1420.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1));
               }

               if (var13 < 0) {
                  break label77;
               }
            }

            this.d();
         }

         var10 = this;
      }

      if (var10.E == ((m9.l)null).L) {
         label62: {
            label61: {
               byte var14 = (byte)(com.larpclient.DecompiledValues.byteValue(var4));
               if (var5 == 0) {
                  if (var4 == false) {
                     break label61;
                  }

                  var15 = this;
                  if (var5 != 0) {
                     break label62;
                  }

                  double var18;
                  var14 = (byte)((var18 = this.W - 0.0) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1));
               }

               if (var14 > 0) {
                  return;
               }
            }

            var15 = this;
         }

         var15.d();
      }
   }

   public boolean V(boolean var1) {
      int var2 = p4.J;
      boolean var10000 = this.I;
      if (var2 == 0) {
         label25:
         if (this.I) {
            m9 var3 = this;
            if (var2 == 0) {
               if (!this.y()) {
                  break label25;
               }

               this.k.N = true;
               var3 = this;
            }

            var3.E = var1 ? ((m9.l)null).w : ((m9.l)null).h;
            this.W = 0.0;
            return true;
         }

         var10000 = false;
      }

      return var10000;
   }

   public boolean e(boolean var1) {
      int var2 = p4.J;
      boolean var10000 = this.I;
      if (var2 == 0) {
         label30:
         if (this.I) {
            m9 var3 = this;
            if (var2 == 0) {
               if (!this.V()) {
                  break label30;
               }

               var3 = this;
            }

            var3.E = var1 ? ((m9.l)null).L : ((m9.l)null).T;
            this.W = var1 ? 1420.0 : 0.0;
            return true;
         }

         var10000 = false;
      }

      return var10000;
   }

   public void d() {
      int var1 = p4.J;
      m9 var10000 = this;
      if (var1 == 0) {
         if (this.E == ((m9.l)null).L) {
            this.E = ((m9.l)null).T;
            this.W = 0.0;
            if (var1 == 0) {
               return;
            }
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.y()) {
            return;
         }

         this.E = ((m9.l)null).h;
         var10000 = this;
      }

      var10000.W = 1420.0;
   }

   public void w() {
      this.k.N = true;
      this.E = ((m9.l)null).h;
      this.W = 1420.0;
   }

   public boolean D(int var1) {
      return this.y.add(var1);
   }

   public boolean s(int var1) {
      return this.y.contains(var1);
   }

   public boolean u(int var1) {
      return this.y.remove(var1);
   }

   public void Y(IntPredicate var1) {
      this.y.removeIf(var1x -> {
         int var2 = p4.J;
         boolean var10000 = var1.test(var1x);
         if (var2 == 0) {
            var10000 = !var10000;
         }

         return var10000;
      });
   }

   public static b5.r Z(int var0, int var1) {
      int var2 = Math.min(188, var0 - 32);
      return new b5.r((var0 - var2) / 2, (int)(var1 * 0.48) + X(var1) / 2 + 42, var2, 28);
   }

   private static int X(int var0) {
      return (int)Math.clamp(var0 * 0.16, 30.0, 86.0);
   }

   public m9.t I(hb var1, boolean var2) {
      b5.r var4 = var1.logo();
      double var5 = var1.width() / 2.0;
      int var10000 = p4.J;
      double var7 = var1.height() * 0.48;
      double var9 = var4.x() + var4.width() / 2.0;
      double var11 = var4.y() + var4.height() / 2.0;
      int var3 = var10000;
      double var13 = X(var1.height());
      boolean var27 = this.V();
      if (var3 == 0) {
         if (var27) {
            return new m9.t(var9, var11, var4.width(), 1.0, 0.0);
         }

         var27 = var2;
      }

      double var15 = var27 ? Math.sin(this.G / 1800.0) * 0.025 : 0.0;
      if (this.y()) {
         return new m9.t(var5, var7, var13, 1.0, var15);
      }

      double var17 = Math.pow(Math.sin(Math.PI * h(this.W / 150.0)), 2.0);
      double var28 = this.W;
      if (var3 == 0) {
         if (this.W < 150.0) {
            return new m9.t(var5, var7 + 5.0 * var17, var13 * (1.0 + 0.06 * var17), 1.0 - 0.15 * var17, var15 - 0.055 * var17);
         }

         var28 = h((this.W - 150.0) / 610.0);
      }

      double var19 = var28;
      double var21 = e(var19);
      double var23 = Math.sin(Math.PI * var21);
      double var25 = Math.sin((Math.PI * 2) * var19) * Math.pow(1.0 - var19, 2.0);
      return new m9.t(
         var5 + (var9 - var5) * var21 + Math.min(42.0, var1.width() * 0.06) * var23,
         var7 + (var11 - var7) * var21 - 24.0 * var23,
         var13 + (var4.width() - var13) * var21,
         1.0 + 0.13 * var25,
         var15 * (1.0 - var21) - 0.28 * var23 + 0.1 * var25
      );
   }

   public m9.u P(hb var1, boolean var2) {
      double var20 = 0;

      int var10000 = p4.J;
      b5.r var4 = var1.logo();
      b5.r var5 = var1.title();
      int var3 = var10000;
      m9.t var6 = this.I(var1, var2);
      double var7 = var6.x() + var6.size() * 0.28;
      m9 var19 = this;
      if (var3 == 0) {
         if (this.V()) {
            return new m9.u(var5.x(), 0.0, var7, 1.0);
         }

         var19 = this;
      }

      label21: {
         if (var3 == 0) {
            if (var19.y()) {
               var20 = 0.0;
               break label21;
            }

            var19 = this;
         }

         var20 = h((var19.W - 720.0) / 600.0);
      }

      double var9 = var20;
      double var11 = 1.0 - Math.pow(1.0 - var9, 3.0);
      double var13 = var4.width() * 0.28 - var5.width() - 2.0;
      double var15 = var5.x() - (var4.x() + var4.width() / 2.0);
      double var17 = var6.y() - (var4.y() + var4.height() / 2.0);
      return new m9.u(var6.x() + var13 + (var15 - var13) * var11, var17, var7, F(var9 / 0.25));
   }

   public m9.q Y(boolean var1) {
      double var2 = this.y() ? 1.0 : 1.0 - F(this.W / 150.0);
      return new m9.q(0.0, 0.0, 1.0, 1.0, 0.0, var2);
   }

   public m9.q V$m9q(boolean var1) {
      double var5;
      label17: {
         int var2 = p4.J;
         boolean var10000 = this.y();
         if (var2 == 0) {
            if (!var10000) {
               var5 = 1.0 - F(this.W / 110.0);
               break label17;
            }

            var10000 = var1;
         }

         var5 = var10000 ? 0.78 + 0.12 * Math.sin(this.G / 900.0) : 1.0;
      }

      double var3 = var5;
      return new m9.q(0.0, 0.0, 1.0, 1.0, 0.0, var3);
   }

   public m9.q m(int var1) {
      int var2 = p4.J;
      int var10000 = var1;
      if (var2 == 0) {
         var10000 = var1 == 5 ? 1 : 0;
      }

      int var3 = var10000;
      var10000 = var1;
      if (var2 == 0) {
         var10000 = var1 < 3 ? 1 : 0;
      }

      int var4;
      double var6;
      label58: {
         var4 = var10000;
         int var10001 = var3;
         if (var2 == 0) {
            if (var3 != 0) {
               var6 = 700 + var1 * 70 + 50;
               break label58;
            }

            var10001 = 700 + var1 * 70;
         }

         var6 = var10001;
      }

      double var10003 = var4 != 0 ? 27.0 : 16.0;
      int var10004 = var3;
      if (var2 == 0) {
         if (var3 != 0) {
            return this.o(var6, 440.0, var10003, -10.0, var4 != 0 ? 0.78 : 0.9);
         }

         if (var2 != 0) {
            return this.o(var6, 440.0, var10003, var1, var4 != 0 ? 0.78 : 0.9);
         }

         var10004 = var1 % 2;
      }

      return this.o(var6, 440.0, var10003, var10004 == 0 ? -7 : 7, var4 != 0 ? 0.78 : 0.9);
   }

   private m9.q o(double var1, double var3, double var5, double var7, double var9) {
      double var20 = 0;

      int var11 = p4.J;
      m9 var10000 = this;
      if (var11 == 0) {
         if (this.V()) {
            return m9.q.REST;
         }

         var10000 = this;
      }

      label21: {
         if (var11 == 0) {
            if (var10000.y()) {
               var20 = 0.0;
               break label21;
            }

            var10000 = this;
         }

         var20 = h((var10000.W - var1) / var3);
      }

      double var12 = var20;
      double var14 = F(var12 / 0.42);
      double var16 = U(var12);
      double var18 = Math.sin(Math.PI * var12) * (1.0 - var12);
      return new m9.q(var7 * var18, var5 * (1.0 - var16), var9 + (1.0 - var9) * var16, var9 + (1.0 - var9) * var16, 0.022 * var7 / 10.0 * var18, var14);
   }

   public double L() {
      int var1 = p4.J;
      m9 var10000 = this;
      if (var1 == 0) {
         if (this.V()) {
            return 1.0;
         }

         var10000 = this;
      }

      return var10000.y() ? 0.12 : 0.12 + 0.88 * e((this.W - 110.0) / 820.0);
   }

   public m9.o b(int var1, hb var2) {
      double var16;
      label28: {
         label31: {
            int var3 = p4.J;
            m9 var10000 = this;
            if (var3 == 0) {
               if (this.y()) {
                  break label31;
               }

               var10000 = this;
            }

            if (var3 == 0) {
               if (var10000.V()) {
                  break label31;
               }

               var10000 = this;
            }

            var16 = h((var10000.W - 180.0 - var1 % 3 * 20) / 660.0);
            break label28;
         }

         var16 = 0.0;
      }

      double var4 = var16;
      double var6 = var1 % 2 == 0 ? -1.0 : 1.0;
      double var8 = -0.9 + var1 / 2.0 * 0.29;
      double var10 = Math.min(var2.width() * 0.43, 270.0) * (1.0 - Math.pow(1.0 - var4, 3.0));
      double var12 = var2.width() / 2.0 + var6 * (20.0 + var10 * Math.cos(var8));
      double var14 = var2.height() * 0.48 + var10 * 0.35 * Math.sin(var8) - 44.0 * Math.sin(Math.PI * var4) + 35.0 * var4 * var4;
      return new m9.o(var12, var14, (3 + var1 % 3 * 2) * (1.0 - 0.6 * var4), var6 * var4 * 2.3, 0.32 * F(var4 / 0.15) * (1.0 - F((var4 - 0.35) / 0.65)));
   }

   public static double h(double var0) {
      return Math.clamp(var0, 0.0, 1.0);
   }

   private static double F(double var0) {
      var0 = h(var0);
      return var0 * var0 * (3.0 - 2.0 * var0);
   }

   private static double e(double var0) {
      var0 = h(var0);
      return var0 * var0 * var0 * (var0 * (var0 * 6.0 - 15.0) + 10.0);
   }

   private static double U(double var0) {
      var0 = h(var0);
      double var2 = var0 - 1.0;
      return 1.0 + 2.4 * var2 * var2 * var2 + 1.4 * var2 * var2;
   }

   public static final class i {
      private boolean N;

      public m9 V() {
         return new m9(this, !this.N);
      }
   }

   public enum l {
      T(),
      w(),
      L(),
      h();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public record o(double x, double y, double size, double rotation, double alpha) {
   }

   public record q(double x, double y, double scaleX, double scaleY, double rotation, double alpha) {
      public static final m9.q REST = new m9.q(0.0, 0.0, 1.0, 1.0, 0.0, 1.0);
   }

   public record t(double x, double y, double size, double stretch, double rotation) {
   }

   public record u(double x, double lift, double clip, double alpha) {
   }
}
