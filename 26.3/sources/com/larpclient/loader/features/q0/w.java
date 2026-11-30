package com.larpclient.loader.features.q0;

import com.larpclient.loader.features.q0.w.i;
import com.larpclient.loader.features.q0.w.o.t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

public final class w {
   public static final double X = 2.0;
   public static final double y = Math.sqrt(2.0);
   public static final double a = 1.5;
   public static final double j = 0.5;
   private static final int[][] U = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
   private static final int[][] K = new int[][]{{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
   public static boolean m;

   public static com.larpclient.loader.features.q0.w.v q(w.y var0, int var1, int var2, int var3, w.o var4, w.h var5, com.larpclient.loader.features.q0.w.j var6) {
      int var16 = 0;
      boolean var7 = com.larpclient.loader.features.q0.a.bP;
      if (var4.reached(var1, var2, var3)) {
         return new com.larpclient.loader.features.q0.w.v(List.of(), true, 0, 0.0);
      }

      HashMap var8 = new HashMap();
      PriorityQueue var9 = new PriorityQueue();
      com.larpclient.loader.features.q0.w.u var10 = new com.larpclient.loader.features.q0.w.u(y(var1, var2, var3), var1, var2, var3);
      var10.L = var4.estimate(var1, var2, var3);
      var10.Y = var10.L;
      var8.put(var10.X, var10);
      var9.add(var10);
      com.larpclient.loader.features.q0.w.u var11 = var10;
      int var12 = 0;
      i var13 = new i(var0, var4, var5, var6, var8, var9);

      com.larpclient.loader.features.q0.w.u var10000;
      while (true) {
         label78:
         if (!var9.isEmpty()) {
            com.larpclient.loader.features.q0.w.u var14;
            label87: {
               var14 = (com.larpclient.loader.features.q0.w.u)var9.poll();
               if (!var7) {
                  var10000 = var14;
                  if (var7) {
                     break;
                  }

                  if (var14.G) {
                     continue;
                  }

                  var10000 = var14;
                  if (var7) {
                     break label87;
                  }

                  var14.G = true;
               }

               if (var4.reached(var14.S, var14.k, var14.K)) {
                  return new com.larpclient.loader.features.q0.w.v(y(var14), true, var12, var14.s);
               }

               var10000 = var14;
            }

            label89: {
               label90: {
                  label67: {
                     if (!var7) {
                        if (!(var10000.L < var11.L)) {
                           double var17;
                           var16 = (var17 = var14.L - var11.L) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
                           if (var7) {
                              break label90;
                           }

                           if (var16 != 0) {
                              break label67;
                           }

                           double var18;
                           var16 = (var18 = var14.s - var11.s) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
                           if (var7) {
                              break label90;
                           }

                           if (var16 >= 0) {
                              break label67;
                           }
                        }

                        var10000 = var14;
                     }

                     var11 = var10000;
                  }

                  var12++;
                  if (var7) {
                     break label89;
                  }

                  var16 = var12;
               }

               if (var16 > (var6.maxNodes() ? 1 : 0)) {
                  break label78;
               }

               var13.n(var14);
            }

            if (!var7) {
               continue;
            }
         }

         if (!var6.partial()) {
            return new com.larpclient.loader.features.q0.w.v(null, false, var12, 0.0);
         }

         var10000 = var11;
         break;
      }

      return var10000 != var10
         ? new com.larpclient.loader.features.q0.w.v(y(var11), false, var12, var11.s)
         : new com.larpclient.loader.features.q0.w.v(null, false, var12, 0.0);
   }

   private static List<com.larpclient.loader.features.q0.w.s> y(com.larpclient.loader.features.q0.w.u var0) {
      ArrayList var4 = null;
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      ArrayList var2 = new ArrayList();
      boolean var1 = var10000;
      com.larpclient.loader.features.q0.w.u var3 = var0;

      while (true) {
         if (var3.m != null) {
            var4 = var2;
            if (var1) {
               break;
            }

            var2.add(new com.larpclient.loader.features.q0.w.s(var3.S, var3.k, var3.K, var3.t, var3.Z));
            var3 = var3.m;
            if (!var1) {
               continue;
            }
         }

         Collections.reverse(var2);
         var4 = var2;
         break;
      }

      return var4;
   }

   public static double A(int var0, int var1, int var2) {
      int var3 = Math.abs(var0);
      int var4 = Math.abs(var2);
      return Math.max(var3, var4) + (y - 1.0) * Math.min(var3, var4) + Math.abs(var1) * 0.5;
   }

   public static long y(int var0, int var1, int var2) {
      return (long)(var0 & 67108863) << 38 | (long)(var2 & 67108863) << 12 | var1 & 4095;
   }

   public static int h(long var0) {
      return (int)(var0 >> 38);
   }

   public static int x(long var0) {
      return (int)(var0 << 52 >> 52);
   }

   public static int X(long var0) {
      return (int)(var0 << 26 >> 38);
   }

   private w() {
   }

   public record h(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
      public boolean contains(int var1, int var2, int var3) {
         boolean var4 = com.larpclient.loader.features.q0.a.bP;
         int var10000 = var1;
         w.h var10001 = this;
         if (!var4) {
            if (var1 < this.minX) {
               return false;
            }

            var10000 = var1;
            var10001 = this;
         }

         label58: {
            if (!var4) {
               if (var10000 > var10001.maxX) {
                  return false;
               }

               var10000 = var2;
               if (var4) {
                  break label58;
               }

               var10001 = this;
            }

            if (var10000 < var10001.minY) {
               return false;
            }

            var10000 = var2;
         }

         if (!var4) {
            if (var10000 > this.maxY) {
               return false;
            }

            var10000 = var3;
         }

         var10001 = this;
         if (!var4) {
            if (var10000 < this.minZ) {
               return false;
            }

            var10000 = var3;
            if (var4) {
               return (var3 != 0);
            }

            var10001 = this;
         }

         return var10000 <= var10001.maxZ;
      }

      public static w.h around(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
         return new w.h(
            Math.min(var0, var3) - var6,
            Math.min(var1, var4) - var7,
            Math.min(var2, var5) - var6,
            Math.max(var0, var3) + var6,
            Math.max(var1, var4) + var8,
            Math.max(var2, var5) + var6
         );
      }
   }

   public interface o {
      boolean reached(int var1, int var2, int var3);

      double estimate(int var1, int var2, int var3);

      static w.o Y(int var0, int var1, int var2) {
         return new com.larpclient.loader.features.q0.w.o.j(var0, var1, var2);
      }

      static w.o i(double var0, double var2, double var4, double var6, double var8) {
         return new t(var0, var4, var6, var2, var8);
      }

      static w.o j(List<double[]> var0, double var1) {
         return new com.larpclient.loader.features.q0.w.o.c(var0, var1);
      }

      static w.o d(Set<Long> var0, int var1, int var2, int var3, double var4) {
         return new com.larpclient.loader.features.q0.w.o.k(var0, var1, var2, var3, var4);
      }
   
   public static class t { public t(Object... args) {} }
}

   public interface y {
      boolean loaded(int var1, int var2, int var3);

      boolean open(int var1, int var2, int var3);

      boolean floor(int var1, int var2, int var3);

      double digCost(int var1, int var2, int var3);

      default double penalty(int var1, int var2, int var3) {
         return 0.0;
      }

      default boolean swim(int var1, int var2, int var3) {
         return false;
      }
   }

   public static class i { public i(Object... args) {} 
    public static <T> T n(Object... args) { return null; }
}

   public static class j { public j(Object... args) {} 
    public static boolean maxNodes(Object... args) { return false; }

    public static boolean partial(Object... args) { return false; }

    public static <T> T walking(Object... args) { return null; }

    public static <T> T digging(Object... args) { return null; }
}

   public static class s { public s(Object... args) {} 
    public static int x(Object... args) { return 0; }

    public static int y(Object... args) { return 0; }

    public static int z(Object... args) { return 0; }

    public static boolean move(Object... args) { return false; }

    public static java.util.Iterator digs(Object... args) { return null; }

    public static boolean digging(Object... args) { return false; }
}

   public static class u { public u(Object... args) {} 
    public static int L = 0;

    public static int s = 0;

    public static com.larpclient.loader.features.q0.w.u m = null;
}

   public static class v { public v(Object... args) {} 
    public static boolean found(Object... args) { return false; }

    public static int steps(Object... args) { return 0; }

    public static <T> T explored(Object... args) { return null; }

    public static <T> T complete(Object... args) { return null; }

    public static <T> T digs(Object... args) { return null; }
}

   public static class x { public x(Object... args) {} 
    public static int y(Object... args) { return 0; }

    public static int z(Object... args) { return 0; }
}
}
