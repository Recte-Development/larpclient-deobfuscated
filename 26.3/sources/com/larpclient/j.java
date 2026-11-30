package com.larpclient;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.world.phys.Vec3;

public final class j {
   private static final int O = 128;
   private static final int T = 32;
   private final Map<Integer, j.s> S = new LinkedHashMap<>();
   private long Q;
   public j.v E = j.v.C;
   public m.i G = m.i.Q;
   public h0.q Y = ((h0.q)null).m;
   public double U = 1.2;
   public double B = 0.12;
   public boolean I = true;
   public boolean X = true;
   public boolean b;
   private boolean A;
   public int J;
   public int W;
   private static  String[] a;
   private static  String[] c;

   public j() {
      this.J = mk.W;
      this.W = mk.x;
      gw.C(a(-27010, -1278), "Ribbon engine initialized: 32 sources, 128 points per source");
   }

   public boolean I() {
      int var10000 = gw.v;
      Iterator var2 = this.S.values().iterator();
      int var1 = var10000;

      while (var2.hasNext()) {
         label42: {
            j.s var3 = (j.s)var2.next();
            j.s var4 = var3;
            if (var1 == 0) {
               if (var3.G == null) {
                  if (this.I) {
                     return true;
                  }
                  break label42;
               }

               var4 = var3;
            }

            boolean var5 = var4.G.glow();
            if (var1 != 0) {
               return var5;
            }

            if (var5) {
               return true;
            }
         }

         if (var1 != 0) {
            break;
         }
      }

      return false;
   }

   public boolean a() {
      return this.A;
   }

   public boolean t() {
      return this.S.isEmpty();
   }

   public int Q() {
      return this.S.size();
   }

   public int q() {
      return this.S.values().stream().mapToInt(var0 -> var0.j).sum();
   }

   public void J() {
      this.S.clear();
      this.Q = 0L;
      this.A = false;
   }

   public void M(int var1) {
      this.S.remove(var1);
   }

   public void b() {
      long var10000 = 0;
      this.Q++;
      this.S.values().removeIf(var1 -> {
         int var2 = gw.v;

         int var3;
         while (true) {
            if (var1.j > 0) {
               double var4;
               label33: {
                  var10000 = this.Q - var1.n[var1.V];
                  j.s var10001 = var1;
                  if (var2 == 0) {
                     if (var1.G == null) {
                        var4 = this.U;
                        break label33;
                     }

                     var10001 = var1;
                  }

                  var4 = var10001.G.lifetime();
               }

               double var5;
               var3 = (var5 = var10000 - var4 * 20.0) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
               if (var2 != 0) {
                  break;
               }

               if (var3 > 0) {
                  var1.V = (var1.V + 1) % 128;
                  var1.j--;
                  if (var2 == 0) {
                     continue;
                  }
               }
            }

            var3 = var1.j;
            break;
         }

         if (var2 == 0) {
            var3 = var3 == 0 ? 1 : 0;
         }

         return com.larpclient.DecompiledValues.bool(var3);
      });
   }

   public void x(int var1, Vec3 var2) {
      int var10000 = gw.v;
      j.s var4 = this.S.get(var1);
      int var3 = var10000;
      j.s var9 = var4;
      if (var3 == 0) {
         if (var4 == null && var3 == 0) {
            if (this.S.size() >= 32) {
               return;
            }

            var4 = new j.s();
            this.S.put(var1, var4);
         }

         var9 = var4;
      }

      label59: {
         label60: {
            if (var3 == 0) {
               label50:
               if (var9.j > 0) {
                  Vec3 var5 = var4.S[(var4.V + var4.j - 1) % 128];
                  double var6 = var5.distanceToSqr(var2);
                  double var10 = var6;
                  double var10001 = 64.0;
                  if (var3 == 0) {
                     if (var6 > 64.0) {
                        var4.V = var4.j = 0;
                        if (var3 == 0) {
                           break label50;
                        }
                     }

                     var10 = var6;
                     var10001 = 4.0E-4;
                  }

                  double var12;
                  var10000 = (var12 = var10 - var10001) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
                  if (var3 != 0) {
                     break label60;
                  }

                  if (var10000 < 0) {
                     return;
                  }
               }

               var9 = var4;
            }

            if (var3 != 0) {
               break label59;
            }

            var10000 = var9.j;
         }

         if (var10000 == 128) {
            var4.V = (var4.V + 1) % 128;
            var4.j--;
         }

         var9 = var4;
      }

      int var8 = (var9.V + var4.j++) % 128;
      var4.S[var8] = var2;
      var4.n[var8] = this.Q;
   }

