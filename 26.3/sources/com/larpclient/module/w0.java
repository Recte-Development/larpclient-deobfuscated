package com.larpclient.module;

import com.larpclient.g3;
import com.larpclient.qm;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class w0 extends Module {
   private final Set<String> Y = new HashSet<>();
   private boolean e = false;
   private static  String[] a;
   private static  String[] b;

   public w0() {
      super("MCFriend", "Middle click a player to add them as a friend", Category.PLAYER, -1);
   }

   @Override
   public void onTick() {
      com.larpclient.module.w0 var10 = null;
      boolean var1 = w8.S;
      if (this.isInGame()) {
         long var2 = mc.getWindow().handle();
         int var10000 = g3.d(var2, 2);
         if (!var1) {
            var10000 = var10000 == 1 ? 1 : 0;
         }

         int var4 = var10000;
         if (!var1) {
            label55: {
               if (var4 != 0) {
                  var10 = this;
                  if (var1) {
                     break label55;
                  }

                  label52:
                  if (!this.e) {
                     Minecraft var11 = mc;
                     if (!var1) {
                        if (mc.gui.screen() != null) {
                           break label52;
                        }

                        var11 = mc;
                     }

                     HitResult var6 = var11.hitResult;
                     if (var1) {
                        return;
                     }

                     if (var6 instanceof EntityHitResult var5) {
                        if (var1) {
                           return;
                        }

                        label43:
                        if (var5.getEntity() instanceof Player var8) {
                           String var9 = var8.getName().getString();
                           Set var12 = this.Y;
                           String var10001 = var9;
                           if (!var1) {
                              if (this.Y.contains(var9)) {
                                 this.Y.remove(var9);
                                 mc.player.sendOverlayMessage(Component.literal("§8[§d§lLarp§8] §cRemoved friend: §f" + var9));
                                 if (!var1) {
                                    break label43;
                                 }
                              }

                              var12 = this.Y;
                              var10001 = var9;
                           }

                           var12.add(var10001);
                           mc.player.sendOverlayMessage(Component.literal("§8[§d§lLarp§8] §aAdded friend: §f" + var9));
                        }
                     }
                  }
               }

               var10 = this;
            }

            var10.e = (boolean)(var4 != 0);
         }
      }
   }

   public boolean p(String var1) {
      boolean var2 = w8.S;
      boolean var10000 = qm.t(var1);
      if (!var2) {
         if (var10000) {
            return true;
         }

         var10000 = this.Y.contains(var1);
      }

      return var10000;
   }

   public Set<String> X() {
      return this.Y;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
