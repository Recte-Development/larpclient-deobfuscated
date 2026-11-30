package com.larpclient.loader;

import net.minecraft.world.entity.vehicle.boat.AbstractBoat;

public interface ut extends AutoCloseable {
   void fly(ut.o var1, AbstractBoat var2);

   void tick(ut.o var1);

   void corrected(ut.o var1);

   void release(ut.o var1, String var2);

   @Override
   void close();

   interface o {
      double speed();

      double verticalSpeed();

      double fallSpeed();

      int smoothing();

      boolean antiKick();

      void status(String var1);
   }
}
