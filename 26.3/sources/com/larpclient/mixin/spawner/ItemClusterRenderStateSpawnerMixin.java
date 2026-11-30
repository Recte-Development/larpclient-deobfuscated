package com.larpclient.mixin.spawner;

import com.larpclient.pq;
import net.minecraft.client.renderer.entity.state.ItemClusterRenderState;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = ItemClusterRenderState.class, remap = false)
public abstract class ItemClusterRenderStateSpawnerMixin {
   @ModifyVariable(method = "extractItemGroupRenderState", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private ItemStack fakeSpawner$entityStack(ItemStack var1) {
      return pq.A(var1);
   }
}
