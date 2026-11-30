package com.larpclient.loader.features.q8;

import java.util.ArrayList;
import java.util.List;
import org.joml.Matrix4f;

public final class p {
   public static final double r = 0.995;
   public static final float V = 0.118F;
   public static final float Z = 0.19666666F;
   private static final int[] B = new int[]{0, 1, 3, 2};
   private static final float p = 0.32F;
   private static final List<p.j> w = q();

   private static List<p.j> q() {
      ArrayList var0 = new ArrayList();

      for (int var1 = 0; var1 < B.length; var1++) {
         float var2 = (float)Math.toRadians(90 * var1);
         var0.add(new p.j(B[var1], 0.32F * (float)Math.sin(var2), 0.0F, -0.32F * (float)Math.cos(var2), var2));
      }

      return List.copyOf(var0);
   }

   public static List<p.j> E(com.larpclient.loader.u0.w var0) {
      return var0 == com.larpclient.loader.u0.w.l ? w : List.of();
   }

   public static Matrix4f h(Matrix4f var0, p.j var1, double var2, Matrix4f var4) {
      float var5 = (float)var2;
      return var4.set(var0)
         .translate(var1.x() * var5, -0.5F - var1.rise() * var5, var1.z() * var5)
         .rotateY((float) Math.PI - var1.angle())
         .rotateZ((float) Math.PI)
         .scale(0.19666666F * var5);
   }

   private p() {
   }

   public static double o(com.larpclient.loader.u0.w var0, double var1) {
      return (var0 == com.larpclient.loader.u0.w.l ? b5.b().rise() : jf.m) * var1;
   }

   public static void z(
      com.larpclient.bh var0, Matrix4f var1, com.larpclient.loader.u0.w var2, double var3, double var5, boolean var7, double var8, double var10
   ) {
      int var12 = __$h.e;
      if (var2 == com.larpclient.loader.u0.w.l) {
         b5.v(var0, var1, var3, var5, var7, var8);
         if (var12 == 0) {
            return;
         }
      }

      jf.q(var0, var1, var3, var5, var10);
   }

   public record j(int coin, float x, float rise, float z, float angle) {
   }
}
