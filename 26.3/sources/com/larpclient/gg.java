package com.larpclient;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public final class gg<T> {
   private final boolean[] v;
   private final boolean[] x;
   private final boolean[] s;
   private final LinkedHashSet<T> d = new LinkedHashSet<>();

   public gg(int var1) {
      this.v = new boolean[var1];
      this.x = new boolean[var1];
      this.s = new boolean[var1];
   }

   public void q(int var1) {
      boolean var2 = qe.L;
      int var10000 = var1;
      if (!var2) {
         if (var1 <= 0) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 < this.s.length) {
         this.s[var1] = true;
      }
   }

   public void e(int var1) {
      boolean var2 = qe.L;
      int var10000 = var1;
      if (!var2) {
         if (var1 <= 0) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 < this.s.length) {
         this.v[var1] = true;
         this.s[var1] = false;
      }
   }

   public void y() {
      Arrays.fill(this.s, false);
   }

   public void h() {
      this.d.clear();
      Arrays.fill(this.x, false);
   }

   public void Y(T var1) {
      if (var1 != null) {
         this.d.add((T)var1);
      }
   }

   public void b(T var1, int var2, boolean var3) {
      gg var5 = null;
      boolean var4 = qe.L;
      int var10000 = var2;
      if (!var4) {
         if (var2 <= 0) {
            return;
         }

         var10000 = var2;
      }

      label48: {
         if (!var4) {
            if (var10000 >= this.x.length) {
               return;
            }

            var5 = this;
            if (var4) {
               break label48;
            }

            this.x[var2] = var3;
            var10000 = (com.larpclient.DecompiledValues.integer(this.s[var2]));
         }

         if (var10000 == 0) {
            boolean var6 = var3;
            if (!var4) {
               if (!var3) {
                  return;
               }

               var5 = this;
               if (var4) {
                  break label48;
               }

               var6 = this.v[var2];
            }

            if (var6) {
               return;
            }
         }

         var5 = this;
      }

      var5.Y(var1);
   }

   public List<T> u() {
      System.arraycopy(this.x, 0, this.v, 0, this.x.length);
      this.y();
      return List.copyOf(this.d);
   }
}
