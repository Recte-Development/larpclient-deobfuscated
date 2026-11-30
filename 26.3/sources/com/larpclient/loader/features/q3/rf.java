package com.larpclient.loader.features.q3;

import com.larpclient.loader.n8;
import com.larpclient.loader.pz;

public final class rf implements pz {
   private final ry Z = new ry();

   public n8 engine() {
      return this.Z;
   }

   public boolean swapBusy() {
      return iw.b().isSwapBusy();
   }

   public boolean queuePreset(int var1, int[] var2) {
      return i2.D().z(var1, var2);
   }

   public int dealtCards() {
      return r7.m().Q();
   }

   public int playerTotal() {
      return r7.m().H();
   }

   public int bankerTotal() {
      return r7.m().g();
   }

   public String presetText() {
      return r7.m().X();
   }

   public String pendingLabel() {
      return iw.b().pendingLabel();
   }

   public int countTemplates() {
      return iw.b().countTemplates();
   }

   public void setTarget(String var1) {
      r7.m().d(var1, iw.b());
   }

   public void setPresetValues(int[] var1) {
      i2.D().S(var1);
   }

   public void close() {
      this.Z.close();
   }
}
