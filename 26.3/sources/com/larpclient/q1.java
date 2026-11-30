package com.larpclient;

import java.util.List;
import org.joml.Matrix3x2f;

public final class q1 {
   public static  List<String> v;
   private static  String[] a;
   private static  String[] b;

   private q1() {
   }

   public static Matrix3x2f q(String var0, double var1, double var3, double var5) {
      int var10000 = (mz.Y ? 1 : 0);
      float var8 = (float)Math.clamp(var1, 0.0, 1.0);
      boolean var7 = (boolean)(var10000 != 0);
      Matrix3x2f var9 = new Matrix3x2f();
      if (!var7) {
         if (var0.equals("Slide")) {
            return var9;
         }

         var9.translate((float)var3, (float)var5);
      }

      String var10 = var0;
      byte var11 = -1;
      var10000 = var10.hashCode();
      label63:
      if (!var7) {
         switch (var10000) {
            case 80433:
               var10000 = (var10.equals("Pop") ? 1 : 0);
               if (var7) {
                  break label63;
               }

               if (var10000 == 0) {
                  break;
               }

               var11 = 0;
               if (!var7) {
                  break;
               }
            case 2791411:
               var10000 = (var10.equals("Zoom") ? 1 : 0);
               if (var7) {
                  break label63;
               }

               if (var10000 == 0) {
                  break;
               }

               var11 = 1;
               if (!var7) {
                  break;
               }
            case 67013:
               var10000 = (var10.equals("CRT") ? 1 : 0);
               if (var7) {
                  break label63;
               }

               if (var10000 == 0) {
                  break;
               }

               var11 = 2;
               if (!var7) {
                  break;
               }
            case 2606813:
               var10000 = (var10.equals("Tilt") ? 1 : 0);
               if (var7) {
                  break label63;
               }

               if (var10000 != 0) {
                  var11 = 3;
               }
         }

         var10000 = var11;
      }

      switch (var10000) {
         case 0:
            var9.translate(0.0F, (1.0F - var8) * 13.0F).scale(0.9F + 0.1F * (float)sk.y.j.p(var8));
            if (!var7) {
               break;
            }
         case 1:
            var9.scale(0.55F + 0.45F * var8);
            if (!var7) {
               break;
            }
         case 2:
            var9.scale(Math.max(0.003F, D(var8)), 0.01F + 0.99F * Y(var8));
            if (!var7) {
               break;
            }
         case 3:
            var9.rotate((float)Math.toRadians((1.0F - var8) * -22.0F));
            var9.scale(1.0F, (float)Math.cos(Math.toRadians((1.0F - var8) * 12.0F)));
            var9.scale(0.5F + var8 * 0.5F);
            if (!var7) {
               break;
            }
         default:
            var9.scale(0.5F + var8 * 0.5F);
      }

      return var9.translate((float)(-var3), (float)(-var5));
   }

   public static double n(String var0, double var1) {
      double var3 = Math.clamp(var1, 0.0, 1.0);
      return var0.equals("CRT") ? Math.min(1.0, var3 * 4.0) : var3;
   }

   public static double i(String var0, double var1) {
      return var0.equals("CRT") ? (1.0F - Y((float)Math.clamp(var1, 0.0, 1.0))) * 0.85 : 0.0;
   }

   private static float D(float var0) {
      return (float)sk.y.G.p(Math.min(1.0F, var0 / 0.4F));
   }

   private static float Y(float var0) {
      return (float)sk.y.G.p(Math.max(0.0F, (var0 - 0.35F) / 0.65F));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
