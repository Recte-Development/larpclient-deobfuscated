package com.larpclient;

import com.larpclient.module.Module;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class qb<C> {
   private C A;
   private int k;
   private int W;
   private int J;
   private int M;
   private int t;
   private List<int[]> N = List.of();
   private static  String a;

   public void i() {
      this.A = null;
      this.J = this.M = 0;
   }

   public void Y(int var1, int var2) {
      int var3 = q5.n;
      qb var10000 = this;
      if (var3 == 0) {
         if (this.A == null) {
            return;
         }

         var10000 = this;
      }

      label33: {
         int var4 = var10000.k;
         if (var3 == 0) {
            if (var10000.k != var1) {
               return;
            }

            var10000 = this;
            if (var3 != 0) {
               break label33;
            }

            var4 = this.W;
         }

         if (var4 != var2) {
            return;
         }

         var10000 = this;
      }

      var10000.A = null;
   }

   public void R(qb.g<C> var1, int var2, int var3, int var4, int var5) {
      qb var18 = null;
      int var6 = q5.n;
      int var10000 = var4;
      if (var6 == 0) {
         if (var4 < 1) {
            throw new IllegalArgumentException(a);
         }

         var10000 = var4;
      }

      if (var6 == 0) {
         if (var10000 > 12) {
            throw new IllegalArgumentException(a);
         }

         var10000 = var5;
      }

      if (var6 == 0) {
         if (var10000 < 1) {
            throw new IllegalArgumentException(a);
         }

         var10000 = var5;
      }

      if (var6 == 0) {
         if (var10000 > 8) {
            throw new IllegalArgumentException(a);
         }

         var10000 = this.t;
      }

      label152:
      if (var6 == 0) {
         if (var10000 != var4) {
            ArrayList var7 = new ArrayList();
            int var8 = -var4;

            label147:
            do {
               var10000 = var8;

               label144:
               while (true) {
                  if (var10000 > var4) {
                     break label147;
                  }

                  var10000 = var4;
                  if (var6 != 0) {
                     break label152;
                  }

                  int var9 = -var4;

                  do {
                     if (var9 > var4) {
                        break label144;
                     }

                     var10000 = (var7.add(new int[]{var8, var9}) ? 1 : 0);
                     if (var6 != 0) {
                        continue label144;
                     }

                     var9++;
                  } while (var6 == 0);

                  Module.Z = !Module.Z;
                  break;
               }

               var8++;
            } while (var6 == 0);

            var7.sort(Comparator.comparingInt(var0 -> var0[0] * var0[0] + var0[1] * var0[1]));
            this.N = List.copyOf(var7);
            this.t = var4;
            this.M = 0;
         }

         var10000 = 0;
      }

      int var11;
      int var13;
      int var14;
      int var15;
      label177: {
         var13 = var10000;
         var14 = 0;
         var15 = 0;
         int var10 = 2 * var4 + 1;
         var11 = var10 * var10;
         if (var6 == 0) {
            if (this.A == null) {
               break label177;
            }

            var13++;
         }

         var18 = this;
         label120:
         if (var6 == 0) {
            if (Math.abs((long)this.k - var2) <= var4) {
               var18 = this;
               if (var6 != 0) {
                  break label120;
               }

               if (Math.abs((long)this.W - var3) <= var4 && var1.loaded(this.k, this.W) == this.A) {
                  break label177;
               }
            }

            var18 = this;
         }

         var18.A = null;
      }

      while (var13 < 16) {
         var10000 = var14;
         if (var6 == 0) {
            if (var14 >= 64) {
               break;
            }

            var10000 = var15;
         }

         if (var10000 >= var5) {
            break;
         }

         qb var20 = this;
         if (var6 == 0) {
            if (this.A == null) {
               label180: {
                  int var12 = this.M++ % var11;
                  this.M %= var11;
                  var10000 = (int)this;
                  if (var6 == 0) {
                     this.k = var2 + this.N.get(var12)[0];
                     this.W = var3 + this.N.get(var12)[1];
                     var13++;
                     if (!var1.due(this.k, this.W)) {
                        continue;
                     }

                     this.A = (C)var1.loaded(this.k, this.W);
                     if (var6 != 0) {
                        break label180;
                     }

                     var10000 = (int)this.A;
                  }

                  if (var10000 == null) {
                     continue;
                  }

                  this.J = 0;
               }

               var1.begin(this.A);
            }

            var20 = this;
         }

         if (var6 == 0) {
            if (var20.J >= var1.sections(this.A)) {
               var1.finish(this.k, this.W);
               this.A = null;
               if (var6 == 0) {
                  continue;
               }
            }

            var20 = this;
         }

         label90: {
            int var16 = var20.J++;
            var14++;
            qb.g var23 = var1;
            Object var24 = this;
            if (var6 == 0) {
               if (!var1.candidate(this.A, var16)) {
                  break label90;
               }

               var15++;
               var23 = var1;
               var24 = this.A;
            }

            var23.scan(var24, var16);
         }

         if (var6 != 0) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public interface g<C> {
      C loaded(int var1, int var2);

      boolean due(int var1, int var2);

      int sections(C var1);

      boolean candidate(C var1, int var2);

      void begin();

      default void begin(C var1) {
         this.begin();
      }

      void scan(C var1, int var2);

      void finish(int var1, int var2);
   }
}
