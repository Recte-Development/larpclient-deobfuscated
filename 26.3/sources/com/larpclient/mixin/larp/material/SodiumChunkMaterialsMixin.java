package com.larpclient.mixin.larp.material;

import com.larpclient.k_;
import com.larpclient.mo;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.render.chunk.DefaultChunkRenderer", remap = false)
public abstract class SodiumChunkMaterialsMixin {
   @WrapOperation(
      method = "render",
      require = 0,
      remap = false,
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;getCompiledPipeline(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)Lcom/mojang/renderpearl/api/pipeline/CompiledRenderPipeline;"
      )
   )
   private CompiledRenderPipeline larp(
      RenderPipeline var1, Operation<CompiledRenderPipeline> var2, @Share("larpTerrainMaterial") LocalRef<RenderPipeline> var3
   ) {
      RenderPipeline var4 = mo.J(var1);
      if (var4 == var1) {
         return (CompiledRenderPipeline)var2.call(new Object[]{var1});
      }

      var3.set(var4);
      return k_.a(var4);
   }

   @WrapOperation(
      method = "render",
      require = 0,
      remap = false,
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/commands/RenderPass;setPipeline(Lcom/mojang/renderpearl/api/pipeline/CompiledRenderPipeline;)V"
      )
   )
   private void larp$material(RenderPass var1, CompiledRenderPipeline var2, Operation<Void> var3, @Share("larpTerrainMaterial") LocalRef<RenderPipeline> var4) {
      var3.call(new Object[]{var1, var2});
      RenderPipeline var5 = (RenderPipeline)var4.get();
      if (var5 != null) {
         mo.f(var1, var5);
      }
   }
}
