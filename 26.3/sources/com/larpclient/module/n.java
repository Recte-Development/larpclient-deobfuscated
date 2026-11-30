package com.larpclient.module;

import com.larpclient.pn;
import com.larpclient.loader.pv;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public final class n {
   private n() {
   }

   public static boolean Q(Module var0) {
      int var1;
      Module var2;
      label34: {
         var1 = Category.o;
         boolean var10000 = com.larpclient.auth.v.I();
         if (var1 == 0) {
            if (!var10000) {
               return false;
            }

            var2 = var0;
            if (var1 != 0) {
               break label34;
            }

            var10000 = ot.K(var0);
         }

         if (var10000) {
            return false;
         }

         var2 = var0;
      }

      boolean var3 = pn.X(var2);
      return var1 != 0 ? var3 : !var3;
   }

   public static boolean K(int var0) {
      int var1 = Category.o;
      int var10000 = var0;
      if (var1 == 0) {
         if (pv.G(var0)) {
            return true;
         }

         pv.l(var0);
         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   public static void f(int var0) {
      pv.U(var0);
   }

   public static void E(LocalPlayer var0) {
      if (var0 == Minecraft.getInstance().player) {
         pv.c();
      }
   }

   public static boolean z() {
      return pv.j();
   }
}
