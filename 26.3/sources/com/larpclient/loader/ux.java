package com.larpclient.loader;

import com.larpclient.hu;
import com.larpclient.s7;
import com.larpclient.module.vp;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec3;

public interface ux extends AutoCloseable {
   void attach(s7 var1, ux.r var2);

   void enable(Runnable var1);

   void disable(Runnable var1);

   void turnOff(Runnable var1);

   void tick();

   void clientTick();

   void chat(Component var1);

   void draw();

   Input steeringKeys();

   List<hu.v> commands();

   String summary();

   String detail();

   hu.g hudCard();

   s7.b state();

   boolean flying();

   double distanceLeft();

   int rocketsUsed();

   Vec3 landingSpot();

   @Override
   void close();

   record r(
      vp destination,
      com.larpclient.module.z flightHeight,
      com.larpclient.module.q autoMending,
      com.larpclient.module.q logOff,
      com.larpclient.module.q waypointLine,
      com.larpclient.module.q statusCard,
      com.larpclient.module.i notifications,
      com.larpclient.module.q autoBuyRockets,
      com.larpclient.module.z rocketStacks,
      com.larpclient.module.q autoBuyXp,
      com.larpclient.module.z xpStacks,
      com.larpclient.module.i priceLimit,
      com.larpclient.module.i tripBudget
   ) {
   }
}
