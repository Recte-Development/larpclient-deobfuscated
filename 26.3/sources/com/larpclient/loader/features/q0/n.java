package com.larpclient.loader.features.q0;

import java.util.ArrayDeque;
import java.util.Iterator;

public final class n {
   public static final long M = 180000L;
   public static final long q = 20000L;
   private final ArrayDeque<long[]> u = new ArrayDeque<>();
   private long f;
   private long E;
   private int V = -1;

   public void j() {
      this.u.clear();
      this.f = this.E = 0L;
      this.V = -1;
   }

   public void a(long var1, int var3) {
      boolean var4;
      n var6;
      label44: {
         var4 = a.bP;
         int var10000 = var3;
         if (!var4) {
            if (var3 < 0) {
               this.j();
               return;
            }

            var6 = this;
            if (var4) {
               break label44;
            }

            var10000 = this.V;
         }

         if (var10000 >= 0 && var3 < this.V) {
            this.f = this.f + (this.V - var3);
         }

         this.V = var3;
         this.E = var1;
         var6 = this;
      }

      var6.u.addLast(new long[]{var1, this.f});

      while (this.u.size() > 2) {
         Iterator var5 = this.u.iterator();
         var5.next();
         if (!var4) {
            if (((long[])var5.next())[0] > var1 - 180000L) {
               break;
            }

            this.u.removeFirst();
         }

         if (var4) {
            break;
         }
      }
   }

   public double Q() {
      boolean var1 = a.bP;
      long var10000 = (long)this;
      if (!var1) {
         if (this.u.size() < 2) {
            return 0.0;
         }

         var10000 = (long)this.u.peekFirst();
      }

      long[] var2 = (long[])var10000;
      long var3 = this.E - var2[0];
      long var5 = this.f - var2[1];
      var10000 = var3;
      if (!var1) {
         if (var3 < 20000L) {
            return 0.0;
         }

         var10000 = var5;
      }

      if (!var1) {
         if (var10000 <= 0L) {
            return 0.0;
         }

         var10000 = var5;
      }

      return var10000 * 60000.0 / var3;
   }

   public long m(long var1) {
      boolean var3 = a.bP;
      n var10000 = this;
      if (!var3) {
         if (this.V < 0) {
            return -1L;
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.V == 0) {
            return 0L;
         }

         var10000 = this;
      }

      double var4 = var10000.Q();
      return var4 <= 0.0 ? -1L : Math.max(0L, Math.round(this.V * 60000.0 / var4) - Math.max(0L, var1 - this.E));
   }

   public static String f(long var0) {
      boolean var2;
      long var9;
      label54: {
         long var3;
         long var5;
         label55: {
            boolean var10000 = a.bP;
            var3 = Math.max(0L, (var0 + 999L) / 1000L);
            var2 = var10000;
            var5 = Math.max(5L, f(var3, 5L));
            if (!var2) {
               if (var5 < 60L) {
                  return "about " + var5 + "s";
               }

               var5 = f(var3, 10L);
               if (var2) {
                  break label55;
               }
            }

            if (var5 < 600L) {
               var9 = var5 / 60L;
               long var10001 = var5;
               if (!var2) {
                  if (var5 % 60L == 0L) {
                     return "about " + var9 + "m" + "";
                  }

                  var10001 = var5 % 60L;
               }

               return "about " + var9 + "m" + " " + var10001 + "s";
            }

            var9 = f(var3, 60L);
            if (var2) {
               break label54;
            }

            var5 = var9;
         }

         if (var5 < 3600L) {
            return "about " + var5 / 60L + "m";
         }

         var9 = f(var3, 300L) / 60L;
      }

      long var7 = var9;
      var9 = var7 / 60L;
      long var13 = var7;
      if (!var2) {
         if (var7 % 60L == 0L) {
            return "about " + var9 + "h" + "";
         }

         var13 = var7 % 60L;
      }

      return "about " + var9 + "h" + " " + var13 + "m";
   }

   private static long f(long var0, long var2) {
      return (var0 + var2 / 2L) / var2 * var2;
   }
}
