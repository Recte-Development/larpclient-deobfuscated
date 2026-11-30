package com.larpclient.loader;

import com.larpclient.gf;
import com.larpclient.module.Module;
import com.larpclient.module.vt;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Input;

public interface u_ extends AutoCloseable {
   void attach(u_.y var1);

   void enable();

   void disable();

   void tick();

   boolean running();

   vt.a state();

   int cycles();

   int smashes();

   int plainHits();

   Input steeringKeys(Minecraft var1);

   @Override
   void close();

   interface y {
      Module module();

      com.larpclient.module.z dropHeight();

      com.larpclient.module.z minRockets();

      gf returnTurn();

      void status(String var1);

      void finalStatus(String var1);

      String takeInterruption();

      void interrupted(String var1);
   }
}
