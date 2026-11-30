package com.larpclient;

import java.util.ArrayList;
import java.util.List;

public final class rz {
   public static final int j = 24;
   public static final int E = 6;

   public static rz.r s(int var0, List<Integer> var1) {
      int var3 = Math.max(1, var0);
      int var4 = 0;
      boolean var2 = ab.j;
      byte var5 = 0;
      ArrayList var6 = new ArrayList();

      for (int var8 : var1) {
         int var9 = Math.clamp(var8, 1, var3);
         if (!var2) {
            int var10000;
            int var10001;
            label28: {
               if (var4 > 0) {
                  var10000 = var4;
                  var10001 = var9;
                  if (var2) {
                     break label28;
                  }

                  if (var4 + var9 > var3) {
                     var4 = 0;
                     var5 += 30;
                  }
               }

               var6.add(new rz.q(var4, var5, var9));
               var10000 = var4;
               var10001 = var9 + 6;
            }

            var4 = var10000 + var10001;
         }

         if (var2) {
            break;
         }
      }

      return new rz.r(List.copyOf(var6), var6.isEmpty() ? 0 : var5 + 24);
   }

   public static rz.r Z(int var0, List<Integer> var1) {
      com.larpclient.rz.q var18 = null;
      int var3 = Math.max(1, var0);
      rz.r var4 = s(var3, var1);
      int var10000 = (ab.j ? 1 : 0);
      ArrayList var5 = new ArrayList();
      boolean var2 = (boolean)(var10000 != 0);
      int var6 = 0;

      while (true) {
         var10000 = var6;

         label56:
         while (true) {
            int var10001 = var4.cells().size();

            int var8;
            label53:
            while (true) {
               if (var10000 >= var10001) {
                  return new rz.r(List.copyOf(var5), var4.height());
               }

               if (var2) {
                  return var4;
               }

               int var7 = var4.cells().get(var6).y();
               var8 = var6;

               label42: {
                  while (var8 < var4.cells().size()) {
                     var18 = var4.cells().get(var8);
                     if (var2) {
                        break label42;
                     }

                     var10000 = ((rz.q)var18).y();
                     if (var2) {
                        continue label56;
                     }

                     if (var10000 != var7) {
                        break;
                     }

                     var8++;
                     if (var2) {
                        break;
                     }
                  }

                  var18 = var4.cells().get(var8 - 1);
               }

               rz.q var9 = (rz.q)var18;
               int var10 = Math.max(0, var3 - (var9.x() + var9.width()));
               int var11 = var8 - var6;
               int var12 = 0;

               while (true) {
                  if (var12 >= var11) {
                     break label53;
                  }

                  rz.q var13 = var4.cells().get(var6 + var12);
                  int var14 = var10 * var12 / var11;
                  var10000 = var10;
                  var10001 = var12 + 1;
                  if (var2) {
                     break;
                  }

                  int var15 = var10 * var10001 / var11 - var14;
                  var5.add(new rz.q(var13.x() + var14, var7, var13.width() + var15));
                  var12++;
                  if (var2) {
                     break label53;
                  }
               }
            }

            var6 = var8;
            if (!var2) {
               break;
            }

            return new rz.r(List.copyOf(var5), var4.height());
         }
      }
   }

   private rz() {
   }

   public record q(int x, int y, int width) {
   }

   public record r(List<rz.q> cells, int height) {
   }
}
