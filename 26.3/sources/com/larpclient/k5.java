package com.larpclient;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.world.phys.Vec3;

public final class k5 {
   static final int J = 128;
   static final int u = 16;
   static final int X = 8;
   static final int Z = 3;
   static final int F = 382;
   private final Map<Integer, k5.o> i = new LinkedHashMap<>();
   private long P;
   private boolean o;
   private h0.q L = ((h0.q)null).q;
   public k5.k B = k5.k.y;
   public j.v v = j.v.C;
   public m.i I = ((m.i)null).Q;
   public double y = 1.2;
   public double e = 0.12;
   public boolean m = true;
   public boolean a = true;
   public int G = mk.W;
   public int x;
   private static  String[] b;
   private static  String[] c;

   public k5() {
      this.x = mk.x;
      gw.C(a(-17970, 10991), "Body trail engine initialized: {} sources, {} points per source", 16, 128);
   }

   public boolean c() {
      return this.i.isEmpty();
   }

   public int R() {
      return this.i.size();
   }

   public int L() {
      return this.i.values().stream().mapToInt(var0 -> var0.k).sum();
   }

   public boolean F() {
      return this.o;
   }

   public void I() {
      this.i.clear();
      this.P = 0L;
      this.o = false;
   }

   public void c$V() {
      this.P++;
      this.i.values().removeIf(var1 -> {
         int var2 = gw.v;

         int var10000;
         while (true) {
            if (var1.k > 0) {
               double var3;
               var10000 = (var3 = this.P - var1.d[var1.r] - this.y * 20.0) == 0.0 ? 0 : (var3 < 0.0 ? -1 : 1);
               if (var2 != 0 || var2 != 0) {
                  break;
               }

               if (var10000 > 0) {
                  var1.r = (var1.r + 1) % 128;
                  var1.k--;
                  if (var2 == 0) {
                     continue;
                  }
               }
            }

            var10000 = var1.k;
            break;
         }

         if (var2 == 0) {
            var10000 = var10000 == 0 ? 1 : 0;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      });
   }

   public void w(int var1, Vec3 var2, double var3, double var5) {
      int var7 = gw.v;
      double var10000 = var2.x;
      if (var7 == 0) {
         if (!Double.isFinite(var2.x)) {
            return;
         }

         var10000 = var2.y;
      }

      if (var7 == 0) {
         if (!Double.isFinite(var10000)) {
            return;
         }

         var10000 = var2.z;
      }

      label101: {
         if (var7 == 0) {
            if (!Double.isFinite(var10000)) {
               return;
            }

            var10000 = var3;
            if (var7 != 0) {
               break label101;
            }
         }

         if (!Double.isFinite(var10000)) {
            return;
         }

         var10000 = var5;
      }

      if (var7 == 0) {
         if (!Double.isFinite(var10000)) {
            return;
         }

         var3 = Math.clamp(var3, 0.1, 6.0);
         var10000 = Math.clamp(var5, 0.1, 4.0);
      }

      var5 = var10000;
      k5.o var8 = this.i.get(var1);
      k5.o var16 = var8;
      if (var7 == 0) {
         if (var8 == null && var7 == 0) {
            if (this.i.size() >= 16) {
               return;
            }

            var8 = new k5.o();
            this.i.put(var1, var8);
         }

         var16 = var8;
      }

      double var9 = var16.z;
      k5.o var17 = var8;
      if (var7 == 0) {
         label63:
         if (var8.k > 0) {
            int var11 = (var8.r + var8.k - 1) % 128;
            double var12 = var8.H[var11].distanceToSqr(var2);
            var10000 = var12;
            if (var7 == 0) {
               if (var12 > 64.0) {
                  var8.r = var8.k = 0;
                  if (var7 == 0) {
                     break label63;
                  }
               }

               var10000 = var12;
            }

            label70:
            if (var7 == 0) {
               if (var10000 < 4.0E-4) {
                  var10000 = Math.abs(var8.w[var11] - var3);
                  if (var7 != 0) {
                     break label70;
                  }

                  if (var10000 < 0.02) {
                     return;
                  }
               }

               var10000 = var9 + Math.sqrt(var12);
            }

            var9 = var10000;
         }

         var17 = var8;
      }

      if (var7 == 0) {
         if (var17.k == 128) {
            var8.r = (var8.r + 1) % 128;
            var8.k--;
         }

         var17 = var8;
      }

      int var15 = (var17.r + var8.k++) % 128;
      var8.H[var15] = var2;
      var8.w[var15] = var3;
      var8.i[var15] = var5;
      var8.f[var15] = var8.z = var9;
      var8.d[var15] = this.P;
   }

   public void x(Vec3 var1, float var2) {
      k5 var12 = null;
      int var10000 = gw.v;
      this.o = false;
      int var3 = var10000;
      this.L = this.B == ((k5.k)null).Q ? ((h0.q)null).m : ((h0.q)null).q;
      double var4 = pt.S();

      for (k5.o var7 : this.i.values()) {
         var7.D = false;
         var7.F = var7.M = 0;
         k5 var10 = this;
         if (var3 == 0) {
            this.h(var7, var2);
            if (var7.Q < 2) {
               continue;
            }

            var10 = this;
         }

         var10000 = var10.B.ordinal();
         if (var3 == 0) {
            switch (var10000) {
               case 0:
                  this.n(var7, var1, var4);
                  if (var3 == 0) {
                     break;
                  }
               case 1:
                  this.d(var7, var1, var4);
                  if (var3 == 0) {
                     break;
                  }
               case 2:
                  this.p(var7, var1, var4);
                  if (var3 == 0) {
                     break;
                  }
               case 3:
                  this.t(var7, var1, var4);
                  if (var3 == 0) {
                     break;
                  }
               case 4:
                  this.G(var7, var1, var4);
            }

            var10000 = 0;
         }

         int var8 = var10000;

         while (true) {
            if (var8 < var7.F) {
               gd.m var9 = var7.B[var8];
               if (var3 == 0) {
                  var12 = this;
                  if (var3 != 0) {
                     break;
                  }

                  if (this.v != j.v.H) {
                     var9.M();
                  }

                  var9.T(var1);
                  var7.m[var8] = H(var9, var1);
                  var7.D = var7.D | var7.m[var8];
                  var8++;
               }

               if (var3 == 0) {
                  continue;
               }
            }

            var12 = this;
            break;
         }

         label53: {
            boolean var13 = var12.m;
            if (var3 == 0) {
               if (!var12.m) {
                  break label53;
               }

               var13 = var7.D;
            }

            if (var13) {
               this.o = true;
            }
         }

         if (var3 != 0) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void i(sd var1, boolean var2) {
      int var3;
      label115: {
         var3 = gw.v;
         boolean var10000 = var2;
         if (var3 == 0) {
            if (!var2) {
               break label115;
            }

            var10000 = this.m;
         }

         if (!var10000) {
            return;
         }
      }

      long var4 = q2.W();
      var1.blend(this.L);
      Iterator var6 = this.i.values().iterator();

      label107: {
         k5.o var7;
         k5.o var14;
         label106:
         while (true) {
            label104:
            if (var6.hasNext()) {
               var7 = (k5.o)var6.next();
               var14 = var7;
               if (var3 != 0) {
                  break;
               }

               byte var15 = (byte)(com.larpclient.DecompiledValues.byteValue(var7.D));
               if (var3 == 0) {
                  if (!var7.D) {
                     continue;
                  }

                  var15 = 0;
               }

               int var8 = var15;

               while (var8 < var7.F) {
                  if (var3 != 0) {
                     continue label106;
                  }

                  label98: {
                     var14 = var7;
                     if (var3 == 0) {
                        if (!var7.m[var8]) {
                           break label98;
                        }

                        var14 = var7;
                     }

                     if (var14.u[var8] >= 0.0) {
                        var1.M(var7.B[var8], var7.u[var8]);
                        if (var3 != 0) {
                           var1.s(var7.B[var8], var7.S[var8]);
                        }
                     } else {
                        var1.s(var7.B[var8], var7.S[var8]);
                     }
                  }

                  var8++;
                  if (var3 != 0) {
                     if (var3 == 0) {
                        continue label106;
                     }
                     break label104;
                  }
               }

               if (var3 == 0) {
                  continue;
               }
            }

            var1.blend(((h0.q)null).q);
            var6 = this.i.values().iterator();
            if (!var6.hasNext()) {
               break label107;
            }

            var7 = (k5.o)var6.next();
            if (var3 != 0) {
               return;
            }

            var14 = var7;
            break;
         }

         while (true) {
            label122: {
               byte var17 = (byte)(com.larpclient.DecompiledValues.byteValue(var14.D));
               if (var3 == 0) {
                  if (!var14.D) {
                     break label122;
                  }

                  var17 = 0;
               }

               int var13 = var17;

               while (var13 < var7.M) {
                  Vec3 var9 = var7.P[var13];
                  int var10 = var7.A[var13];
                  double var11 = var7.l[var13];
                  if (var3 != 0) {
                     break label122;
                  }

                  var1.q(var9.x, var9.y, var9.z, var11, 0.0, gb.b(var10, 0.32), b8.y.e, 0.0, 0.0, 0.0);
                  var1.q(var9.x, var9.y, var9.z, var11 * 0.32, 0.0, gb.o(var10, var10 & 0xFF000000 | 16777215, 0.7), b8.y.e, 0.0, 0.0, 0.0);
                  var13++;
                  if (var3 != 0) {
                     break;
                  }
               }

               if (var3 != 0) {
                  break;
               }
            }

            if (!var6.hasNext()) {
               break;
            }

            var7 = (k5.o)var6.next();
            if (var3 != 0) {
               return;
            }

            var14 = var7;
         }
      }

      var1.blend(((h0.q)null).m);
      q2.h("Body Trails", var4);
   }

   private void h(k5.o var1, float var2) {
      k5.o var32 = null;
      int var10000 = gw.v;
      var1.Q = 0;
      int var3 = var10000;
      var10000 = var1.k;
      if (var3 == 0) {
         if (var1.k == 0) {
            return;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(this.a));
      }

      if (var3 == 0) {
         var10000 = var10000 != 0 ? 3 : 1;
      }

      int var4 = var10000;
      int var5 = 1;

      label133:
      while (var5 < var1.k) {
         int var6;
         int var7;
         Vec3 var8;
         Vec3 var9;
         double var10;
         double var12;
         double var14;
         label130: {
            label138: {
               var6 = (var1.r + var5 - 1) % 128;
               var7 = (var1.r + var5) % 128;
               var8 = var1.H[var6];
               var9 = var1.H[var7];
               var10 = var1.w[var7];
               var12 = var1.i[var7];
               var14 = var1.f[var7];
               var10000 = var5;
               if (var3 == 0) {
                  if (var5 != var1.k - 1) {
                     break label130;
                  }

                  var32 = var1;
                  if (var3 != 0) {
                     break label138;
                  }

                  long var37;
                  var10000 = (var37 = var1.d[var7] - this.P) == 0L ? 0 : (var37 < 0L ? -1 : 1);
               }

               if (var10000 != 0) {
                  break label130;
               }

               var9 = var8.lerp(var9, var2);
               var10 = var1.w[var6] + (var10 - var1.w[var6]) * var2;
               var12 = var1.i[var6] + (var12 - var1.i[var6]) * var2;
               var32 = var1;
            }

            var14 = var32.f[var6] + (var14 - var1.f[var6]) * var2;
         }

         double var16 = this.L(var1.d[var6], var2);
         k5 var33 = this;

         label118:
         while (true) {
            double var18 = var33.L(var1.d[var7], var2);
            var10000 = var5;
            if (var3 == 0) {
               if (var5 == 1) {
                  this.O(var1, var8, var1.w[var6], var1.i[var6], var16, var1.f[var6]);
               }

               var10000 = var4;
            }

            if (var3 == 0) {
               if (var10000 > 1) {
                  Vec3 var20 = var5 > 1 ? var1.H[(var1.r + var5 - 2) % 128] : var8.add(var8.subtract(var9));
                  Vec3 var21 = var5 < var1.k - 1 ? var1.H[(var1.r + var5 + 1) % 128] : var9.add(var9.subtract(var8));
                  var1.j.q(var20, var8, var9, var21);
               }

               var10000 = 1;
            }

            int var28 = var10000;

            while (var28 <= var4) {
               double var29 = (double)var28 / var4;
               var33 = this;
               if (var3 != 0) {
                  continue label118;
               }

               this.O(
                  var1,
                  var4 == 1 ? var9 : var1.j.R(var29),
                  var1.w[var6] + (var10 - var1.w[var6]) * var29,
                  var1.i[var6] + (var12 - var1.i[var6]) * var29,
                  var16 + (var18 - var16) * var29,
                  var1.f[var6] + (var14 - var1.f[var6]) * var29
               );
               var28++;
               if (var3 != 0) {
                  break;
               }
            }

            var5++;
            if (var3 != 0) {
               break label133;
            }
            break;
         }
      }

      Vec3 var23 = null;
      int var24 = 0;

      while (var24 < var1.Q) {
         Vec3 var25 = var1.p[Math.min(var24 + 1, var1.Q - 1)].subtract(var1.p[Math.max(var24 - 1, 0)]);
         double var26 = Math.sqrt(var25.x * var25.x + var25.z * var25.z);
         Vec3 var35;
         if (var26 < 1.0E-6) {
            var35 = var23;
            if (var3 == 0) {
               var35 = var23 != null ? var23 : new Vec3(1.0, 0.0, 0.0);
            }
         } else {
            var35 = new Vec3(-var25.z / var26, 0.0, var25.x / var26);
         }

         Vec3 var27 = var35;
         if (var3 == 0) {
            label95:
            if (var23 != null) {
               Vec3 var36 = var27;
               if (var3 == 0) {
                  if (!(var27.dot(var23) < 0.0)) {
                     break label95;
                  }

                  var36 = var27.scale(-1.0);
               }

               var27 = var36;
            }

            var23 = var27;
            var1.h[var24] = var27;
            var24++;
         }

         if (var3 != 0) {
            break;
         }
      }
   }

   private void O(k5.o var1, Vec3 var2, double var3, double var5, double var7, double var9) {
      int var11 = var1.Q++;
      var1.p[var11] = var2;
      var1.X[var11] = var3;
      var1.x[var11] = var5;
      var1.e[var11] = var7;
      var1.G[var11] = var9;
   }

   private double L(long var1, float var3) {
      return Math.clamp(1.0 - ((float)this.P + var3 - (float)var1) / (this.y * 20.0), 0.0, 1.0);
   }

   private void n(k5.o var1, Vec3 var2, double var3) {
      this.q(var1, var2, 4, 0.1, 0.0, 0.0, var3, false);
      double[] var6 = new double[]{0.16, 0.52, 0.88};
      int var5 = gw.v;
      int var7 = 0;

      label29:
      while (true) {
         int var10000 = var7;

         label27:
         while (var10000 < var6.length) {
            gd.m var8 = this.Y(var1, 0.55, false);
            int var9 = 0;

            while (var9 < var1.Q) {
               double var10 = var1.e[var9];
               double var12 = var1.X[var9];
               double var14 = var1.G[var9];
               double var16 = 1.0 - var10;
               double var18 = var12 * var6[var7] + Math.sin(var14 * 2.4 + var7 * 2.1 - var3 * 1.6) * 0.09 * var12 * var16;
               double var20 = Math.cos(var14 * 1.8 + var7 * 1.7 - var3 * 1.2) * 0.16 * var16;
               var10000 = gb.o(this.I(var10), gb.o(this.G, this.x, 0.5), var7 * 0.18);
               if (var5 != 0) {
                  continue label27;
               }

               int var22 = var10000;
               this.T(var8, var1, var9, var18, var20, this.e * 1.15 * this.v(var10), var22, 0.9 * this.I.S(1.0 - var10), var2);
               var9++;
               if (var5 != 0) {
                  break;
               }
            }

            var7++;
            if (var5 != 0) {
               return;
            }
            continue label29;
         }

         return;
      }
   }

   private void d(k5.o var1, Vec3 var2, double var3) {
      int var10000 = gw.v;
      this.q(var1, var2, 6, 0.24, 3.2, 5.0, var3, true);
      int var5 = var10000;
      int var6 = 0;

      while (var6 < 2) {
         gd.m var7 = this.Y(var1, -1.0, true);
         int var8 = 0;

         while (true) {
            if (var8 < var1.Q) {
               double var9 = var1.e[var8];
               double var11 = var1.X[var8];
               if (var5 != 0) {
                  break;
               }

               double var13 = Math.min(1.0, this.v(var9));
               double var15 = var6 == 0 ? var11 * 0.97 : var11 * 0.04;
               double var17 = var11 * 0.5;
               double var19 = var17 + (var15 - var17) * (0.25 + 0.75 * var13);
               this.T(var7, var1, var8, var19, 0.0, this.e * 0.55 * this.v(var9), this.I(var9), this.I.S(1.0 - var9), var2);
               var8++;
               if (var5 == 0) {
                  continue;
               }
            }

            var6++;
            break;
         }

         if (var5 != 0) {
            break;
         }
      }
   }

   private void p(k5.o var1, Vec3 var2, double var3) {
      k5 var32 = null;
      k5.o var33 = null;
      double[] var6 = new double[]{-1.0, 0.0, 1.0};
      double[] var7 = var6;
      int var5 = gw.v;
      int var8 = var7.length;
      int var9 = 0;

      byte var10000;
      while (true) {
         if (var9 < var8) {
            double var10 = var7[var9];
            gd.m var12 = this.Y(var1, 0.0, false);
            var10000 = 0;
            if (var5 != 0) {
               break;
            }

            int var13 = 0;

            label71: {
               while (var13 < var1.Q) {
                  double var14 = var1.e[var13];
                  if (var5 != 0) {
                     break label71;
                  }

                  double var16 = var1.X[var13];
                  double var18 = var14 * var14;
                  this.T(
                     var12, var1, var13, var16 * (0.55 + var10 * 0.32 * var18), 0.0, var16 * 0.42 * var18, this.I(var14), 0.13 * this.I.S(1.0 - var14), var2
                  );
                  var13++;
                  if (var5 != 0) {
                     break;
                  }
               }

               var9++;
            }

            if (var5 == 0) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      int var20 = var10000;

      k5.o var10001;
      double var10002;
      while (true) {
         if (var20 < 2) {
            var32 = this;
            var10001 = var1;
            var10002 = -1.0;
            if (var5 != 0) {
               break;
            }

            gd.m var22 = this.Y(var1, -1.0, true);
            var9 = 0;

            label51: {
               while (var9 < var1.Q) {
                  double var27 = var1.e[var9];
                  double var28 = var1.X[var9];
                  if (var5 != 0) {
                     break label51;
                  }

                  double var29 = var1.G[var9];
                  double var30 = 1.0 - var27;
                  double var31 = var29 * 3.0 + var20 * Math.PI - var3 * 3.0;
                  this.T(
                     var22,
                     var1,
                     var9,
                     var28 * 0.55 + Math.cos(var31) * 0.22 * var28 * var30,
                     Math.sin(var31) * 0.3 * var30,
                     this.e * 0.4 * this.v(var27),
                     gb.o(this.I(var27), this.x, 0.3),
                     0.8 * this.I.S(1.0 - var27),
                     var2
                  );
                  var9++;
                  if (var5 != 0) {
                     break;
                  }
               }

               var20++;
            }

            if (var5 == 0) {
               continue;
            }
         }

         var32 = this;
         var10001 = var1;
         var10002 = -1.0;
         break;
      }

      gd.m var21 = var32.Y(var10001, var10002, true);
      var8 = 0;

      while (true) {
         if (var8 < var1.Q) {
            var33 = var1;
            if (var5 != 0) {
               break;
            }

            double var26 = var1.e[var8];
            this.T(var21, var1, var8, var1.X[var8] * 0.55, 0.0, this.e * 2.2 * this.v(var26), this.I(var26), (0.4 + 0.6 * var26) * this.I.S(1.0 - var26), var2);
            var8++;
            if (var5 == 0) {
               continue;
            }
         }

         var33 = var1;
         break;
      }

      var8 = var33.Q - 1;
      this.f(var1, var1.p[var8].add(0.0, var1.X[var8] * 0.55, 0.0), this.G, var1.X[var8] * 0.3, var2);
   }

   private void t(k5.o var1, Vec3 var2, double var3) {
      gd.m var6 = this.Y(var1, 0.0, false);
      int var7 = 0;
      int var5 = gw.v;

      while (true) {
         if (var7 < var1.Q) {
            if (var5 != 0) {
               break;
            }

            double var8 = var1.e[var7];
            this.T(
               var6,
               var1,
               var7,
               var1.X[var7] * 0.5,
               0.0,
               var1.X[var7] * 0.3 * Math.min(1.0, this.v(var8) + 0.2),
               this.I(var8),
               0.12 * this.I.S(1.0 - var8),
               var2
            );
            var7++;
            if (var5 == 0) {
               continue;
            }
         }

         var7 = 0;
         break;
      }

      while (var7 < 2) {
         gd.m var26 = this.Y(var1, -1.0, true);
         Vec3 var9 = null;
         int var10 = 0;

         while (true) {
            if (var10 < var1.Q) {
               double var11 = var1.e[var10];
               double var13 = var1.X[var10];
               if (var5 != 0) {
                  break;
               }

               double var19;
               double var21;
               double var23;
               int var27;
               label46: {
                  double var15 = var1.G[var10];
                  double var17 = 0.6 + 0.4 * var11;
                  var19 = var15 * 2.4 + var7 * Math.PI - var3 * 2.4;
                  var21 = 0.46 * var13 * var17;
                  var23 = Math.max(var1.x[var10] * 0.8, 0.45) * var17;
                  var27 = var7;
                  if (var5 == 0) {
                     if (var7 == 0) {
                        var27 = this.I(var11);
                        break label46;
                     }

                     var27 = this.G;
                  }

                  var27 = gb.o(var27, this.x, var11);
               }

               int var25 = var27;
               this.T(
                  var26,
                  var1,
                  var10,
                  var13 * 0.5 + Math.cos(var19) * var21,
                  Math.sin(var19) * var23,
                  this.e * 0.75 * this.v(var11),
                  var25,
                  this.I.S(1.0 - var11),
                  var2
               );
               var9 = var26.D[var26.s - 1];
               var10++;
               if (var5 == 0) {
                  continue;
               }
            }

            if (var9 != null) {
               int var10003 = var7;
               if (var5 == 0) {
                  var10003 = var7 == 0 ? this.G : this.x;
               }

               this.f(var1, var9, var10003, 0.16, var2);
            }

            var7++;
            break;
         }

         if (var5 != 0) {
            break;
         }
      }
   }

   private void G(k5.o var1, Vec3 var2, double var3) {
      this.q(var1, var2, 4, 0.07, 7.0, 3.0, var3, true);
   }

   private void q(k5.o var1, Vec3 var2, int var3, double var4, double var6, double var8, double var10, boolean var12) {
      int var14 = 0;
      int var13 = gw.v;

      while (var14 < var3) {
         gd.m var15 = this.Y(var1, 0.0, false);
         double var16 = (var14 + 0.5) / var3;
         double var18 = Math.abs(var16 * 2.0 - 1.0);
         double var20 = var12 ? 0.55 + 0.45 * var18 * var18 : 1.0;
         int var22 = 0;

         while (true) {
            if (var22 < var1.Q) {
               double var23 = var1.e[var22];
               double var25 = var1.X[var22];
               if (var13 != 0) {
                  break;
               }

               double var29;
               double var31;
               double var35;
               label35: {
                  double var27 = var1.G[var22];
                  var29 = 0.3 + 0.7 * Math.min(1.0, this.v(var23));
                  var31 = var25 * 0.5 + (var16 - 0.5) * var25 * var29;
                  var35 = var6;
                  if (var13 == 0) {
                     if (var6 == 0.0) {
                        var35 = 1.0;
                        break label35;
                     }

                     var35 = 0.7;
                  }

                  var35 += 0.3 * Math.sin(var27 * var6 - var10 * var8 + var14 * 0.9);
               }

               double var33 = var35;
               this.T(var15, var1, var22, var31, 0.0, 2.0 * var25 / var3 * var29, this.I(var23), var4 * var20 * var33 * this.I.S(1.0 - var23), var2);
               var22++;
               if (var13 == 0) {
                  continue;
               }
            }

            var14++;
            break;
         }

         if (var13 != 0) {
            break;
         }
      }
   }

   private gd.m Y(k5.o var1, double var2, boolean var4) {
      int var10000 = gw.v;
      int var6 = var1.F++;
      int var5 = var10000;
      k5.o var8 = var1;
      if (var5 == 0) {
         if (var1.B[var6] == null) {
            var1.B[var6] = new gd.m(382);
         }

         var8 = var1;
      }

      gd.m var7 = var8.B[var6];
      var7.D();
      var7.d = 4096.0;
      var1.u[var6] = var2;
      var1.S[var6] = var4;
      return var7;
   }

   private void T(gd.m var1, k5.o var2, int var3, double var4, double var6, double var8, int var10, double var11, Vec3 var13) {
      Vec3 var14 = var2.h[var3];
      Vec3 var15 = var2.p[var3];
      Vec3 var16 = new Vec3(var15.x + var14.x * var6, var15.y + var4, var15.z + var14.z * var6);
      var1.j(var16, Math.max(0.0, var8), gb.b(var10, Math.clamp(var11, 0.0, 1.0) * b(var16, var13)));
   }

   private void f(k5.o var1, Vec3 var2, int var3, double var4, Vec3 var6) {
      double var8;
      k5.o var12;
      label24: {
         int var10000 = gw.v;
         var8 = b(var2, var6);
         int var7 = var10000;
         double var14;
         int var11 = (var14 = var8 - 0.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
         if (var7 == 0) {
            if (var11 <= 0) {
               return;
            }

            var12 = var1;
            if (var7 != 0) {
               break label24;
            }

            var11 = var1.M;
         }

         if (var11 >= var1.P.length) {
            return;
         }

         var12 = var1;
      }

      int var10 = var12.M++;
      var1.P[var10] = var2;
      var1.A[var10] = gb.b(var3, var8);
      var1.l[var10] = var4;
   }

   static double b(Vec3 var0, Vec3 var1) {
      return com.larpclient.m.z((var0.distanceTo(var1) - 0.6) / 1.4);
   }

   private int I(double var1) {
      return gb.o(this.x, this.G, var1);
   }

   private double v(double var1) {
      return switch (this.v) {
         case H -> 1.0;
         case C -> var1 * var1;
         case w -> Math.sin(Math.PI * var1);
         case p -> Math.pow(var1, 3.0) * 1.4;
      };
   }

   private static boolean H(gd.m var0, Vec3 var1) {
      gd.m var6 = null;
      int var3 = 1;
      int var2 = gw.v;

      while (var3 < var0.s) {
         label74: {
            Vec3[] var10000 = var0.D;
            int var10001 = var3;
            byte var10002 = 1;
            if (var2 == 0) {
               double var8;
               int var4 = (var8 = var0.D[var3 - 1].distanceToSqr(var1) - var0.d) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
               if (var2 != 0) {
                  return com.larpclient.DecompiledValues.bool(var4);
               }

               if (var4 > 0) {
                  break label74;
               }

               var10000 = var0.D;
               var10001 = var3;
               var10002 = 1;
            }

            label76: {
               double var5 = var10000[var10001 - var10002].distanceToSqr(var0.D[var3]);
               if (var2 == 0) {
                  if (!(var5 >= 1.0E-10)) {
                     break label74;
                  }

                  var6 = var0;
                  if (var2 != 0) {
                     break label76;
                  }

                  var5 = var0.e[var3 - 1];
               }

               if (!(var5 > 0.0)) {
                  var6 = var0;
                  if (var2 != 0) {
                     break label76;
                  }

                  if (!(var0.e[var3] > 0.0)) {
                     break label74;
                  }
               }

               var6 = var0;
            }

            int var7 = var6.c[var3 - 1];
            if (var2 != 0) {
               return com.larpclient.DecompiledValues.bool(var7);
            }

            if (var7 >>> 24 > 0) {
               return true;
            }

            int var9 = var0.c[var3];
            if (var2 != 0) {
               return com.larpclient.DecompiledValues.bool(var9);
            }

            if (var9 >>> 24 > 0) {
               return true;
            }
         }

         var3++;
         if (var2 != 0) {
            break;
         }
      }

      return false;
   }

   gd.m W(int var1, int var2) {
      k5.o var3 = this.i.get(var1);
      return var3 != null && var2 < var3.F ? var3.B[var2] : null;
   }

   int M(int var1) {
      int var10000 = gw.v;
      k5.o var3 = this.i.get(var1);
      int var2 = var10000;
      k5.o var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return 0;
         }

         var4 = var3;
      }

      return var4.F;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum k {
      Q(),
      y(),
      A(),
      P(),
      J();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   private static final class o {
      final Vec3[] H = new Vec3[128];
      final double[] w = new double[128];
      final double[] i = new double[128];
      final double[] f = new double[128];
      final long[] d = new long[128];
      int r;
      int k;
      double z;
      final Vec3[] p = new Vec3[382];
      final Vec3[] h = new Vec3[382];
      final double[] X = new double[382];
      final double[] x = new double[382];
      final double[] e = new double[382];
      final double[] G = new double[382];
      int Q;
      final gd.z j = new gd.z();
      final gd.m[] B = new gd.m[8];
      final double[] u = new double[8];
      final boolean[] S = new boolean[8];
      final boolean[] m = new boolean[8];
      int F;
      final Vec3[] P = new Vec3[2];
      final int[] A = new int[2];
      final double[] l = new double[2];
      int M;
      boolean D;
   }
}
