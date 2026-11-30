package com.larpclient.mixin.larp.material;

import com.larpclient.km;
import com.larpclient.m8;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer", remap = false)
public abstract class SodiumSnowMeshMixin {
   @Unique
   private BlockGetter W;

   @Inject(method = "prepare", at = @At("HEAD"), require = 0, remap = false)
   private void larp$snowLevel(@Coerce Object var1, @Coerce Object var2, @Coerce Object var3, CallbackInfo var4) {
      this.W = var2 instanceof BlockGetter var5 ? var5 : null;
   }

   @Inject(method = "release", at = @At("HEAD"), require = 0, remap = false)
   private void larp$snowRelease(CallbackInfo var1) {
      this.W = null;
      km.n();
   }

   @Inject(method = "renderModel", at = @At("HEAD"), require = 0, remap = false)
   private void larp$snowBlock(@Coerce Object var1, BlockState var2, BlockPos var3, BlockPos var4, CallbackInfo var5) {
      km.c(var2, var4, this.W, var3);
   }

   @Inject(method = "renderModel", at = @At("RETURN"), require = 0, remap = false)
   private void larp$snowBlockEnd(@Coerce Object var1, BlockState var2, BlockPos var3, BlockPos var4, CallbackInfo var5) {
      km.n();
   }

   @Inject(
      method = "bufferQuad",
      at = @At(
         value = "INVOKE",
         target = "Lnet/caffeinemc/mods/sodium/client/render/chunk/vertex/builder/ChunkMeshBufferBuilder;push([Lnet/caffeinemc/mods/sodium/client/render/chunk/vertex/format/ChunkVertexEncoder$Vertex;I)V"
      ),
      require = 0,
      remap = false
   )
   private void larp$snowQuad(@Coerce Object var1, float[] var2, @Coerce Object var3, CallbackInfo var4) {
      m8.W(this, var3);
   }
}
