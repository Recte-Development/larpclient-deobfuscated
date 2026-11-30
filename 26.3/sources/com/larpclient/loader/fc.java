package com.larpclient.loader;

import java.util.UUID;
import java.util.function.BooleanSupplier;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.MinecraftServer;

public interface fc extends AutoCloseable {
   boolean report(LocalPlayer var1, boolean var2, BooleanSupplier var3);

   boolean holdGlideStart(Packet<?> var1);

   void afterPositionSent(LocalPlayer var1);

   void corrected(LocalPlayer var1);

   boolean correctedFall();

   void restart();

   void tick(MinecraftServer var1, UUID var2);

   @Override
   default void close() {
      this.restart();
   }
}
