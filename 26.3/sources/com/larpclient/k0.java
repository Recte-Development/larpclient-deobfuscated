package com.larpclient;

import org.joml.Matrix3x2f;

public final class k0 {
   private k0() {
   }

   public static double F(double var0, double var2, double var4, boolean var6) {
      return var6 ? sk.y.G.p((var0 - var2) / var4) : 1.0;
   }

   public static k0.h L(double var0, double var2, double var4, boolean var6, boolean var7) {
      if (!var6) {
         return new k0.h(1.0, 0.0);
      }

      double var8 = Math.clamp(var0, 0.0, 1.0);
      double var10 = Math.clamp(var2, 0.0, 1.0);
      return new k0.h(var7 ? 1.0 + 0.035 * var8 - 0.025 * var10 : 1.0 - 0.015 * var10, var4 - (var7 ? 2.5 * var8 : 0.0) + var10);
   }

   public record h(double scale, double offsetY) {
      public static final k0.h REST = new k0.h(1.0, 0.0);

      public double localX(double var1, double var3) {
         return var3 + (var1 - var3) / this.scale;
      }

      public double localY(double var1, double var3) {
         return var3 + (var1 - var3 - this.offsetY) / this.scale;
      }

      public double screenX(double var1, double var3) {
         return var3 + (var1 - var3) * this.scale;
      }

      public double screenY(double var1, double var3) {
         return var3 + (var1 - var3) * this.scale + this.offsetY;
      }

      public Matrix3x2f matrix(double var1, double var3) {
         return new Matrix3x2f().translate((float)var1, (float)(var3 + this.offsetY)).scale((float)this.scale).translate((float)(-var1), (float)(-var3));
      }
   }
}
