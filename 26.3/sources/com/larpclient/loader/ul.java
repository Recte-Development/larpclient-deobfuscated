package com.larpclient.loader;

import com.larpclient.module.v6;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;

public interface ul extends AutoCloseable {
   void enable(v6 var1);

   void disable(v6 var1);

   void returnShieldSlot();

   void pause(v6 var1, String var2);

   void tick(v6 var1, ul.a var2, String var3);

   double meleeReach(v6 var1, ul.a var2, LivingEntity var3);

   LivingEntity target();

   String status();

   boolean resetting(LocalPlayer var1);

   boolean blocksUse();

   double indicatorReach(LivingEntity var1);

   String zone(LivingEntity var1);

   @Override
   void close();

   record a(
      com.larpclient.module.i rotation,
      com.larpclient.module.i auraMode,
      com.larpclient.module.i version,
      com.larpclient.module.z attackRange,
      com.larpclient.module.z aimRange,
      com.larpclient.module.z fov,
      com.larpclient.module.q players,
      com.larpclient.module.q mobs,
      com.larpclient.module.q animals,
      com.larpclient.module.q invisibles,
      com.larpclient.module.q naked,
      com.larpclient.module.i criticals,
      com.larpclient.module.i aimPoint,
      com.larpclient.module.q predict,
      com.larpclient.module.z predictValue,
      com.larpclient.module.q entityRaycast,
      com.larpclient.module.q dynamicReach,
      com.larpclient.module.q predictCriticals,
      com.larpclient.module.q randomizeTiming,
      com.larpclient.module.i sprintMode,
      com.larpclient.module.q throughWalls,
      com.larpclient.module.q wallBypass,
      com.larpclient.module.q shieldBreaker,
      com.larpclient.module.q shieldUnpress,
      com.larpclient.module.q raycast,
      com.larpclient.module.q tpsSync,
      com.larpclient.module.q noEating,
      com.larpclient.module.z minCps,
      com.larpclient.module.z maxCps,
      com.larpclient.module.q autoJump,
      com.larpclient.module.q smartAim,
      com.larpclient.module.q focusTarget,
      com.larpclient.module.i sortMode,
      com.larpclient.module.q deliberateMiss,
      com.larpclient.module.z missThreshold
   ) {
   }
}
