package com.larpclient.update;

import java.util.HashSet;
import java.util.Set;
import java.util.function.IntPredicate;

public final class UpdateConsentKeys {
   private static final int[] SELECTION = new int[]{32, 257, 335};
   private final Set<Integer> held = new HashSet<>();

   public void begin(IntPredicate var1) {
      int var10000 = UpdateService.M;
      this.held.clear();
      int[] var3 = SELECTION;
      int var4 = var3.length;
      int var2 = var10000;
      int var5 = 0;

      while (var5 < var4) {
         int var6 = var3[var5];
         if (var2 == 0) {
            if (var1.test(var6)) {
               this.held.add(var6);
            }

            var5++;
         }

         if (var2 != 0) {
            break;
         }
      }
   }

   public boolean press(int var1) {
      int[] var3 = SELECTION;
      int var4 = var3.length;
      int var2 = UpdateService.M;
      int var5 = 0;

      int var10000;
      while (true) {
         if (var5 < var4) {
            var10000 = var3[var5];
            if (var2 != 0) {
               break;
            }

            int var6 = var10000;
            if (var2 == 0) {
               if (var1 == var6) {
                  return this.held.add(var1);
               }

               var5++;
            }

            if (var2 == 0) {
               continue;
            }
         }

         var10000 = 1;
         break;
      }

      return (boolean)(var10000 != 0);
   }

   void release(int var1) {
      this.held.remove(var1);
   }

   public void reconcile(IntPredicate var1) {
      this.held.removeIf(var1x -> {
         int var2 = UpdateService.M;
         boolean var10000 = var1.test(var1x);
         if (var2 == 0) {
            var10000 = !var10000;
         }

         return var10000;
      });
   }
}
