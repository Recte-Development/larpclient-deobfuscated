package com.larpclient;

import java.util.Locale;
import java.util.SplittableRandom;
import net.minecraft.util.Mth;

public final class gf implements k7 {
   public static final double t = 180.0;
   public static final float n = 0.55F;
   public static final float R = 0.8F;
   public static final float e = 1.0F;
   public static final float C = 30.0F;
   public static final float p = 0.5F;
   private static final double h = 0.3;
   private static final float K = 6.0F;
   private static final int s = 16;
   private final SplittableRandom Q;
   private final com.larpclient.module.c O;
   private final com.larpclient.module.k a = new com.larpclient.module.k();
   private float A;
   private float X;
   private float o;
   private boolean J;
   private final StringBuilder v = new StringBuilder();
   private int l;
   private float P;
   private float T;
   private static  String[] b;
   private static  String[] c;

   public gf() {
      this(new SplittableRandom());
   }

   public gf(SplittableRandom var1) {
      this.Q = var1;
      this.O = new com.larpclient.module.c(com.larpclient.module.c.C, var1.split());
   }

   public float[] Y(float var1, float var2, float var3, float var4, double var5, boolean var7) {
      return this.step(var1, var2, var3, var4, var5, var7, com.larpclient.module.j.A());
   }

   @Override
   public float[] step(float var1, float var2, float var3, float var4, double var5, boolean var7, float var8) {
      float var9 = Mth.clamp(var4, -90.0F, 90.0F);
      float[] var10 = var7 ? this.q(var1, var2, var3, var9, (float)Math.clamp(var5, 1.0, 180.0), var8) : U(var1, var2, var3, var9, var5);
      this.L(var1, var2, var10);
      return var10;
   }

   public static float[] U(float var0, float var1, float var2, float var3, double var4) {
      int var10000 = (com.larpclient.DecompiledValues.integer(qe.L));
      float var7 = Mth.clamp(var3, -90.0F, 90.0F);
      boolean var6 = com.larpclient.DecompiledValues.bool(var10000);
      double var10;
      var10000 = (var10 = var4 - 180.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
      if (!var6) {
         if (var10000 < 0) {
            return hj.i(var0, var1, var2, var7, var4);
         }

         var10000 = 2;
      }

      float[] var9 = new float[var10000];
      var9[0] = var0 + Mth.wrapDegrees(var2 - var0);
      var9[1] = var7;
      return var9;
   }

   private float[] q(float var1, float var2, float var3, float var4, float var5, float var6) {
      gf var25 = null;
      boolean var7;
      float var8;
      float var9;
      float var10;
      int var26;
      label95: {
         label98: {
            var8 = Mth.wrapDegrees(var3 - var1);
            var9 = var4 - var2;
            var7 = qe.L;
            var10 = (float)Math.hypot(var8, var9);
            float var10000 = var10;
            if (!var7) {
               if (var10 < 1.0E-4F) {
                  this.A = 0.0F;
                  this.J = false;
                  return new float[]{var1, var2};
               }

               var25 = this;
               if (var7) {
                  break label98;
               }

               var10000 = this.A;
            }

            if (var10000 == 0.0F) {
               var25 = this;
               if (var7) {
                  break label98;
               }

               if (!this.J) {
                  float var29;
                  var26 = (var29 = var10 - 30.0F) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1);
                  if (var7) {
                     break label95;
                  }

                  if (var26 > 0) {
                     var25 = this;
                     if (var7) {
                        break label98;
                     }

                     if (this.Q.nextDouble() < 0.3) {
                        float var11 = (float)(0.02 + this.Q.nextDouble() * 0.04);
                        this.X = var8 * var11;
                        this.o = var9 * var11;
                        this.J = true;
                     }
                  }
               }
            }

            var25 = this;
         }

         var26 = (var25.J ? 1 : 0);
      }

      if (!var7) {
         label72:
         if (var26 != 0) {
            float var19 = var8 + this.X;
            float var12 = Mth.clamp(var4 + this.o, -90.0F, 90.0F) - var2;
            float var13 = (float)Math.hypot(var19, var12);
            if (!var7) {
               if (var13 <= 1.5F) {
                  this.J = false;
                  if (!var7) {
                     break label72;
                  }
               }

               var8 = var19;
               var9 = var12;
            }

            var10 = var13;
         }

         float var30;
         var26 = (var30 = var10 - 6.0F) == 0.0F ? 0 : (var30 < 0.0F ? -1 : 1);
      }

      if (!var7) {
         var26 = var26 < 0 ? 1 : 0;
      }

      float var15;
      float var16;
      label101: {
         int var20 = var26;
         this.O.I();
         float var21 = com.larpclient.DecompiledValues.bool(this.O.G(var10, (var20 != 0)));
         float var22 = com.larpclient.DecompiledValues.bool(this.O.b(com.larpclient.module.c.d.x, (var20 != 0)) + this.O.i(com.larpclient.module.c.d.x) * 0.05F);
         float var14 = com.larpclient.DecompiledValues.bool(this.O.b(com.larpclient.module.c.d.v, (var20 != 0)) + this.O.i(com.larpclient.module.c.d.v) * 0.05F);
         float var27 = var10;
         if (!var7) {
            if (var10 <= 1.0F) {
               var15 = var8;
               var16 = var9;
               if (!var7) {
                  break label101;
               }
            }

            var27 = Math.min(var5, this.A + var5 * 0.55F);
         }

         float var17 = var27;
         var17 = Math.min(var17, Math.max(1.0F, var10 * 0.8F)) * var21;
         var15 = var8 / var10 * var17 * var22;
         var16 = var9 / var10 * var17 * var14;
         if (!var7) {
            if (var20 == 0) {
               var16 += this.O.A(var15);
            }

            var15 = T(var15, var8);
            var16 = T(var16, var9);
         }

         float var18 = (float)Math.hypot(var15, var16);
         float var28 = var18;
         if (!var7) {
            if (!(var18 > var5)) {
               break label101;
            }

            var15 *= var5 / var18;
            var28 = var16 * (var5 / var18);
         }

         var16 = var28;
      }

      com.larpclient.module.e var24 = this.a
         .b(new com.larpclient.module.e(var1, var2), new com.larpclient.module.e(var1 + var15, Mth.clamp(var2 + var16, -90.0F, 90.0F)), var6);
      this.A = (float)Math.hypot(var24.N - var1, var24.X - var2);
      return new float[]{var24.N, var24.X};
   }

