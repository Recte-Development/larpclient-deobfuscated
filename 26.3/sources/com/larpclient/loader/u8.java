package com.larpclient.loader;

import com.larpclient.module.Module;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;

public interface u8 extends AutoCloseable {
   void attach(u8.e var1);

   void enable();

   void disable();

   void tick();

   boolean holdsInput(LocalPlayer var1);

   boolean busy(boolean var1);

   void serverSlot(int var1, int var2, int var3);

   void serverInventory(int var1);

   void serverResync(int var1, int var2);

   void entityEvent(Entity var1, byte var2);

   void timeSync();

   void swapSent();

   @Override
   default void close() {
      this.disable();
   }

   interface e {
      Module module();

      com.larpclient.module.i mode();

      com.larpclient.module.z healthThreshold();

      com.larpclient.module.q absorption();

      com.larpclient.module.i swapMode();

      com.larpclient.module.i style();

      com.larpclient.module.z clickDelay();

      com.larpclient.module.z clickDelayMax();

      com.larpclient.module.q offhandKey();

      com.larpclient.module.q openInventory();

      com.larpclient.module.z delay();

      com.larpclient.module.z randomDelay();

      com.larpclient.module.q refill();

      com.larpclient.module.z reserves();

      com.larpclient.module.q inventoryScreen();
   }
}
