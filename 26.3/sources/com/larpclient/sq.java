package com.larpclient;

import java.util.ArrayList;
import java.util.List;

public final class sq {
   static final double S = 0.075;
   static final double J = 0.06;
   private static  String a;

   private sq() {
   }

   public static List<sq.z> N(gi.h var0, double var1) {
      double var25 = 0;
      java.util.ArrayList var26 = null;
      java.util.ArrayList var24 = null;
      int var10000 = m0.u;
      String var4 = var0.text().strip();
      int var3 = var10000;
      String var22 = var4;
      if (var3 == 0) {
         if (var4.isEmpty()) {
            return List.of();
         }

         var22 = var4;
      }

      String[] var5 = var22.split(a);
      ArrayList var6 = new ArrayList(var5.length);
      var10000 = var0.words().size();
      if (var3 == 0) {
         if (var10000 != var5.length) {
            double var19 = 0.0;
            String[] var9 = var5;
            int var10 = var9.length;
            int var11 = 0;

            double var10001;
            while (true) {
               if (var11 < var10) {
                  String var12 = var9[var11];
                  var25 = var19;
                  var10001 = var12.codePointCount(0, var12.length()) + 1;
                  if (var3 != 0) {
                     break;
                  }

                  var19 += var10001;
                  var11++;
                  if (var3 == 0) {
                     continue;
                  }
               }

               var25 = 0.2;
               var10001 = var1 - var0.seconds();
               break;
            }

            double var20 = Math.max(var25, var10001);
            double var21 = Math.min(var20 * 0.92, Math.max(0.35, var19 * 0.075 + var5.length * 0.06));
            double var13 = 0.0;
            String[] var15 = var5;
            int var16 = var15.length;
            int var17 = 0;

            while (true) {
               if (var17 < var16) {
                  String var18 = var15[var17];
                  var26 = var6;
                  if (var3 != 0) {
                     break;
                  }

                  var6.add(new sq.z(var18, var0.seconds() + var21 * var13 / var19));
                  var13 += var18.codePointCount(0, var18.length()) + 1;
                  var17++;
                  if (var3 == 0) {
                     continue;
                  }
               }

               var26 = var6;
               break;
            }

            return var26;
         }

         var10000 = 0;
      }

      int var7 = var10000;

      while (true) {
         if (var7 < var5.length) {
            var24 = var6;
            if (var3 != 0) {
               break;
            }

            var6.add(new sq.z(var5[var7], var0.words().get(var7)));
            var7++;
            if (var3 == 0) {
               continue;
            }
         }

         var24 = var6;
         break;
      }

      return var24;
   }

   public static int v(List<sq.z> var0, double var1) {
      int var4 = 0;
      int var3 = m0.u;
      int var5 = 0;

      List var10000;
      while (true) {
         if (var5 < var0.size()) {
            var10000 = var0;
            if (var3 != 0) {
               break;
            }

            label29: {
               double var8;
               int var6 = (var8 = ((sq.z)var0.get(var5)).start() - var1) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
               if (var3 == 0) {
                  if (var6 > 0) {
                     break label29;
                  }

                  var6 = var5;
               }

               var4 = var6;
            }

            var5++;
            if (var3 == 0) {
               continue;
            }
         }

         var10000 = var0;
         break;
      }

      byte var7 = (byte)(var10000.isEmpty() ? 1 : 0);
      if (var3 == 0) {
         var7 = (byte)(var7 != 0 ? -1 : var4);
      }

      return var7;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public record z(String text, double start) {
   }
}
