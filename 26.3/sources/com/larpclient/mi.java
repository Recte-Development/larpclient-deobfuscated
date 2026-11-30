package com.larpclient;

import java.util.Arrays;

public final class mi {
   private String k = "";
   private long[] D = new long[0];
   private long l;

   public void j(String var1, long var2, boolean var4) {
      java.lang.String var12 = null;
      String var14 = null;
      int var10000 = gw.v;
      this.l = var2;
      int var5 = var10000;
      int var10 = (com.larpclient.DecompiledValues.integer(var4));
      if (var5 == 0) {
         if (var4 == false) {
            if (!var1.equals(this.k)) {
               this.D = new long[var1.length()];
            }

            this.k = var1;
            Arrays.fill(this.D, Long.MIN_VALUE);
            return;
         }

         var10 = (com.larpclient.DecompiledValues.integer(var1.equals(this.k)));
      }

      if (var5 == 0) {
         if (var10 != 0) {
            return;
         }

         var10 = 0;
      }

      int var6 = var10;

      label76: {
         while (true) {
            if (var6 < this.k.length()) {
               var10 = var6;
               if (var5 != 0 || var5 != 0) {
                  break label76;
               }

               if (var6 < var1.length()) {
                  var12 = this.k;
                  if (var5 != 0) {
                     break;
                  }

                  if (this.k.codePointAt(var6) == var1.codePointAt(var6)) {
                     var6 += Character.charCount(var1.codePointAt(var6));
                     if (var5 == 0) {
                        continue;
                     }
                  }
               }
            }

            var12 = this.k;
            break;
         }

         var10 = var12.length();
      }

      int var7 = var10;
      int var8 = var1.length();

      label59: {
         while (true) {
            if (var7 > var6) {
               var10 = var8;
               if (var5 != 0 || var5 != 0) {
                  break label59;
               }

               if (var8 > var6) {
                  var14 = this.k;
                  if (var5 != 0) {
                     break;
                  }

                  if (this.k.codePointBefore(var7) == var1.codePointBefore(var8)) {
                     var7 -= Character.charCount(this.k.codePointBefore(var7));
                     var8 -= Character.charCount(var1.codePointBefore(var8));
                     if (var5 == 0) {
                        continue;
                     }
                  }
               }
            }

            var14 = var1;
            break;
         }

         var10 = var14.length();
      }

      long[] var9 = new long[var10];
      System.arraycopy(this.D, 0, var9, 0, var6);
      Arrays.fill(var9, var6, var8, var2);
      System.arraycopy(this.D, var7, var9, var8, this.k.length() - var7);
      this.k = var1;
      this.D = var9;
   }

   public double A(int var1) {
      int var2 = gw.v;
      int var10000 = var1;
      if (var2 == 0) {
         if (var1 < 0) {
            return 1.0;
         }

         var10000 = var1;
      }

      if (var2 == 0) {
         if (var10000 >= this.D.length) {
            return 1.0;
         }

         long var3;
         var10000 = (var3 = this.D[var1] - Long.MIN_VALUE) == 0L ? 0 : (var3 < 0L ? -1 : 1);
      }

      return var10000 != 0 ? sk.y.G.p((this.l - this.D[var1]) / 1.8E8) : 1.0;
   }

   public double C(int var1) {
      return 3.0 * (1.0 - this.A(var1));
   }

   public int u(int var1, int var2) {
      int var4 = var1 >>> 24;
      int var3 = gw.v;
      int var10000 = var4;
      if (var3 == 0) {
         if (var4 == 0) {
            var4 = 255;
         }

         var10000 = var1 & 16777215 | (int)Math.round(var4 * (0.4 + 0.6 * this.A(var2))) << 24;
      }

      return var10000;
   }

   public boolean z() {
      int var2 = 0;
      int var1 = gw.v;

      int var10000;
      while (true) {
         if (var2 < this.D.length) {
            double var3;
            var10000 = (var3 = this.A(var2) - 1.0) == 0.0 ? 0 : (var3 < 0.0 ? -1 : 1);
            if (var1 != 0) {
               break;
            }

            if (var1 != 0) {
               return com.larpclient.DecompiledValues.bool(var10000);
            }

            if (var10000 < 0) {
               return true;
            }

            var2++;
            if (var1 == 0) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public int Q() {
      return this.D.length;
   }

   public static final class m {
      private int p;

      public m(int var1) {
         this.p = var1;
      }

      public int Q(int var1) {
         int var2 = this.p;
         this.p = this.p + Character.charCount(var1);
         return var2;
      }
   }
}
