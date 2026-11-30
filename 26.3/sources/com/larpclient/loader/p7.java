package com.larpclient.loader;

import com.larpclient.sd;
import java.nio.ByteBuffer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.phys.Vec3;

public interface p7 extends AutoCloseable {
   void clear();

   void clearSnowfall();

   void clearTrail();

   void feet(Vec3 var1);

   void footsteps(Vec3 var1, boolean var2, double var3, double var5);

   void snowfall(Vec3 var1, double var2, double var4, double var6, int var8, ClientLevel var9);

   void prepare(Vec3 var1, float var2);

   boolean prepared();

   void render(sd var1);

   void writeTrail(ByteBuffer var1, Vec3 var2, double var3, double var5, boolean var7);

   @Override
   default void close() {
      this.clear();
   }
}