   public void E(int var1, Vec3 var2, j.h var3) {
      int var10000 = gw.v;
      this.x(var1, var2);
      j.s var5 = this.S.get(var1);
      int var4 = var10000;
      j.s var6 = var5;
      if (var4 == 0) {
         if (var5 == null) {
            return;
         }

         var6 = var5;
      }

      var6.G = var3;
   }

   public void W(Vec3 var1, float var2) {
      double var35 = 0;
      double var37 = 0;
      boolean var43 = false;
      com.larpclient.j.v var45 = null;
      com.larpclient.m.i var47 = null;
      boolean var54 = false;
      j.s var48 = null;
      int var10000 = gw.v;
      this.A = false;
      double var4 = pt.S();
      int var3 = var10000;

      for (j.s var7 : this.S.values()) {
         j.h var8;
         label205: {
            var7.g.D();
            var7.g.d = 4096.0;
            var8 = var7.G;
            j.h var34 = var8;
            if (var3 == 0) {
               if (var8 == null) {
                  var35 = this.U;
                  break label205;
               }

               var34 = var8;
            }

            var35 = var34.lifetime();
         }

         double var9;
         label199: {
            var9 = var35;
            j.h var36 = var8;
            if (var3 == 0) {
               if (var8 == null) {
                  var37 = this.B;
                  break label199;
               }

               var36 = var8;
            }

            var37 = var36.width();
         }

         double var11;
         label193: {
            var11 = var37;
            j.h var38 = var8;
            if (var3 == 0) {
               if (var8 == null) {
                  var10000 = this.J;
                  break label193;
               }

               var38 = var8;
            }

            var10000 = var38.from();
         }

         int var13;
         label187: {
            var13 = var10000;
            j.h var40 = var8;
            if (var3 == 0) {
               if (var8 == null) {
                  var10000 = this.W;
                  break label187;
               }

               var40 = var8;
            }

            var10000 = var40.to();
         }

         int var14;
         label181: {
            var14 = var10000;
            j.h var42 = var8;
            if (var3 == 0) {
               if (var8 == null) {
                  var43 = this.X;
                  break label181;
               }

               var42 = var8;
            }

            var43 = var42.smoothing();
         }

         byte var15;
         label175: {
            var15 = (byte)(var43 ? 1 : 0);
            j.h var44 = var8;
            if (var3 == 0) {
               if (var8 == null) {
                  var45 = this.E;
                  break label175;
               }

               var44 = var8;
            }

            var45 = var44.widthCurve();
         }

         j.v var16;
         label169: {
            var16 = var45;
            j.h var46 = var8;
            if (var3 == 0) {
               if (var8 == null) {
                  var47 = this.G;
                  break label169;
               }

               var46 = var8;
            }

            var47 = var46.alphaCurve();
         }

         m.i var17;
         h0.q var52;
         label163: {
            var17 = var47;
            j.h var10001 = var8;
            if (var3 == 0) {
               if (var8 == null) {
                  var52 = this.Y;
                  break label163;
               }

               var10001 = var8;
            }

            var52 = var10001.blend();
         }

         label157: {
            var7.J = var52;
            j.h var53 = var8;
            if (var3 == 0) {
               if (var8 == null) {
                  var54 = this.I;
                  break label157;
               }

               var53 = var8;
            }

            var54 = var53.glow();
         }

         var7.u = var54;
         var7.X = this.b;
         int var18 = 1;

         while (true) {
            if (var18 < var7.j) {
               int var19 = (var7.V + var18 - 1) % 128;
               var48 = var7;
               if (var3 != 0) {
                  break;
               }

               int var20;
               Vec3 var21;
               Vec3 var22;
               label145: {
                  var20 = (var7.V + var18) % 128;
                  var21 = var7.S[var19];
                  var22 = var7.S[var20];
                  var10000 = var18;
                  if (var3 == 0) {
                     if (var18 != var7.j - 1) {
                        break label145;
                     }

                     long var55;
                     var10000 = (var55 = var7.n[var20] - this.Q) == 0L ? 0 : (var55 < 0L ? -1 : 1);
                  }

                  if (var10000 == 0) {
                     var22 = var21.lerp(var22, var2);
                  }
               }

               double var23 = Math.clamp(1.0 - ((float)this.Q + var2 - (float)var7.n[var19]) / (var9 * 20.0), 0.0, 1.0);
               double var25 = Math.clamp(1.0 - ((float)this.Q + var2 - (float)var7.n[var20]) / (var9 * 20.0), 0.0, 1.0);
               var10000 = var18;
               if (var3 == 0) {
                  if (var18 == 1) {
                     this.A(var7.g, var21, var23, var13, var14, var17, var16, var11, var4);
                  }

                  var10000 = var15;
               }

               if (var3 == 0) {
                  var10000 = var10000 != 0 ? 4 : 1;
               }

               int var27 = var10000;
               var10000 = var27;
               if (var3 == 0) {
                  if (var27 > 1) {
                     Vec3 var28 = var18 > 1 ? var7.S[(var7.V + var18 - 2) % 128] : var21.add(var21.subtract(var22));
                     Vec3 var29 = var18 < var7.j - 1 ? var7.S[(var7.V + var18 + 1) % 128] : var22.add(var22.subtract(var21));
                     var7.c.q(var28, var21, var22, var29);
                  }

                  var10000 = 1;
               }

               int var32 = var10000;

               label138: {
                  while (var32 <= var27) {
                     if (var3 != 0) {
                        break label138;
                     }

                     double var33 = (double)var32 / var27;
                     Vec3 var31 = var27 == 1 ? var22 : var7.c.R(var33);
                     this.A(var7.g, var31, var23 + (var25 - var23) * var33, var13, var14, var17, var16, var11, var4);
                     var32++;
                     if (var3 != 0) {
                        break;
                     }
                  }

                  var18++;
               }

               if (var3 == 0) {
                  continue;
               }
            }

            if (var16 != j.v.H) {
               var7.g.M();
            }

            var7.g.T(var1);
            var7.b = v(var7.g, var1);
            var48 = var7;
            break;
         }

         label124: {
            if (var3 == 0) {
               if (!var48.u) {
                  break label124;
               }

               var48 = var7;
            }

            if (var48.b) {
               this.A = true;
            }
         }

         if (var3 != 0) {
            break;
         }
      }
   }

