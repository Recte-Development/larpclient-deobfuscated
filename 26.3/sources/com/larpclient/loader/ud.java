package com.larpclient.loader;

import java.util.BitSet;
import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.chunk.LevelChunk;

public interface ud extends AutoCloseable {
   void reset(ud.e var1, ClientLevel var2);

   void capture(ud.e var1, ClientLevel var2, int var3, int var4, BitSet var5, BitSet var6, List<byte[]> var7);

   void sensitivityChanged();

   void unload(ClientLevel var1, LevelChunk var2);

   void tick(ud.e var1);

   void draw(ud.e var1);

   int discoveries();

   int tracked();

   @Override
   void close();

   interface e {
      int sensitivity();

      boolean hudNotification();

      boolean soundNotification();

      boolean chatNotifications();

      boolean showCoords();

      boolean showTracers();

      double tracerAlpha();

      int highlightColor();

      int opacity();

      void alert(String var1);

      void dismissAlerts();
   }
}
