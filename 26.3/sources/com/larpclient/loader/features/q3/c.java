package com.larpclient.loader.features.q3;

import com.larpclient.loader.fk;
import com.larpclient.loader.n8;

public final class c implements fk {
   private final ry l = new ry();

   public n8 engine() {
      return this.l;
   }

   public void choose(int var1) {
      ik.K().Q(var1);
   }

   public boolean connected() {
      return ik.K().d();
   }

   public void close() {
      this.l.close();
   }
}
