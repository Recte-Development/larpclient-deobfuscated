package com.larpclient.mixin;

import com.larpclient.ek;
import com.larpclient.module.o9;
import com.larpclient.module.ob;
import com.larpclient.module.wr;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.component.SwingAnimation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LivingEntity.class, remap = false)
public class SwingSpeedMixin {
   @Inject(method = "getModifiedSwingDuration", at = @At("RETURN"), cancellable = true)
   private void onGetHandSwingDuration(SwingAnimation var1, CallbackInfoReturnable<Integer> var2) {
      if (this instanceof LocalPlayer var3) {
         if (this == Minecraft.getInstance().player) {
            ob var10 = ob.G();
            InteractionHand var5 = ek.I(var3);
            InteractionHand var6 = var5 == null ? InteractionHand.MAIN_HAND : var5;
            if (var10 == null || !var10.u(var3.getItemInHand(var6))) {
               int var7 = (Integer)var2.getReturnValue();
               wr var8 = wr.G();
               if (var8 != null && var8.isRuntimeActive() && var8.A()) {
                  var7 = var8.C(var7);
               }

               o9 var9 = o9.d();
               if (var9 != null && var9.isRuntimeActive()) {
                  var7 = var9.S(var7);
               }

               if (var7 != (Integer)var2.getReturnValue()) {
                  var2.setReturnValue(var7);
               }
            }
         }
      }
   }
}
