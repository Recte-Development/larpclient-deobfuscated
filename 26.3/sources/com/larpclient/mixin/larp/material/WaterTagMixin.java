package com.larpclient.mixin.larp.material;

import com.larpclient.km;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.FluidRenderer;
import net.minecraft.client.renderer.block.FluidRenderer.Output;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = FluidRenderer.class, remap = false)
public abstract class WaterTagMixin {
   @WrapMethod(method = "tesselate")
   private void larp$fluid(BlockAndTintGetter var1, BlockPos var2, Output var3, BlockState var4, FluidState var5, Operation<Void> var6) {
      if (!km.j(var1, var2, var5)) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      } else {
         try {
            var6.call(new Object[]{var1, var2, var3, var4, var5});
         } finally {
            km.Q();
         }
      }
   }

   @ModifyVariable(method = "vertex", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private int larp$waterKind(int var1) {
      return km.z(var1);
   }
}
