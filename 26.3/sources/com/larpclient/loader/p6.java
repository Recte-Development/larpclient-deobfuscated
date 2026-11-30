package com.larpclient.loader;

import com.larpclient.sd;
import net.minecraft.world.entity.LivingEntity;

public interface p6 extends AutoCloseable {
   void tick(p6.u var1, LivingEntity var2);

   void prepare(p6.u var1, LivingEntity var2, float var3, boolean var4);

   boolean glowing();

   void render(sd var1, boolean var2);

   void restyle();

   void clear();

   @Override
   default void close() {
      this.clear();
   }

   record u(
      com.larpclient.module.i style,
      com.larpclient.module.z speed,
      com.larpclient.module.z width,
      com.larpclient.module.z rate,
      com.larpclient.module.q bloom,
      com.larpclient.module.q theme,
      com.larpclient.module.f color,
      com.larpclient.module.f end
   ) {
   }
}
