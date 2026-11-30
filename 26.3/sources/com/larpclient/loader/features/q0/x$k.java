package com.larpclient.loader.features.q0;

import java.util.List;

public record x$k(List<com.larpclient.loader.features.q0.x.o> exposed, List<com.larpclient.loader.features.q0.x.o> dig, int nextToLava, int wet) {
   public List<com.larpclient.loader.features.q0.x.o> usable(boolean var1) {
      boolean var2 = a.bP;
      x$k var10000 = this;
      if (!var2) {
         if (this.exposed.isEmpty() && var1) {
            return this.dig;
         }

         var10000 = this;
      }

      return var10000.exposed;
   }
}
