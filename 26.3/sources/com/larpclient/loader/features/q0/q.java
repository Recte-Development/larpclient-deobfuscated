package com.larpclient.loader.features.q0;

import java.util.Locale;

public final class q {
   private final q.m I;
   private final int D;
   private final int B;
   private final boolean m;
   private final boolean n;
   private final boolean X;
   private static  String a;

   public q(q.m var1, int var2, int var3, int var4, int var5) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      this.I = var1;
      boolean var6 = (var10000 != 0);
      this.D = Math.max(1, var2);
      this.B = Math.max(1, var3);
      this.m = var1.rowsAlongX();
      var10000 = (this.m ? 1 : 0);
      if (!var6) {
         var10000 = this.m ? var4 : var5;
      }

      int var7 = var10000;
      var10000 = (this.m ? 1 : 0);
      if (!var6) {
         var10000 = this.m ? var5 : var4;
      }

      int var8 = var10000;
      int var10001 = var7 - this.h();
      if (!var6) {
         var10001 = Math.abs(var10001) <= Math.abs(var7 - this.j()) ? 1 : 0;
      }

      this.X = (var10001 != 0);
      var10001 = var8 - this.m();
      if (!var6) {
         var10001 = Math.abs(var10001) <= Math.abs(var8 - this.q()) ? 1 : 0;
      }

