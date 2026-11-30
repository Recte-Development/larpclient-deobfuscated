package com.larpclient;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public interface ga {
   Minecraft client();

   Screen screen();

   int viewportWidth();

   int viewportHeight();

   boolean embeds(pz var1);

   void rememberView();

   void onClose();

   void openHudEditor();

   void closeSelection();
}
