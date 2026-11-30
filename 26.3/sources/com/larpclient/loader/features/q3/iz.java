package com.larpclient.loader.features.q3;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;

@Environment(EnvType.CLIENT)
public class iz {
   private static final iz B = new iz();
   public boolean P;

   private iz() {
   }

   public static iz P() {
      return B;
   }

   public void e(int var1) {
      iw.b().queueForce(var1);
   }

   public void x(int... var1) {
      iw.b().queueForceSequence(var1);
   }

   public void V() {
      iw.b().clearQueue();
   }

   public boolean Y() {
      boolean var1 = iq.Mk;
      int var10000 = iw.b().getPendingValue();
      if (!var1) {
         var10000 = var10000 != -1 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public int t() {
      return iw.b().getPendingValue();
   }

   public String I() {
      return iw.b().pendingLabel();
   }

   public void B(Minecraft var1) {
      iw var3;
      label25: {
         boolean var2 = iq.Mk;
         boolean var10000 = this.P;
         if (!var2) {
            if (this.P) {
               iw.b().tick(var1);
               return;
            }

            var3 = iw.b();
            if (var2) {
               break label25;
            }

            var3.clearQueue();
            var10000 = iw.b().isSwapActive();
         }

         if (!var10000) {
            return;
         }

         var3 = iw.b();
      }

      var3.tick(var1);
   }
}
