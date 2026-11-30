package com.larpclient.loader.features.q3;

import com.larpclient.loader.fn;
import com.larpclient.loader.n8;
import net.minecraft.world.item.Item;

public final class l implements fn {
   private final ry s = new ry();

   public n8 engine() {
      return this.s;
   }

   public Item normalItem() {
      return i_.d().g;
   }

   public Item triggerItem() {
      return i_.d().u;
   }

   public void setNormalItem(Item var1) {
      i_.d().g = var1;
   }

   public void setTriggerItem(Item var1) {
      i_.d().u = var1;
   }

   public boolean armed() {
      return i_.d().W;
   }

   public boolean toggleArm() {
      boolean var10000 = iq.Mk;
      i_ var2 = i_.d();
      boolean var1 = var10000;
      i_ var3 = var2;
      if (!var1) {
         if (var2.W) {
            var2.W = false;
            if (!var1) {
               return var2.W;
            }
         }

         var3 = var2;
      }

      var3.k();
      return var2.W;
   }

   public void close() {
      this.s.close();
   }
}
