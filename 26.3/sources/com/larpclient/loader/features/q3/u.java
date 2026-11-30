package com.larpclient.loader.features.q3;

import com.larpclient.loader.n8;
import com.larpclient.loader.p4;

public final class u implements p4 {
   private final ry H = new ry();

   public n8 engine() {
      return this.H;
   }

   public void setRigOn(boolean var1) {
      ih.s().q(var1);
   }

   public boolean rigOn() {
      return ih.s().L;
   }

   public boolean rodHidden() {
      return ih.s().F;
   }

   public void toggleRodHidden() {
      ih.s().U();
   }

   public int rodSlot() {
      return ih.s().C();
   }

   public void close() {
      this.H.close();
   }
}
