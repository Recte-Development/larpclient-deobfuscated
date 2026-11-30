package com.larpclient.mixin.bot;

import com.larpclient.h6;
import com.larpclient.s4;
import com.larpclient.s7;
import com.larpclient.sg;
import com.larpclient.si;
import com.larpclient.module.vt;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = KeyboardInput.class, remap = false)
public abstract class BotInputMixin extends ClientInput {
   @Inject(method = "tick", at = @At("TAIL"))
   private void larp$botInput(CallbackInfo var1) {
      Input var2 = vt.c();
      if (var2 == null) {
         var2 = s7.j();
      }

      if (var2 == null) {
         var2 = si.N();
      }

      if (var2 == null) {
         var2 = sg.n();
      }

      if (var2 == null) {
         var2 = s4.W();
      }

      if (var2 != null) {
         this.keyPresses = var2;
         this.moveVector = h6.S(var2);
      }
   }
}
