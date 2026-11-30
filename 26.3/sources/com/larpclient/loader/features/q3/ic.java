package com.larpclient.loader.features.q3;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;

@Environment(EnvType.CLIENT)
public class ic {
   private static final ic f = new ic();
   public boolean q;

   private ic() {
   }

   public static ic S() {
      return f;
   }

   public void Y(int var1) {
      ir.Q().queueForce(var1);
   }

   public void P(int... var1) {
      ir.Q().queueForceSequence(var1);
   }

   public void s() {
      ir.Q().clearQueue();
   }

   public boolean z() {
      boolean var1 = iq.Mk;
      int var10000 = ir.Q().getPendingValue();
      if (!var1) {
         var10000 = var10000 != -1 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public int E() {
      return ir.Q().getPendingValue();
   }

   public String a() {
      return ir.Q().pendingLabel();
   }

   public void B(Minecraft var1) {
      if (!this.q) {
         ir.Q().clearQueue();
      } else {
         ir.Q().tick(var1);
      }
   }
}
