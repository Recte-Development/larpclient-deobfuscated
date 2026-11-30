package com.larpclient.module;

import com.larpclient.gw;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;

public class d5 extends Module {
   private LocalPlayer b;
   private ClientLevel R;
   private static  String[] a;
   private static  String[] c;

   public d5() {
      super("AutoRespawn", "Respawns you right away when you die", Category.PLAYER, -1);
   }

   @Override
   protected boolean canActivateWhileDead() {
      return true;
   }

   @Override
   public void onEnable() {
      this.Z();
      gw.C("AutoRespawn", "Active; waiting for death or respawn confirmation");
   }

   @Override
   public void onDisable() {
      this.Z();
   }

   @Override
   public void suspendForDisconnect() {
      this.Z();
      super.suspendForDisconnect();
   }

   private void Z() {
      boolean var1 = w8.S;
      d5 var10000 = this;
      if (!var1) {
         label27:
         if (this.isInGame()) {
            Minecraft var2 = mc;
            if (!var1) {
               if (mc.player != this.b) {
                  break label27;
               }

               var2 = mc;
            }

            if (!var1) {
               if (var2.level != this.R) {
                  break label27;
               }

               var2 = mc;
            }

            if (!var2.player.isAlive()) {
               return;
            }
         }

         this.b = null;
         var10000 = this;
      }

      var10000.R = null;
   }

   @Override
   public void onTick() {
      net.minecraft.client.player.@org.jspecify.annotations.Nullable LocalPlayer var3 = null;
      d5 var4;
      label33: {
         label34: {
            boolean var10000 = w8.S;
            this.Z();
            boolean var1 = var10000;
            boolean var2 = this.isInGame();
            if (!var1) {
               if (!var2) {
                  return;
               }

               var3 = mc.player;
               if (var1) {
                  break label34;
               }

               var2 = mc.player.isDeadOrDying();
            }

            if (!var2) {
               return;
            }

            var4 = this;
            if (var1) {
               break label33;
            }

            var3 = this.b;
         }

         if (var3 != null) {
            return;
         }

         this.b = mc.player;
         var4 = this;
      }

      var4.R = mc.level;
      mc.player.respawn();
      mc.gui.setScreen(null);
      gw.C(b(273, -21303), "Requested respawn; waiting for server confirmation");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
