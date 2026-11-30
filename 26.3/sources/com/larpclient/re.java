package com.larpclient;

import java.util.Random;

public final class re {
   public static final int t = 160;
   private final re.i[] i = new re.i[160];
   private long r;
   private double K;

   public re() {
      Random var1 = new Random(14044L);

      for (int var2 = 0; var2 < this.i.length; var2++) {
         this.i[var2] = new re.i(var1.nextDouble(), var1.nextDouble(), 0.25 + var1.nextDouble() * 0.75, var1.nextDouble() * Math.PI * 2.0);
      }
   }

   public void g(long var1, boolean var3) {
      re var5;
      label31: {
         label30: {
            int var4 = p4.J;
            int var10000 = (var3 ? 1 : 0);
            if (var4 == 0) {
               if (!var3) {
                  break label30;
               }

               var5 = this;
               if (var4 != 0) {
                  break label31;
               }

               long var7;
               var10000 = (var7 = this.r - 0L) == 0L ? 0 : (var7 < 0L ? -1 : 1);
            }

            label25:
            if (var10000 != 0) {
               long var6 = var1;
               re var10001 = this;
               if (var4 == 0) {
                  if (var1 <= this.r) {
                     break label25;
                  }

                  var6 = var1;
                  var10001 = this;
               }

               if (var6 - var10001.r <= 500000000L) {
                  this.K = this.K + Math.min(0.1, (var1 - this.r) / 1.0E9);
               }
            }
         }

         var5 = this;
      }

      var5.r = var1;
   }

   public double P() {
      return this.K;
   }

   public re.i M(int var1) {
      return this.i[var1];
   }

   public static double z(double var0) {
      return var0 - Math.floor(var0);
   }

   public record i(double x, double y, double depth, double phase) {
   }
}
