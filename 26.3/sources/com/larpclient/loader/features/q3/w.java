package com.larpclient.loader.features.q3;

import com.larpclient.loader.n8;
import com.larpclient.loader.nc;

public final class w implements nc {
   private final ry U = new ry();

   public n8 engine() {
      return this.U;
   }

   public void setTarget(String var1) {
      ix.J().L(var1);
   }

   public int referenceValue() {
      return ix.J().z();
   }

   public String pendingLabel() {
      return ix.J().pendingLabel();
   }

   public int countTemplates() {
      return ix.J().countTemplates();
   }

   public void close() {
      this.U.close();
   }
}
