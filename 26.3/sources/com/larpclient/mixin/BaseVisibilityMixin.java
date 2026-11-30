package com.larpclient.mixin;

import com.larpclient.module.db;
import com.larpclient.module.v5;
import com.larpclient.module.w7;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ClientLevel.class, remap = false)
public abstract class BaseVisibilityMixin {
   @Inject(method = "setServerVerifiedBlockState", at = @At("HEAD"))
   private void observeVisibility(BlockPos var1, BlockState var2, int var3, CallbackInfo var4) {
      v5.Q((ClientLevel)this, var1, var2);
   }

   @Inject(method = "setServerVerifiedBlockState", at = @At("TAIL"))
   private void observePassages(BlockPos var1, BlockState var2, int var3, CallbackInfo var4) {
      db.Z((ClientLevel)this, var1);
   }

   @Inject(method = "setServerVerifiedBlockState", at = @At("TAIL"))
   private void observeBlockEsp(BlockPos var1, BlockState var2, int var3, CallbackInfo var4) {
      w7.I((ClientLevel)this, var1, var2);
   }
}
