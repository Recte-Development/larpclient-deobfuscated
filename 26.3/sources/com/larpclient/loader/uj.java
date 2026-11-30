package com.larpclient.loader;

import com.larpclient.sd;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionContext;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.HitResult;

public interface uj extends AutoCloseable {
   void clear();

   void extract(uj.x var1, LevelExtractionContext var2, HitResult var3, boolean var4);

   boolean replaces(BlockPos var1, LevelRenderState var2);

   boolean glowing(LevelRenderState var1);

   void render(sd var1, boolean var2, LevelRenderState var3);

   @Override
   default void close() {
      this.clear();
   }

   record x(
      com.larpclient.module.z transition,
      com.larpclient.module.i colorMode,
      com.larpclient.module.f color,
      com.larpclient.module.z opacity,
      com.larpclient.module.z width,
      com.larpclient.module.q fill,
      com.larpclient.module.z fillOpacity,
      com.larpclient.module.z glow
   ) {
   }
}
