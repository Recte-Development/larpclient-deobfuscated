package com.larpclient.loader;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;

public interface ne extends AutoCloseable {
   void spawn(LocalPlayer var1, ne.v var2);

   void tick(LocalPlayer var1, ClientLevel var2, ne.v var3);

   void rename(int var1, LocalPlayer var2, ne.v var3);

   boolean isFriend(String var1);

   boolean owns(Object var1);

   String status(ne.v var1);

   void remove();

   @Override
   default void close() {
      this.remove();
   }

   interface v {
      String name(int var1);

      String skin();

      String behavior();

      double spacing();

      boolean copySneak();

      boolean copyEmotes();
   }
}
