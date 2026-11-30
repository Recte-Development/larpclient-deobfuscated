package com.larpclient.loader.features.q2;

import java.util.Locale;

public final class w {
   public static final long k = 500L;
   public static final long J = 1000L;
   public static final long l = 200L;
   public static final double q = 0.05;
   private String n;
   private String I;
   private long f = -4611686018427387904L;
   private int E;
   private double d = Double.NaN;
   private long o = -4611686018427387904L;
   private long z = -4611686018427387904L;
   private int W;
   private static  String[] a;
   private static  String[] b;

   public static boolean f() {
      return Boolean.getBoolean("larp.debug");
   }

   public String k(String var1, String var2, long var3) {
      int var5 = com.larpclient.loader.features.q2.f.p;
      String var10000 = var1;
      if (var5 == 0) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      String var10001 = this.I;
      if (var5 == 0) {
         if (!var10000.equals(this.I)) {
            this.I = var1;
            this.E++;
         }

         var10000 = var1;
         var10001 = this.n;
      }

      int var7 = (var10000.equals(var10001) ? 1 : 0);
      if (var5 == 0) {
         if (var7 != 0) {
            return null;
         }

         long var11;
         var7 = (var11 = var3 - this.f - 500L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
      }

      if (var5 == 0) {
         if (var7 < 0) {
            return null;
         }

         var7 = this.E;
      }

      int var6;
      var6 = var7;
      this.n = var1;
      this.f = var3;
      this.E = 0;
      var10001 = var2;
      label53:
      if (var5 == 0) {
         label50:
         if (var2 != null) {
            var10001 = var2;
            if (var5 == 0) {
               if (var2.isEmpty()) {
                  break label50;
               }

               var10001 = var2;
            }

            var10001 = "; " + var10001;
            break label53;
         }

         var10001 = "";
      }

      int var10002 = var6;
      if (var5 == 0) {
         if (var6 <= 1) {
            return "Decision: " + var1 + var10001 + "";
         }

         var10002 = var6 - 1;
      }

      return "Decision: " + var1 + var10001 + " (" + var10002 + " other changes since the last decision line)";
   }

   public String X(double var1, double var3, long var5) {
      int var7 = com.larpclient.loader.features.q2.f.p;
      double var10000 = var1;
      if (var7 == 0) {
         if (!Double.isFinite(var1)) {
            return null;
         }

         var10000 = this.d;
      }

      boolean var9 = Double.isFinite(var10000);
      if (var7 == 0) {
         var9 = !var9;
      }

      boolean var8 = var9;
      if (var7 == 0) {
         if (!var8) {
            double var11;
            int var10 = (var11 = Math.abs(var1 - this.d) - 0.05) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
            if (var7 == 0) {
               if (var10 < 0) {
                  return null;
               }

               long var12;
               var10 = (var12 = var5 - this.o - 1000L) == 0L ? 0 : (var12 < 0L ? -1 : 1);
            }

            if (var10 < 0) {
               return null;
            }
         }

         this.d = var1;
         this.o = var5;
      }

      return String.format(Locale.ROOT, "Effective reach %.2f of %.2f%s", var1, var3, var1 < var3 - 0.001 ? " (shortened by Dynamic Safe Reach)" : "");
   }

   public String L(String var1, long var2) {
      int var4 = com.larpclient.loader.features.q2.f.p;
      long var7;
      int var10000 = (var7 = var2 - this.z - 200L) == 0L ? 0 : (var7 < 0L ? -1 : 1);
      if (var4 == 0) {
         if (var10000 < 0) {
            this.W++;
            return null;
         }

         var10000 = this.W;
      }

      int var5 = var10000;
      this.z = var2;
      this.W = 0;
      int var10001 = var5;
      if (var4 == 0) {
         if (var5 <= 0) {
            return "Attack sent (client side; server damage not confirmed): " + var1 + "";
         }

         var10001 = var5;
      }

      return "Attack sent (client side; server damage not confirmed): " + var1 + " (+" + var10001 + " more since the last attack line)";
   }

   public void D() {
      this.d = Double.NaN;
   }

   public void I() {
      this.n = this.I = null;
      this.f = this.o = this.z = -4611686018427387904L;
      this.E = this.W = 0;
      this.d = Double.NaN;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
