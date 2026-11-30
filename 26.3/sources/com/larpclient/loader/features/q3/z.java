package com.larpclient.loader.features.q3;

import com.larpclient.loader.n8;
import com.larpclient.loader.no;

public final class z implements no {
   private final ry k = new ry();

   public n8 engine() {
      return this.k;
   }

   public boolean hasLearnedItems(boolean var1) {
      return r.w().G(var1);
   }

   public boolean setUniversalItems(boolean var1) {
      return r.w().f(var1);
   }

   public void setTarget(String var1) {
      r.w().a(var1);
   }

   public void close() {
      this.k.close();
   }
}
