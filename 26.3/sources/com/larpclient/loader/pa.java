package com.larpclient.loader;

import com.larpclient.hu;
import com.larpclient.si;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec3;

public interface pa extends AutoCloseable {
   void attach(si var1, pa.j var2);

   void enable(Runnable var1);

   void disable(Runnable var1);

   void turnOff(Runnable var1);

   void tick();

   void serverLine(String var1);

   boolean ownsScreen();

   void aimAt(Vec3 var1, float var2);

   void aimPlacement(float var1, float var2);

   Input steeringKeys();

   void draw();

   List<hu.v> commands();

   String summary();

   String detail();

   hu.g hudCard();

   si.n state();

   boolean running();

   int anchorsMined();

   BlockPos target();

   int dug();

   double sprintShare();

   @Override
   void close();

   record j(
      com.larpclient.module.i region,
      com.larpclient.module.z playerRange,
      com.larpclient.module.q ignoreFriends,
      com.larpclient.module.q logOutIfCaught,
      com.larpclient.module.q digToHidden,
      com.larpclient.module.q pearlTravel,
      com.larpclient.module.q enderChestStash,
      com.larpclient.module.z stopAfter,
      com.larpclient.module.i notifications,
      com.larpclient.module.q statusCard,
      com.larpclient.module.q showPath,
      com.larpclient.module.q fightMobs,
      com.larpclient.module.q autoSell
   ) {
   }
}
