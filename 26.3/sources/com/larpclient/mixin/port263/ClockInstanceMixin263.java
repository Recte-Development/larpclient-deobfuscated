package com.larpclient.mixin.port263;

import com.larpclient.ps;
import com.larpclient.module.o1;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.minecraft.client.ClientClockManager$ClientClockInstance", remap = false)
public class ClockInstanceMixin263 implements ps {
   @Unique
   private boolean e;

   @Override
   public void larp$markOverworld() {
      this.e = true;
   }

   @Inject(method = "totalTicks", at = @At("RETURN"), cancellable = true)
   private void larp$timeOfDay(CallbackInfoReturnable<Long> var1) {
      if (this.e) {
         o1 var2 = o1.q();
         if (var2 != null) {
            long var3 = (Long)var1.getReturnValue();
            long var5 = var2.z(var3);
            if (var5 != var3) {
               var1.setReturnValue(var5);
            }
         }
      }
   }
}
