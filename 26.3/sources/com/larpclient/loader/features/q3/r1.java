package com.larpclient.loader.features.q3;

import com.larpclient.loader.n8;
import com.larpclient.loader.uv;

public final class r1 implements uv {
   private final ry l = new ry();

   public n8 engine() {
      return this.l;
   }

   public void setTarget(String var1) {
      i4.Z().k(var1, ir.Q());
   }

   public String playerLabel() {
      return i4.Z().i();
   }

   public String dealerLabel() {
      return i4.Z().w();
   }

   public int next() {
      return i4.Z().x();
   }

   public int countTemplates() {
      return ir.Q().countTemplates();
   }

   public void close() {
      this.l.close();
   }
}
