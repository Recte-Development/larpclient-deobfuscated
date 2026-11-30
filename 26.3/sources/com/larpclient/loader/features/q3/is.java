package com.larpclient.loader.features.q3;

import com.larpclient.loader.fa;
import com.larpclient.loader.n8;

public final class is implements fa {
   private final ry b = new ry();

   private static iv O() {
      return iv.f;
   }

   public n8 engine() {
      return this.b;
   }

   public String choiceName(int var1) {
      return O().k(var1);
   }

   public void choose(int var1) {
      iv var2 = O();
      var2.n(var1);
      var2.B(true);
   }

   public String status() {
      return O().e();
   }

   public void close() {
      this.b.close();
   }
}
