package com.larpclient;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public interface hw {
   void larpOpenMenuPopup();

   ra larpMenuPopup();

   boolean larpDrawingMenuPopup();

   static ra x(Screen var0) {
      int var1 = p4.J;
      Screen var10000 = var0;
      if (var1 == 0) {
         if (!(var0 instanceof hw)) {
            return null;
         }

         var10000 = var0;
      }

      hw var2 = (hw)var10000;
      return var2.larpMenuPopup();
   }

   static k0.h L(Screen var0) {
      int var1 = p4.J;
      if (Minecraft.getInstance().level != null) {
         return k0.h.REST;
      }

      ra var2 = x(var0);
      ra var10000 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return k0.h.REST;
         }

         var10000 = var2;
      }

      return var10000.J();
   }

   static boolean K() {
      int var10000 = p4.J;
      Minecraft var1 = Minecraft.getInstance();
      int var0 = var10000;
      kz var2 = mz.c();
      Object var3 = var2;
      if (var0 == 0) {
         if (!var2.a) {
            return false;
         }

         var3 = var2;
      }

      if (var0 == 0) {
         if (((kz)var3).D == pi.p.J) {
            return false;
         }

         var3 = var1.options.panoramaSpeed().get();
      }

      double var5;
      int var4 = (var5 = (Double)var3 - 0.0) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
      return (boolean)(var0 != 0 ? (var4 != 0) : var4 > 0);
   }
}
