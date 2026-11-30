package com.larpclient.loader.features.q3;

import com.larpclient.loader.n8;
import com.larpclient.loader.pd;

public final class ie implements pd {
   private final ry D = new ry();

   private static iv C() {
      return iv.p;
   }

   public n8 engine() {
      return this.D;
   }

   public String choiceName(int var1) {
      return C().k(var1);
   }

   public void choose(int var1) {
      iv var2 = C();
      var2.n(var1);
      var2.B(true);
   }

   public String status() {
      return C().e();
   }

   public void close() {
      this.D.close();
   }
}
