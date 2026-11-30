package com.larpclient.loader.features.q0;

import java.util.SplittableRandom;

public final class zc {
   public static final float J = 3.0F;
   public static final float G = 3.0F;
   public static final int y = 30;
   public static final int Z = 90;
   public static final float c = 0.04F;
   public static final double K = 0.8;
   public static final double L = 1.35;
   public static final int p = 600;
   public static final int g = 1800;
   public static final int P = 500;
   public static final int Y = 1500;
   public static final int B = 8;
   public static final int m = 22;
   public static final int S = 1200;
   public static final int Q = 3000;
   public static final int e = 20;
   public static final int x = 60;
   public static final int T = 4800;
   public static final int a = 9600;
   public static final int O = 80;
   public static final int A = 200;
   private final SplittableRandom w;
   private long u;
   private long f;
   private long V;
   private long d;
   private float o;
   private float k;
   private float i;
   private float s;
   private long E;
   private long C;
   private double q = 1.0;
   private double I = 1.0;

   public zc(SplittableRandom var1) {
      this.w = var1;
      this.k();
   }

   public void k() {
      this.u = 0L;
      this.o = this.k = this.i = this.s = 0.0F;
      this.E = this.C = 0L;
      this.q = this.I = 1.0;
      this.f = this.v(500, 1500);
      this.V = this.v(1200, 3000);
      this.d = this.v(4800, 9600);
   }

   public void t() {
      zc var10000;
      zc var10001;
      label23: {
         boolean var1 = com.larpclient.loader.features.q0.a.bP;
         this.u++;
         if (!var1) {
            if (this.u >= this.E) {
               this.i = (float)((this.w.nextDouble() * 2.0 - 1.0) * 3.0);
               this.s = (float)((this.w.nextDouble() * 2.0 - 1.0) * 3.0);
               this.E = this.u + this.w.nextInt(30, 91);
            }

            var10000 = this;
            var10001 = this;
            if (var1) {
               break label23;
            }

            this.o = this.o + (this.i - this.o) * 0.04F;
            this.k = this.k + (this.s - this.k) * 0.04F;
         }

         if (this.u >= this.C) {
            this.I = 0.8 + this.w.nextDouble() * 0.55;
            this.C = this.u + this.w.nextInt(600, 1801);
         }

         var10000 = this;
         var10001 = this;
      }

      var10000.q = var10001.q + (this.I - this.q) * 0.01;
   }

   public float T() {
      return this.o;
   }

   public float X() {
      return this.k;
   }

   public double t$D() {
      return this.q;
   }

   public long T$J() {
      return this.u;
   }

   public static int p(int var0, double var1) {
      return Math.max(0, (int)Math.round(var0 * var1 + Math.max(0.0, var1 - 1.0) * 5.0));
   }

   public com.larpclient.loader.features.q0.zc.w l() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      long var10000 = this.u;
      long var10001 = this.d;
      if (!var1) {
         if (this.u >= this.d) {
            return ((com.larpclient.loader.features.q0.zc.w)null).a;
         }

         var10000 = this.u;
         if (var1) {
            return this.u >= this.f ? ((com.larpclient.loader.features.q0.zc.w)null).o : null;
         }

         var10001 = this.V;
      }

      if (var10000 >= var10001) {
         return ((com.larpclient.loader.features.q0.zc.w)null).y;
      } else {
         return this.u >= this.f ? ((com.larpclient.loader.features.q0.zc.w)null).o : null;
      }
   }

   public void p(com.larpclient.loader.features.q0.zc.w var1) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      this.f = this.u + this.v(500, 1500);
      boolean var2 = var10000;
      com.larpclient.loader.features.q0.zc.w var3 = var1;
      if (!var2) {
         if (var1 != ((com.larpclient.loader.features.q0.zc.w)null).o) {
            this.V = this.u + this.v(1200, 3000);
         }

         var3 = var1;
      }

      if (var3 == ((com.larpclient.loader.features.q0.zc.w)null).a) {
         this.d = this.u + this.v(4800, 9600);
      }
   }

   // $VF: Unable to simplify switch-on-enum, as the enum class was not able to be found.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int N(com.larpclient.loader.features.q0.zc.w var1) {
      return switch (var1.ordinal()) {
         case 0 -> this.w.nextInt(8, 23);
         case 1 -> this.w.nextInt(20, 61);
         case 2 -> this.w.nextInt(80, 201);
         default -> throw new MatchException(null, null);
      };
   }

   private long v(int var1, int var2) {
      return this.w.nextInt(var1, var2 + 1);
   }

   public enum w { a, o, y }
}
