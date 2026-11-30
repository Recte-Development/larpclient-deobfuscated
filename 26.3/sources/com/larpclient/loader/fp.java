package com.larpclient.loader;

import net.minecraft.client.gui.screens.Screen;

public interface fp extends AutoCloseable {
   void tick(fp.x var1, Screen var2);

   void release(Screen var1);

   @Override
   void close();

   interface x {
      boolean sneak();

      boolean sprint();

      String blocked();

      void report(String var1);
   }
}
