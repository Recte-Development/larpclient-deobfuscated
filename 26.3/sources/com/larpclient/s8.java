package com.larpclient;

public record s8(float u, float v, int width, int height) {
   private static  String a;

   public static s8 cover(int var0, int var1) {
      return cover(var0, var1, 1.0, 0.0, 0.0);
   }

   public static s8 cover(int var0, int var1, double var2, double var4, double var6) {
      return cover(var0, var1, 1672, 941, var2, var4, var6);
   }

   public static s8 cover(int var0, int var1, int var2, int var3, double var4, double var6, double var8) {
      int var10 = p4.J;
      int var10000 = var2;
      if (var10 == 0) {
         if (var2 <= 0) {
            throw new IllegalArgumentException(a);
         }

         var10000 = var3;
      }

      if (var10 == 0) {
         if (var10000 <= 0) {
            throw new IllegalArgumentException(a);
         }

         var10000 = Math.max(1, var0);
      }

      double var11 = Math.max((double)var10000 / var2, (double)Math.max(1, var1) / var3);
      double var10001 = var4;
      if (var10 == 0) {
         var10001 = Double.isFinite(var4) ? var4 : 1.0;
      }

      double var13 = var11 * Math.clamp(var10001, 1.0, 1.1);
      int var15 = Math.min(var2, Math.max(1, (int)Math.round(var0 / var13)));
      int var16 = Math.min(var3, Math.max(1, (int)Math.round(var1 / var13)));
      double var17 = Math.min((var2 - var15) / 2.0, Math.max(0.0, (var0 / var11 - var15) / 2.0));
      double var19 = Math.min((var3 - var16) / 2.0, Math.max(0.0, (var1 / var11 - var16) / 2.0));
      double var25 = var6;
      if (var10 == 0) {
         var25 = Double.isFinite(var6) ? Math.clamp(var6, -1.0, 1.0) : 0.0;
      }

      double var21 = var25;
      double var26 = var8;
      if (var10 == 0) {
         var26 = Double.isFinite(var8) ? Math.clamp(var8, -1.0, 1.0) : 0.0;
      }

      double var23 = var26;
      return new s8((float)((var2 - var15) / 2.0 - var21 * var17), (float)((var3 - var16) / 2.0 - var23 * var19), var15, var16);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
