package com.larpclient;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class at {
   private at() {
   }

   public static void b(Component var0, boolean var1) {
      int var10000 = pq.t;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      if (var3.player != null) {
         if (var1) {
            var3.gui.hud.setOverlayMessage(var0, false);
            if (var2 == 0) {
               return;
            }
         }

         var3.gui.chatListener().handleSystemMessage(var0, false);
      }
   }
}
