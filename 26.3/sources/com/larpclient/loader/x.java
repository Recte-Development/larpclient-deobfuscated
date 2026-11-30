package com.larpclient.loader;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public interface x extends AutoCloseable {
   void tick(x.w var1);

   void reset();

   @Override
   default void close() {
      this.reset();
   }

   interface w {
      boolean canEquip(ItemStack var1, EquipmentSlot var2);

      int protection(ItemStack var1, EquipmentSlot var2);
   }
}
