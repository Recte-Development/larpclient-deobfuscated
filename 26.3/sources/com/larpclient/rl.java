package com.larpclient;

import com.larpclient.module.x6;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.joml.Vector4f;

public final class rl {
   private static rl.d d;
   private static double I;
   private static int h;
   private static int G;
   private static  String[] a;
   private static  String[] b;

   public static void W(CameraRenderState var0) {
      int var1 = gw.v;
      x6 var2 = x6.D();
      if (var1 == 0) {
         if (var2 != null) {
            d = new rl.d(var2.x.getValue(), var2.v.getValue(), var2.H.getValue(), var2.O.getValue(), var2.g.getValue());
         }

         I = pt.S();
      }

      CameraRenderState var10000 = var0;
      if (var1 == 0) {
         if (var0.fogData == null) {
            return;
         }

         var10000 = var0;
      }

      FogData var4 = var10000.fogData;
      if (var1 == 0) {
         if (var10000.fogData.color == null) {
            return;
         }

         var4 = var0.fogData;
      }

      Vector4f var3 = var4.color;
      h = 0xFF000000
         | Math.clamp(Math.round(var3.x * 255.0F), 0, 255) << 16
         | Math.clamp(Math.round(var3.y * 255.0F), 0, 255) << 8
         | Math.clamp(Math.round(var3.z * 255.0F), 0, 255);
   }

   public static boolean c() {
      int var0 = gw.v;
      if (var0 != 0) {
         return (boolean)(G != 0);
      }

      if (G == bk.U) {
         return false;
      }

      try {
         k1.b();
         return true;
      } catch (RuntimeException var2) {
         G = bk.U;
         gw.F(a(20933, -30207), "Standard material unavailable; native skin retained until resource reload", var2);
         return false;
      }
   }

   public static boolean n() {
      return d.armor;
   }

   public static void H(RuntimeException var0) {
      G = bk.U;
      gw.F(a(20935, 10443), "Material submission failed; native geometry retained until resource reload", var0);
   }

   public static int B(x6 var0, double var1) {
      return (int)(Math.clamp(var1, 0.0, 1.0) * 255.0) << 24 | (int)(d.gloss * 255.0) << 16 | (int)(d.edge * 255.0) << 8 | (int)(d.iridescence * 255.0);
   }

   public static double M(x6 var0) {
      return I * d.flow % (Math.PI * 2);
   }

   public static int S() {
      return h >>> 8 & 65535;
   }

   public static int n$I() {
      return h & 0xFF;
   }

   private rl() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record d(double flow, double gloss, double edge, double iridescence, boolean armor) {
   }
}
