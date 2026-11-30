package com.larpclient.loader;

import com.larpclient.ae;
import com.larpclient.g6;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.culling.Frustum;

public interface fi extends AutoCloseable {
   void prepare(fi.r var1, float var2, Frustum var3, boolean var4);

   boolean render(PoseStack var1, g6 var2, Object var3, Object var4);

   boolean stale(Object var1, Object var2);

   void clear();

   @Override
   default void close() {
      this.clear();
   }

   record r(
      com.larpclient.module.q players,
      com.larpclient.module.q mobs,
      com.larpclient.module.z range,
      com.larpclient.module.z limit,
      ae appearance,
      com.larpclient.module.q renderSelf,
      com.larpclient.module.q teamColors,
      com.larpclient.module.i style,
      com.larpclient.module.z styleOpacity,
      com.larpclient.module.z patternScale,
      com.larpclient.module.q throughWalls
   ) {
   }
}
