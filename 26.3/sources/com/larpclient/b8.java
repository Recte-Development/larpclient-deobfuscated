package com.larpclient;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class b8 {
   private static final int I = 2048;
   private final b8.v[] t = new b8.v[2048];
   private final Random j = new Random();
   private Int2IntOpenHashMap u;
   private int X;
   private int v;
   private int E;
   private int S;
   private final b8.x[] n = new b8.x[2048];
   private final b8.x[] Z = new b8.x[2048];
   private boolean m;
   private static  Comparator<b8.x> l;
   public int L = 2048;
   public double H = 64.0;
   private static  String[] a;
   private static  String[] b;

   public b8() {
      for (int var1 = 0; var1 < 2048; var1++) {
         this.t[var1] = new b8.v();
         this.n[var1] = new b8.x();
      }

      gw.C(a(4894, -30344), a(4893, -5839), 2048);
   }

   public int X() {
      return this.X;
   }

   public void z() {
      int var1 = gw.v;
      b8 var10000 = this;
      boolean var10001 = false;
      if (var1 == 0) {
         this.X = 0;
         if (this.u != null) {
            this.u.clear();
         }

         this.v = 0;
         this.E = this.S = 0;
         var10000 = this;
         var10001 = false;
      }

      var10000.m = var10001;
   }

   public void E(int var1) {
      int var3 = this.X - 1;
      int var2 = gw.v;

      while (var3 >= 0) {
         label19: {
            b8 var10000 = this;
            if (var2 == 0) {
               if (this.t[var3].k != var1) {
                  break label19;
               }

               var10000 = this;
            }

            var10000.d(var3);
         }

         var3--;
         if (var2 != 0) {
            break;
         }
      }
   }

   private void d(int var1) {
      b8.v var3;
      label30: {
         var3 = this.t[var1];
         int var2 = gw.v;
         b8 var10000 = this;
         if (var2 == 0) {
            if (this.u == null) {
               break label30;
            }

            var10000 = this;
         }

         int var4 = var10000.u.get(var3.k) - 1;
         label21:
         if (var2 == 0) {
            if (var4 == 0) {
               this.u.remove(var3.k);
               if (var2 == 0) {
                  break label21;
               }
            }

            this.u.put(var3.k, var4);
         }
      }

      if (var3.X) {
         this.v--;
      }

      this.t[var1] = this.t[--this.X];
      this.t[this.X] = var3;
   }

   public boolean O() {
      int var1 = gw.v;
      int var10000 = this.v;
      if (var1 == 0) {
         var10000 = this.v > 0 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   private double D(double var1, double var3) {
      return var1 + this.j.nextDouble() * (var3 - var1);
   }

   public void s(Vec3 var1, h0 var2) {
      int var42 = 0;
      double var46 = 0;
      b8.v var33 = null;
      b8.v var35 = null;
      b8.v var38 = null;
      b8.v var39 = null;
      h0 var41 = null;
      h0 var44 = null;
      int var10000 = gw.v;
      int var4 = Math.clamp(this.L, 0, 2048);
      int var3 = var10000;
      var10000 = var2.y;
      if (var3 == 0) {
         var10000 = var2.y < 2048 ? this.l(var2.V) : 0;
      }

      int var5 = var10000;
      int var6 = Math.clamp(var2.y, 0, 2048);
      var10000 = (com.larpclient.DecompiledValues.integer(var2.n));
      if (var3 == 0) {
         var10000 = var2.n ? this.l(var2.V) : 0;
      }

      int var7 = var10000;
      double var8 = Math.cos(var2.x * 0.05);
      double var10 = Math.sin(var2.x * 0.05);
      int var12 = 0;

      while (var12 < Math.clamp(var2.s, 0, 2048)) {
         var10000 = this.X;
         if (var3 == 0) {
            if (this.X >= var4) {
               break;
            }

            var10000 = var5++;
         }

         if (var10000 >= var6) {
            break;
         }

         b8.v var13;
         double var14;
         double var47;
         b8 var10001;
         label159: {
            var13 = this.t[this.X++];
            var13.n = var7++;
            var14 = this.D(0.0, Math.PI * 2);
            double var16 = Math.sqrt(this.j.nextDouble());
            double var18 = this.D(-0.5, 0.5);
            double var20 = 0.0;
            double var22 = 0.0;
            if (var3 == 0) {
               switch (var2.d) {
                  case j:
                     var20 = this.D(-0.5, 0.5);
                     var22 = this.D(-0.5, 0.5);
                     if (var3 == 0) {
                        break;
                     }
                  case M:
                     double var24 = this.D(-1.0, 1.0);
                     double var26 = Math.cbrt(this.j.nextDouble()) * 0.5;
                     double var28 = Math.sqrt(1.0 - var24 * var24) * var26;
                     var20 = Math.cos(var14) * var28;
                     var22 = Math.sin(var14) * var28;
                     var18 = var24 * var26;
                     if (var3 == 0) {
                        break;
                     }
                  case g:
                     var20 = Math.cos(var14) * var16 * 0.5;
                     var22 = Math.sin(var14) * var16 * 0.5;
                     if (var3 == 0) {
                        break;
                     }
                  case m:
                     var20 = Math.cos(var14) * 0.5;
                     var22 = Math.sin(var14) * 0.5;
                     var18 = 0.0;
                     if (var3 == 0) {
                        break;
                     }
                  case q:
                     var18 = 0.0;
               }

               var13.N = var13.U = var1.x + var20 * var2.Y;
               var13.l = var13.S = var1.y + var18 * var2.g;
               var13.Y = var13.C = var1.z + var22 * var2.o;
               var33 = var13;
               var10001 = this;
               var47 = -1.0;
               if (var3 != 0) {
                  break label159;
               }

               var13.F = this.D(-1.0, 1.0) * var2.z * var2.H + var2.p + var2.J;
               var13.As = this.D(-1.0, 1.0) * var2.z * var2.H + var2.c;
            }

            var33 = var13;
            var10001 = this;
            var47 = var2.n ? -1.0 : -0.4;
         }

         var33.i = var10001.D(var47, 1.0) * var2.z + var2.i + var2.b;
         var13.M = -Math.max(0.0, var2.r);
         var13.v = Math.max(0.05, this.D(var2.S, var2.W));
         b8.v var34 = var13;
         double var40 = Math.max(0.001, this.D(var2.f, var2.R));
         if (var3 == 0) {
            var13.u = var40;
            if (var2.j != ((h0.u)null).o && Double.isFinite(var2.B)) {
               var13.l = var13.S = Math.max(var13.l, var2.B + var13.u * 1.2 + 0.002);
            }

            var34 = var13;
            var40 = var14;
         }

         label144: {
            var34.b = var40;
            h0 var48 = var2;
            if (var3 == 0) {
               if (Double.isFinite(var2.L)) {
                  var47 = var2.L;
                  break label144;
               }

               var48 = var2;
            }

            var47 = -var48.A;
         }

         label138: {
            label171: {
               label172: {
                  label135: {
                     var13.f = this.D(var47, var2.A);
                     if (var3 == 0) {
                        var13.q = var2.n;
                        var13.E = var2.v;
                        var13.c = var2.G;
                        var13.d = this.D(0.0, Math.PI * 2);
                        var13.Z = var13.d;
                        var13.t = var2.E;
                        var13.H = var2.l;
                        var13.A = (Math.PI * 2) / Math.max(0.05, var2.U);
                        var13.r = var13.s = var13.I = 0.0;
                        if (var13.t == 0.0) {
                           var35 = var13;
                           if (var3 != 0) {
                              break label172;
                           }

                           if (var13.H == 0.0) {
                              break label135;
                           }
                        }

                        var13.r = Math.sin(var13.Z * 0.83) * var13.H;
                        var13.s = Math.sin(var13.Z) * var13.t;
                        var13.I = Math.cos(var13.Z * 0.67) * var13.H;
                        var13.N = var13.U = var13.U + var13.r;
                        var13.l = var13.S = var13.S + var13.s;
                     }

                     var13.Y = var13.C = var13.C + var13.I;
                  }

                  var13.Q = var2.I;
                  var13.a = Math.exp(-Math.max(0.0, var2.t) * 0.05);
                  var35 = var13;
                  var41 = var2;
                  if (var3 != 0) {
                     break label171;
                  }

                  var13.AK = var2.X;
                  var13.g = var2.x;
                  var13.h = var8;
                  var13.W = var10;
                  var13.G = var2.K;
                  var13.z = var2.Z;
                  var13.j = var2.q;
                  var35 = var13;
               }

               if (var2.F == b8.y.w) {
                  var42 = var2.O;
                  break label138;
               }

               var41 = var2;
            }

            var42 = gb.o(var41.O, var2.M, this.j.nextDouble() * 0.35);
         }

         var35.w = var42;
         b8.v var36 = var13;
         int var43 = var2.M;
         if (var3 == 0) {
            var13.D = var2.M;
            var13.X = var2.P;
            if (var13.X) {
               this.v++;
            }

            var13.R = var2.F;
            var13.e = var2.j;
            var36 = var13;
            var43 = 0;
         }

         label173: {
            label174: {
               label116: {
                  var36.V = com.larpclient.DecompiledValues.bool(var43);
                  b8.v var37 = var13;
                  if (var3 == 0) {
                     var13.K = var2.u.x;
                     var13.L = var2.u.y;
                     var13.Aq = var2.u.z;
                     var13.o = var13.O = var13.P = var13.T = 0.0;
                     if (var13.R != b8.y.w) {
                        var38 = var13;
                        if (var3 != 0) {
                           break label174;
                        }

                        if (var13.R != b8.y.h) {
                           break label116;
                        }
                     }

                     var13.o = this.D(0.0, Math.PI * 2);
                     var13.O = this.D(0.0, Math.PI * 2);
                     var13.P = this.D(-2.4, 2.4);
                     var37 = var13;
                  }

                  var37.T = this.D(-1.8, 1.8);
               }

               var39 = var13;
               var44 = var2;
               if (var3 != 0) {
                  break label173;
               }

               var13.B = var2.N;
               var13.p = var2.C;
               var13.m = var2.m;
               var38 = var13;
            }

            var38.k = var2.V;
            if (this.u != null) {
               this.u.addTo(var13.k, 1);
            }

            var39 = var13;
            var44 = var2;
         }

         label103: {
            double var45 = var44.h;
            if (var3 == 0) {
               if (Double.isFinite(var44.h)) {
                  var46 = Math.max(0.0, var2.h);
                  break label103;
               }

               var45 = 0.0;
            }

            var46 = Math.max(var45, this.H);
         }

         var39.J = var46;
         var12++;
         if (var3 != 0) {
            break;
         }
      }
   }

   public void y(Vec3 var1, b8.y var2, int var3, double var4, double var6, int var8, int var9, boolean var10, double var11) {
      h0 var13 = new h0();
      var13.F = var2;
      var13.s = var3;
      var13.f = var13.R = var4;
      var13.S = var13.W = var6;
      var13.O = var8;
      var13.M = var9;
      var13.P = var10;
      var13.C = var4 * var11;
      this.s(var1, var13);
   }

   public void u() {
      this.t(1.0);
   }

   public void t(double var1) {
      this.o(var1, null);
   }

   public void o(double var1, ha.s var3) {
      b8.v var17 = null;
      int var4 = gw.v;
      double var10000 = var1;
      if (var4 == 0) {
         if (!Double.isFinite(var1)) {
            throw new IllegalArgumentException(a(4891, 28931));
         }

         var10000 = var1;
      }

      double var19;
      int var13 = (var19 = var10000 - 0.0) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
      if (var4 == 0) {
         if (var13 < 0) {
            throw new IllegalArgumentException(a(4891, 28931));
         }

         var13 = 0;
      }

      int var5 = var13;

      while (var5 < this.X) {
         label140: {
            b8.v var6 = this.t[var5];
            var6.M += 0.05;
            var10000 = var6.M;
            if (var4 == 0) {
               if (var6.M >= var6.v) {
                  this.d(var5);
                  if (var4 == 0) {
                     continue;
                  }
               }

               var6.U = var6.N;
               var6.S = var6.l;
               if (var4 != 0) {
                  break label140;
               }

               var6.C = var6.Y;
               var10000 = var6.M;
            }

            label76:
            if (var10000 >= 0.0) {
               b8.v var15 = var6;
               if (var4 == 0) {
                  if (var6.R == b8.y.y) {
                     break label76;
                  }

                  var15 = var6;
               }

               if (var4 == 0) {
                  if (var15.V) {
                     break label76;
                  }

                  var15 = var6;
               }

               if (var4 == 0) {
                  if (var15.q) {
                     var6.N = var6.N + var6.F * 0.05 * var1;
                     var6.l = var6.l + var6.i * 0.05 * var1;
                     var6.Y = var6.Y + var6.As * 0.05 * var1;
                     var6.F = var6.F * var6.a;
                     var6.As = var6.As * var6.a;
                     var6.i = (var6.i - var6.Q * 0.05) * var6.a;
                     var5++;
                     if (var4 == 0) {
                        continue;
                     }
                  }

                  var15 = var6;
               }

               label105: {
                  label104: {
                     double var7 = var15.d + var6.M * 3.0;
                     double var9 = var6.F;
                     double var11 = var6.As;
                     b8.v var16 = var6;
                     double var10001 = var9 * var6.h - var11 * var6.W;
                     b8.v var10002 = var6;
                     if (var4 == 0) {
                        label101: {
                           var6.F = var10001 * var6.a;
                           var6.As = (var9 * var6.W + var11 * var6.h) * var6.a;
                           var6.i = (var6.i - var6.Q * 0.05) * var6.a;
                           if (var6.AK == 0.0) {
                              var16 = var6;
                              if (var4 != 0) {
                                 break label101;
                              }

                              if (var6.F == 0.0) {
                                 var16 = var6;
                                 if (var4 != 0) {
                                    break label101;
                                 }

                                 if (var6.i == 0.0) {
                                    var17 = var6;
                                    if (var4 != 0) {
                                       break label105;
                                    }

                                    if (var6.As == 0.0) {
                                       break label104;
                                    }
                                 }
                              }
                           }

                           var6.N = var6.N + (var6.F + Math.sin(var7) * var6.AK) * 0.05 * var1;
                           var6.l = var6.l + (var6.i + Math.cos(var7 * 1.3) * var6.AK * 0.4) * 0.05 * var1;
                           var16 = var6;
                        }

                        var10001 = var16.Y;
                        var10002 = var6;
                     }

                     var16.Y = var10001 + (var10002.As + Math.cos(var7 * 0.83) * var6.AK) * 0.05 * var1;
                  }

                  var17 = var6;
               }

               label86: {
                  label85:
                  if (var4 == 0) {
                     if (var17.t == 0.0) {
                        var17 = var6;
                        if (var4 != 0) {
                           break label85;
                        }

                        if (var6.H == 0.0) {
                           break label86;
                        }
                     }

                     var17 = var6;
                  }

                  u(var17, var1);
               }

               label69:
               if (var3 != null) {
                  b8.v var18 = var6;
                  if (var4 == 0) {
                     if (var6.e == ((h0.u)null).o) {
                        break label69;
                     }

                     var18 = var6;
                  }

                  j(var18, var3);
               }
            }

            var5++;
         }

         if (var4 != 0) {
            break;
         }
      }
   }

   private static void j(b8.v var0, ha.s var1) {
      double var15 = 0;

      b8.v var19 = null;
      Vec3 var3 = new Vec3(var0.U, var0.S, var0.C);
      int var10000 = gw.v;
      Vec3 var4 = new Vec3(var0.N, var0.l, var0.Y);
      int var2 = var10000;
      if (!(var3.distanceToSqr(var4) < 1.0E-12)) {
         label79: {
            b8.v var14 = var0;
            if (var2 == 0) {
               if (var0.R != b8.y.h) {
                  var15 = 0.015;
                  break label79;
               }

               var14 = var0;
            }

            var15 = var14.u * 1.2;
         }

         double var5 = var15;
         q2.U(a(4890, -15335), 1L);
         ha.i var7 = var1.g(var3.add(0.0, -var5, 0.0), var4.add(0.0, -var5, 0.0));
         ha.i var16 = var7;
         if (var2 == 0) {
            if (var7 == null) {
               return;
            }

            var16 = var7;
         }

         Vec3 var8 = var16.normal();
         var0.N = var7.point().x + var8.x * 0.002;
         var0.l = var7.point().y + var5 + var8.y * 0.002;
         var0.Y = var7.point().z + var8.z * 0.002;
         double var9 = var0.F * var8.x + var0.i * var8.y + var0.As * var8.z;
         double var17 = var9;
         double var10001 = 0.0;
         if (var2 == 0) {
            if (var9 >= 0.0) {
               return;
            }

            var17 = var8.y;
            var10001 = 0.5;
         }

         label70: {
            label69: {
               if (var17 > var10001) {
                  if (var0.e == ((h0.u)null).d) {
                     break label69;
                  }

                  double var21;
                  var10000 = (var21 = -var9 - 0.55) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
                  if (var2 != 0) {
                     break label70;
                  }

                  if (var10000 < 0) {
                     break label69;
                  }
               }

               var10000 = 0;
               break label70;
            }

            var10000 = 1;
         }

         label58: {
            double var10002;
            label85: {
               int var11 = var10000;
               if (var2 == 0) {
                  if (var11 == 0) {
                     break label58;
                  }

                  var0.V = true;
                  var0.F = var0.i = var0.As = 0.0;
                  var19 = var0;
                  var10001 = var0.b;
                  var10002 = var0.M * var0.f;
                  if (var2 != 0) {
                     break label85;
                  }

                  var0.b += var10002;
                  var0.o = var0.o + var0.M * var0.P;
                  var0.O = var0.O + var0.M * var0.T;
                  var0.f = var0.P = var0.T = 0.0;
               }

               if (var0.R != b8.y.h) {
                  return;
               }

               var19 = var0;
               var10001 = var7.point().y + hn.K(var0.u, var0.o, var0.O);
               var10002 = 0.002;
            }

            var19.l = var10001 + var10002;
            if (var2 == 0) {
               return;
            }
         }

         double var12 = var0.e == ((h0.u)null).p ? 0.38 : 0.08;
         var0.F = (var0.F - (1.0 + var12) * var9 * var8.x) * 0.72;
         var0.i = (var0.i - (1.0 + var12) * var9 * var8.y) * 0.72;
         var0.As = (var0.As - (1.0 + var12) * var9 * var8.z) * 0.72;
      }
   }

   private static void u(b8.v var0, double var1) {
      var0.Z = var0.Z + 0.05 * var1 * var0.A;
      double var3 = Math.sin(var0.Z * 0.83) * var0.H;
      double var5 = Math.sin(var0.Z) * var0.t;
      double var7 = Math.cos(var0.Z * 0.67) * var0.H;
      var0.N = var0.N + (var3 - var0.r);
      var0.l = var0.l + (var5 - var0.s);
      var0.Y = var0.Y + (var7 - var0.I);
      var0.r = var3;
      var0.s = var5;
      var0.I = var7;
   }

   public int l(int var1) {
      int var2 = gw.v;
      b8 var10000 = this;
      if (var2 == 0) {
         if (this.u == null) {
            this.E();
         }

         var10000 = this;
      }

      return var10000.u.get(var1);
   }

   private void E() {
      int var10000 = gw.v;
      this.u = new Int2IntOpenHashMap();
      int var2 = 0;
      int var1 = var10000;

      while (var2 < this.X) {
         this.u.addTo(this.t[var2].k, 1);
         var2++;
         if (var1 != 0) {
            break;
         }
      }
   }

   public boolean s() {
      int var1 = gw.v;
      int var10000 = this.S;
      if (var1 == 0) {
         var10000 = this.S > 0 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public boolean Y() {
      return this.m;
   }

   public int b() {
      return this.E;
   }

   public static int Y(double var0, int var2) {
      long var3 = ((long)(var0 * 1000.0) / 12L + var2 * 14L) % 360L;
      return gb.C((float)var3 / 360.0F, 0.7F, 1.0F);
   }

   public void V(Vec3 var1, float var2, Frustum var3) {
      double var42 = 0;
      double var46 = 0;
      int var10000 = gw.v;
      long var5 = q2.W();
      this.E = this.S = 0;
      this.m = false;
      int var4 = var10000;
      boolean var7 = false;
      int var8 = 0;

      while (true) {
         if (var8 < this.X) {
            b8.v var9 = this.t[var8];
            double var10 = var9.M + var2 * 0.05;
            if (var4 != 0) {
               break;
            }

            label136: {
               double var37 = var10;
               if (var4 == 0) {
                  if (var10 < 0.0) {
                     break label136;
                  }

                  var37 = var9.U + (var9.N - var9.U) * var2;
               }

               double var12 = var37;
               double var14 = var9.S + (var9.l - var9.S) * var2;
               double var16 = var9.C + (var9.Y - var9.C) * var2;
               double var18 = var12 - var1.x;
               double var20 = var14 - var1.y;
               double var22 = var16 - var1.z;
               double var38 = var18 * var18 + var20 * var20 + var22 * var22;
               if (var4 == 0) {
                  if (var38 > var9.J * var9.J) {
                     break label136;
                  }

                  var38 = Math.clamp(var10 / var9.v, 0.0, 1.0);
               }

               double var24;
               double var26;
               label121: {
                  var24 = var38;
                  var26 = var9.u * var9.z.K(var24);
                  b8.v var39 = var9;
                  if (var4 == 0) {
                     if (var9.E) {
                        var10000 = Y(pt.S(), var9.n);
                        break label121;
                     }

                     var39 = var9;
                  }

                  var10000 = gb.o(var39.w, var9.D, var24);
               }

               int var28;
               label115: {
                  var28 = var10000;
                  double var41 = var9.c;
                  if (var4 == 0) {
                     if (var9.c == 1.0) {
                        var42 = var9.G.S(var24);
                        break label115;
                     }

                     var41 = var9.G.S(var24);
                  }

                  var42 = Math.pow(var41, var9.c);
               }

               label109: {
                  double var29 = var42;
                  var10000 = (com.larpclient.DecompiledValues.integer(var9.q));
                  if (var4 == 0) {
                     if (var9.q) {
                        var10000 = var28 & 16777215 | Math.clamp(Math.round((var28 >>> 24) * var29), 0, 255) << 24;
                        break label109;
                     }

                     var10000 = var28;
                  }

                  var10000 = gb.b(var10000, var29);
               }

               int var31 = var10000;
               label79:
               if (var31 >>> 24 != 0) {
                  label102: {
                     b8.v var45 = var9;
                     if (var4 == 0) {
                        if (var9.R != b8.y.y) {
                           var46 = var26;
                           break label102;
                        }

                        var45 = var9;
                     }

                     var46 = var45.p * (1.0 - Math.pow(1.0 - var24, 3.0));
                  }

                  double var32;
                  label95: {
                     var32 = var46;
                     double var34 = var9.R == b8.y.y ? var32 + Math.abs(var9.m) : Math.abs(var26) * 5.0;
                     Frustum var47 = var3;
                     if (var4 == 0) {
                        if (var3 == null) {
                           break label95;
                        }

                        var47 = var3;
                     }

                     if (!var47.isVisible(new AABB(var12 - var34, var14 - var34, var16 - var34, var12 + var34, var14 + var34, var16 + var34)) && var4 == 0) {
                        break label79;
                     }
                  }

                  b8.x var36 = this.n[this.E];
                  var36.A = var12;
                  var36.j = var14;
                  var36.I = var16;
                  var36.N = var26;
                  var36.d = var32;
                  var36.S = var9.b + var10 * var9.f;
                  var36.r = var9.o + var10 * var9.P;
                  var36.w = var9.O + var10 * var9.T;
                  var36.v = var9.d + var10 * 4.0;
                  var36.R = var9.F;
                  var36.Z = var9.i;
                  var36.l = var9.As;
                  var36.U = var9.m;
                  var36.c = var9.K;
                  var36.y = var9.L;
                  var36.W = var9.Aq;
                  b8.x var48 = var36;
                  int var10001 = var31;
                  if (var4 == 0) {
                     var36.p = var31;
                     var36.k = var9.X;
                     var36.V = var9.R;
                     var36.L = var9.j;
                     var36.C = var9.B;
                     var48 = var36;
                     var10001 = var9.R != b8.y.V && var9.R != b8.y.e ? 0 : 1;
                  }

                  var48.g = com.larpclient.DecompiledValues.bool(var10001);
                  var36.T = var18 * var18 + var20 * var20 + var22 * var22;
                  var7 |= var36.L != ((h0.q)null).q;
                  b8 var49 = this;
                  if (var4 == 0) {
                     this.Z[this.E++] = var36;
                     if (var36.k) {
                        this.S++;
                     }

                     var49 = this;
                  }

                  var49.m = var49.m | var36.g;
               }
            }

            var8++;
            if (var4 == 0) {
               continue;
            }
         }

         if (var7) {
            Arrays.sort(this.Z, 0, this.E, l);
         }

         q2.U(a(4888, -9054), this.E);
         q2.h(a(4895, -10825), var5);
         break;
      }
   }

   public void s(sd var1, Vec3 var2, float var3, boolean var4) {
      b8.x var12 = null;
      int var10000 = gw.v;
      long var6 = q2.W();
      b8.x var8 = null;
      int var9 = 0;
      int var5 = var10000;

      while (true) {
         if (var9 < this.E) {
            b8.x var10 = this.Z[var9];
            if (var5 != 0) {
               break;
            }

            label97: {
               label86: {
                  label85: {
                     boolean var11 = var4;
                     if (var5 == 0) {
                        if (!var4) {
                           break label85;
                        }

                        var12 = var10;
                        if (var5 != 0) {
                           break label86;
                        }

                        var11 = var10.k;
                     }

                     if (!var11) {
                        break label97;
                     }
                  }

                  var12 = var8;
               }

               label76:
               if (var5 == 0) {
                  label74:
                  if (var12 != null) {
                     var12 = var10;
                     if (var5 == 0) {
                        if (var10.L == ((h0.q)null).q) {
                           var12 = var8;
                           if (var5 != 0) {
                              break label76;
                           }

                           if (var8.L == ((h0.q)null).q) {
                              break label74;
                           }
                        }

                        var12 = var8;
                     }

                     if (var5 != 0) {
                        break label76;
                     }

                     if (!a(var12, var10)) {
                        var1.o();
                     }
                  }

                  var1.blend(var10.L);
                  var1.v(var10.g);
                  var12 = var10;
               }

               label100: {
                  if (var5 == 0) {
                     if (var12.V == b8.y.y) {
                        var1.y(var10.A, var10.j, var10.I, var10.d, var10.U, var10.p, var10.c, var10.y, var10.W);
                        if (var5 == 0) {
                           break label100;
                        }
                     }

                     var12 = var10;
                  }

                  b8.y var13 = var12.V;
                  if (var5 == 0) {
                     if (var12.V == b8.y.w) {
                        var1.b(var10.A, var10.j, var10.I, var10.N, var10.S, var10.r, var10.w, var10.v, var10.p);
                        if (var5 == 0) {
                           break label100;
                        }
                     }

                     var13 = var10.V;
                  }

                  if (var13 == b8.y.h) {
                     var1.Z(var10.A, var10.j, var10.I, var10.N, var10.S, var10.r, var10.w, var10.p);
                     if (var5 == 0) {
                        break label100;
                     }
                  }

                  var1.p(var10.A, var10.j, var10.I, var10.N, var10.S, var10.p, var10.V, var10.R, var10.Z, var10.l, var10.C);
               }

               var8 = var10;
            }

            var9++;
            if (var5 == 0) {
               continue;
            }
         }

         var1.v(false);
         var1.blend(((h0.q)null).m);
         q2.h(a(4892, -32081), var6);
         break;
      }
   }

   private static boolean a(b8.x var0, b8.x var1) {
      int var2 = gw.v;
      b8.x var10000 = var0;
      if (var2 == 0) {
         if (var0.L != var1.L) {
            return false;
         }

         var10000 = var0;
      }

      if (var2 == 0) {
         if (var10000.g != var1.g) {
            return false;
         }

         var10000 = var0;
      }

      if (var2 == 0) {
         if (var10000.C != var1.C) {
            return false;
         }

         var10000 = var0;
      }

      return var10000.V == b8.y.w == (var1.V == b8.y.w) && var0.V == b8.y.h == (var1.V == b8.y.h) && var0.V == b8.y.y == (var1.V == b8.y.y);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class v {
      double N;
      double l;
      double Y;
      double U;
      double S;
      double C;
      double F;
      double i;
      double As;
      double M;
      double v;
      double u;
      double b;
      double f;
      double d;
      double o;
      double O;
      double P;
      double T;
      double Q;
      double a;
      double AK;
      double g;
      double h;
      double W;
      double p;
      double m;
      double J;
      double t;
      double H;
      double Z;
      double A;
      double r;
      double s;
      double I;
      double K;
      double L;
      double Aq;
      h0.u e;
      boolean V;
      int w;
      int D;
      int k;
      int n;
      boolean X;
      boolean q;
      boolean E;
      double c;
      b8.y R;
      h0.c B;
      m.i G;
      m.d z;
      h0.q j;
   }

   private static final class x {
      double A;
      double j;
      double I;
      double N;
      double d;
      double U;
      double S;
      double r;
      double w;
      double v;
      double R;
      double Z;
      double l;
      double T;
      double c;
      double y;
      double W;
      int p;
      boolean k;
      boolean g;
      b8.y V;
      h0.c C;
      h0.q L;
   }

   public enum y {
      P(),
      e(),
      z(),
      Y(),
      f(),
      W(),
      E(),
      y(),
      o(),
      h(),
      K(),
      V(),
      w();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
