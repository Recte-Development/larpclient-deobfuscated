package com.larpclient.loader;

import java.util.List;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;

public interface nb extends AutoCloseable {
   void damage(ClientboundDamageEventPacket var1);

   void entityEvent(ClientboundEntityEventPacket var1, nb.j var2);

   void tick(nb.j var1);

   void clear();

   @Override
   default void close() {
      this.clear();
   }

   interface j {
      List<String> templates();

      boolean random();

      double delay();

      double cooldown();
   }
}
