package com.larpclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.random.RandomGenerator;

public final class i {
   public static final int s = 118;
   private final List<i.n> Q = new ArrayList<>();

   public List<i.n> O() {
      return Collections.unmodifiableList(this.Q);
   }

   public void d() {
      this.Q.clear();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void F(double var1, RandomGenerator var3) {
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      double var5 = Math.clamp(var1 / 6.0, 0.0, 1.0);
      boolean var4 = com.larpclient.DecompiledValues.bool(var10000);
      double var16;
      var10000 = (var16 = var1 - 0.05) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
      if (!var4) {
         if (var10000 <= 0) {
            return;
         }

         var10000 = this.Q.size();
      }

      while (var10000 > 80) {
         this.Q.removeFirst();
         if (var4) {
            break;
         }

         var10000 = this.Q.size();
      }

      int var7 = 24 + (int)Math.round(var5 * 14.0);
      int var8 = 0;

      while (var8 < var7) {
         double var9 = var3.nextDouble(Math.PI * 2);
         double var11 = 2.0 * (var3.nextDouble(62.0, 118.0) + var5 * 48.0);
         double var13 = var3.nextDouble(0.0, 8.0);
         this.Q
            .add(
               new i.n(
                  Math.cos(var9) * var13,
                  Math.sin(var9) * var13,
                  Math.cos(var9) * var11,
                  Math.sin(var9) * var11,
                  var3.nextDouble(8.4, 14.8),
                  var3.nextDouble(0.62, 0.92),
                  var3.nextBoolean()
               )
            );
         var8++;
         if (var4) {
            break;
         }
      }
   }

   public void o(double var1) {
      boolean var10000 = mz.Y;
      double var4 = Math.clamp(var1, 0.0, 0.25);
      boolean var3 = var10000;

      while (true) {
         if (var4 > 0.0) {
            if (var3) {
               break;
            }

            double var6 = Math.min(0.008333333333333333, var4);
            Iterator var10 = this.Q.iterator();

            label28:
            while (true) {
               Iterator var8 = var10;

               while (true) {
                  if (!var8.hasNext()) {
                     break label28;
                  }

                  var10 = var8;
                  if (var3) {
                     break;
                  }

                  i.n var9 = (i.n)var8.next();
                  var9.E += var6;
                  var9.Z = var9.Z + var9.C * var6;
                  var9.z = var9.z + var9.Q * var6;
                  var9.C = var9.C * Math.max(0.0, 1.0 - 3.2 * var6);
                  var9.Q = var9.Q * Math.max(0.0, 1.0 - 3.2 * var6) + 16.0 * var6;
                  if (var3) {
                     break label28;
                  }
               }
            }

            var4 -= var6;
            if (!var3) {
               continue;
            }
         }

         this.Q.removeIf(var0 -> {
            boolean var1x = mz.Y;
            double var2;
            int var10000x = (var2 = var0.E - var0.F) == 0.0 ? 0 : (var2 < 0.0 ? -1 : 1);
            if (!var1x) {
               var10000x = var10000x >= 0 ? 1 : 0;
            }

            return com.larpclient.DecompiledValues.bool(var10000x);
         });
         break;
      }
   }

   public static final class n {
      public double Z;
      public double z;
      public double C;
      public double Q;
      public double E;
      public final double A;
      public final double F;
      public final boolean x;

      private n(double var1, double var3, double var5, double var7, double var9, double var11, boolean var13) {
         this.Z = var1;
         this.z = var3;
         this.C = var5;
         this.Q = var7;
         this.A = var9;
         this.F = var11;
         this.x = var13;
      }
   }
}
