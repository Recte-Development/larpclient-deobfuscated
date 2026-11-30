package com.larpclient.loader;

import com.larpclient.q6;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.LivingEntity;

public interface q extends AutoCloseable {
   void clear();

   void tick(q.l var1, boolean var2);

   boolean outlining();

   int outlineColor(q.l var1, LivingEntity var2);

   void renderBoxes(q.l var1);

   void renderScreen(q.l var1, GuiGraphicsExtractor var2, float var3);

   @Override
   default void close() {
      this.clear();
   }

   record l(
      com.larpclient.module.i mode,
      com.larpclient.module.q players,
      com.larpclient.module.q mobs,
      com.larpclient.module.q animals,
      com.larpclient.module.z range,
      q6 style,
      com.larpclient.module.z limit,
      com.larpclient.module.q healthBars,
      com.larpclient.module.z healthWidth,
      com.larpclient.module.q healthText,
      com.larpclient.module.q notifications
   ) {
   }
}
