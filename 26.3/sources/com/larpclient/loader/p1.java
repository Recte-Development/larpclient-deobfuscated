package com.larpclient.loader;

import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;

public interface p1 extends AutoCloseable {
   boolean qualifies(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, float var7, boolean var8);

   void forgetAttack();

   void beginAttack(Object var1, Object var2, boolean var3);

   void observeAttack(Object var1, Object var2);

   boolean finishAttack(Object var1, Object var2);

   void arm(int var1);

   boolean poll(int var1, boolean var2);

   boolean suppressing(int var1);

   boolean pending();

   void clear();

   Input release(Input var1);

   Vec2 vector(Input var1);

   @Override
   default void close() {
      this.clear();
   }
}
