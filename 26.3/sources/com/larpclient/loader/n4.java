package com.larpclient.loader;

import com.larpclient.module.Module;
import net.minecraft.client.player.LocalPlayer;

public interface n4 extends AutoCloseable {
   void tick(n4.e var1);

   boolean visiting(LocalPlayer var1);

   boolean refilling();

   void finish(n4.e var1, String var2);

   void reset();

   @Override
   default void close() {
      this.reset();
   }

   interface e {
      Module module();

      boolean silent();

      boolean fixedSlot();

      int slot();

      boolean onlyIfEmpty();

      int stacks();

      boolean standStill();

      double openDelay();

      double openDelayMax();

      double moveDelay();

      double moveDelayMax();

      double closeDelay();

      double closeDelayMax();

      String mode();
   }
}