      this.n = (var10001 != 0);
   }

   public q.m u() {
      return this.I;
   }

   public boolean k() {
      return this.m;
   }

   public int P() {
      return this.D;
   }

   public int f() {
      return this.B;
   }

   public int M() {
      return (this.I.sizeY() + this.D - 1) / this.D;
   }

   public com.larpclient.loader.features.q0.q.a Z(int var1) {
      int var2 = this.I.maxY - var1 * this.D;
      return new com.larpclient.loader.features.q0.q.a(var1, Math.max(this.I.minY, var2 - this.D + 1), var2);
   }

   public int N(int var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = var1;
      if (!var2) {
         label20:
         if (var1 <= this.I.maxY) {
            var10000 = var1;
            if (!var2) {
               if (var1 < this.I.minY) {
                  break label20;
               }

               var10000 = (this.I.maxY - var1) / this.D;
            }

            return var10000;
         }

         var10000 = -1;
      }

      return var10000;
   }

   private int h() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      q var10000 = this;
      if (!var1) {
         if (this.m) {
            return this.I.minX;
         }

         var10000 = this;
      }

      return var10000.I.minZ;
   }

   private int j() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      q var10000 = this;
      if (!var1) {
         if (this.m) {
            return this.I.maxX;
         }

         var10000 = this;
      }

      return var10000.I.maxZ;
   }

   private int m() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      q var10000 = this;
      if (!var1) {
         if (this.m) {
            return this.I.minZ;
         }

         var10000 = this;
      }

      return var10000.I.minX;
   }

   private int q() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      q var10000 = this;
      if (!var1) {
         if (this.m) {
            return this.I.maxZ;
         }

         var10000 = this;
      }

      return var10000.I.maxX;
   }

   public int g() {
      return (this.q() - this.m() + this.B) / this.B;
   }

   public int g(int var1, int var2, int var3) {
      boolean var4 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = (this.m ? 1 : 0);
      if (!var4) {
         var10000 = this.m ? var2 : var1;
      }

      label32: {
         int var5 = var10000;
         q var8 = this;
         if (!var4) {
            if (this.n) {
               var10000 = var5 - this.m();
               break label32;
            }

            var8 = this;
         }

         var10000 = var8.q() - var5;
      }

      int var6 = var10000;
      int var7 = var6 / this.B;
      var10000 = var3;
      if (!var4) {
         if (var3 % 2 == 0) {
            return var7;
         }

         var10000 = this.g() - 1;
      }

      return var10000 - var7;
   }

   public int[] m(int var1, int var2) {
      boolean var3;
      int var7;
      label36: {
         var3 = com.larpclient.loader.features.q0.a.bP;
         var7 = var2;
         int var10001 = 2;
         if (!var3) {
            if (var2 % 2 == 0) {
               var7 = var1;
               break label36;
            }

            var7 = this.g() - 1;
            var10001 = var1;
         }

         var7 -= var10001;
      }

      label30: {
         int var4 = var7;
         q var8 = this;
         if (!var3) {
            if (this.n) {
               var7 = this.m() + var4 * this.B;
               break label30;
            }

            var8 = this;
         }

         var7 = var8.q() - var4 * this.B;
      }

      int var5;
      label24: {
         var5 = var7;
         q var10 = this;
         if (!var3) {
            if (this.n) {
               var7 = Math.min(this.q(), var5 + this.B - 1);
               break label24;
            }

            var10 = this;
         }

         var7 = Math.max(var10.m(), var5 - this.B + 1);
      }

      int var6 = var7;
      return new int[]{Math.min(var5, var6), Math.max(var5, var6)};
   }

   public int b(int var1, int var2) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var4 = var1 + this.h(var2);
      boolean var3 = (var10000 != 0);
      int var10001 = var4;
      if (!var3) {
         var10001 = var4 % 2 == 0 ? 1 : 0;
      }

      int var5 = (this.X ? 1 : 0) == var10001 ? 1 : 0;
      var10000 = var5;
      if (!var3) {
         var10000 = var5 != 0 ? 1 : -1;
      }

      return var10000;
   }

   private int h(int var1) {
      return (int)((long)this.g() * var1 % 2L);
   }

   public long f(int var1, int var2, int var3, int var4) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var6 = this.g(var1, var3, var4);
      boolean var5 = (var10000 != 0);
      var10000 = (this.m ? 1 : 0);
      if (!var5) {
         var10000 = this.m ? var1 : var3;
      }

      label21: {
         int var7 = var10000;
         int var8 = this.b(var6, var4);
         var10000 = var8;
         if (!var5) {
            if (var8 > 0) {
               var10000 = var7 - this.h();
               break label21;
            }

            var10000 = this.j();
         }

         var10000 -= var7;
      }

      int var9 = var10000;
      int var10 = this.I.maxY - var2;
      return (long)var6 << 40 | (long)var9 << 12 | Math.min(var10, 4095);
   }

   public boolean w(int var1, int var2) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int[] var4 = this.m(var1, var2);
      boolean var3 = (var10000 != 0);
      com.larpclient.loader.features.q0.q.a var5 = this.Z(var2);
      var10000 = var4[1] - var4[0];
      if (!var3) {
         if (var10000 != 2) {
            return false;
         }

         var10000 = var5.height();
      }

      return (boolean)(var3 ? (var10000 != 0) : var10000 == 3);
   }

   public int L(int var1, int var2) {
      int[] var3 = this.m(var1, var2);
      return (var3[0] + var3[1]) / 2;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static int[] K(String var0) {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      String var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return null;
         }

         var10000 = var0.trim().replace(',', ' ');
      }

      String[] var2 = var10000.split(a);
      int var6 = var2.length;
      label22:
      if (var1) {
         try {
            int[] var7 = new int[var6];
            var7[0] = Integer.parseInt(var2[0]);
            var7[1] = Integer.parseInt(var2[1]);
            var7[2] = Integer.parseInt(var2[2]);
            return var7;
         } catch (NumberFormatException var4) {
            return null;
         }
      } else {
         if (var6 != 3) {
            return null;
         }

         try {
            var6 = 3;
            break label22;
         } catch (NumberFormatException var5) {
            return null;
         }
      }
   }

   public static String D(int var0, int var1, int var2) {
      return var0 + " " + var1 + " " + var2;
   }

   public static boolean z(int var0, int var1, int var2) {
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = var0;
      if (!var3) {
         var10000 = var0 - (var1 + 1) <= var2 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public record m(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
      private static  String a;

      public static q.m of(int[] var0, int[] var1) {
         return new q.m(
            Math.min(var0[0], var1[0]),
            Math.min(var0[1], var1[1]),
            Math.min(var0[2], var1[2]),
            Math.max(var0[0], var1[0]),
            Math.max(var0[1], var1[1]),
            Math.max(var0[2], var1[2])
         );
      }

      public int sizeX() {
         return this.maxX - this.minX + 1;
      }

      public int sizeY() {
         return this.maxY - this.minY + 1;
      }

      public int sizeZ() {
         return this.maxZ - this.minZ + 1;
      }

      public long volume() {
         return (long)this.sizeX() * this.sizeY() * this.sizeZ();
      }

      public boolean contains(int var1, int var2, int var3) {
         boolean var4 = com.larpclient.loader.features.q0.a.bP;
         int var10000 = var1;
         q.m var10001 = this;
         if (!var4) {
            if (var1 < this.minX) {
               return false;
            }

            var10000 = var1;
            var10001 = this;
         }

         if (!var4) {
            if (var10000 > var10001.maxX) {
               return false;
            }

            var10000 = var2;
            var10001 = this;
         }

         if (!var4) {
            if (var10000 < var10001.minY) {
               return false;
            }

            var10000 = var2;
            var10001 = this;
         }

         if (!var4) {
            if (var10000 > var10001.maxY) {
               return false;
            }

            var10000 = var3;
            var10001 = this;
         }

         if (!var4) {
            if (var10000 < var10001.minZ) {
               return false;
            }

            var10000 = var3;
            if (var4) {
               return (var3 != 0);
            }

            var10001 = this;
         }

         return var10000 <= var10001.maxZ;
      }

      public boolean containsColumn(int var1, int var2) {
         boolean var3 = com.larpclient.loader.features.q0.a.bP;
         int var10000 = var1;
         if (!var3) {
            if (var1 < this.minX) {
               return false;
            }

            var10000 = var1;
         }

         q.m var10001 = this;
         if (!var3) {
            if (var10000 > this.maxX) {
               return false;
            }

            var10000 = var2;
            if (var3) {
               return (boolean)(var3 ? (var2 != 0) : var2 <= this.maxZ);
            }

            var10001 = this;
         }

         if (var10000 < var10001.minZ) {
            return false;
         } else {
            return (boolean)(var3 ? (var2 != 0) : var2 <= this.maxZ);
         }
      }

      public boolean rowsAlongX() {
         boolean var1 = com.larpclient.loader.features.q0.a.bP;
         int var10000 = this.sizeX();
         if (!var1) {
            var10000 = var10000 >= this.sizeZ() ? 1 : 0;
         }

         return (var10000 != 0);
      }

      public String describe() {
         return String.format(Locale.ROOT, a, this.sizeX(), this.sizeY(), this.sizeZ(), this.volume());
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   public static class a { public a(Object... args) {} 
    public static int top(Object... args) { return 0; }

    public static int bottom(Object... args) { return 0; }

    public static boolean contains(Object... args) { return false; }

    public static int height(Object... args) { return 0; }
}
}
