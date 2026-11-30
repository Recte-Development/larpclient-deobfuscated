package com.larpclient;

public final class bz {
   public static  bz p;
   public static final int C = 900;
   public static final int D = 750;
   public static final int n = 75;
   public static  int j;
   public static final int Y = 400;
   public static final int c = 500;
   public final bz.c s = new bz.c();
   private long M = -1L;
   private long d = -1L;
   private static  String[] a;
   private static  String[] b;

   public void D(long var1) {
      int var3 = gw.v;
      bz var10000 = this;
      if (var3 == 0) {
         if (this.M >= 0L) {
            return;
         }

         var10000 = this;
      }

      var10000.M = var1;
   }

   public void A(long var1) {
      int var3 = gw.v;
      bz var10000 = this;
      if (var3 == 0) {
         if (this.d >= 0L) {
            return;
         }

         var10000 = this;
      }

      var10000.d = var1;
   }

   public boolean N() {
      int var1 = gw.v;
      long var2;
      int var10000 = (var2 = this.d - 0L) == 0L ? 0 : (var2 < 0L ? -1 : 1);
      if (var1 == 0) {
         var10000 = var10000 >= 0 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public double U(long var1) {
      int var3 = gw.v;
      long var10000 = this.M;
      if (var3 == 0) {
         if (this.M < 0L) {
            return 0.0;
         }

         var10000 = Math.max(0L, var1 - this.M);
      }

      return var10000 / 1000000.0;
   }

   public double t(long var1) {
      int var3 = gw.v;
      long var10000 = this.M;
      long var10001 = 0L;
      if (var3 == 0) {
         if (this.M < 0L) {
            return 0.0;
         }

         var10000 = this.d;
         if (var3 != 0) {
            return this.d / 1000000.0;
         }

         var10001 = 0L;
      }

      return var10000 < var10001 ? 0.0 : Math.max(0L, var1 - Math.max(this.d, this.M + j * 1000000L)) / 1000000.0;
   }

   public double G(long var1, boolean var3) {
      return var3 ? I(this.U(var1) / 450.0) : 1.0;
   }

   public double b(long var1, boolean var3) {
      return var3 ? 0.82 + 0.18 * p(this.U(var1) / 900.0) : 1.0;
   }

   public double w(long var1, boolean var3) {
      return var3 ? (-Math.PI * 2) * (1.0 - p(this.U(var1) / 900.0)) : 0.0;
   }

   public int Q(long var1, boolean var3) {
      int var4 = gw.v;
      byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(var3));
      if (var4 == 0) {
         var10000 = (byte)(var3 != false ? Math.clamp((int)((this.U(var1) - 750.0) / 75.0), 0, a(15969, 14128).length()) : a(15968, -6927).length());
      }

      return var10000;
   }

   public double l(long var1, boolean var3) {
      int var4 = gw.v;
      long var6;
      int var10000 = (var6 = this.d - 0L) == 0L ? 0 : (var6 < 0L ? -1 : 1);
      if (var4 == 0) {
         if (var10000 < 0) {
            return 1.0;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var3));
      }

      return var10000 != 0 ? 1.0 - I(this.t(var1) / 400.0) : 0.0;
   }

   public double s(long var1, boolean var3) {
      int var4 = gw.v;
      long var5;
      int var10000 = (var5 = this.d - 0L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
      if (var4 == 0) {
         if (var10000 < 0) {
            return 0.0;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var3));
      }

      return var10000 != 0 ? I((this.t(var1) - 400.0) / 500.0) : 1.0;
   }

   public boolean a(long var1, boolean var3) {
      int var4 = gw.v;
      double var5;
      int var10000 = (var5 = this.s(var1, var3) - 1.0) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
      if (var4 == 0) {
         var10000 = var10000 >= 0 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public bz.o w$bzo(long var1, boolean var3) {
      bz var6 = null;
      int var4 = gw.v;
      long var10000 = this.M;
      long var10001 = 0L;
      if (var4 == 0) {
         if (this.M < 0L) {
            return bz.o.L;
         }

         var10000 = this.d;
         var10001 = 0L;
      }

      long var8;
      int var5 = (var8 = var10000 - var10001) == 0L ? 0 : (var8 < 0L ? -1 : 1);
      if (var4 == 0) {
         if (var5 < 0) {
            return bz.o.P;
         }

         var5 = (com.larpclient.DecompiledValues.integer(var3));
      }

      if (var4 == 0) {
         label46: {
            if (var5 != 0) {
               var6 = this;
               if (var4 != 0) {
                  break label46;
               }

               if (this.U(var1) < j) {
                  return bz.o.P;
               }
            }

            var6 = this;
         }

         if (var4 != 0) {
            return var6.a(var1, (boolean)var3) ? bz.o.I : bz.o.x;
         }

         double var9;
         var5 = (var9 = var6.l(var1, (boolean)var3) - 0.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      }

      if (var5 > 0) {
         return bz.o.t;
      } else {
         return this.a(var1, (boolean)var3) ? bz.o.I : bz.o.x;
      }
   }

   public static double I(double var0) {
      var0 = Math.clamp(var0, 0.0, 1.0);
      return var0 * var0 * (3.0 - 2.0 * var0);
   }

   private static double p(double var0) {
      var0 = Math.clamp(var0, 0.0, 1.0);
      return 1.0 - Math.pow(1.0 - var0, 3.0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static final class c {
      public static final long j = 50000000L;
      private long O = -1L;
      private long B;
      private long x;
      private long v = -1L;

      public long d(long var1) {
         int var3 = gw.v;
         long var10000 = this.O;
         if (var3 == 0) {
            bz.c var10001;
            label25: {
               if (this.O >= 0L) {
                  var1 = Math.max(var1, this.O);
                  long var4 = var1 - this.O;
                  var10000 = var4;
                  if (var3 == 0) {
                     if (var4 > 50000000L) {
                        this.B += var4 - 50000000L;
                     }

                     var10000 = var4;
                  }

                  var10001 = this;
                  if (var3 != 0) {
                     break label25;
                  }

                  if (var10000 > this.x) {
                     this.x = var4;
                     this.v = var1 - this.B;
                  }
               }

               this.O = var1;
               var10000 = var1;
               var10001 = this;
            }

            var10000 -= var10001.B;
         }

         return var10000;
      }

      public long o(long var1) {
         int var3 = gw.v;
         long var10000 = this.O;
         if (var3 == 0) {
            if (this.O < 0L) {
               return var1;
            }

            var10000 = Math.clamp(var1, this.O, this.O + 50000000L);
         }

         return var10000 - this.B;
      }

      public long g() {
         return this.B / 1000000L;
      }

      public long M() {
         return this.x / 1000000L;
      }

      public long I() {
         return this.v;
      }
   }

   public enum o {
      L(),
      P(),
      t(),
      x(),
      I();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