   private static float T(float var0, float var1) {
      boolean var2 = qe.L;
      float var10000 = var1;
      if (!var2) {
         if (var1 >= 0.0F) {
            return Mth.clamp(var0, -0.5F, var1);
         }

         var10000 = var0;
      }

      return Mth.clamp(var10000, var1, 0.5F);
   }

   public static boolean K(float var0, float var1, float var2, float var3, float var4) {
      return k7.R(var0, var1, var2, var3, var4);
   }

   public static float D(boolean var0, float var1, float var2) {
      return var0 ? Math.max(var1, var2 * 0.6F) : var1;
   }

   public void q() {
      this.O.S();
      this.a.R();
      this.A = this.X = this.o = 0.0F;
      this.J = false;
   }

   @Override
   public void mark() {
      this.v.setLength(0);
      this.l = 0;
      this.P = this.T = 0.0F;
   }

   public int Z() {
      return this.l;
   }

   @Override
   public String summary() {
      CharSequence var2;
      Locale var10000;
      String var10001;
      Object[] var10002;
      Object[] var10003;
      byte var10004;
      label14: {
         boolean var1 = qe.L;
         var10000 = Locale.ROOT;
         var10001 = "%d ticks, %.1f degrees, fastest %.1f/tick: %s";
         var10002 = new Object[]{this.l, this.P, null, null};
         var10003 = var10002;
         var10004 = 2;
         gf var10005 = this;
         if (!var1) {
            var10002[2] = this.T;
            var10003 = var10002;
            var10004 = 3;
            if (this.v.length() == 0) {
               var2 = "no turn";
               break label14;
            }

            var10005 = this;
         }

         var2 = var10005.v;
      }

      var10003[var10004] = var2;
      return String.format(var10000, var10001, var10002);
   }

   private void L(float var1, float var2, float[] var3) {
      boolean var4 = qe.L;
      float var5 = (float)Math.hypot(Mth.wrapDegrees(var3[0] - var1), var3[1] - var2);
      if (!var4) {
         if (var5 <= 0.0F) {
            return;
         }

         this.l++;
         this.P += var5;
         this.T = Math.max(this.T, var5);
      }

      gf var10000 = this;
      if (!var4) {
         if (this.l <= 16) {
            var10000 = this;
            if (!var4) {
               if (this.v.length() > 0) {
                  this.v.append(" > ");
               }

               var10000 = this;
            }

            var10000.v.append(String.format(Locale.ROOT, "%.1f/%.1f", Mth.wrapDegrees(var3[0]), var3[1]));
            if (!var4) {
               return;
            }
         }

         var10000 = this;
      }

      if (!var4) {
         if (var10000.l != 17) {
            return;
         }

         var10000 = this;
      }

      var10000.v.append(" > ...");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
