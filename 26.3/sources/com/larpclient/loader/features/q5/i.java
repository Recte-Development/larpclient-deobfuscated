package com.larpclient.loader.features.q5;

import com.larpclient.loader.nn;
import net.minecraft.client.player.LocalPlayer;

public final class i implements nn {
   public static final nn P = new i();

   public boolean holds(LocalPlayer var1) {
      boolean var2 = e.d;
      boolean var10000 = var1.isPassenger();
      if (!var2) {
         var10000 = !var10000;
      }

      return var10000;
   }
}
