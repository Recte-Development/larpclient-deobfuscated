package com.larpclient;

import java.util.Locale;
import java.util.regex.Pattern;

public final class pf {
   public static final String K = "Enter coordinates as X Y Z or X Z";
   private static  Pattern R;
   private static  String[] a;
   private static  String[] b;

   private pf() {
   }

   public static pf.w x(String var0, pf.w var1) {
      int var12 = 0;
      boolean var2;
      String var8;
      label47: {
         var2 = ge.T;
         var8 = var0;
         if (!var2) {
            if (var0 == null) {
               var8 = "";
               break label47;
            }

            var8 = var0.strip().replaceAll("^[(\\[]+|[)\\]]+$", "");
         }

         var8 = var8.strip();
      }

      String var3 = var8;
      var8 = var3;
      if (!var2) {
         if (var3.isEmpty()) {
            return var1;
         }

         var8 = var3;
      }

      String[] var4;
      var4 = var8.split("[\\s,;]+");
      var8 = var4;
      label40:
      if (!var2) {
         if (var4.length != 2) {
            var8 = var4;
            if (var2) {
               break label40;
            }

            if (var4.length != 3) {
               throw new IllegalArgumentException("Enter coordinates as X Y Z or X Z");
            }
         }

         var8 = var4;
      }

      int var5;
      label33: {
         var5 = M(((Object[])var8)[0], var1.x(), 30000000);
         String[] var11 = var4;
         if (!var2) {
            if (var4.length != 3) {
               var12 = var1.y();
               break label33;
            }

            var11 = var4;
         }

         var12 = M(var11[1], var1.y(), 4096);
      }

      int var6 = var12;
      int var7 = M(var4[var4.length - 1], var1.z(), 30000000);
      return new pf.w(var5, var6, var7);
   }

   private static int M(String var0, int var1, int var2) {
      boolean var3;
      byte var4;
      String var5;
      byte var8;
      boolean var10000 = ge.T;
      var4 = (byte)(com.larpclient.DecompiledValues.byteValue(var0.startsWith("~")));
      var3 = var10000;
      var5 = var4 != 0 ? var0.substring(1) : var0;
      var8 = var4;
      label41:
      if (!var3) {
         if (var4 != 0) {
            var8 = (byte)(com.larpclient.DecompiledValues.byteValue(var5.isEmpty()));
            if (var3) {
               break label41;
            }

            if (var8 != 0) {
               return var1;
            }
         }

         var8 = (byte)(com.larpclient.DecompiledValues.byteValue(R.matcher(var5).matches()));
      }

      if (var8 == 0) {
         throw new IllegalArgumentException("Enter coordinates as X Y Z or X Z");
      }

      double var9 = Double.parseDouble(var5);
      byte var10001 = var4;
      if (!var3) {
         var10001 = (byte)(var4 != 0 ? var1 : 0);
      }

      double var6 = var9 + var10001;
      double var10 = Math.abs(var6);
      if (!var3) {
         if (var10 > var2) {
            throw new IllegalArgumentException("Those coordinates are outside the world");
         }

         var10 = Math.floor(var6);
      }

      return (int)var10;
   }

   public static String d(pf.w var0) {
      return var0.x() + " " + var0.y() + " " + var0.z();
   }

   public static String n(double var0) {
      boolean var2 = ge.T;
      double var10000 = var0;
      if (!var2) {
         if (!(var0 < 999.5)) {
            return String.format(Locale.ROOT, "%.1fkm", var0 / 1000.0);
         }

         var10000 = var0;
      }

      return Math.round(var10000) + "m";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record w(int x, int y, int z) {
   }
}
