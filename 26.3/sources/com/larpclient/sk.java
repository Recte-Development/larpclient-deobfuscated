package com.larpclient;

import java.util.Objects;
import java.util.function.LongSupplier;

public final class sk {
   private final LongSupplier a;
   private double l;
   private double D;
   private long C;
   private double y = 1.0;
   private sk.y t = ((sk.y)null).G;

   public sk(double var1) {
      this(var1, System::nanoTime);
   }

   public sk(double var1, LongSupplier var3) {
      this.a = Objects.requireNonNull(var3);
      this.l = this.D = var1;
      this.C = var3.getAsLong();
   }

   public void r(double var1) {
      this.l = this.D = var1;
      this.C = this.a.getAsLong();
   }

   public double r() {
      return this.l + (this.D - this.l) * this.t.p((this.a.getAsLong() - this.C) / this.y);
   }

   public void I(int var1) {
      int var2 = gw.v;
      sk var10000 = this;
      if (var2 == 0) {
         if (this.r() >= 1.0) {
            this.r(0.0);
         }

         var10000 = this;
      }

      var10000.f(1.0, var1, ((sk.y)null).G);
   }

   public double L(double var1, int var3) {
      return this.f(var1, var3, ((sk.y)null).G);
   }

   public double f(double var1, int var3, sk.y var4) {
      int var5 = gw.v;
      sk var10000 = this;
      if (var5 == 0) {
         if (this.D != var1) {
            this.l = this.r();
            this.D = var1;
            this.C = this.a.getAsLong();
            this.y = Math.max(1, var3) * 1000000.0;
            this.t = var4;
         }

         var10000 = this;
      }

      return var10000.r();
   }

   public enum y {
      Q(),
      M(),
      t(),
      v(),
      Y(),
      G(),
      n(),
      y(),
      J(),
      j();

      // $VF: Could not properly define all variable types!
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public double p(double var1) {
         double var4 = Math.clamp(var1, 0.0, 1.0);

         return switch (this) {
            case Q -> var4;
            case M -> var4 * var4;
            case t -> 1.0 - (1.0 - var4) * (1.0 - var4);
            case v -> var4 < 0.5 ? 2.0 * var4 * var4 : 1.0 - Math.pow(-2.0 * var4 + 2.0, 2.0) / 2.0;
            case Y -> var4 * var4 * var4;
            case G -> 1.0 - Math.pow(1.0 - var4, 3.0);
            case n -> var4 < 0.5 ? 4.0 * var4 * var4 * var4 : 1.0 - Math.pow(-2.0 * var4 + 2.0, 3.0) / 2.0;
            case y -> var4 == 1.0 ? 1.0 : 1.0 - Math.pow(2.0, -10.0 * var4);
            case J -> Math.sin(var4 * Math.PI / 2.0);
            case j -> 1.0 + 2.70158 * Math.pow(var4 - 1.0, 3.0) + 1.70158 * Math.pow(var4 - 1.0, 2.0);
         };
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
