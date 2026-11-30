package com.larpclient.loader;

import com.larpclient.q5;
import com.larpclient.module.Module;
import net.minecraft.world.inventory.ChestMenu;

public interface pn extends AutoCloseable {
   void attach(pn.y var1);

   void enable();

   void disable();

   void tick();

   String status();

   void serverClosed(int var1);

   @Override
   void close();

   interface y {
      Module module();

      boolean inGame();

      q5.t policy();

      long selectionRevision();

      ChestMenu sellMenu();

      String menuTitle();

      String itemMode();

      int minCycle();

      int maxCycle();

      int openWait();

      boolean randomize();

      boolean messages();

      boolean stats();
   }
}
