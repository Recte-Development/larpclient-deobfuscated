package com.larpclient.loader;

import com.larpclient.q6;
import java.util.function.Predicate;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.level.block.entity.BlockEntity;

public interface np extends AutoCloseable {
   void reset();

   void invalidate();

   void clear();

   void tick(np.n var1);

   boolean scanned(Object var1);

   void draw(np.n var1);

   void renderLabels(np.n var1, GuiGraphicsExtractor var2);

   @Override
   default void close() {
      this.clear();
   }

   record n(
      Predicate<BlockEntity> included,
      com.larpclient.module.z range,
      com.larpclient.module.z limit,
      com.larpclient.module.i mode,
      com.larpclient.module.q labels,
      com.larpclient.module.z labelRange,
      com.larpclient.module.z labelLimit,
      com.larpclient.module.z labelScale,
      com.larpclient.module.q labelIcons,
      com.larpclient.module.q labelOverlap,
      com.larpclient.module.q boxes,
      com.larpclient.module.q tracers,
      com.larpclient.module.i tracerOrigin,
      com.larpclient.module.z tracerRange,
      com.larpclient.module.z tracerLimit,
      q6 style
   ) {
   }
}
