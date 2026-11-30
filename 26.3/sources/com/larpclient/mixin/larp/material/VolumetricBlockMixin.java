package com.larpclient.mixin.larp.material;

import com.larpclient.ss;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ClientLevel.class, remap = false)
public abstract class VolumetricBlockMixin {
   @Inject(method = "sendBlockUpdated", at = @At("HEAD"))
   private void larp$waterChange(BlockPos var1, BlockState var2, BlockState var3, int var4, CallbackInfo var5) {
      if (var2 != var3) {
         ss.x(var1, var2, var3);
      }
   }
}
