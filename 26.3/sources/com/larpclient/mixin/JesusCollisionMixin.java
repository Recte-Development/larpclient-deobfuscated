package com.larpclient.mixin;

import com.larpclient.module.d2;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = EntityCollisionContext.class, remap = false)
public class JesusCollisionMixin {
   @Inject(method = "getCollisionShape", at = @At("RETURN"), cancellable = true)
   private void waterSurface(BlockState var1, CollisionGetter var2, BlockPos var3, CallbackInfoReturnable<VoxelShape> var4) {
      var4.setReturnValue(d2.E(var1, var2, var3, (EntityCollisionContext)this, (VoxelShape)var4.getReturnValue()));
   }
}
