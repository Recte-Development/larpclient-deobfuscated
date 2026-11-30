package com.larpclient;

import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

public final class ae {
   public final com.larpclient.module.f Q = new com.larpclient.module.f("Color 1", "First gradient color", -16738561);
   public final com.larpclient.module.f x;
   public final com.larpclient.module.z K;
   public final com.larpclient.module.z e;
   public final com.larpclient.module.z i;
   public final com.larpclient.module.z h;
   public final com.larpclient.module.z R;
   public final com.larpclient.module.z f;
   public final com.larpclient.module.z y;
   private final ae.p N;
   private static  String[] a;
   private static  String[] b;

   public ae(Consumer<com.larpclient.module.p<?>> var1) {
      int var10000 = gw.v;
      this.x = new com.larpclient.module.f("Color 2", "Second gradient color", -16111496);
      this.K = w("Line Width", "Outline radius in screen pixels", 2.0, 1.0, 8.0, 0.5);
      this.e = w("Outline Opacity", "Silhouette border opacity", 1.0, 0.0, 1.0, 0.05);
      this.i = w("Fill Opacity", "Gradient inside the silhouette", 0.25, 0.0, 1.0, 0.05);
      this.h = w("Glow Radius", "Gaussian halo radius in pixels", 12.0, 0.0, 32.0, 1.0);
      this.R = w("Glow Intensity", "Soft halo strength", 0.75, 0.0, 1.0, 0.05);
      this.f = w("Speed", "Gradient cycles per second", 0.5, 0.0, 3.0, 0.1);
      this.y = w("Gradient Scale", "Gradient repetitions across the screen", 1.0, 0.25, 4.0, 0.25);
      int var2 = var10000;
      this.N = new ae.p();
      Iterator var3 = List.of(this.Q, this.x, this.K, this.e, this.i, this.h, this.R, this.f, this.y).iterator();

      while (true) {
         if (var3.hasNext()) {
            com.larpclient.module.p var5 = (com.larpclient.module.p)var3.next();
            if (var2 != 0) {
               break;
            }

            com.larpclient.module.p var4 = var5;
            var1.accept(var4);
            if (var2 == 0) {
               continue;
            }
         }

         this.h.N(() -> {
            int var1x = gw.v;
            double var2x;
            int var10000x = (var2x = this.R.getValue() - 0.0) == 0.0 ? 0 : (var2x < 0.0 ? -1 : 1);
            if (var1x == 0) {
               var10000x = var10000x > 0 ? 1 : 0;
            }

            return com.larpclient.DecompiledValues.bool(var10000x);
         });
         break;
      }
   }

   private static com.larpclient.module.z w(String var0, String var1, double var2, double var4, double var6, double var8) {
      return new com.larpclient.module.z(var0, var1, var2, var4, var6, var8);
   }

   public List<com.larpclient.module.p<?>> c() {
      return List.of(this.Q, this.x);
   }

   public List<com.larpclient.module.p<?>> o() {
      return List.of(this.K, this.e, this.i);
   }

   public List<com.larpclient.module.p<?>> g() {
      return List.of(this.h, this.R);
   }

   public List<com.larpclient.module.p<?>> G() {
      return List.of(this.f, this.y);
   }

   public ae.w r(boolean var1) {
      return new ae.w(
         this.Q.getValue(),
         this.x.getValue(),
         this.K.getValue().floatValue(),
         this.y.getValue().floatValue(),
         this.i.getValue().floatValue(),
         this.e.getValue().floatValue(),
         this.h.getValue().floatValue(),
         this.R.getValue().floatValue(),
         this.N.x(pt.S(), this.f.getValue()),
         var1
      );
   }

   public void R() {
      this.N.Z();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static final class p {
      private double G = Double.NaN;
      private double E;

      public float x(double var1, double var3) {
         int var5 = gw.v;
         double var10000 = var1;
         if (var5 == 0) {
            label25:
            if (Double.isFinite(var1)) {
               var10000 = var3;
               if (var5 == 0) {
                  if (!Double.isFinite(var3)) {
                     break label25;
                  }

                  if (var5 != 0) {
                     return (float)this.E;
                  }

                  var10000 = this.G;
               }

               if (Double.isFinite(var10000)) {
                  if (var5 != 0) {
                     return (float)var1;
                  }

                  if (var1 >= this.G) {
                     this.E = (this.E + (var1 - this.G) * Math.max(0.0, var3)) % 1.0;
                  }
               }

               this.G = var1;
               return (float)this.E;
            }

            var10000 = this.E;
         }

         return (float)var10000;
      }

      public void Z() {
         this.G = Double.NaN;
         this.E = 0.0;
      }
   }

   public record w(
      int color1, int color2, float lineWidth, float scale, float fill, float outline, float radius, float intensity, float phase, boolean entityColor
   ) {
      public boolean glowing() {
         int var1 = gw.v;
         ae.w var10000 = this;
         if (var1 == 0) {
            if (!(this.radius > 0.0F)) {
               return false;
            }

            var10000 = this;
         }

         float var3;
         int var2 = (var3 = var10000.intensity - 0.0F) == 0.0F ? 0 : (var3 < 0.0F ? -1 : 1);
         return (boolean)(var1 != 0 ? (var2 != 0) : var2 > 0);
      }
   }
}