   private static boolean v(gd.m var0, Vec3 var1) {
      int var3 = 1;
      int var2 = gw.v;

      while (var3 < var0.s) {
         label74: {
            gd.m var10000 = var0;
            if (var2 == 0) {
               double var8;
               int var4 = (var8 = var0.D[var3 - 1].distanceToSqr(var1) - 4096.0) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
               if (var2 != 0) {
                  return com.larpclient.DecompiledValues.bool(var4);
               }

               if (var4 > 0) {
                  break label74;
               }

               var10000 = var0;
            }

            label76: {
               double var5 = var10000.D[var3 - 1].distanceToSqr(var0.D[var3]);
               if (var2 == 0) {
                  if (!(var5 >= 1.0E-10)) {
                     break label74;
                  }

                  var10000 = var0;
                  if (var2 != 0) {
                     break label76;
                  }

                  var5 = var0.e[var3 - 1];
               }

               if (!(var5 > 0.0)) {
                  var10000 = var0;
                  if (var2 != 0) {
                     break label76;
                  }

                  if (!(var0.e[var3] > 0.0)) {
                     break label74;
                  }
               }

               var10000 = var0;
            }

            int var7 = var10000.c[var3 - 1];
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

   private void A(gd.m var1, Vec3 var2, double var3, int var5, int var6, m.i var7, j.v var8, double var9, double var11) {
      int var10000 = gw.v;
      int var14 = gb.b(gb.o(var6, var5, var3), var7.S(1.0 - var3));
      int var13 = var10000;
      double var15 = var9 * this.h(var3, var8);
      if (var13 == 0) {
         if (this.b) {
            var15 *= (1.0 + 0.075 * Math.sin(var2.x * 7.0 + var2.y * 3.0 + var2.z * 5.0 - var11 * 1.7)) * (1.0 + 0.3 * var3);
            var14 = gb.b(var14, var3 * var3);
         }

         var1.j(var2, var15, var14);
      }
   }

   public void e(sd var1, float var2, boolean var3) {
      int var10000 = gw.v;
      long var5 = q2.W();
      Iterator var7 = this.S.values().iterator();
      int var4 = var10000;

      while (true) {
         if (var7.hasNext()) {
            j.s var8 = (j.s)var7.next();
            if (var4 != 0) {
               break;
            }

            boolean var9 = var8.b;
            if (var4 == 0) {
               if (!var8.b) {
                  continue;
               }

               var9 = var3;
            }

            label30: {
               if (var4 == 0) {
                  if (!var9) {
                     break label30;
                  }

                  var9 = var8.u;
               }

               if (!var9) {
                  continue;
               }
            }

            var1.blend(var8.J);
            var1.s(var8.g, var8.X);
            if (var4 == 0) {
               continue;
            }
         }

         var1.blend(((h0.q)null).m);
         q2.h("Trails", var5);
         break;
      }
   }

   private double h(double var1, j.v var3) {
      return switch (var3) {
         case H -> 1.0;
         case C -> var1 * var1;
         case w -> Math.sin(Math.PI * var1);
         case p -> Math.pow(var1, 3.0) * 1.4;
      };
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record h(double lifetime, double width, int from, int to, boolean glow, boolean smoothing, h0.q blend, j.v widthCurve, m.i alphaCurve) {
      private static  String a;

      public h(double lifetime, double width, int from, int to, boolean glow, boolean smoothing, h0.q blend, j.v widthCurve, m.i alphaCurve) {
         int var10000 = gw.v;
         
         int var12 = var10000;
         double var13 = lifetime;
         if (var12 == 0) {
            if (!Double.isFinite(lifetime)) {
               throw new IllegalArgumentException(a);
            }

            var13 = lifetime;
         }

         if (var12 == 0) {
            if (var13 <= 0.0) {
               throw new IllegalArgumentException(a);
            }

            var13 = width;
         }

         if (var12 == 0) {
            if (!Double.isFinite(var13)) {
               throw new IllegalArgumentException(a);
            }

            var13 = width;
         }

         if (!(var13 <= 0.0)) {
            Objects.requireNonNull(blend);
            Objects.requireNonNull(widthCurve);
            Objects.requireNonNull(alphaCurve);
            this.lifetime = lifetime;
            this.width = width;
            this.from = from;
            this.to = to;
            this.glow = glow;
            this.smoothing = smoothing;
            this.blend = blend;
            this.widthCurve = widthCurve;
            this.alphaCurve = alphaCurve;
         } else {
            throw new IllegalArgumentException(a);
         }
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   private static final class s {
      final Vec3[] S = new Vec3[128];
      final long[] n = new long[128];
      int V;
      int j;
      j.h G;
      final gd.m g = new gd.m(512);
      final gd.z c = new gd.z();
      h0.q J;
      boolean u;
      boolean X;
      boolean b;
   }

   public enum v {
      H(),
      C(),
      w(),
      p();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
