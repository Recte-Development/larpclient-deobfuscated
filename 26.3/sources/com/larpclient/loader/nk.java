package com.larpclient.loader;

import com.larpclient.module.vl;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;

public interface nk extends AutoCloseable {
   void enable(nk.m var1);

   void disable(nk.m var1);

   void tick(nk.m var1);

   boolean receive(nk.m var1, Packet<?> var2, Runnable var3);

   boolean holdOutgoing(nk.m var1, Connection var2, Packet<?> var3, ChannelFutureListener var4, boolean var5);

   void attacked(nk.m var1, Entity var2);

   int routing(nk.m var1);

   boolean holding();

   boolean replaying();

   boolean releasingPongs();

   Entity target();

   int held();

   AABB serverBox(nk.m var1);

   @Override
   void close();

   record m(
      vl owner,
      com.larpclient.module.i version,
      com.larpclient.module.z rangeMin,
      com.larpclient.module.z rangeMax,
      com.larpclient.module.z delayMin,
      com.larpclient.module.z delayMax,
      com.larpclient.module.z nextMin,
      com.larpclient.module.z nextMax,
      com.larpclient.module.z trackingBuffer,
      com.larpclient.module.z chance,
      com.larpclient.module.q pauseHurt,
      com.larpclient.module.z hurtTime,
      com.larpclient.module.i targetMode,
      com.larpclient.module.z attackWindow,
      com.larpclient.module.q releaseReach,
      com.larpclient.module.z releaseDistance,
      com.larpclient.module.z newRangeMin,
      com.larpclient.module.z newRangeMax,
      com.larpclient.module.z newDelay,
      com.larpclient.module.q onlyAttack
   ) {
   }
}
