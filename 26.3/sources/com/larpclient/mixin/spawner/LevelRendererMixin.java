package com.larpclient.mixin.spawner;

import com.larpclient.pq;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Collection;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.blockentity.state.SpawnerRenderState;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value = LevelExtractor.class, remap = false)
public abstract class LevelRendererMixin {
   @Shadow
   private ClientLevel level;
   @Shadow
   @Final
   private LevelRenderer levelRenderer;

   @WrapMethod(method = "extractVisibleBlockEntities")
   private void fakeSpawner$extractMissingSpawners(Camera var1, float var2, LevelRenderState var3, Operation<Void> var4) {
      var4.call(new Object[]{var1, var2, var3});
      if (this.level != null && pq.p()) {
         Collection var5 = pq.J(this.level);
         if (!var5.isEmpty()) {
            BlockEntityRenderer var6 = this.levelRenderer.blockEntityRenderDispatcher().getRenderer((SpawnerBlockEntity)var5.iterator().next());
            if (var6 != null) {
               Collection var7 = pq.l(this.level, var1.position(), var6.getViewDistance());
               LongOpenHashSet var8 = new LongOpenHashSet();
               var3.blockEntityRenderStates
                  .removeIf(var2x -> pq.J(var2x.blockPos) && !var6.shouldRenderOffScreen() && !var1.getCullFrustum().isVisible(new AABB(var2x.blockPos)));

               for (BlockEntityRenderState var10 : var3.blockEntityRenderStates) {
                  if (pq.J(var10.blockPos)) {
                     var8.add(var10.blockPos.asLong());
                  }
               }

               int var21 = 0;

               for (BlockEntity var11 : var7) {
                  BlockPos var12 = var11.getBlockPos();
                  if (!var11.isRemoved() && this.level.hasChunkAt(var12) && pq.J(var12)) {
                     BlockEntityRenderer var13 = this.levelRenderer.blockEntityRenderDispatcher().getRenderer(var11);
                     if (var13 != null
                        && var13.shouldRender(var11, var1.position())
                        && (var13.shouldRenderOffScreen() || var1.getCullFrustum().isVisible(new AABB(var12)))) {
                        if (var8.contains(var12.asLong())) {
                           var21++;
                        } else {
                           BlockEntityRenderState var14 = this.levelRenderer
                              .blockEntityRenderDispatcher()
                              .tryExtractRenderState(var11, var2, null, var13.shouldRenderOffScreen());
                           if (var14 != null) {
                              var3.blockEntityRenderStates.add(var14);
                              var21++;
                           }
                        }
                     }
                  }
               }

               pq.I(var7.size(), var21);

               for (BlockEntityRenderState var24 : var3.blockEntityRenderStates) {
                  if (var24 instanceof SpawnerRenderState var25 && var25.displayEntity != null && pq.J(var24.blockPos)) {
                     int var26 = LightCoordsUtil.block(var24.lightCoords);
                     int var27 = LightCoordsUtil.sky(var24.lightCoords);

                     for (Direction var18 : Direction.values()) {
                        BlockPos var19 = var24.blockPos.relative(var18);
                        if (this.level.hasChunkAt(var19)) {
                           int var20 = LightCoordsUtil.getLightCoords(this.level, var19);
                           var26 = Math.max(var26, LightCoordsUtil.block(var20));
                           var27 = Math.max(var27, LightCoordsUtil.sky(var20));
                        }
                     }

                     var24.lightCoords = LightCoordsUtil.pack(var26, var27);
                     var25.displayEntity.lightCoords = var24.lightCoords;
                  }
               }
            }
         }
      }
   }
}
