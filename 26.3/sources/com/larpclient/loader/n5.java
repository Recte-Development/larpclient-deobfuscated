package com.larpclient.loader;

import com.larpclient.gf;
import com.larpclient.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public interface n5 extends AutoCloseable {
   void attach(n5.o var1);

   void enable();

   void disable();

   void tick();

   void beforeInput();

   void beforeAttack(LocalPlayer var1, Entity var2);

   boolean claimsStunSlam(LocalPlayer var1, Entity var2);

   void afterAttack(LocalPlayer var1, Entity var2);

   double ringRange(LocalPlayer var1);

   double ringRadius(double var1, double var3, double var5);

   LivingEntity aimTarget();

   void releaseAim();

   void noteSmash();

   boolean smashReady(LocalPlayer var1, LivingEntity var2);

   boolean holdsSmash(LocalPlayer var1, LivingEntity var2);

   boolean sprintHeld(Minecraft var1);

   @Override
   default void close() {
      this.disable();
   }

   interface o {
      Module module();

      com.larpclient.module.q autoSwap();

      com.larpclient.module.i pick();

      com.larpclient.module.q breachSwap();

      com.larpclient.module.q swapBack();

      com.larpclient.module.q smashAssist();

      com.larpclient.module.i smashTiming();

      com.larpclient.module.z minFall();

      com.larpclient.module.q mobs();

      com.larpclient.module.q silentAim();

      com.larpclient.module.z aimRange();

      com.larpclient.module.z turnSpeed();

      com.larpclient.module.i rotation();

      com.larpclient.module.q leadTurn();

      com.larpclient.module.i stunSlam();

      com.larpclient.module.i rangeRing();

      com.larpclient.module.z returnSpeed();

      gf returnTurn();

      void status(String var1);
   }
}
