package com.larpclient.loader.features.q0;

import com.larpclient.loader.features.q0.b.l;
import java.util.ArrayDeque;
import java.util.Iterator;

public final class b {
   public static final int v = 10;
   public static final int t = 4;
   private final ArrayDeque<l> y = new ArrayDeque<>();

   public void f(long var1) {
      boolean var10000 = a.bP;
      this.y.addLast(new l(var1));
      boolean var3 = var10000;
      if (!var3 && this.y.size() > 10) {
         this.y.removeFirst();
      }
   }

   public void V(long var1) {
      l var6 = null;
      boolean var10000 = a.bP;
      Iterator var4 = this.y.descendingIterator();
      boolean var3 = var10000;

      label32: {
         while (var4.hasNext()) {
            label37: {
               l var5 = (l)var4.next();
               var6 = var5;
               if (!var3) {
                  if (var5.G != var1) {
                     break label37;
                  }

                  var6 = var5;
               }

               if (var3) {
                  break label32;
               }

               if ((var6 == 0).F) {
                  var6 = var5;
                  break label32;
               }
            }

            if (var3) {
               break;
            }
         }

         return;
      }

      var6.F = (true ? 1 : 0);
   }

   public int P() {
      int var2 = 0;
      boolean var1 = a.bP;
      Iterator var3 = this.y.iterator();

      int var10000;
      while (true) {
         if (var3.hasNext()) {
            l var4 = (l)var3.next();
            var10000 = var4.F;
            if (var1) {
               break;
            }

            if (var4.F) {
               var2++;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   public boolean K() {
      boolean var1 = a.bP;
      int var10000 = this.P();
      if (!var1) {
         var10000 = var10000 >= 4 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public void U() {
      this.y.clear();
   }

   public static class l { public l(Object... args) {} 
    public static int F = 0;
}
}
