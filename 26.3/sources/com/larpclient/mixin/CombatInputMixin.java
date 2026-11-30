package com.larpclient.mixin;

import com.larpclient.gw;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.rm;
import com.larpclient.module.Module;
import com.larpclient.module.n;
import com.larpclient.module.v4;
import com.larpclient.module.vy;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Minecraft.class, remap = false)
public abstract class CombatInputMixin {
   @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;tick()V"))
   private void larpCombatBeforeInput(CallbackInfo var1) {
      q7.S();
      if (n.z()) {
         qe.n();
         vy var2 = rm.O(vy.class);
         if (var2 != null && var2.isRuntimeActive()) {
            V(var2, var2::g);
         }

         v4 var3 = v4.N();
         if (var3 != null && var3.isRuntimeActive()) {
            V(var3, v4::X);
         }
      }
   }

   @Unique
   private static void V(Module var0, Runnable var1) {
      try {
         var1.run();
      } catch (RuntimeException var3) {
         gw.F("Combat", "Pre-input tick failed; releasing " + var0.getName(), var3);
         var0.disable();
      }
   }
}
