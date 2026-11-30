package com.larpclient.loader;

import com.larpclient.af;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public interface r extends AutoCloseable {
   void drawWorld(r.y var1);

   void drawLabels(r.y var1, GuiGraphicsExtractor var2);

   @Override
   default void close() {
   }

   interface y {
      List<af> waypoints();

      String dimension();

      boolean beams();

      boolean tracers();

      boolean distance();

      float labelScale();
   }
}
