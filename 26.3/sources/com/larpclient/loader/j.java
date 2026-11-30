package com.larpclient.loader;

import net.minecraft.client.Minecraft;

public interface j extends u9 {
   boolean hasImportedTemplates();

   String importHotbar();

   boolean visibleScreen(Minecraft var1);

   void setForceOnlySide(String var1);
}
