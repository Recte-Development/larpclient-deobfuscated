package com.larpclient.loader.features.q3;

import com.larpclient.loader.n8;
import com.larpclient.loader.u9;

public final class p implements u9 {
   private final ry V = new ry();

   public n8 engine() {
      return this.V;
   }

   public String handText(int var1) {
      return ru.W().D(var1);
   }

   public int countTemplates() {
      return in.q().countTemplates();
   }

   public void setHandCount(int var1) {
      ru.W().z(var1);
   }

   public void selectHand(int var1) {
      ru.W().L(var1);
   }

   public int selectedHand() {
      return ru.W().N();
   }

   public String planText() {
      return ru.W().J();
   }

   public void close() {
      this.V.close();
   }
}
