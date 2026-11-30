package com.larpclient;

public final class pt {
   private static long x;
   private static double t;
   private static double C;
   private static float c;

   public static void q() {
      x++;
   }

   public static void t(float var0) {
      c = Math.clamp(var0, 0.0F, 1.0F);
      double var1 = ((float)x + c) * 0.05;
      C = Math.clamp(var1 - t, 0.0, 0.1);
      t = var1;
   }

   public static double S() {
      return t;
   }

   public static double U() {
      return C;
   }

   public static float d() {
      return c;
   }

   public static double i() {
      return x * 0.05;
   }

   private pt() {
   }
}
