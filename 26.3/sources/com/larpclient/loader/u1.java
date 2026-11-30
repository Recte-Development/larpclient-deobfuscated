package com.larpclient.loader;

import com.larpclient.s3;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec3;

public interface u1 extends AutoCloseable {
   void attach(s3 var1, u1.h var2);

   void reset();

   void storageChanged();

   void tick();

   void aimAt(Vec3 var1, float var2);

   Input steeringKeys();

   @Override
   void close();

   record h(
      com.larpclient.module.q legit,
      com.larpclient.module.i width,
      com.larpclient.module.z reach,
      com.larpclient.module.q baseFinder,
      com.larpclient.module.z hazardScan,
      com.larpclient.module.q avoidLava,
      com.larpclient.module.q avoidWater,
      com.larpclient.module.q avoidDrops,
      com.larpclient.module.q avoidGravel,
      com.larpclient.module.z detour,
      com.larpclient.module.q chests,
      com.larpclient.module.q barrels,
      com.larpclient.module.q enderChests,
      com.larpclient.module.q hoppers,
      com.larpclient.module.q spawners,
      com.larpclient.module.q shulkers,
      com.larpclient.module.z blocksToFlag,
      com.larpclient.module.q skipDungeons,
      com.larpclient.module.z ignoreStart,
      com.larpclient.module.i onFind,
      com.larpclient.module.q logFinds,
      com.larpclient.module.z saveTool,
      com.larpclient.module.z stopHealth
   ) {
   }
}
