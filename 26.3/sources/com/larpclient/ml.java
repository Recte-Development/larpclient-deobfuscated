package com.larpclient;

import com.mojang.blaze3d.vertex.PoseStack;

public enum ml {
   m,
   F;

   public final String u;
   public final String T;
   public final float R;
   public final ml.b b;
   private final p.a K;

   ml(String var3, String var4, String var5, float var6, ml.b var7) {
      this.u = var3;
      this.T = var4;
      this.R = var6;
      this.b = var7;
      this.K = new p.a(var3 + " Hit", var5, null, var4);
   }

   public p.a N() {
      return this.K;
   }

   public void i(PoseStack var1, double var2, double var4, double var6, double var8) {
      boolean var10 = k9.p;
      if (this == m) {
         o.p(var1, var2, var4, var6, var8);
         if (!var10) {
            return;
         }
      }

      ql.F(var1, var2, var4, var6, var8);
   }

   public float r(float var1) {
      return this == m ? o.H(var1) : ql.D(var1);
   }

   public static ml K(String var0) {
      ml[] var2 = values();
      int var3 = var2.length;
      int var4 = 0;
      boolean var1 = k9.p;

      while (var4 < var3) {
         ml var5 = var2[var4];
         if (!var1) {
            if (var5.T.equals(var0)) {
               return var5;
            }

            var4++;
         }

         if (var1) {
            break;
         }
      }

      return null;
   }

   public static ml U(String var0) {
      com.larpclient.ml var6 = null;
      boolean var10000 = k9.p;
      ml[] var2 = values();
      int var3 = var2.length;
      int var4 = 0;
      boolean var1 = var10000;

      while (true) {
         if (var4 < var3) {
            var6 = var2[var4];
            if (var1) {
               break;
            }

            ml var5 = var6;
            if (!var1) {
               if (var5.u.equals(var0)) {
                  return var5;
               }

               var4++;
            }

            if (!var1) {
               continue;
            }
         }

         var6 = m;
         break;
      }

      return var6;
   }

   public static String[] e() {
      String[] var1 = new String[values().length];
      int var2 = 0;
      boolean var0 = k9.p;

      String[] var10000;
      while (true) {
         if (var2 < var1.length) {
            var10000 = var1;
            if (var0) {
               break;
            }

            var1[var2] = values()[var2].u;
            var2++;
            if (!var0) {
               continue;
            }
         }

         var10000 = var1;
         break;
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static { /* Obfuscated string initialization removed. */ }

   public record b(
      float life, float leakLife, float size, float grow, float maxSize, float alpha, int perTick, float speed, float leak, boolean wisp, int color
   ) {
   }

      ml() { this("", "", "", 0, null); }
}
