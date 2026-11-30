package com.larpclient.loader.features.q8;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.LongPredicate;

public final class mj {
   private final Map<Long, mj.g> T = new HashMap<>();
   private final Map<Long, mj.g> p = new HashMap<>();
   private final Map<Long, Long> n = new HashMap<>();
   private final LinkedHashMap<Long, Long> w = new LinkedHashMap<>();
   public static final int k = 1024;
   private static final long D = 1200L;
   private static final long H = 6000L;
   private final Map<Long, mj.g> A = Collections.unmodifiableMap(this.p);

   public Map<Long, mj.g> u() {
      return Map.copyOf(this.T);
   }

   public void S(long var1) {
      this.n.remove(var1);
   }

   public Map<Long, mj.g> O() {
      return Map.copyOf(this.p);
   }

   public Map<Long, mj.g> o() {
      return this.A;
   }

   public int Z() {
      return this.p.size();
   }

   public int l() {
      return this.n.size();
   }

   public int p() {
      return this.w.size();
   }

   public boolean A(long var1, long var3, long var5) {
      int var10000 = __$h.e;
      Long var8 = this.n.get(var1);
      int var7 = var10000;
      if (var8 != null) {
         long var10;
         var10000 = (var10 = var3 - var8 - var5) == 0L ? 0 : (var10 < 0L ? -1 : 1);
         if (var7 != 0) {
            return (var10000 != 0);
         }

         if (var10000 < 0) {
            return false;
         }
      }

      return true;
   }

   public boolean U(long var1, mj.g var3, boolean var4, long var5) {
      int var7 = __$h.e;
      if (var7 == 0) {
         if (this.T.size() >= 1024) {
            if (var7 != 0) {
               return this.D(var1, var3, var4, var5);
            }

            if (!this.T.containsKey(var1)) {
               return false;
            }
         }

         this.n.put(var1, var5);
         this.T.put(var1, var3);
      }

      return this.D(var1, var3, var4, var5);
   }

   public boolean D(long var1, mj.g var3, boolean var4, long var5) {
      int var7 = __$h.e;
      int var10000 = (this.T.containsKey(var1) ? 1 : 0);
      if (var7 == 0) {
         if ((var10000 == 0)) {
            return false;
         }

         var10000 = (var4 ? 1 : 0);
      }

      if (var7 == 0) {
         if (var10000 != 0) {
            int var8 = this.p.put(var1, var3) == null ? 1 : 0;
            Long var9 = this.w.get(var1);
            var10000 = var8;
            if (var7 == 0) {
               label51:
               if (var8 != 0) {
                  if (var7 == 0) {
                     if (var9 != null) {
                        long var11;
                        var10000 = (var11 = var5 - var9 - 1200L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
                        if (var7 != 0) {
                           return (var10000 != 0);
                        }

                        if (var10000 < 0) {
                           break label51;
                        }
                     }

                     this.w.remove(var1);
                     this.w.put(var1, var5);
                  }

                  while (this.w.size() > 1024) {
                     this.w.remove(this.w.keySet().iterator().next());
                     if (var7 != 0) {
                        break;
                     }
                  }

                  return true;
               }

               var10000 = 0;
            }

            return (var10000 != 0);
         }

         this.p.remove(var1);
         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public void F(long var1) {
      this.p.remove(var1);
      this.T.remove(var1);
      this.n.remove(var1);
   }

   public void I(LongPredicate var1, long var2) {
      this.T.keySet().removeIf(var1x -> {
         int var2x = __$h.e;
         boolean var10000 = var1.test(var1x);
         if (var2x == 0) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.p.keySet().removeIf(var1x -> {
         int var2x = __$h.e;
         boolean var10000 = var1.test(var1x);
         if (var2x == 0) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.n.keySet().removeIf(var1x -> {
         int var2x = __$h.e;
         boolean var10000 = var1.test(var1x);
         if (var2x == 0) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.w.values().removeIf(var2x -> {
         int var3 = __$h.e;
         long var4;
         int var10000 = (var4 = var2 - var2x - 6000L) == 0L ? 0 : (var4 < 0L ? -1 : 1);
         if (var3 == 0) {
            var10000 = var10000 >= 0 ? 1 : 0;
         }

         return (var10000 != 0);
      });
   }

   public void F() {
      this.T.clear();
      this.p.clear();
      this.n.clear();
      this.w.clear();
   }

   public record g(int mature, int buds, int spawners, int sampleY, bt base, j0 sus, List<com.larpclient.loader.features.q8.mj.b> hits) {
      public g(int mature, int buds, int spawners, int sampleY, bt base, j0 sus, List<com.larpclient.loader.features.q8.mj.b> hits) {
         hits = List.copyOf(hits);
         this.mature = mature;
         this.buds = buds;
         this.spawners = spawners;
         this.sampleY = sampleY;
         this.base = base;
         this.sus = sus;
         this.hits = hits;
      }

      public g(int var1, int var2, int var3, int var4, bt var5) {
         this(var1, var2, var3, var4, var5, j0.EMPTY, List.of());
      }

      public g(int var1, int var2, int var3, int var4) {
         this(var1, var2, var3, var4, bt.EMPTY);
      }

      public boolean matureAmethyst(int var1, int var2) {
         long var4 = (long)this.mature + this.buds;
         int var3 = __$h.e;
         int var10000 = this.mature;
         if (var3 == 0) {
            if (this.mature < var1) {
               return false;
            }

            if (var3 != 0) {
               return var4 >= 0L;
            }

            long var8;
            var10000 = (var8 = var4 - 0L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
         }

         if (var10000 <= 0) {
            return false;
         } else {
            return (boolean)(var3 != 0 ? (this.mature != 0) : this.mature * 100L >= var4 * var2);
         }
      }

      public int maturePercent() {
         long var2 = (long)this.mature + this.buds;
         int var1 = __$h.e;
         long var10000 = var2;
         if (var1 == 0) {
            if (var2 == 0L) {
               return 0;
            }

            var10000 = this.mature * 100L / var2;
         }

         return (int)var10000;
      }
   }

   public static class b { public b(Object... args) {} 
    public static java.lang.String name(Object... args) { return null; }

    public static int y(Object... args) { return 0; }

    public static int x(Object... args) { return 0; }

    public static int z(Object... args) { return 0; }

    public static boolean trial(Object... args) { return false; }
}
}
