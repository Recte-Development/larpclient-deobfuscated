package com.larpclient.loader.features.q0;

import com.larpclient.si;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class m {
   public static final long C = 12000L;
   public static final long S = 15000L;
   public static final long X = 3000L;
   public static final long m = 60000L;
   public static final int M = 4;
   public static final int l = 5;
   public static  long[] x;
   public static final long P = 10000L;
   public static final long v = 1500L;
   public static final long o = 3000L;
   public static final long V = 600L;
   private static final long F = -2305843009213693952L;
   private final ArrayDeque<Long> n = new ArrayDeque<>();
   private boolean y;
   private long A = -2305843009213693952L;
   private long t = -2305843009213693952L;
   private long T = -2305843009213693952L;
   private long w = -2305843009213693952L;
   private long j = -1L;
   private int R;
   private int N;
   public static  List<String> h;
   public static  List<String> L;
   public static final long G = 15000L;
   public static final double b = 5.0;
   public static final float U = 8.0F;
   public static final float d = 10.0F;

   public void z() {
      this.n.clear();
      this.y = false;
      this.A = this.t = this.T = this.w = -2305843009213693952L;
      this.j = -1L;
      this.R = this.N = 0;
   }

   public boolean I() {
      return this.y;
   }

   public long G(long var1) {
      this.a(var1);
      long var3 = Math.max(this.T, this.t + 3000L);
      if (this.n.size() >= 4) {
         var3 = Math.max(var3, this.n.peekFirst() + 60000L);
      }

      return var3;
   }

   public boolean y(long var1) {
      boolean var3 = a.bP;
      byte var10000 = (byte)(this.y ? 1 : 0);
      if (!var3) {
         if (this.y) {
            return false;
         }

         long var4;
         var10000 = (byte)((var4 = var1 - this.G(var1)) == 0L ? 0 : (var4 < 0L ? -1 : 1));
      }

      return (boolean)(var3 ? (var10000 != 0) : var10000 >= 0);
   }

   public void U(long var1) {
      this.a(var1);
      this.n.addLast(var1);
      this.t = var1;
      this.y = true;
      this.A = var1 + 12000L;
   }

   public long r(long var1) {
      return this.y ? Math.max(0L, this.A - var1) : Math.max(0L, this.G(var1) - var1);
   }

   public boolean R(long var1) {
      boolean var3 = a.bP;
      byte var10000 = (byte)(this.y ? 1 : 0);
      if (!var3) {
         if (!this.y) {
            return false;
         }

         long var4;
         var10000 = (byte)((var4 = var1 - this.A) == 0L ? 0 : (var4 < 0L ? -1 : 1));
      }

      return (boolean)(var3 ? (var10000 != 0) : var10000 >= 0);
   }

   public void g(long var1) {
      boolean var3 = a.bP;
      m var10000 = this;
      if (!var3) {
         if (this.y) {
            this.A = Math.max(this.A, var1 + 15000L);
         }

         var10000 = this;
      }

      var10000.N = 0;
   }

   public boolean i(long var1) {
      int var10000 = (a.bP ? 1 : 0);
      this.y = false;
      this.N++;
      this.T = Math.max(this.T, var1 + this.Z());
      boolean var3 = (var10000 != 0);
      var10000 = this.N;
      if (!var3) {
         var10000 = this.N >= 5 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public void A(long var1, long var3) {
      m var7;
      long var10001;
      label25: {
         boolean var10000 = a.bP;
         this.y = false;
         boolean var5 = var10000;
         var7 = this;
         if (!var5) {
            this.N = 0;
            if (var3 < 0L) {
               this.T = Math.max(this.T, var1 + this.Z());
               return;
            }

            this.R = 0;
            var7 = this;
            var10001 = var1;
            if (var5) {
               break label25;
            }

            this.T = Math.max(var1 + 1L, var1 + var3 + 600L);
            var7 = this;
         }

         if (var7.w == -2305843009213693952L) {
            return;
         }

         var7 = this;
         var10001 = Math.clamp(var1 - this.w + var3, 5000, 600000);
      }

      var7.j = var10001;
   }

   public void Q(long var1, long var3) {
      this.y = false;
      this.T = Math.max(this.T, var1 + var3);
   }

   public void F(long var1) {
      boolean var10000 = a.bP;
      this.y = false;
      boolean var3 = var10000;
      this.N = this.R = 0;
      this.w = var1;
      long var10001 = this.j;
      if (!var3) {
         var10001 = this.j > 0L ? var1 + this.j + 600L : -2305843009213693952L;
      }

      this.T = var10001;
   }

   public long Q() {
      return this.j;
   }

   private long Z() {
      return x[Math.min(this.R++, x.length - 1)];
   }

   private void a(long var1) {
      boolean var3 = a.bP;

      while (!this.n.isEmpty() && var1 - this.n.peekFirst() >= 60000L) {
         this.n.removeFirst();
         if (var3) {
            break;
         }
      }
   }

   public static com.larpclient.loader.features.q0.m.b V(
      boolean var0, boolean var1, boolean var2, boolean var3, double var4, long var6, boolean var8, long var9
   ) {
      long var13 = 0;
      boolean var11 = a.bP;
      int var10000 = (var0 ? 1 : 0);
      if (!var11) {
         if (var0 == false) {
            return ((com.larpclient.loader.features.q0.m.b)null).u;
         }

         var10000 = (var2 ? 1 : 0);
      }

      if (!var11) {
         if (var10000 != 0) {
            var10000 = (var3 ? 1 : 0);
            if (!var11) {
               if (var3 == false) {
                  return ((com.larpclient.loader.features.q0.m.b)null).Q;
               }

               double var18;
               var10000 = (byte)((var18 = var4 - 12.0) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1));
            }

            if (var10000 >= 0) {
               return ((com.larpclient.loader.features.q0.m.b)null).z;
            }

            return ((com.larpclient.loader.features.q0.m.b)null).Q;
         }

         var10000 = (var1 ? 1 : 0);
      }

      label90: {
         label94: {
            label95: {
               if (!var11) {
                  if (var10000 != 0) {
                     return ((com.larpclient.loader.features.q0.m.b)null).J;
                  }

                  var13 = var9;
                  if (var11) {
                     break label95;
                  }

                  long var19;
                  var10000 = (var19 = var9 - 0L) == 0L ? 0 : (var19 < 0L ? -1 : 1);
               }

               if (var10000 < 0) {
                  break label94;
               }

               var13 = var9;
            }

            long var20;
            var10000 = (var20 = var13 - 15000L) == 0L ? 0 : (var20 < 0L ? -1 : 1);
            if (var11) {
               break label90;
            }

            if (var10000 < 0) {
               var10000 = 1;
               break label90;
            }
         }

         var10000 = 0;
      }

      int var12 = var10000;
      var10000 = (var8 ? 1 : 0);
      if (!var11) {
         if (var8 == false) {
            return ((com.larpclient.loader.features.q0.m.b)null).Q;
         }

         double var21;
         var10000 = (var21 = var4 - 5.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
      }

      if (!var11) {
         if (var10000 > 0) {
            return ((com.larpclient.loader.features.q0.m.b)null).Q;
         }

         long var22;
         var10000 = (var22 = var6 - 3000L) == 0L ? 0 : (var22 < 0L ? -1 : 1);
      }

      if (!var11) {
         if (var10000 <= 0) {
            return ((com.larpclient.loader.features.q0.m.b)null).Q;
         }

         var10000 = var12;
      }

      return var10000 == 0 ? ((com.larpclient.loader.features.q0.m.b)null).d : ((com.larpclient.loader.features.q0.m.b)null).Q;
   }

   public static boolean i(boolean var0, boolean var1, double var2, double var4, float var6) {
      boolean var7 = a.bP;
      byte var10000 = (byte)(var0 ? 1 : 0);
      if (!var7) {
         if (var0 != false) {
            return false;
         }

         var10000 = (byte)(var1 ? 1 : 0);
      }

      if (!var7) {
         if (var10000 != 0) {
            return false;
         }

         float var8;
         var10000 = (byte)((var8 = var6 - 8.0F) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1));
      }

      if (!var7) {
         if (var10000 <= 0) {
            return false;
         }

         double var9;
         var10000 = (byte)((var9 = var2 - var4) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1));
      }

      return (boolean)(var7 ? (var10000 != 0) : var10000 <= 0);
   }

   public static boolean N(boolean var0, boolean var1, float var2) {
      boolean var3 = a.bP;
      byte var10000 = (byte)(var0 ? 1 : 0);
      if (!var3) {
         if (var0 != false) {
            return false;
         }

         var10000 = (byte)(var1 ? 1 : 0);
      }

      if (!var3) {
         if (var10000 != 0) {
            return false;
         }

         float var4;
         var10000 = (byte)((var4 = var2 - 8.0F) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1));
      }

      return (boolean)(var3 ? (var10000 != 0) : var10000 > 0);
   }

   public static boolean f(double var0, boolean var2, boolean var3, float var4, boolean var5) {
      boolean var6 = a.bP;
      float var11;
      int var10000 = (var11 = var4 - 10.0F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
      if (!var6) {
         var10000 = var10000 <= 0 ? 1 : 0;
      }

      int var7 = var10000;
      var10000 = (var5 ? 1 : 0);
      if (!var6) {
         if (var5 != false) {
            int var10001;
            label71: {
               var10001 = (var2 ? 1 : 0);
               if (!var6) {
                  if (var2 != false) {
                     var10001 = 16;
                     break label71;
                  }

                  var10001 = var7;
               }

               if (!var6) {
                  var10001 = var10001 != 0 ? 12 : 10;
               }
            }

            double var12;
            var10000 = (var12 = var0 - var10001) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
            if (!var6) {
               var10000 = var10000 <= 0 ? 1 : 0;
            }

            return (var10000 != 0);
         }

         var10000 = (var3 ? 1 : 0);
      }

      label99:
      if (!var6) {
         if (var10000 == 0) {
            double var13;
            var10000 = (var13 = var0 - 3.0) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
            if (var6) {
               break label99;
            }

            if (var10000 > 0) {
               return false;
            }
         }

         var10000 = (var2 ? 1 : 0);
      }

      if (!var6) {
         if (var10000 != 0) {
            double var14;
            var10000 = (var14 = var0 - 7.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
            if (!var6) {
               var10000 = var10000 <= 0 ? 1 : 0;
            }

            return (var10000 != 0);
         }

         double var15;
         var10000 = (var15 = var0 - 5.0) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      }

      if (!var6) {
         if (var10000 > 0) {
            var10000 = var7;
            if (!var6) {
               if (var7 == 0) {
                  return false;
               }

               double var16;
               var10000 = (var16 = var0 - 8.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
            }

            if (var6) {
               return (var10000 != 0);
            }

            if (var10000 > 0) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public static double[] P(double var0, double var2, List<double[]> var4, double var5) {
      double var8 = 0.0;
      boolean var7 = a.bP;
      double var10 = 0.0;
      Iterator var12 = var4.iterator();

      double var10000;
      double var10001;
      while (true) {
         if (var12.hasNext()) {
            double[] var13 = (double[])var12.next();
            var10000 = var0;
            var10001 = var13[0];
            if (var7) {
               break;
            }

            double var14 = var0 - var10001;
            double var16 = var2 - var13[1];
            double var18 = Math.hypot(var14, var16);
            var10000 = var18;
            if (!var7) {
               if (var18 < 0.001) {
                  var14 = 1.0;
                  var16 = 0.0;
                  var18 = 1.0;
               }

               var8 += var14 / var18 / Math.max(1.0, var18);
               var10000 = var10 + var16 / var18 / Math.max(1.0, var18);
            }

            var10 = var10000;
            if (!var7) {
               continue;
            }
         }

         var10000 = var8;
         var10001 = var10;
         break;
      }

      double var20 = Math.hypot(var10000, var10001);
      byte var22 = (byte)(var4.isEmpty() ? 1 : 0);
      if (!var7) {
         if (var22 != 0) {
            return null;
         }

         double var24;
         var22 = (byte)((var24 = var20 - 1.0E-9) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1));
      }

      if (!var7) {
         if (var22 < 0) {
            return null;
         }

         var22 = 2;
      }

      double[] var23 = new double[var22];
      var23[0] = var0 + var8 / var20 * var5;
      var23[1] = var2 + var10 / var20 * var5;
      return var23;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public static final class z {
      private final Map<String, Integer> s = new HashMap<>();
      private int e;

      public void L() {
         this.s.clear();
         this.e = 0;
      }

      public String W(String var1) {
         boolean var2;
         String var7;
         label44: {
            var2 = a.bP;
            var7 = var1;
            if (!var2) {
               if (var1 == null) {
                  var7 = "";
                  break label44;
               }

               var7 = var1.trim();
            }

            var7 = var7.toLowerCase(Locale.ROOT);
         }

         String var3 = var7;
         byte var8 = (byte)(com.larpclient.loader.features.q0.m.L.contains(var3) ? 1 : 0);
         if (!var2) {
            if (var8 != 0) {
               return var3;
            }

            var8 = 0;
         }

         int var4 = var8;

         while (true) {
            if (var4 < com.larpclient.loader.features.q0.m.L.size()) {
               String var5 = com.larpclient.loader.features.q0.m.L.get(Math.floorMod(this.e + var4, com.larpclient.loader.features.q0.m.L.size()));
               if (!var2) {
                  var7 = this.s;
                  if (var2) {
                     break;
                  }

                  if (this.s.getOrDefault(var5, 0) < 2) {
                     this.e = Math.floorMod(this.e + var4 + 1, com.larpclient.loader.features.q0.m.L.size());
                     return var5;
                  }

                  var4++;
               }

               if (!var2) {
                  continue;
               }
            }

            this.s.clear();
            var7 = com.larpclient.loader.features.q0.m.L.get(Math.floorMod(this.e, com.larpclient.loader.features.q0.m.L.size()));
            break;
         }

         String var6 = var7;
         this.e = Math.floorMod(this.e + 1, com.larpclient.loader.features.q0.m.L.size());
         return var6;
      }

      public void D(String var1) {
         boolean var2 = a.bP;
         if (var1 != null && !var2 && com.larpclient.loader.features.q0.m.L.contains(var1)) {
            this.s.merge(var1, 1, Integer::sum);
         }
      }

      public void B(String var1) {
         boolean var2 = a.bP;
         if (!var2 && var1 != null) {
            this.s.remove(var1);
         }
      }
   }

   public enum b { J, Q, d, u, z }
}
