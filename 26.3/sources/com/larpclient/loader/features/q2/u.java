package com.larpclient.loader.features.q2;

import com.larpclient.loader.f9;
import java.util.concurrent.ThreadLocalRandom;

public final class u implements f9 {
   private final b8 o = new b8();
   private final b8 j = new b8();
   private boolean X;

   public boolean ready(boolean var1, long var2) {
      return (var1 ? this.j : this.o).h(var2);
   }

   public void completed(boolean var1, long var2, double var4, double var6) {
      int var8 = f.p;
      (var1 ? this.j : this.o).u(var2, var4, var6, ThreadLocalRandom.current().nextDouble());
      boolean var10001 = var1;
      if (var8 == 0) {
         var10001 = !var1;
      }

      this.X = var10001;
   }

   public boolean preferRight() {
      return this.X;
   }

   public void clear(boolean var1) {
      (var1 ? this.j : this.o).P();
   }

   public void clear() {
      this.o.P();
      this.j.P();
   }

   public void reset() {
      this.clear();
      this.X = false;
   }
}
