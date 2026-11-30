package com.larpclient.loader;

import com.larpclient.hx;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public interface uk extends AutoCloseable {
   void prepare(GuiGraphicsExtractor var1, boolean var2, int var3, boolean var4);

   int radius(boolean var1, String var2, int var3, int var4, boolean var5, boolean var6);

   void draw(
      GuiGraphicsExtractor var1,
      int var2,
      int var3,
      boolean var4,
      String var5,
      int var6,
      int var7,
      hx var8,
      int var9,
      boolean var10,
      double var11,
      boolean var13
   );

   double spin(boolean var1, double var2);

   double turnAngle(boolean var1, double var2);

   void queueTurn(long var1, double var3);

   void resetTurn();

   void reset();

   @Override
   void close();
}
