package com.larpclient.loader.features.q8;

import com.larpclient.gw;

public final class mi {
   public static final double i = 0.14;
   private static  mi.z N;
   private float C;
   private float f;
   private float B;
   private double Y = Double.NaN;
   private static  String[] a;
   private static  String[] b;

   public void s() {
      this.C = this.f = this.B = 0.0F;
      this.Y = Double.NaN;
   }

   public mi.z i(_e.f var1, double var2) {
      mi var8 = null;
      double var9 = 0;
      int var4 = __$h.e;
      _e.f var10000 = var1;
      if (var4 == 0) {
         if (var1.z == 2) {
            this.Y = Double.NaN;
            this.C = var1.l;
            this.f = j6.a(this.C);
            return new mi.z(this.C, this.f);
         }

         var10000 = var1;
      }

      label61: {
         boolean var7 = var10000.Q;
         if (var4 == 0) {
            label52: {
               if (var10000.Q) {
                  var8 = this;
                  if (var4 != 0) {
                     break label52;
                  }

                  if (this.f > 0.0F) {
                     this.Y = var2;
                     this.B = this.f;
                     gw.a(a(-212, -16062), "Watch inspect interrupted at phase {}, releasing over {}s", new Object[]{String.format("%.2f", this.C), 0.14});
                  }
               }

               this.f = 0.0F;
               var8 = this;
            }

            var9 = var8.Y;
            if (var4 != 0) {
               break label61;
            }

            var7 = Double.isFinite(var8.Y);
         }

         if (!var7) {
            return N;
         }

         var9 = var2;
      }

      if (var4 == 0) {
         if (!Double.isFinite(var9)) {
            return N;
         }

         var9 = Math.clamp((var2 - this.Y) / 0.14, 0.0, 1.0);
      }

      float var5 = (float)var9;
      if (var4 == 0) {
         if (!(var5 >= 1.0F) && !(var2 < this.Y)) {
            float var6 = 1.0F - var5 * var5 * (3.0F - 2.0F * var5);
            return new mi.z(this.C, this.B * var6);
         }

         this.Y = Double.NaN;
      }

      return N;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record z(float phase, float weight) {
   }
}
