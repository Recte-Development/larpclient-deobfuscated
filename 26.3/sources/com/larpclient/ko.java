package com.larpclient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class ko {
   private final StringBuilder G = new StringBuilder();
   private int[] X = new int[16];
   private int[] C = new int[16];

   public static ko A(String var0, int var1) {
      return new ko().b(var0, var1);
   }

   public static ko S() {
      return new ko();
   }

   public ko b(String var1, int var2) {
      return this.e(var1, var2, 0);
   }

   public ko e(String var1, int var2, int var3) {
      boolean var4 = r0.R;
      if (var1 == null) {
         return this;
      }

      int var5 = 0;

      while (var5 < var1.length()) {
         label46: {
            char var6 = var1.charAt(var5);
            char var10000 = var6;
            if (!var4) {
               if (var6 == '\t') {
                  while (true) {
                     this.u(' ', var2, var3);
                     if (this.G.length() % 8 == 0) {
                        break label46;
                     }
                  }
               }

               var10000 = var6;
            }

            if (!var4) {
               if (var10000 < ' ') {
                  break label46;
               }

               var10000 = var6;
            }

            if (var10000 != 127) {
               this.u(var6, var2, var3);
            }
         }

         var5++;
         if (var4) {
            break;
         }
      }

      return this;
   }

   public ko R(ko var1) {
      int var3 = 0;
      boolean var2 = r0.R;

      ko var10000;
      while (true) {
         if (var3 < var1.Q()) {
            var10000 = this;
            if (var2) {
               break;
            }

            this.u(var1.W(var3), var1.q(var3), var1.J(var3));
            var3++;
            if (!var2) {
               continue;
            }
         }

         var10000 = this;
         break;
      }

      return var10000;
   }

   public ko f(int var1, int var2) {
      boolean var3 = r0.R;

      ko var10000;
      while (true) {
         if (this.G.length() < var1) {
            var10000 = this;
            if (var3) {
               break;
            }

            this.u(' ', var2, 0);
            if (!var3) {
               continue;
            }
         }

         var10000 = this;
         break;
      }

      return var10000;
   }

   public ko n() {
      return new ko().R(this);
   }

   private void u(char var1, int var2, int var3) {
      boolean var4 = r0.R;
      int var5 = this.G.length();
      if (!var4) {
         if (var5 == this.X.length) {
            this.X = Arrays.copyOf(this.X, var5 * 2);
            this.C = Arrays.copyOf(this.C, var5 * 2);
         }

         this.G.append(var1);
         this.X[var5] = var2;
         this.C[var5] = var3;
      }
   }

   public int Q() {
      return this.G.length();
   }

   public char W(int var1) {
      return this.G.charAt(var1);
   }

   public int q(int var1) {
      return this.X[var1];
   }

   public int J(int var1) {
      return this.C[var1];
   }

   public String Q$String() {
      return this.G.toString();
   }

   public int N(int var1) {
      return Math.max(1, (this.Q() + var1 - 1) / var1);
   }

   public List<ko> C(int var1) {
      int var10000 = (com.larpclient.DecompiledValues.integer(r0.R));
      ArrayList var3 = new ArrayList(this.N(var1));
      boolean var2 = com.larpclient.DecompiledValues.bool(var10000);
      var10000 = this.Q();
      if (!var2) {
         if (var10000 <= var1) {
            var3.add(this);
            return var3;
         }

         var10000 = 0;
      }

      int var4 = var10000;

      while (var4 < this.Q()) {
         ko var8 = new ko();

         label35:
         while (true) {
            ko var5 = var8;
            int var6 = var4;

            while (var6 < Math.min(this.Q(), var4 + var1)) {
               var8 = var5;
               if (var2) {
                  continue label35;
               }

               var5.u(this.G.charAt(var6), this.X[var6], this.C[var6]);
               var6++;
               if (var2) {
                  break;
               }
            }

            var3.add(var5);
            var4 += var1;
            if (var2) {
               return var3;
            }
            break;
         }
      }

      return var3;
   }

   @Override
   public String toString() {
      return this.G.toString();
   }
}
