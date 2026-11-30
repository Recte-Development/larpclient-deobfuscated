package com.larpclient;

import java.util.Objects;
import net.minecraft.world.item.ItemStack;

public final class kh {
   private ItemStack y;
   private g7.s p;
   private Object o;

   public void K() {
      this.y = null;
      this.p = null;
      this.o = null;
   }

   public Object O(ItemStack var1, g7.s var2) {
      kh var10000;
      int var3 = hr.W;
      var10000 = this;
      label25:
      if (var3 == 0) {
         if (this.y != null) {
            var10000 = this;
            if (var3 != 0) {
               break label25;
            }

            if (ItemStack.isSameItemSameComponents(this.y, var1)) {
               if (var3 != 0) {
                  return this;
               }

               if (Objects.equals(this.p, var2)) {
                  return this.o;
               }
            }
         }

         this.y = var1.copy();
         this.p = var2;
         var10000 = this;
      }

      var10000.o = new Object();
      return this.o;
   }
}
