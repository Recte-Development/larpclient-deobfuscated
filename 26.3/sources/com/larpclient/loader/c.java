package com.larpclient.loader;

import com.larpclient.module.Module;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

public interface c extends AutoCloseable {
   void tick(c.l var1, long var2);

   void explosion(Vec3 var1, float var2);

   void done(c.l var1, String var2);

   void forget();

   @Override
   default void close() {
      this.forget();
   }

   interface l {
      Module module();

      boolean running();

      boolean paused();

      boolean visible();

      double turnSpeed();

      int charge();

      double range();

      boolean players();

      boolean mobs();

      double targetRange();

      double minDamage();

      boolean antiSelf();

      double maxSelf();

      void highlight(BlockPos var1);

      void status(String var1);

      void report(String var1);
   }
}
