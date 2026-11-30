package com.larpclient.loader;

import com.larpclient.bd;
import com.larpclient.module.Module;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;

public interface mz extends AutoCloseable {
   void attach(mz.y var1);

   void enable();

   void disable();

   void settingChanged(boolean var1);

   void tick();

   void aim(float var1, float var2);

   boolean wantsView();

   float heading();

   boolean ledgeSneaking();

   void outerCameraReleased();

   Input assistInput(LocalPlayer var1, Input var2, boolean var3, String var4);

   String status();

   @Override
   default void close() {
      this.disable();
   }

   interface y {
      Module module();

      boolean autoSwitch();

      boolean keepHeight();

      double lookAhead();

      double range();

      int delay();

      bd highlight();

      boolean ready();

      boolean wantsFreeView();

      boolean walking();

      boolean outerView();

      Object player();
   }
}
