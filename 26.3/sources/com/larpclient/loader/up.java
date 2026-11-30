package com.larpclient.loader;

import net.minecraft.world.item.Item;

public interface up extends fd {
   int[] slotTargets();

   void applySlotTargets(int[] var1);

   Item item(int var1);

   void setItem(int var1, Item var2);

   void setWinner(String var1);

   Item winnerItem();
}
