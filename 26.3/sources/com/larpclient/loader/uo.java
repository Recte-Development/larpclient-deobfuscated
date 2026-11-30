package com.larpclient.loader;

import java.nio.file.Path;
import java.util.concurrent.Executor;
import net.minecraft.world.entity.player.PlayerSkin;

public interface uo extends AutoCloseable {
   String status();

   void report(String var1);

   boolean holdsTexture();

   void forget(boolean var1);

   void edited(String var1);

   void chosen();

   void tick(uo.n var1);

   void applySelection(uo.n var1);

   void release();

   void restore();

   PlayerSkin replace(PlayerSkin var1, uo.n var2);

   @Override
   default void close() {
      this.release();
   }

   interface n {
      String skin();

      String model();

      String copyPlayer();

      boolean loading();

      Path folder();

      Executor worker();
   }
}
