package com.larpclient.module;

import com.larpclient.gw;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public class dx extends Module {
   private final z l = this.addSetting(new z("Health", "Disconnect below health", 4.0, 1.0, 20.0, 0.5));
   private static  String[] a;
   private static  String[] b;

   public dx() {
      super("AutoDisconnect", "Leaves the server when your health gets low", Category.PLAYER, -1);
   }

   @Override
   public void onTick() {
      float var2 = 0;
      Minecraft var3;
      label34: {
         label35: {
            boolean var1 = w8.S;
            byte var10000 = (byte)(this.isInGame() ? 1 : 0);
            if (!var1) {
               if (var10000 == 0) {
                  return;
               }

               var2 = mc.player.getHealth();
               if (var1) {
                  break label35;
               }

               double var4;
               var10000 = (byte)((var4 = var2 - this.l.getValue()) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1));
            }

            if (var10000 > 0) {
               return;
            }

            var3 = mc;
            if (var1) {
               break label34;
            }

            var2 = mc.player.getHealth();
         }

         if (!(var2 > 0.0F)) {
            return;
         }

         gw.C("AutoDisconnect", "Health {} at or below {}; leaving the server", mc.player.getHealth(), this.l.getValue());
         var3 = mc;
      }

      var3.player.connection.getConnection().disconnect(Component.literal("LarpClient AutoDisconnect - Health too low!"));
      this.disable();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
