package com.larpclient.loader;

import net.minecraft.world.item.Item;

public interface fn extends fd {
   Item normalItem();

   Item triggerItem();

   void setNormalItem(Item var1);

   void setTriggerItem(Item var1);

   boolean armed();

   boolean toggleArm();
}
