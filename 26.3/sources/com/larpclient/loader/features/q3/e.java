package com.larpclient.loader.features.q3;

import com.larpclient.loader.n8;
import com.larpclient.loader.n9;

public final class e implements n9 {
   private final ry d = new ry();

   public n8 engine() {
      return this.d;
   }

   public void setParity(boolean var1) {
      boolean var10000 = iq.Mk;
      i0 var3 = i0.v();
      boolean var2 = var10000;
      byte var10001 = (byte)(var1 ? 1 : 0);
      if (!var2) {
         var10001 = (byte)(var1 != false ? 1 : 0);
      }

      var3.k(var10001);
      var3.clearQueue();
   }

   public String pendingLabel() {
      return i0.v().pendingLabel();
   }

   public int countTemplates() {
      return i0.v().countTemplates();
   }

   public void close() {
      this.d.close();
   }
}
