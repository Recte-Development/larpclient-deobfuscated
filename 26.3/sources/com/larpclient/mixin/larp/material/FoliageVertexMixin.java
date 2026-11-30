package com.larpclient.mixin.larp.material;

import com.larpclient.km;
import com.mojang.blaze3d.vertex.BufferBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = BufferBuilder.class, remap = false)
public abstract class FoliageVertexMixin {
   @ModifyVariable(method = "addVertex(FFFIFFIIFFF)V", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private int larp$foliageWeight(int var1, float var2, float var3, float var4) {
      return km.Z(var1, var2, var3, var4);
   }
}
