package com.larpclient.loader;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;

public interface un extends AutoCloseable {
   void spawn(LocalPlayer var1, un.h var2);

   void tick(LocalPlayer var1, un.h var2);

   void rename(un.h var1);

   void equip(un.h var1);

   void attacked(Entity var1, LocalPlayer var2);

   String status();

   void remove();

   @Override
   default void close() {
      this.remove();
   }

   interface h {
      String name();

      String skin();

      String skinPlayer();

      String mainHand();

      String offHand();

      String armor();

      boolean glint();

      String facing();

      boolean sneak();
   }
}
