package com.larpclient.mixin;

import com.larpclient.gk;
import com.larpclient.sm;
import com.larpclient.module.n;
import com.larpclient.module.oj;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = KeyboardHandler.class, remap = false)
public abstract class ClientKeyPressMixin {
   @Inject(method = "keyPress", at = @At("HEAD"), cancellable = true)
   private void larpPress(long var1, int var3, KeyEvent var4, CallbackInfo var5) {
      if (var1 == Minecraft.getInstance().getWindow().handle()) {
         if (var3 == 1 && n.K(gk.t(var4))) {
            var5.cancel();
         } else {
            if (oj.u(var3, var4) || sm.w(var3, var4)) {
               var5.cancel();
            }
         }
      }
   }

   @Inject(method = "charTyped", at = @At("HEAD"), cancellable = true)
   private void larpCharacter(long var1, CharacterEvent var3, CallbackInfo var4) {
      if (var1 == Minecraft.getInstance().getWindow().handle() && (oj.x(var3) || sm.z(var3))) {
         var4.cancel();
      }
   }
}
