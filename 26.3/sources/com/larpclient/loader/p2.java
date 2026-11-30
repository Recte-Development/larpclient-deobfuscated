package com.larpclient.loader;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;

public interface p2 extends AutoCloseable {
   void reset();

   void corrected(p2.u var1);

   void tick(p2.u var1);

   Input assistInput(p2.u var1, LocalPlayer var2, Input var3);

   void afterMovement(p2.u var1, LocalPlayer var2);

   @Override
   default void close() {
      this.reset();
   }

   interface u {
      double boost();

      int limit();

      boolean available();

      void status(String var1);
   }
}
