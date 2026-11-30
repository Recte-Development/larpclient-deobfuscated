package com.larpclient.loader;

public enum pt {
   N,
   l,
   q,
   G,
   j,
   r,
   M;

   public final String C;
   public final String A;
   public final double h;
   public final double K;
   public final double Q;
   public final float b;
   public final float p;
   public final float t;

   pt(String var3, String var4, double var5, double var7, double var9, float var11, float var12, float var13) {
      this.C = var3;
      this.A = var4;
      this.h = var5;
      this.K = var7;
      this.Q = var9;
      this.b = var11;
      this.p = var12;
      this.t = var13;
   }

   public static pt i(String var0) {
      com.larpclient.loader.pt var6 = null;
      int var10000 = fw.x;
      pt[] var2 = values();
      int var3 = var2.length;
      int var1 = var10000;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            var6 = var2[var4];
            if (var1 != 0) {
               break;
            }

            pt var5 = var6;
            if (var1 == 0) {
               if (var5.C.equals(var0)) {
                  return var5;
               }

               var4++;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var6 = N;
         break;
      }

      return var6;
   }

   public boolean M() {
      int var1 = fw.x;
      pt var10000 = this;
      if (var1 == 0) {
         if (this == j) {
            return true;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000 == r) {
            return true;
         }

         var10000 = this;
      }

      return var10000 == M;
   }

   public boolean E() {
      int var1 = fw.x;
      boolean var10000 = this.M();
      if (var1 == 0) {
         var10000 = !var10000 || this == j;
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static { /* Obfuscated string initialization removed. */ }

      pt() { this("", "", 0, 0, 0, 0, 0, 0); }
}
