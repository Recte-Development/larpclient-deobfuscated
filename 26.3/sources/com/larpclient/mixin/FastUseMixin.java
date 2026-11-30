package com.larpclient.mixin;

import com.larpclient.module.wq;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = Minecraft.class, remap = false)
public class FastUseMixin {
   @ModifyConstant(method = "startUseItem()V", constant = @Constant(intValue = 4), require = 1, allow = 1)
   private int larp$useCooldown(int var1) {
      return wq.y(var1);
   }
}
