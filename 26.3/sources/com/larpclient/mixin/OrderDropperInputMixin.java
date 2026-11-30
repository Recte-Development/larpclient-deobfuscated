package com.larpclient.mixin;

import com.larpclient.h6;
import com.larpclient.module.dz;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = KeyboardInput.class, remap = false)
public abstract class OrderDropperInputMixin extends ClientInput {
   @Inject(method = "tick", at = @At("TAIL"))
   private void larp$orderDropperInput(CallbackInfo var1) {
      Input var2 = dz.f();
      if (var2 != null) {
         this.keyPresses = var2;
         this.moveVector = h6.S(var2);
      }
   }
}
