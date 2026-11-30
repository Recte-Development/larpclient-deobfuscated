package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.h0;
import com.larpclient.pt;
import com.larpclient.q2;
import com.larpclient.qr;
import com.larpclient.r2;
import com.larpclient.sd;
import com.larpclient.loader.p6;
import com.larpclient.module.i;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public final class _k implements p6 {
   private com.larpclient.loader.p6.u I;
   private final h0 V = new h0();
   private double a;
   private int v;
   private final qr l = new qr();
   private final com.larpclient.gd.m[] m;
   private double t;
   private final ArrayList<_k.l> o;
   private final ArrayList<_k.n> D;
   private static final int M = 900;
   private static final int x = 900;
   private final double[] X;
   private final int[] i;
   private final boolean[] C;
   private final double[] U;
   private final int[] N;
   private int O;
   private int Q;
   private boolean L;
   private final Vec3[] G;
   private final boolean[] r;
   private boolean Y;
   private boolean e;
   private Object g;
   private int E;
   private Vec3 T;
   private double A;
   private static  double[][] J;
   private static final int d = 4;
   private static final int z = 14;
   private static final int k = 10;
   private static  String[] b;
   private static  String[] c;

   public _k() {
      _k var3 = null;
      int var10000 = __$h.e;
      this.m = new com.larpclient.gd.m[18];
      int var1 = var10000;
      int var2 = 0;

      while (true) {
         if (var2 < this.m.length) {
            var3 = this;
            if (var1 != 0) {
               break;
            }

            this.m[var2] = new com.larpclient.gd.m(65);
            var2++;
            if (var1 == 0) {
               continue;
            }
         }

         this.t = Double.NaN;
         this.o = new ArrayList<>(10);
         this.D = new ArrayList<>(8);
         this.X = new double[8100];
         this.i = new int[2700];
         this.C = new boolean[900];
         this.U = new double[6300];
         this.N = new int[1800];
         this.G = new Vec3[6];
         this.r = new boolean[8];
         this.E = -1;
         var3 = this;
         break;
      }

      var3.A = Double.NaN;
   }

   public boolean glowing() {
      int var1 = __$h.e;
      _k var10000 = this;
      if (var1 == 0) {
         if (!this.Y) {
            return false;
         }

         var10000 = this;
      }

      return var1 != 0 ? var10000.e : var10000.e;
   }

   public void restyle() {
      this.L = false;
   }

   public void tick(com.larpclient.loader.p6.u var1, LivingEntity var2) {
      int var3 = __$h.e;
      _k var10000 = this;
      if (var3 == 0) {
         this.I = var1;
         if (var2 == null) {
            this.a = 0.0;
            return;
         }

         this.x(var2, var2.position());
         this.a = this.a + (Double)var1.rate().getValue() * 0.05;
         var10000 = this;
      }

      int var4 = (int)var10000.a;
      var10000 = this;
      if (var3 == 0) {
         this.a -= var4;
         if (var4 == 0) {
            return;
         }

         var10000 = this;
      }

      h0 var5 = var10000.L(var1, var4, var2.getBbWidth(), var2.getBbHeight());
      r2.I.s(var2.position().add(0.0, this.A(var2.getBbHeight()), 0.0), var5);
   }

   private double A(double var1) {
      int var3 = __$h.e;
      _k var10000 = this;
      if (var3 == 0) {
         if (this.I.style().b("Halo")) {
            return var1 + 0.22;
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (!var10000.I.style().b("Star of David")) {
            return var1 * 0.65;
         }

         var10000 = this;
      }

      if (var3 != 0) {
         return var10000.t * 0.65;
      } else {
         return Double.isFinite(var10000.t) ? this.t : var1 * 0.65;
      }
   }

   public h0 L(com.larpclient.loader.p6.u var1, int var2, double var3, double var5) {

      com.larpclient.h0 var12 = null;
      com.larpclient.h0 var13 = null;
      com.larpclient.h0 var14 = null;
      this.I = var1;
      this.V.V = 2;
      this.V.s = var2;
      this.V.d = com.larpclient.h0.k.g;
      int var10000 = __$h.e;
      byte var8 = (byte)(var1.style().b("Star of David") ? 1 : 0);
      byte var9 = (byte)(var1.style().b("Holo Diamonds") ? 1 : 0);
      byte var10 = (byte)(var1.style().b("Lightning") ? 1 : 0);
      int var7 = var10000;
      double var10002 = var3;
      double var10003 = 0.75;
      if (var7 == 0) {
         var10002 = var3 * 0.75 + 0.35;
         var10003 = var8 == 0 && var9 == 0 ? 2.0 : 2.6;
      }

      label99: {
         this.V.Y = this.V.o = var10002 * var10003;
         var12 = this.V;
         byte var21 = (byte)(var1.style().b("Halo") ? 1 : 0);
         if (var7 == 0) {
            if (var21 != 0) {
               var10002 = 0.08;
               break label99;
            }

            var21 = var8;
         }

         var10002 = var21 != 0 ? 0.1 : 0.8;
      }

      int var18;
      label93: {
         var12.g = var5 * var10002;
         var13 = this.V;
         Object var10001 = var1.theme().getValue();
         if (var7 == 0) {
            if ((Boolean)var10001) {
               var18 = com.larpclient.mk.W;
               break label93;
            }

            var10001 = var1.color().getValue();
         }

         var18 = (Integer)var10001;
      }

      label87: {
         var13.O = var18;
         var14 = this.V;
         Object var19 = var1;
         if (var7 == 0) {
            if ((Boolean)var1.theme().getValue()) {
               var18 = com.larpclient.mk.x;
               break label87;
            }

            var19 = var1.end().getValue();
         }

         var18 = (Integer)var19;
      }

      var14.M = var18;
      this.V.S = 0.85;
      this.V.W = 1.4;
      this.V.f = 0.055;
      this.V.R = 0.13;
      this.V.y = 128;
      this.V.I = -0.05;
      this.V.z = 0.1;
      this.V.i = 0.12;
      this.V.X = 0.3;
      this.V.x = 1.5;
      this.V.P = (Boolean)var1.bloom().getValue();
      this.V.F = com.larpclient.b8.y.e;
      this.V.q = ((com.larpclient.h0.q)null).q;
      this.V.H = 1.0;
      int var15 = var8;
      if (var7 == 0) {
         if (var8 != 0) {
            this.V.x = 0.6;
            this.V.X = 0.18;
         }

         var15 = 0;
      }

      byte var11;
      var11 = (byte)var15;
      var15 = (var1.style().b("Halo") ? 1 : 0);
      label80:
      if (var7 == 0) {
         if (var15 == 0) {
            this.V.O = gb.b(this.V.O, 0.85);
            this.V.M = gb.b(this.V.M, 0.65);
            this.V.R = 0.11;
            var15 = ++this.v;
            if (var7 != 0) {
               break label80;
            }

            if (var15 % 9 == 0) {
               var11 = 1;
               this.V.F = com.larpclient.b8.y.P;
               this.V.f = 0.025;
               this.V.R = 0.045;
               this.V.S = 0.18;
               this.V.W = 0.35;
               this.V.z = 0.75;
               this.V.H = 0.35;
               this.V.X = 0.08;
               this.V.O = gb.o(this.V.O, this.V.O & 0xFF000000 | 16777215, 0.35);
            }
         }

         var15 = var9;
      }

      label73:
      if (var7 == 0) {
         if (var15 != 0) {
            var15 = var11;
            if (var7 != 0) {
               break label73;
            }

            if (var11 == 0) {
               this.V.F = com.larpclient.b8.y.o;
               this.V.f = 0.03;
               this.V.R = 0.065;
               this.V.i = 0.16;
               this.V.X = 0.1;
               this.V.x = 0.9;
            }
         }

         var15 = var10;
      }

      if (var7 == 0) {
         if (var15 == 0) {
            return this.V;
         }

         this.V.F = com.larpclient.b8.y.P;
         this.V.f = 0.02;
         if (var7 != 0) {
            return this.V;
         }

         this.V.R = 0.045;
         this.V.S = 0.12;
         this.V.W = 0.32;
         this.V.z = 0.85;
         this.V.H = 0.45;
         this.V.X = 0.06;
         this.V.x = 0.4;
         var15 = var11;
      }

      if (var15 == 0) {
         this.V.O = gb.o(this.V.O, this.V.O & 0xFF000000 | 16777215, 0.35);
      }

      return this.V;
   }

   public void prepare(com.larpclient.loader.p6.u var1, LivingEntity var2, float var3, boolean var4) {


      net.minecraft.world.phys.Vec3 var32 = null;
      float var48 = 0;
      com.larpclient.module.i var53 = null;
      double var55 = 0;
      com.larpclient.loader.p6.u var50 = null;
      com.larpclient.loader.p6.u var52 = null;
      _k var54 = null;
      com.larpclient.loader.p6.u var56 = null;
      this.I = var1;
      this.Y = false;
      this.t = Double.NaN;
      int var10000 = __$h.e;
      this.o.clear();
      this.D.clear();
      this.O = this.Q = 0;
      int var5 = var10000;
      com.larpclient.gd.m[] var6 = this.m;
      int var7 = var6.length;
      int var8 = 0;

      while (true) {
         if (var8 < var7) {
            com.larpclient.gd.m var9 = var6[var8];
            var9.D();
            if (var5 != 0) {
               break;
            }

            var8++;
            if (var5 == 0) {
               continue;
            }
         }

         if (!var4) {
            return;
         }
         break;
      }

      double var31 = this.l.o(pt.S(), (Double)var1.speed().getValue());
      LivingEntity var40 = var2;
      if (var5 == 0) {
         if (var2 == null) {
            this.T = null;
            this.E = -1;
            return;
         }

         var40 = var2;
      }

      double var10;
      double var12;
      Vec3 var33;
      label235: {
         var32 = var40.getPosition(var3);
         this.x(var2, var32);
         this.Y = true;
         this.e = (Boolean)var1.bloom().getValue();
         var33 = Minecraft.getInstance().gameRenderer.mainCamera().position();
         var10 = var2.getBbWidth() * 0.75 + 0.35;
         var12 = var2.getBbHeight();
         Object var41 = var1.theme();
         if (var5 == 0) {
            if ((Boolean)var41.getValue()) {
               var10000 = com.larpclient.mk.W;
               break label235;
            }

            var41 = var1.color().getValue();
         }

         var10000 = (Integer)var41;
      }

      int var14;
      label229: {
         var14 = var10000;
         Object var43 = var1;
         if (var5 == 0) {
            if ((Boolean)var1.theme().getValue()) {
               var10000 = com.larpclient.mk.x;
               break label229;
            }

            var43 = var1.end().getValue();
         }

         var10000 = (Integer)var43;
      }

      int var15;
      label223: {
         var15 = var10000;
         LivingEntity var45 = var2;
         if (var5 == 0) {
            if (var2.hurtDuration <= 0) {
               var10000 = 10;
               break label223;
            }

            var45 = var2;
         }

         var10000 = var45.hurtDuration;
      }

      label217: {
         int var16 = var10000;
         LivingEntity var47 = var2;
         if (var5 == 0) {
            if (var2.hurtTime <= 0) {
               var48 = 0.0;
               break label217;
            }

            var47 = var2;
         }

         var48 = Math.clamp((var47.hurtTime - var3) / var16, 0.0F, 1.0F);
      }

      label248: {
         double var17;
         label249: {
            var17 = var48;
            i var49 = var1.style();
            if (var5 == 0) {
               if (var49.b("Holo Diamonds")) {
                  this.M(var32, var10, var12, var31, var33, var14, var15);
                  if (var5 == 0) {
                     break label248;
                  }
               }

               var50 = var1;
               if (var5 != 0) {
                  break label249;
               }

               var49 = var1.style();
            }

            if (var49.b("Lock On")) {
               this.i(var32, var2.getBbWidth(), var12, var31, var33, var17, var14);
               if (var5 == 0) {
                  break label248;
               }
            }

            var50 = var1;
         }

         label251: {
            i var51 = var50.style();
            if (var5 == 0) {
               if (var51.b("Lightning")) {
                  this.H(var32, var10, var12, var31, var14, var15);
                  if (var5 == 0) {
                     break label248;
                  }
               }

               var52 = var1;
               if (var5 != 0) {
                  break label251;
               }

               var51 = var1.style();
            }

            if (var51.b("Hex Shield")) {
               this.D(var32, var10, var12, var31, var33, var17, var14, var15);
               if (var5 == 0) {
                  break label248;
               }
            }

            var52 = var1;
         }

         String var10001;
         label184: {
            label253: {
               if (var5 == 0) {
                  if (!var52.style().b("Orbit")) {
                     var53 = var1.style();
                     var10001 = "Helix";
                     if (var5 != 0) {
                        break label184;
                     }

                     if (!var53.b(var10001)) {
                        break label253;
                     }
                  }

                  var52 = var1;
               }

               boolean var19 = var52.style().b("Helix");
               int var20 = 0;

               label174: {
                  while (var20 < 2) {
                     var54 = this;
                     if (var5 != 0) {
                        break label174;
                     }

                     com.larpclient.gd.m var21 = this.m[var20];
                     int var22 = 0;

                     label170: {
                        while (true) {
                           if (var22 <= 64) {
                              double var23 = var22 / 64.0;
                              if (var5 != 0) {
                                 break;
                              }

                              Vec3 var25 = T(var32, var10, var12, var31, var20, var23, var19);
                              double var26 = var19 ? Math.sin(Math.PI * var23) : C(var23);
                              double var28 = (Double)var1.width().getValue() * var26 * 3.4;
                              int var30 = gb.b(gb.o(var15, var14, var23), 0.92 * (var19 ? Math.sin(Math.PI * var23) : Math.pow(var23, 0.65)));
                              var21.j(var25, var28, var30);
                              var22++;
                              if (var5 == 0) {
                                 continue;
                              }
                           }

                           if (var19) {
                              var55 = 0.5 + 0.44 * Math.sin(var31 * 0.33 + var20 * Math.PI);
                              break label170;
                           }
                           break;
                        }

                        var55 = 1.0;
                     }

                     double var38 = var55;
                     Vec3 var58 = var32;
                     double var10002 = var10;
                     double var10003 = var12;
                     if (var5 == 0) {
                        var58 = T(var32, var10, var12, var31, var20, var38, var19);
                        var10002 = (Double)var1.width().getValue();
                        var10003 = var19 ? 1.6 : 2.1;
                     }

                     this.C(var58, var10002 * var10003, gb.o(var15, var14, var38));
                     var20++;
                     if (var5 != 0) {
                        break;
                     }
                  }

                  var54 = this;
               }

               var54.d(var32.add(0.0, 0.055, 0.0), var10 * 1.05, (Double)var1.width().getValue() * 2.0, gb.b(var15, 0.55));
               if (var5 == 0) {
                  break label248;
               }
            }

            var53 = var1.style();
            var10001 = "Energy";
         }

         if (var5 == 0) {
            if (var53.b(var10001)) {
               this.A(this.m[0], var32, var10, var12 * 0.48, var12, var31, var14, var15);
               this.A(this.m[1], var32, var10 * 0.92, var12 * 0.88, var12, -var31 * 0.83 + 2.1, var15, var14);
               this.C(Y(var32, var10, var12 * 0.48, var12, var31, pt.S(), 1.0), (Double)var1.width().getValue() * 2.1, var14);
               this.C(Y(var32, var10 * 0.92, var12 * 0.88, var12, -var31 * 0.83 + 2.1, pt.S(), 1.0), (Double)var1.width().getValue() * 2.1, var15);
               this.d(var32.add(0.0, 0.055, 0.0), var10 * 1.1, (Double)var1.width().getValue() * 2.5, gb.b(var14, 0.6));
               if (var5 == 0) {
                  break label248;
               }
            }

            var53 = var1.style();
            var10001 = "Atom";
         }

         label256: {
            if (var5 == 0) {
               if (var53.b(var10001)) {
                  this.u(var32, var10, var12, var31, var14, var15);
                  if (var5 == 0) {
                     break label248;
                  }
               }

               var56 = var1;
               if (var5 != 0) {
                  break label256;
               }

               var53 = var1.style();
               var10001 = "Vortex";
            }

            if (var53.b(var10001)) {
               this.X(var32, var10, var12, var31, var14, var15);
               if (var5 == 0) {
                  break label248;
               }
            }

            var56 = var1;
         }

         i var57 = var56.style();
         if (var5 == 0) {
            if (var57.b("Scanner")) {
               this.J(var32, var10, var12, var31, var14, var15);
               if (var5 == 0) {
                  break label248;
               }
            }

            var57 = var1.style();
         }

         if (var57.b("Star of David")) {
            this.y(var32, var10, var12, var31, var14, var15);
            if (var5 == 0) {
               break label248;
            }
         }

         Vec3 var34 = var32.add(0.0, var12 + 0.22 + Math.sin(var31 * 0.6) * 0.045, 0.0);
         this.d(var34, var10 * 1.05, (Double)var1.width().getValue() * 3.0, gb.b(var14, 0.95));
         this.d(var34, var10 * 1.05, (Double)var1.width().getValue() * 6.0, gb.b(var15, 0.25));
         this.A(this.m[0], var32, var10 * 1.05, var34.y - var32.y, var12 * 0.08, var31 * 0.65, var14, var15);
         this.C(Y(var32, var10 * 1.05, var34.y - var32.y, var12 * 0.08, var31 * 0.65, pt.S(), 1.0), (Double)var1.width().getValue() * 1.8, var14);
         this.d(var32.add(0.0, 0.055, 0.0), var10 * 1.05, (Double)var1.width().getValue() * 2.0, gb.b(var15, 0.55));
      }

      for (com.larpclient.gd.m var39 : this.m) {
         var39.T(var33);
         if (var5 != 0) {
            break;
         }
      }
   }

   private void x(LivingEntity var1, Vec3 var2) {
      _k var5;
      label35: {
         Level var4;
         label34: {
            int var3 = __$h.e;
            var4 = var1.level();
            if (var3 == 0) {
               label31: {
                  if (this.g == var4) {
                     var5 = this;
                     if (var3 != 0) {
                        break label31;
                     }

                     if (this.E == var1.getId()) {
                        var5 = this;
                        if (var3 != 0) {
                           break label35;
                        }

                        if (this.T == null) {
                           break label34;
                        }

                        var5 = this;
                        if (var3 != 0) {
                           break label35;
                        }

                        if (!(this.T.distanceToSqr(var2) > 64.0)) {
                           break label34;
                        }
                     }
                  }

                  this.a = 0.0;
                  var5 = this;
               }

               var5.A = pt.S();
            }

            r2.I.E(2);
         }

         this.g = var4;
         this.E = var1.getId();
         var5 = this;
      }

      var5.T = var2;
   }

   private void d(Vec3 var1, double var2, double var4, int var6) {
      this.o.add(new _k.l(var1, var2, var4, var6));
   }

   private void C(Vec3 var1, double var2, int var4) {
      this.D.add(new _k.n(var1, var2, gb.o(var4, var4 & 0xFF000000 | 16777215, 0.55)));
   }

   private void h(Vec3 var1, Vec3 var2, Vec3 var3, int var4, int var5, int var6, boolean var7) {
      int var8 = __$h.e;
      int var10000 = this.O;
      if (var8 == 0) {
         if (this.O == 900) {
            this.b("facet");
            return;
         }

         this.C[this.O] = var7;
         var10000 = this.O * 9;
      }

      int var9 = var10000;
      int var10 = this.O++ * 3;
      this.X[var9] = var1.x;
      this.X[var9 + 1] = var1.y;
      this.X[var9 + 2] = var1.z;
      this.X[var9 + 3] = var2.x;
      this.X[var9 + 4] = var2.y;
      this.X[var9 + 5] = var2.z;
      this.X[var9 + 6] = var3.x;
      this.X[var9 + 7] = var3.y;
      this.X[var9 + 8] = var3.z;
      this.i[var10] = var4;
      this.i[var10 + 1] = var5;
      this.i[var10 + 2] = var6;
   }

   private void O(Vec3 var1, Vec3 var2, double var3, int var5, int var6) {
      int var10000 = 0;
      _k var10;
      label29: {
         int var7 = __$h.e;
         var10000 = var5;
         label26:
         if (var7 == 0) {
            if (var5 >>> 24 == 0) {
               var10000 = var6;
               if (var7 != 0) {
                  break label26;
               }

               if (var6 >>> 24 == 0) {
                  return;
               }
            }

            var10 = this;
            if (var7 != 0) {
               break label29;
            }

            var10000 = this.Q;
         }

         if (var10000 == 900) {
            this.b("stroke");
            return;
         }

         var10 = this;
      }

      int var8 = var10.Q * 7;
      int var9 = this.Q++ * 2;
      this.U[var8] = var1.x;
      this.U[var8 + 1] = var1.y;
      this.U[var8 + 2] = var1.z;
      this.U[var8 + 3] = var2.x;
      this.U[var8 + 4] = var2.y;
      this.U[var8 + 5] = var2.z;
      this.U[var8 + 6] = var3;
      this.N[var9] = var5;
      this.N[var9 + 1] = var6;
   }

   private void b(String var1) {
      int var2 = __$h.e;
      _k var10000 = this;
      if (var2 == 0) {
         if (this.L) {
            return;
         }

         var10000 = this;
      }

      var10000.L = true;
      gw.b("TargetAura", "{} buffer full for style {}; skipping the rest of this frame's {}s", new Object[]{var1, this.I.style().getValue(), var1});
   }

   private static double v(int var0, int var1) {
      int var2 = var0 * -1640531527 + var1 * -2048144789;
      var2 ^= var2 >>> 16;
      var2 *= 2146121005;
      var2 ^= var2 >>> 15;
      var2 *= -2073254261;
      var2 ^= var2 >>> 16;
      return (var2 >>> 8) / 1.6777216E7;
   }

   private static int X(int var0, double var1) {
      return gb.o(var0, var0 & 0xFF000000 | 16777215, var1);
   }

   private void M(Vec3 var1, double var2, double var4, double var6, Vec3 var8, int var9, int var10) {
      net.minecraft.world.phys.Vec3 var67 = null;
      net.minecraft.world.phys.Vec3 var68 = null;
      net.minecraft.world.phys.Vec3 var69 = null;
      int var10000 = __$h.e;
      double var12 = (Double)this.I.width().getValue();
      int var11 = var10000;
      double var14 = pt.S();
      int var16 = 0;

      do {
         var10000 = var16;
         int var10001 = J.length;

         double var17;
         Vec3 var19;
         int var20;
         double var25;
         double var46;
         label205:
         while (true) {
            if (var10000 >= var10001) {
               return;
            }

            var17 = W(var2, var16);
            var19 = g(var1, var2, var4, var6, var16);
            var10000 = var16;
            if (var11 == 0) {
               var10000 = v(var16, (int)Math.floor(var14 * 14.0)) < 0.035 ? 1 : 0;
            }

            var20 = var10000;
            double var21 = var20 != 0 ? 0.35 : 1.0;
            if (var20 != 0) {
               var46 = Math.toRadians(J[var16][0]);
               var19 = var19.add(-Math.sin(var46) * 0.045, 0.0, Math.cos(var46) * 0.045);
            }

            double var60 = var6 * 0.8;
            var10001 = var16;
            if (var11 == 0) {
               var10001 = var16 % 2 == 0 ? 1 : -1;
            }

            var46 = var60 * var10001 + var16 * 1.3;
            var25 = 0.14 * Math.sin(var6 * 0.41 + var16 * 1.7);
            int var27 = 0;

            label147: {
               while (var27 < 6) {
                  if (var11 != 0) {
                     break label147;
                  }

                  this.G[var27] = x(var19, var17, var46, var25, var27);
                  var27++;
                  if (var11 != 0) {
                     break;
                  }
               }

               var27 = 0;
            }

            label170: {
               while (var27 < 8) {
                  if (var11 != 0) {
                     break label170;
                  }

                  int var28 = var27 & 3;
                  var10000 = var27;
                  if (var11 == 0) {
                     var10000 = var27 < 4 ? 1 : 0;
                  }

                  int var29 = var10000;
                  var10001 = var29;
                  if (var11 == 0) {
                     var10001 = var29 != 0 ? 4 : 5;
                  }

                  Vec3 var30 = this.G[var10001];
                  Vec3 var31 = this.G[var28];
                  Vec3 var32 = this.G[var28 + 1 & 3];
                  Vec3 var33 = var31.subtract(var30).cross(var32.subtract(var30));
                  Vec3 var34 = var30.add(var31).add(var32).scale(0.3333333333333333);
                  Vec3 var62 = var33;
                  Vec3 var66 = var34.subtract(var19);
                  if (var11 == 0) {
                     if (var33.dot(var66) < 0.0) {
                        var33 = var33.scale(-1.0);
                     }

                     var33 = var33.normalize();
                     var62 = var33;
                     var66 = var8.subtract(var34).normalize();
                  }

                  double var35 = var62.dot(var66);
                  double var77;
                  int var10002 = (var77 = var35 - 0.0) == 0.0 ? 0 : (var77 < 0.0 ? -1 : 1);
                  if (var11 == 0) {
                     var10002 = var10002 > 0 ? 1 : 0;
                  }

                  int var41;
                  double var42;
                  label160: {
                     this.r[var27] = (var10002 != 0);
                     double var37 = 0.5 + 0.5 * Math.sin(2.0 * (var46 + (var28 + 0.5) * Math.PI / 2.0) + var6 * 0.6 + var16);
                     double var39 = Math.max(0.0, var33.x * 0.3 + var33.y * 0.8 + var33.z * 0.52);
                     double var78;
                     var10000 = (var78 = var35 - 0.0) == 0.0 ? 0 : (var78 < 0.0 ? -1 : 1);
                     if (var11 == 0) {
                        if (var10000 > 0) {
                           double var44 = Math.pow(1.0 - var35, 1.5);
                           var41 = X(gb.o(var9, var10, var37), 0.12 * var39);
                           var42 = (0.3 + 0.3 * var44 + 0.1 * var39) * var21;
                           if (var11 == 0) {
                              break label160;
                           }
                        }

                        var10000 = gb.o(var10, var9, var37);
                     }

                     var41 = var10000;
                     var42 = 0.12 * var21;
                  }

                  int var57 = gb.b(var41, var42);
                  this.h(var30, var31, var32, gb.b(X(var41, 0.2), var42), var57, var57, false);
                  var27++;
                  if (var11 != 0) {
                     break;
                  }
               }

               var27 = 0;
            }

            while (true) {
               if (var27 >= 4) {
                  break label205;
               }

               var10000 = var27;
               var10001 = 3;
               if (var11 != 0) {
                  break;
               }

               int var48;
               int var51;
               Vec3 var70;
               boolean var10003;
               var48 = var27 + 3 & 3;
               double var49 = 0.5 + 0.5 * Math.sin(var46 + var27 * Math.PI / 2.0 + var6 * 0.6);
               var51 = X(gb.o(var9, var10, var49), 0.12);
               var67 = this.G[var27];
               var70 = this.G[var27 + 1 & 3];
               var10003 = this.r[var27];
               label200:
               if (var11 == 0) {
                  if (!var10003) {
                     var10003 = this.r[4 + var27];
                     if (var11 != 0) {
                        break label200;
                     }

                     if (!var10003) {
                        var10003 = false;
                        break label200;
                     }
                  }

                  var10003 = true;
               }

               this.L(var67, var70, var10003, var12, var51, var51, var21);
               var68 = this.G[4];
               var70 = this.G[var27];
               var10003 = this.r[var48];
               label192:
               if (var11 == 0) {
                  if (!var10003) {
                     var10003 = this.r[var27];
                     if (var11 != 0) {
                        break label192;
                     }

                     if (!var10003) {
                        var10003 = false;
                        break label192;
                     }
                  }

                  var10003 = true;
               }

               this.L(var68, var70, var10003, var12, X(var9, 0.25), var51, var21);
               var69 = this.G[5];
               var70 = this.G[var27];
               var10003 = this.r[4 + var48];
               label184:
               if (var11 == 0) {
                  if (!var10003) {
                     var10003 = this.r[4 + var27];
                     if (var11 != 0) {
                        break label184;
                     }

                     if (!var10003) {
                        var10003 = false;
                        break label184;
                     }
                  }

                  var10003 = true;
               }

               this.L(var69, var70, var10003, var12, X(var10, 0.25), var51, var21);
               var27++;
               if (var11 != 0) {
                  break label205;
               }
            }
         }

         double var50;
         label136: {
            double var47 = K(var6 * 0.12 + var16 * 0.37);
            if (var20 == 0) {
               double var74;
               label133: {
                  var50 = -1.6 * var17 + var47 * 2.85 * var17;
                  var74 = var50;
                  if (var11 == 0) {
                     if (var50 >= 0.0) {
                        var74 = var50 / (1.25 * var17);
                        break label133;
                     }

                     var74 = -var50;
                  }

                  var74 /= 1.6 * var17;
               }

               double var52 = var17 * (1.0 - var74);
               int var53 = gb.b(X(var9, 0.35), 0.75 * Math.pow(Math.sin(Math.PI * var47), 0.7));
               int var54 = 0;

               while (var54 < 4) {
                  double var55 = var54 * Math.PI / 2.0;
                  double var56 = (var54 + 1) * Math.PI / 2.0;
                  this.O(
                     f(var19, Math.cos(var55) * var52, var50, Math.sin(var55) * var52, var46, var25),
                     f(var19, Math.cos(var56) * var52, var50, Math.sin(var56) * var52, var46, var25),
                     var12 * 0.3,
                     var53,
                     var53
                  );
                  if (var11 != 0) {
                     break label136;
                  }

                  var54++;
                  if (var11 != 0) {
                     break;
                  }
               }
            }

            var50 = Math.exp(-m((var47 - 0.93) / 0.05));
            if (var11 != 0) {
               continue;
            }
         }

         if (var50 > 0.05) {
            this.C(this.G[4], var12 * 1.7 * var50, var9);
         }

         var16++;
      } while (var11 == 0);
   }

   private void L(Vec3 var1, Vec3 var2, boolean var3, double var4, int var6, int var7, double var8) {
      double var10 = (var3 ? 0.9 : 0.3) * var8;
      this.O(var1, var2, var4 * 0.45, gb.b(var6, var10), gb.b(var7, var10));
   }

   public static double W(double var0, int var2) {
      return Math.clamp(var0 * 0.17, 0.08, 0.36) * J[var2][3];
   }

   public static Vec3 g(Vec3 var0, double var1, double var3, double var5, int var7) {
      double[] var8 = J[var7];
      double var9 = Math.toRadians(var8[0]) + 0.06 * Math.sin(var5 * 0.23 + var7);
      double var11 = var1 * var8[2] * (1.0 + 0.035 * Math.sin(var5 * 0.31 + var7 * 2.3));
      double var13 = Math.max(var3 * (var8[1] + 0.035 * Math.sin(var5 * 0.5 + var7 * 1.9)), W(var1, var7) * 1.75);
      return var0.add(Math.cos(var9) * var11, var13, Math.sin(var9) * var11);
   }

   public static Vec3 x(Vec3 var0, double var1, double var3, double var5, int var7) {
      int var8 = __$h.e;
      int var10000 = var7;
      if (var8 == 0) {
         if (var7 >= 4) {
            return f(var0, 0.0, var7 == 4 ? var1 * 1.25 : -var1 * 1.6, 0.0, var3, var5);
         }

         var10000 = var7;
      }

      double var9 = var10000 * Math.PI / 2.0;
      return f(var0, Math.cos(var9) * var1, 0.0, Math.sin(var9) * var1, var3, var5);
   }

   private static Vec3 f(Vec3 var0, double var1, double var3, double var5, double var7, double var9) {
      double var11 = Math.cos(var9);
      double var13 = Math.sin(var9);
      double var15 = Math.cos(var7);
      double var17 = Math.sin(var7);
      double var19 = var3 * var11 - var5 * var13;
      double var21 = var3 * var13 + var5 * var11;
      return var0.add(var1 * var15 - var21 * var17, var19, var1 * var17 + var21 * var15);
   }

   private void i(Vec3 var1, double var2, double var4, double var6, Vec3 var8, double var9, int var11) {
      double var53 = 0;
      double var55 = 0;
      double var13 = (Double)this.I.width().getValue();
      int var10000 = __$h.e;
      double var15 = pt.S();
      int var12 = var10000;
      Vec3 var17 = o(var1, var8);
      Vec3 var18 = new Vec3(var17.z, 0.0, -var17.x);
      double var19 = 0.04;
      double var21 = var4 + 0.16;
      Vec3 var23 = var1.add(0.0, (var19 + var21) / 2.0, 0.0).add(var18.scale(var2 * 0.5 + 0.12));
      double var51 = this.A;
      if (var12 == 0) {
         var51 = Double.isFinite(this.A) ? com.larpclient.m.z((var15 - this.A) / 0.35) : 1.0;
      }

      double var24 = var51;
      double var26 = (1.0 + 0.6 * (1.0 - var24)) * (1.0 + 0.025 * Math.sin(var6 * 0.8)) * (1.0 - 0.08 * var9);
      double var28 = (var2 * 0.5 + 0.34) * var26;
      double var30 = (var21 - var19) / 2.0;
      double var32 = var30 * (1.0 + 0.6 * (1.0 - var24)) * (1.0 - 0.04 * var9);
      double var34 = Math.min(var28, var30) * 0.42;
      double var36 = 0.35 + 0.65 * var24;
      int var38 = gb.b(X(var11, 0.55 * var9), var36);
      int var39 = 0;

      while (var39 < 4) {
         label48: {
            label47: {
               var10000 = var39;
               if (var12 == 0) {
                  if (var39 == 0) {
                     break label47;
                  }

                  var10000 = var39;
               }

               if (var10000 != 3) {
                  var53 = 1.0;
                  break label48;
               }
            }

            var53 = -1.0;
         }

         double var40;
         double var42;
         label38: {
            var40 = var53;
            var42 = var39 < 2 ? 1.0 : -1.0;
            double var54 = var42;
            if (var12 == 0) {
               if (var42 > 0.0) {
                  var55 = var32;
                  break label38;
               }

               var54 = var30;
            }

            var55 = -var54;
         }

         double var44 = var55;
         com.larpclient.gd.m var46 = this.m[var39];
         var46.j(z(var23, var17, var40 * var28, var44 - var42 * var34), var13 * 1.5, gb.b(var38, 0.55));
         var46.j(z(var23, var17, var40 * var28, var44), var13 * 1.5, var38);
         var46.j(z(var23, var17, var40 * (var28 - var34), var44), var13 * 1.5, gb.b(var38, 0.55));
         var39++;
         if (var12 != 0) {
            break;
         }
      }

      double var48 = var32 + 0.2 + 0.05 * Math.sin(var6 * 0.9);
      double var41 = 0.11 * var26;
      Vec3 var43 = z(var23, var17, 0.0, var48);
      Vec3 var49 = z(var23, var17, -var41, var48 + var41 * 1.3);
      Vec3 var45 = z(var23, var17, var41, var48 + var41 * 1.3);
      int var50 = gb.b(X(var11, 0.55 * var9), 0.55 * var36);
      this.h(var43, var49, var45, var50, gb.b(var50, 0.7), gb.b(var50, 0.7), false);
      int var47 = gb.b(X(var11, 0.2), var36);
      this.O(var43, var49, var13 * 0.8, var47, var47);
      this.O(var49, var45, var13 * 0.8, var47, var47);
      this.O(var45, var43, var13 * 0.8, var47, var47);
   }

   public static Vec3 o(Vec3 var0, Vec3 var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.z - var0.z;
      double var6 = Math.hypot(var2, var4);
      return var6 < 1.0E-6 ? new Vec3(1.0, 0.0, 0.0) : new Vec3(-var4 / var6, 0.0, var2 / var6);
   }

   private static Vec3 z(Vec3 var0, Vec3 var1, double var2, double var4) {
      return var0.add(var1.x * var2, var4, var1.z * var2);
   }

   private void H(Vec3 var1, double var2, double var4, double var6, int var8, int var9) {
      double var34 = 0;
      int var35 = 0;
      int var10000 = __$h.e;
      double var11 = (Double)this.I.width().getValue();
      int var10 = var10000;
      double var13 = var6 * 1.5;
      int var15 = 0;

      while (var15 < 4) {
         label72: {
            label80: {
               double var16 = var13 + var15 * 0.37 + v(var15, 91) * 0.5;
               int var18 = (int)Math.floor(var16);
               double var19 = var16 - var18;
               int var21 = var18 * 31 + var15 * 7919;
               double var33 = v(var21, 0);
               if (var10 == 0) {
                  if (var33 < 0.22) {
                     break label80;
                  }

                  var33 = var19;
               }

               label65: {
                  if (var10 == 0) {
                     if (var33 < 0.35) {
                        var34 = 1.0;
                        break label65;
                     }

                     var33 = 1.0 - (var19 - 0.35) / 0.65;
                  }

                  var34 = m(var33);
               }

               double var22 = var34;
               var22 *= 0.72 + 0.28 * v(var21, 40 + (int)(var19 * 5.0));
               com.larpclient.gd.m var24 = this.m[var15];
               int var25 = 0;

               label81: {
                  double var10001;
                  while (true) {
                     if (var25 <= 16) {
                        var35 = var25;
                        var10001 = 16.0;
                        if (var10 != 0) {
                           break;
                        }

                        double var26 = var35 / 16.0;
                        double var28 = 0.35 + 0.65 * Math.sqrt(Math.sin(Math.PI * var26));
                        var24.j(O(var1, var2, var4, var21, var26), var11 * 2.3 * var28 * (0.8 + 0.4 * var22), gb.b(X(gb.o(var8, var9, var26), 0.1), var22));
                        var25++;
                        if (var10 == 0) {
                           continue;
                        }
                     }

                     var35 = var19;
                     if (var10 != 0) {
                        break label81;
                     }

                     var10001 = 0.45;
                     break;
                  }

                  if (var35 < var10001) {
                     this.C(O(var1, var2, var4, var21, 0.0), var11 * 2.2 * (1.0 - var19), var8);
                     this.C(O(var1, var2, var4, var21, 1.0), var11 * 2.2 * (1.0 - var19), var9);
                  }

                  var35 = v(var21, 12);
               }

               if (!(var35 < 0.35)) {
                  com.larpclient.gd.m var31 = this.m[4 + var15];
                  int var32 = 0;

                  while (var32 <= 8) {
                     double var27 = var32 / 8.0;
                     if (var10 != 0) {
                        break label72;
                     }

                     var31.j(
                        B(var1, var2, var4, var21, var27),
                        var11 * 1.4 * (1.0 - 0.7 * var27) * (0.8 + 0.4 * var22),
                        gb.b(X(var9, 0.1), 0.85 * var22 * (1.0 - 0.5 * var27))
                     );
                     var32++;
                     if (var10 != 0) {
                        break;
                     }
                  }
               }
            }

            var15++;
         }

         if (var10 != 0) {
            break;
         }
      }
   }

   public static Vec3 O(Vec3 var0, double var1, double var3, int var5, double var6) {
      int var10000 = __$h.e;
      double var9 = Math.clamp(var6, 0.0, 1.0);
      int var8 = var10000;
      double var11 = v(var5, 1) * Math.PI * 2.0;
      double var27 = 0.9 + 1.1 * v(var5, 2);
      int var10001 = var5;
      if (var8 == 0) {
         var10001 = v(var5, 3) < 0.5 ? -1 : 1;
      }

      double var13 = var27 * var10001;
      double var15 = var3 * (0.1 + 0.8 * v(var5, 4));
      double var17 = var3 * (0.1 + 0.8 * v(var5, 5));
      double var19 = var1 * (0.92 + 0.2 * v(var5, 6));
      double var21 = var11 + var13 * var9;
      double var23 = var19 * (1.0 + 0.16 * r(var5, 100, var9));
      double var25 = var15 + (var17 - var15) * var9 + r(var5, 200, var9) * Math.abs(var13) * var19 * 0.14;
      return var0.add(Math.cos(var21) * var23, Math.clamp(var25, 0.02, var3 * 1.06), Math.sin(var21) * var23);
   }

   public static Vec3 B(Vec3 var0, double var1, double var3, int var5, double var6) {
      double var8 = Math.clamp(var6, 0.0, 1.0);
      Vec3 var10 = O(var0, var1, var3, var5, 0.3 + 0.4 * v(var5, 7));
      double var11 = Math.atan2(var10.z - var0.z, var10.x - var0.x) + (v(var5, 8) - 0.5) * 0.9;
      double var13 = var1 * (1.3 + 0.2 * v(var5, 9));
      double var15 = Math.clamp(var10.y - var0.y + (v(var5, 11) - 0.5) * var3 * 0.3, 0.02, var3 * 1.06);
      Vec3 var17 = var0.add(Math.cos(var11) * var13, var15, Math.sin(var11) * var13);
      double var18 = r(var5, 300, var8) * var10.distanceTo(var17) * 0.18;
      Vec3 var20 = var10.lerp(var17, var8);
      return new Vec3(var20.x, var0.y + Math.clamp(var20.y - var0.y + var18, 0.02, var3 * 1.06), var20.z);
   }

   private static double r(int var0, int var1, double var2) {
      double var5 = 0.0;
      double var7 = 1.0;
      double var9 = 0.0;
      int var4 = __$h.e;
      int var11 = 0;

      double var10000;
      double var10001;
      while (true) {
         if (var11 < 4) {
            int var12 = 2 << var11;
            int var13 = Math.min((int)(var2 * var12), var12 - 1);
            var10000 = var2 * var12;
            var10001 = var13;
            if (var4 != 0) {
               break;
            }

            double var14;
            label33: {
               var14 = var10000 - var10001;
               int var20 = var13;
               if (var4 == 0) {
                  if (var13 == 0) {
                     var10000 = 0.0;
                     break label33;
                  }

                  var20 = var0;
               }

               var10000 = v(var20, var1 + var11 * 20 + var13) * 2.0 - 1.0;
            }

            double var16;
            label27: {
               var16 = var10000;
               int var22 = var13;
               int var24 = 1;
               if (var4 == 0) {
                  if (var13 + 1 == var12) {
                     var10000 = 0.0;
                     break label27;
                  }

                  var22 = var0;
                  var24 = var1 + var11 * 20 + var13 + 1;
               }

               var10000 = v(var22, var24) * 2.0 - 1.0;
            }

            double var18 = var10000;
            var5 += var7 * (var16 + (var18 - var16) * var14);
            var9 += var7;
            var11++;
            var7 *= 0.62;
            if (var4 == 0) {
               continue;
            }
         }

         var10000 = var5;
         var10001 = var9;
         break;
      }

      return var10000 / var10001;
   }

   private void D(Vec3 var1, double var2, double var4, double var6, Vec3 var8, double var9, int var11, int var12) {
      double var14 = (Double)this.I.width().getValue();
      double var16 = var2 * 1.05;
      double var18 = Math.PI / 7;
      double var20 = var18 * var16 / Math.sqrt(3.0);
      double var22 = var20 * 1.5;
      double var24 = var4 + 0.12;
      double var26 = var6 * 0.04;
      int var28 = Math.clamp((int)Math.ceil(var24 / var22) + 1, 2, 10);
      double var29 = (K(var6 * 0.09) * 1.4 - 0.2) * var24;
      int var10000 = __$h.e;
      double var31 = Math.atan2(var8.z - var1.z, var8.x - var1.x);
      double var33 = var4 * 0.55;
      double var35 = (1.0 - var9) * Math.PI * var16;
      int var37 = 0;
      int var13 = var10000;

      while (var37 < var28) {
         double var38 = var20 * 0.9 + var37 * var22;
         double var73 = com.larpclient.m.z(var38 / (var20 * 1.2));
         double var10001 = var24 + var20 * 0.5 - var38;
         double var10002 = var20 * 1.6;

         label80:
         while (true) {
            double var40 = var73 * com.larpclient.m.z(var10001 / var10002);
            double var78;
            var10000 = (var78 = var40 - 0.01) == 0.0 ? 0 : (var78 < 0.0 ? -1 : 1);
            if (var13 == 0) {
               if (var10000 < 0) {
                  break;
               }

               var10000 = gb.o(var11, var12, Math.clamp(var38 / var24, 0.0, 1.0));
            }

            int var42 = var10000;
            int var43 = 0;

            while (true) {
               if (var43 >= 14) {
                  break label80;
               }

               var73 = var26;
               var10001 = var43;
               var10002 = (var37 & 1) * 0.5;
               if (var13 != 0) {
                  break;
               }

               double var44 = var26 + (var10001 + var10002) * var18;
               double var46 = Math.cos(var44 - var31);
               double var48 = 0.25 + 0.75 * com.larpclient.m.z((var46 + 0.25) / 0.75);
               double var50 = Math.exp(-m((var38 - var29) / (var20 * 1.3)));
               double var52 = var6 * 0.22 + v(var43, var37 + 400) * 8.0;
               int var54 = (int)Math.floor(var52);
               double var75 = v(var43 * 131 + var37, var54);
               if (var13 == 0) {
                  var75 = var75 < 0.1 ? m(1.0 - (var52 - var54)) : 0.0;
               }

               double var55 = var75;
               double var57 = 0.0;
               double var76 = var9;
               if (var13 == 0) {
                  if (var9 > 0.0) {
                     double var59 = Math.IEEEremainder(var44 - var31, Math.PI * 2);
                     double var61 = Math.hypot(var59 * var16, var38 - var33);
                     var57 = Math.exp(-m((var61 - var35) / (var20 * 1.4))) * Math.pow(var9, 0.6) + 0.5 * var9 * var9 * var9;
                  }

                  var76 = var40 * var48;
               }

               double var71 = var76;
               double var72 = Math.min(1.0, (0.2 + 0.45 * var50 + 0.5 * var55 + 0.8 * var57) * var71);
               double var63 = Math.min(1.0, (0.05 * var50 + 0.3 * var55 + 0.4 * var57) * var71);
               int var65 = gb.b(X(var42, 0.08 + 0.5 * Math.min(1.0, var57)), var72);
               Vec3 var77 = L(var1, var16, var20, var44, var38, 5, 0.88);

               label70:
               while (true) {
                  Vec3 var66 = var77;
                  Vec3 var67 = null;
                  if (var63 > 0.01) {
                     var67 = var1.add(Math.cos(var44) * var16, var38, Math.sin(var44) * var16);
                  }

                  int var68 = gb.b(X(gb.o(var12, var11, var55), 0.3 * Math.min(1.0, var57)), var63);
                  int var69 = 0;

                  while (true) {
                     if (var69 >= 6) {
                        break label70;
                     }

                     var77 = var1;
                     if (var13 != 0) {
                        break;
                     }

                     Vec3 var70 = L(var1, var16, var20, var44, var38, var69, 0.88);
                     if (var13 == 0) {
                        this.O(var66, var70, var14 * 0.38, var65, var65);
                        if (var67 != null) {
                           this.h(var67, var66, var70, var68, gb.b(var68, 0.45), gb.b(var68, 0.45), true);
                        }

                        var66 = var70;
                        var69++;
                     }

                     if (var13 != 0) {
                        break label70;
                     }
                  }
               }

               var43++;
               if (var13 != 0) {
                  break label80;
               }
            }
         }

         var37++;
         if (var13 != 0) {
            break;
         }
      }
   }

   public static Vec3 L(Vec3 var0, double var1, double var3, double var5, double var7, int var9, double var10) {
      double var12 = (Math.PI / 2) + Math.floorMod(var9, 6) * Math.PI / 3.0;
      double var14 = Math.cos(var12) * var3 * var10;
      double var16 = Math.sin(var12) * var3 * var10;
      double var18 = var5 + var14 / var1;
      return var0.add(Math.cos(var18) * var1, var7 + var16, Math.sin(var18) * var1);
   }

   public static Vec3 T(Vec3 var0, double var1, double var3, double var5, int var7, double var8, boolean var10) {
      double var21;
      double var10000;
      label19: {
         int var11 = __$h.e;
         var10000 = var5;
         var21 = var7;
         if (var11 == 0) {
            var10000 = var5 + var21 * Math.PI;
            if (var10) {
               var21 = var8 * Math.PI * 4.0;
               break label19;
            }

            var21 = -(1.0 - var8) * Math.PI;
         }

         var21 *= 1.85;
      }

      double var12 = var10000 + var21;
      double var14 = Math.sin(var12 * 2.3 + var5 * 0.23 + var7);
      double var16 = var1 * (1.0 + 0.045 * var14);
      double var18 = var10 ? var3 * (0.06 + 0.97 * var8) : 0.54 * var3 + Math.sin(var12 * 1.2) * var3 * 0.34;
      var18 += Math.sin(var12 * 1.7 - var5 * 0.31) * var3 * 0.025;
      return var0.add(Math.cos(var12) * var16, var18, Math.sin(var12) * var16);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void u(Vec3 var1, double var2, double var4, double var6, int var8, int var9) {
      int var10000 = __$h.e;
      Vec3 var11 = var1.add(0.0, var4 * 0.55, 0.0);
      double var12 = var2 * 1.15;
      int var10 = var10000;
      double var14 = (Double)this.I.width().getValue();
      int var16 = 0;

      while (true) {
         if (var16 < 3) {
            double var17 = var6 * 0.18 + var16 * Math.PI * 2.0 / 3.0;
            double var19 = var6 * (1.0 + var16 * 0.17) + var16 * 2.1;
            if (var10 != 0) {
               break;
            }

            int var21 = gb.o(var8, var9, var16 / 2.0);
            int var22 = 0;

            label56:
            while (true) {
               if (var22 <= 48) {
                  if (var10 == 0) {
                     this.m[var16].j(M(var11, var12, var4, var17, var22 / 48.0 * Math.PI * 2.0), var14 * 1.3, gb.b(var21, 0.24));
                     var22++;
                     if (var10 == 0) {
                        continue;
                     }

                     var22 = 0;
                     if (var22 > 32) {
                        break;
                     }
                  } else if (var22 > 32) {
                     break;
                  }
               } else {
                  var22 = 0;
                  if (var22 > 32) {
                     break;
                  }
               }

               while (true) {
                  double var23 = var22 / 32.0;
                  com.larpclient.gd.m var25 = this.m[var16 + 3];
                  Vec3 var10001 = M(var11, var12, var4, var17, var19 - (1.0 - var23) * Math.PI * 1.1);
                  if (var10 == 0) {
                     var25.j(var10001, var14 * C(var23) * 3.2, gb.b(gb.o(var9, var8, var23), 0.95 * Math.pow(var23, 0.65)));
                     if (var10 != 0 || ++var22 > 32) {
                        break label56;
                     }
                  } else {
                     var25.j(var10001, var14 * 1.3, gb.b(var21, 0.24));
                     var22++;
                     if (var10 == 0) {
                        break;
                     }

                     var22 = 0;
                     if (var22 > 32) {
                        break label56;
                     }
                  }
               }
            }

            this.C(M(var11, var12, var4, var17, var19), var14 * 2.0, var21);
            var16++;
            if (var10 == 0) {
               continue;
            }
         }

         this.d(var1.add(0.0, 0.055, 0.0), var2 * 1.05, var14 * 2.0, gb.b(var9, 0.5));
         break;
      }
   }

   public static Vec3 M(Vec3 var0, double var1, double var3, double var5, double var7) {
      double var9 = Math.toRadians(56.0);
      double var11 = Math.min(var1 * Math.sin(var9), var3 * 0.42);
      double var13 = Math.cos(var7);
      double var15 = Math.sin(var7);
      double var17 = var1 * Math.cos(var9) * var15;
      return var0.add(Math.cos(var5) * var1 * var13 - Math.sin(var5) * var17, var11 * var15, Math.sin(var5) * var1 * var13 + Math.cos(var5) * var17);
   }

   private void X(Vec3 var1, double var2, double var4, double var6, int var8, int var9) {
      int var10000 = __$h.e;
      double var11 = (Double)this.I.width().getValue();
      int var13 = 0;
      int var10 = var10000;

      while (true) {
         if (var13 < 3) {
            double var14 = K(var6 * 0.12 + var13 / 3.0);
            if (var10 != 0) {
               break;
            }

            int var16 = 0;

            label27: {
               while (var16 <= 64) {
                  double var17 = var16 / 64.0;
                  if (var10 != 0) {
                     break label27;
                  }

                  double var19 = G(var17);
                  double var21 = Math.exp(-m((var17 - var14) / 0.09));
                  this.m[var13]
                     .j(
                        r(var1, var2, var4, var6, var13, var17),
                        var11 * (1.6 + 1.6 * var17) * (1.0 + 0.7 * var21) * var19,
                        gb.b(gb.o(var8, var9, var17), (0.38 + 0.57 * var21) * var19)
                     );
                  var16++;
                  if (var10 != 0) {
                     break;
                  }
               }

               this.C(r(var1, var2, var4, var6, var13, var14), var11 * 1.9 * G(var14), gb.o(var8, var9, var14));
               var13++;
            }

            if (var10 == 0) {
               continue;
            }
         }

         this.d(var1.add(0.0, 0.055, 0.0), var2 * 0.8, var11 * 2.0, gb.b(var8, 0.55));
         this.d(var1.add(0.0, var4 * 1.1, 0.0), var2 * 1.36, var11 * 1.6, gb.b(var9, 0.32));
         break;
      }
   }

   public static Vec3 r(Vec3 var0, double var1, double var3, double var5, int var7, double var8) {
      double var10 = var5 * 0.9 + var7 * Math.PI * 2.0 / 3.0 - var8 * Math.PI * 2.3;
      double var12 = var1 * (0.72 + 0.62 * Math.pow(var8, 1.3));
      return var0.add(Math.cos(var10) * var12, var3 * (0.02 + 1.08 * var8), Math.sin(var10) * var12);
   }

   private static double G(double var0) {
      return Math.pow(Math.sin(Math.PI * Math.clamp(var0, 0.0, 1.0)), 0.6);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void J(Vec3 var1, double var2, double var4, double var6, int var8, int var9) {
      double var27 = 0;
      double var11 = (Double)this.I.width().getValue();
      double var13 = var6 * 0.45;
      int var10000 = __$h.e;
      double var15 = E(var4, var13);
      double var17 = Math.sin(var13);
      int var10 = var10000;
      double var19 = Math.abs(var17) * var4 * 0.32;
      double var21 = Math.min(1.0, var19 * 8.0);
      this.d(var1.add(0.0, var15, 0.0), var2 * 1.02, var11 * 2.6, gb.b(var8, 0.95));
      this.d(var1.add(0.0, var15, 0.0), var2 * 1.02, var11 * 7.0, gb.b(var9, 0.28));
      int var23 = 1;

      while (true) {
         if (var23 <= 6) {
            var27 = var21;
            if (var10 != 0) {
               break;
            }

            double var29;
            var10000 = (var29 = var21 - 0.02) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
            if (var10 == 0) {
               if (var10000 > 0) {
                  double var24 = var23 / 6.0;
                  this.d(
                     var1.add(0.0, var15 - Math.signum(var17) * var19 * var24, 0.0),
                     var2 * (1.02 - 0.04 * var24),
                     var11 * 1.6,
                     gb.b(gb.o(var8, var9, var24), 0.55 * Math.pow(1.0 - var24, 1.4) * var21)
                  );
                  var23++;
                  if (var10 == 0) {
                     continue;
                  }
               }

               var10000 = 0;
            }

            var23 = var10000;
         } else {
            var23 = 0;
         }

         if (var23 >= 2) {
            return;
         }

         var27 = var6 * 1.1 + var23 * Math.PI;
         break;
      }

      while (true) {
         double var26 = var27;
         Vec3 var10001 = var1.add(Math.cos(var26) * var2 * 1.02, var15, Math.sin(var26) * var2 * 1.02);
         double var10002 = var11 * 1.8;
         int var10003 = var23;
         if (var10 == 0) {
            var10003 = var23 == 0 ? var8 : var9;
         }

         this.C(var10001, var10002, var10003);
         if (var10 != 0 || ++var23 >= 2) {
            return;
         }

         var27 = var6 * 1.1 + var23 * Math.PI;
      }
   }

   public static double E(double var0, double var2) {
      return 0.04 + (0.5 - 0.5 * Math.cos(var2)) * (var0 + 0.06);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void y(Vec3 var1, double var2, double var4, double var6, int var8, int var9) {
      double var32 = 0;
      double var11 = (Double)this.I.width().getValue();
      double var13 = var6 * 0.45;
      double var15 = Math.sin(var13);
      int var10000 = __$h.e;
      double var17 = var2 * 1.3 * (1.0 + 0.025 * Math.sin(var6 * 0.5));
      double var19 = var6 * 0.1;
      double var21 = E(var4, var13);
      double var23 = Math.abs(var15) * var4 * 0.32;
      double var25 = Math.min(1.0, var23 * 8.0);
      this.t = var21;
      Vec3 var27 = var1.add(0.0, var21, 0.0);
      this.k(var27, var17, var19, var6, var8, var9, 1.0, 1.0, 0, true);
      int var10 = var10000;
      int var28 = 1;

      label56: {
         while (true) {
            if (var28 <= 2) {
               var32 = var25;
               if (var10 != 0) {
                  break label56;
               }

               double var34;
               var10000 = (var34 = var25 - 0.02) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
               if (var10 != 0) {
                  var28 = var10000;
                  break;
               }

               if (var10000 > 0) {
                  double var29 = var28 / 2.0;
                  this.k(
                     var1.add(0.0, var21 - Math.signum(var15) * var23 * var29, 0.0),
                     var17 * (1.0 - 0.04 * var29),
                     var19,
                     var6,
                     var8,
                     var9,
                     (var28 == 1 ? 0.42 : 0.16) * var25,
                     0.7,
                     var28 * 6,
                     false
                  );
                  var28++;
                  if (var10 == 0) {
                     continue;
                  }
               }
            }

            this.d(var27, var17 * 1.12, var11 * 2.4, gb.b(var8, 0.85));
            this.d(var27, var17 * 1.24, var11 * 1.2, gb.b(var9, 0.45));
            var28 = 1;
            break;
         }

         if (var28 > 4) {
            return;
         }

         var32 = var25;
      }

      while (true) {
         double var10001 = 0.02;
         if (var10 == 0) {
            if (!(var32 > 0.02)) {
               break;
            }

            var32 = var28;
            var10001 = 4.0;
         }

         double var31 = var32 / var10001;
         this.d(
            var1.add(0.0, var21 - Math.signum(var15) * var23 * var31, 0.0),
            var17 * 1.12 * (1.0 - 0.04 * var31),
            var11 * 1.4,
            gb.b(gb.o(var8, var9, var31), 0.4 * Math.pow(1.0 - var31, 1.4) * var25)
         );
         if (var10 != 0 || ++var28 > 4) {
            break;
         }

         var32 = var25;
      }
   }

   private void k(Vec3 var1, double var2, double var4, double var6, int var8, int var9, double var10, double var12, int var14, boolean var15) {
      int var10000 = __$h.e;
      double var17 = (Double)this.I.width().getValue();
      int var16 = var10000;
      int var19 = 0;

      while (true) {
         if (var19 < 2) {
            if (var16 != 0) {
               break;
            }

            var10000 = var19;
            if (var16 == 0) {
               var10000 = var19 == 0 ? var8 : var9;
            }

            int var20 = var10000;
            double var35 = var6 * 0.09;
            int var10001 = var19;
            if (var16 == 0) {
               var10001 = var19 == 0 ? 1 : -1;
            }

            double var21 = K(var35 * var10001 + var19 * 0.5);
            int var23 = 0;

            label92: {
               while (true) {
                  if (var23 < 3) {
                     if (var16 != 0) {
                        break;
                     }

                     Vec3 var24 = d$Vec3(var1, var2, var4, var19 + var23 * 2);
                     Vec3 var25 = d$Vec3(var1, var2, var4, var19 + var23 * 2 + 2);
                     int var26 = 0;

                     label86: {
                        while (var26 <= 16) {
                           double var27 = var26 / 16.0;
                           if (var16 != 0) {
                              break label86;
                           }

                           double var29 = (var23 + var27) / 3.0 - var21;
                           double var31 = Math.exp(-m(var29 - Math.rint(var29)) / 0.006);
                           this.m[var14 + var19 * 3 + var23]
                              .j(var24.lerp(var25, var27), var17 * (2.6 + 1.6 * var31) * var12, gb.b(var20, (0.72 + 0.28 * var31) * var10));
                           var26++;
                           if (var16 != 0) {
                              break;
                           }
                        }

                        var23++;
                     }

                     if (var16 == 0) {
                        continue;
                     }
                  }

                  var10000 = (var15 ? 1 : 0);
                  if (var16 == 0) {
                     if (var15 == false) {
                        break label92;
                     }

                     var10000 = (int)(var21 * 3.0);
                  }

                  var23 = var10000;
                  break;
               }

               this.C(d$Vec3(var1, var2, var4, var19 + var23 * 2).lerp(d$Vec3(var1, var2, var4, var19 + var23 * 2 + 2), var21 * 3.0 - var23), var17 * 2.3, var20);
            }

            var19++;
            if (var16 == 0) {
               continue;
            }
         }

         byte var37 = (byte)(var15 ? 1 : 0);
         if (var16 == 0) {
            if ((var15 ? 1 : 0) == 0) {
               break;
            }

            var37 = 0;
         }

         var19 = var37;

         while (var19 < 6) {
            Vec3 var38 = d$Vec3(var1, var2, var4, var19);
            double var10002 = var17 * 1.5;
            int var10003 = var19;
            if (var16 == 0) {
               var10003 = var19 % 2 == 0 ? var8 : var9;
            }

            this.C(var38, var10002, var10003);
            var19++;
            if (var16 != 0) {
               return;
            }
         }

         return;
      }
   }

   public static Vec3 d$Vec3(Vec3 var0, double var1, double var3, int var5) {
      double var6 = var3 + Math.floorMod(var5, 6) * Math.PI / 3.0;
      return var0.add(Math.cos(var6) * var1, 0.0, Math.sin(var6) * var1);
   }

   private static double K(double var0) {
      return var0 - Math.floor(var0);
   }

   private static double m(double var0) {
      return var0 * var0;
   }

   private static double C(double var0) {
      return (0.12 + 0.88 * Math.pow(var0, 0.8)) * com.larpclient.m.z(var0 / 0.08);
   }

   private static Vec3 Y(Vec3 var0, double var1, double var3, double var5, double var7, double var9, double var11) {
      double var13 = var7 - (1.0 - var11) * 2.4;
      double var15 = Math.sin(var13 * 2.1 + var9 * 0.7);
      double var17 = var1 * (1.0 + var15 * 0.045);
      return var0.add(Math.cos(var13) * var17, var3 + var5 * 0.045 * Math.sin(var13 * 1.6), Math.sin(var13) * var17);
   }

   public void render(sd var1, boolean var2) {
      double var26 = 0;
      int var3 = __$h.e;
      int var10000 = (this.Y ? 1 : 0);
      if (var3 == 0) {
         if (!this.Y) {
            return;
         }

         var10000 = (var2 ? 1 : 0);
      }

      label145: {
         if (var3 == 0) {
            if (!(var10000 != 0)) {
               break label145;
            }

            var10000 = (this.e ? 1 : 0);
         }

         if (!(var10000 != 0)) {
            return;
         }
      }

      long var4 = q2.W();
      var1.blend(com.larpclient.h0.q.q);
      com.larpclient.gd.m[] var6 = this.m;
      int var7 = var6.length;
      int var8 = 0;

      label133: {
         while (true) {
            if (var8 < var7) {
               com.larpclient.gd.m var9 = var6[var8];
               var1.s(var9, true);
               if (var3 != 0) {
                  break;
               }

               var8++;
               if (var3 == 0) {
                  continue;
               }
            }

            if (var2) {
               var26 = 0.5;
               break label133;
            }
            break;
         }

         var26 = 1.0;
      }

      double var16 = var26;
      boolean[] var17 = new boolean[]{false, true};
      int var20 = var17.length;
      int var10 = 0;

      label121:
      while (true) {
         if (var10 < var20) {
            boolean[] var27 = var17;
            int var10001 = var10;

            label116:
            while (true) {
               var10000 = (var27[var10001] ? 1 : 0);
               if (var3 != 0) {
                  break label121;
               }

               byte var11 = var10000;
               var1.blend(var11 != 0 ? com.larpclient.h0.q.q : com.larpclient.h0.q.m);
               int var12 = 0;

               while (true) {
                  if (var12 >= this.O) {
                     break label116;
                  }

                  var27 = this.C;
                  var10001 = var12;
                  if (var3 != 0) {
                     break;
                  }

                  label111: {
                     var10000 = (this.C[var12] ? 1 : 0);
                     if (var3 == 0) {
                        if (var10000 != var11) {
                           break label111;
                        }

                        var10000 = var12 * 9;
                     }

                     int var13 = var10000;
                     int var14 = var12 * 3;
                     int var15 = gb.b(this.i[var14 + 2], var16);
                     var1.vertex(this.X[var13], this.X[var13 + 1], this.X[var13 + 2], gb.b(this.i[var14], var16));
                     var1.vertex(this.X[var13 + 3], this.X[var13 + 4], this.X[var13 + 5], gb.b(this.i[var14 + 1], var16));
                     var1.vertex(this.X[var13 + 6], this.X[var13 + 7], this.X[var13 + 8], var15);
                     var1.vertex(this.X[var13 + 6], this.X[var13 + 7], this.X[var13 + 8], var15);
                  }

                  var12++;
                  if (var3 != 0) {
                     break label116;
                  }
               }
            }

            var10++;
            if (var3 == 0) {
               continue;
            }
         }

         var10000 = (byte)0;
         break;
      }

      var8 = var10000;

      while (var8 < this.Q) {
         var20 = var8 * 7;
         var10 = var8 * 2;
         var1.n(
            this.U[var20],
            this.U[var20 + 1],
            this.U[var20 + 2],
            this.U[var20 + 3],
            this.U[var20 + 4],
            this.U[var20 + 5],
            this.U[var20 + 6],
            this.U[var20 + 6],
            this.N[var10],
            this.N[var10 + 1]
         );
         var8++;
         if (var3 != 0) {
            break;
         }
      }

      Iterator var19 = this.o.iterator();

      while (true) {
         if (var19.hasNext()) {
            _k.l var22 = (_k.l)var19.next();
            var1.S(var22.center(), var22.radius(), var22.width(), var22.color());
            if (var3 != 0) {
               break;
            }

            if (var3 == 0) {
               continue;
            }
         }

         var19 = this.D.iterator();
         break;
      }

      while (true) {
         if (var19.hasNext()) {
            _k.n var23 = (_k.n)var19.next();
            Vec3 var25 = var23.center();
            if (var3 != 0) {
               break;
            }

            label73: {
               sd var30 = var1;
               double var31 = var25.x;
               double var10002 = var25.y;
               double var10003 = var25.z;
               double var10004 = var23.size() * (var2 ? 1.8 : 2.6);
               double var10005 = 0.0;
               int var10006 = gb.b(var23.color(), var2 ? 0.35 : 0.18);
               if (var3 == 0) {
                  var1.b(var31, var10002, var10003, var10004, 0.0, var10006);
                  if (var2) {
                     break label73;
                  }

                  var30 = var1;
                  var31 = var25.x;
                  var10002 = var25.y;
                  var10003 = var25.z;
                  var10004 = var23.size();
                  var10005 = 0.0;
                  var10006 = var23.color();
               }

               var30.b(var31, var10002, var10003, var10004, var10005, var10006);
            }

            if (var3 == 0) {
               continue;
            }
         }

         var1.blend(com.larpclient.h0.q.m);
         q2.h("TargetAura", var4);
         break;
      }
   }

   private void A(com.larpclient.gd.m var1, Vec3 var2, double var3, double var5, double var7, double var9, int var11, int var12) {
      int var14 = 0;
      int var13 = __$h.e;

      while (var14 <= 32) {
         double var15 = var14 / 32.0;
         Vec3 var17 = Y(var2, var3, var5, var7, var9, pt.S(), var15);
         double var18 = (Double)this.I.width().getValue() * C(var15) * 3.4;
         int var20 = gb.b(gb.o(var12, var11, var15), Math.pow(var15, 0.65));
         var1.j(var17, var18, var20);
         var14++;
         if (var13 != 0) {
            break;
         }
      }
   }

   public void clear() {
      this.a = 0.0;
      this.v = 0;
      this.Y = false;
      this.t = Double.NaN;
      this.T = null;
      this.g = null;
      this.E = -1;
      this.A = Double.NaN;
      this.o.clear();
      int var10000 = __$h.e;
      this.D.clear();
      this.O = this.Q = 0;
      com.larpclient.gd.m[] var2 = this.m;
      int var3 = var2.length;
      int var4 = 0;
      int var1 = var10000;

      while (true) {
         if (var4 < var3) {
            com.larpclient.gd.m var5 = var2[var4];
            var5.D();
            if (var1 != 0) {
               break;
            }

            var4++;
            if (var1 == 0) {
               continue;
            }
         }

         this.l.W();
         r2.I.E(2);
         break;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record l(Vec3 center, double radius, double width, int color) {
   }

   private record n(Vec3 center, double size, int color) {
   }
}
