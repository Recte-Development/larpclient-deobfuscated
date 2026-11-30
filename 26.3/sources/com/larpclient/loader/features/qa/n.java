package com.larpclient.loader.features.qa;

import com.larpclient.loader.ue;
import java.util.concurrent.ThreadLocalRandom;

public final class n implements ue {
   private static final long i = 1000L;
   private static final int Q = 99999;
   private int W = -1;
   private long h;
   private double U;
   private static  String[] a;
   private static  String[] b;

   public static ue K() {
      return new n();
   }

   public int shown(int var1, String var2, double var3, double var5, double var7, double var9) {
      boolean var11;
      int var10000;
      label30: {
         label29: {
            var11 = p.D;
            long var12 = System.currentTimeMillis();
            if (!var11) {
               if (var1 == this.W) {
                  long var14;
                  var10000 = (var14 = var12 - this.h - 1000L) == 0L ? 0 : (var14 < 0L ? -1 : 1);
                  if (var11) {
                     break label30;
                  }

                  if (var10000 < 0) {
                     break label29;
                  }
               }

               this.W = var1;
               this.h = var12;
            }

            this.U = ThreadLocalRandom.current().nextDouble(-1.0, 1.0);
         }

         var10000 = B(var2, var1, var3, var5, var7, var9 / 100.0 * this.U);
      }

      if (u.R) {
         p.D = !var11;
      }

      return var10000;
   }

   public static int B(String var0, int var1, double var2, double var4, double var6, double var8) {
      double var15 = 0;
      boolean var10;
      int var10000;
      String var13 = var0;
      byte var14 = -1;
      var10 = p.D;
      var10000 = var13.hashCode();
      label38:
      if (!var10) {
         switch (var10000) {
            case 65665:
               var10000 = (var13.equals("Add") ? 1 : 0);
               if (var10) {
                  break label38;
               }

               if (var10000 == 0) {
                  break;
               }

               var14 = 0;
               if (!var10) {
                  break;
               }
            case 67893076:
               var10000 = (var13.equals("Fixed") ? 1 : 0);
               if (var10) {
                  break label38;
               }

               if (var10000 != 0) {
                  var14 = 1;
               }
         }

         var10000 = var14;
      }

      label24: {
         if (!var10) {
            switch (var10000) {
               case 0:
                  var15 = var1 + var4;
                  break label24;
               case 1:
                  var15 = var6;
                  break label24;
               default:
                  var10000 = var1;
            }
         }

         var15 = var10000 * var2;
      }

      double var11 = var15;
      return Math.clamp(Math.round(var11 * (1.0 + var8)), 1, 99999);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
