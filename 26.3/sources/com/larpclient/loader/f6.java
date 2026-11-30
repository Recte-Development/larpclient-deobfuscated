package com.larpclient.loader;

import com.larpclient.module.Module;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public interface f6 extends AutoCloseable {
   void attach(f6.n var1);

   void enable();

   void disable();

   void tick();

   void beforeInput();

   void manualSelection();

   boolean holdingRod();

   void yieldForAttack();

   double trackingRange();

   Vec3 auraAim(LivingEntity var1);

   void modeChanged();

   String status();

   @Override
   default void close() {
      this.disable();
   }

   interface n {
      Module module();

      com.larpclient.module.i mode();

      com.larpclient.module.z range();

      com.larpclient.module.z delay();

      com.larpclient.module.z timeout();
   }
}
