package com.larpclient.mixin;

import com.larpclient.module.o0;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = BlockStateBase.class, remap = false)
public class XRayStateMixin {
   @Inject(method = "isSolidRender", at = @At("HEAD"), cancellable = true)
   private void onIsOpaqueFullCube(CallbackInfoReturnable<Boolean> var1) {
      if (o0.s()) {
         BlockStateBase var2 = (BlockStateBase)this;
         if (!o0.p(var2.getBlock())) {
            var1.setReturnValue(false);
         }
      }
   }

   @Inject(method = "canOcclude", at = @At("HEAD"), cancellable = true)
   private void onIsOpaque(CallbackInfoReturnable<Boolean> var1) {
      if (o0.s()) {
         BlockStateBase var2 = (BlockStateBase)this;
         if (!o0.p(var2.getBlock())) {
            var1.setReturnValue(false);
         }
      }
   }

   @Inject(method = "getRenderShape", at = @At("HEAD"), cancellable = true)
   private void onGetRenderType(CallbackInfoReturnable<RenderShape> var1) {
      if (o0.s()) {
         BlockStateBase var2 = (BlockStateBase)this;
         if (!o0.p(var2.getBlock())) {
            var1.setReturnValue(RenderShape.INVISIBLE);
         }
      }
   }
}
