package com.larpclient.loader;

import com.larpclient.q6;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.chunk.LevelChunk;

public interface a extends AutoCloseable {
   void enable(a.b var1);

   void disable(a.b var1);

   void reset(a.b var1, String var2);

   void alertsChanged();

   void unload(a.b var1, ClientLevel var2, LevelChunk var3);

   void tick(a.b var1);

   void draw(a.b var1);

   int size();

   @Override
   void close();

   interface b {
      String name();

      boolean runtimeActive();

      boolean inGame();

      double radius();

      int sectionsPerTick();

      long rescanSeconds();

      double markerY();

      int markerLimit();

      String markerStyle();

      boolean labels();

      boolean tracers();

      boolean notifications();

      boolean chatAlerts();

      boolean alertSound();

      q6 style();

      void alert(String var1);

      void dismissAlerts();
   }
}
