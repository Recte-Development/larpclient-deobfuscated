package com.larpclient.loader.features.q5;

import com.larpclient.r7;
import com.larpclient.loader.x.w;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;

public final class y implements com.larpclient.loader.x {
   private int E = 0;

   public void reset() {
      this.E = 0;
   }

   public void tick(w var1) {
      int var10000 = (e.d ? 1 : 0);
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = (var10000 != 0);
      var10000 = this.E;
      if (!var2) {
         if (this.E > 0) {
            this.E--;
            return;
         }

         var10000 = (r7.l() ? 1 : 0);
      }

      if (!var2) {
         if (var10000 != 0) {
            return;
         }

         var10000 = 4;
      }

      EquipmentSlot[] var18 = new EquipmentSlot[var10000];
      var18[0] = EquipmentSlot.HEAD;
      var18[1] = EquipmentSlot.CHEST;
      var18[2] = EquipmentSlot.LEGS;
      var18[3] = EquipmentSlot.FEET;
      EquipmentSlot[] var4 = var18;
      int var5 = var4.length;
      int var6 = 0;

      while (var6 < var5) {
         int var8;
         ItemStack var9;
         int var11;
         int var13;
         label106: {
            label114: {
               EquipmentSlot var7;
               label104: {
                  var7 = var4[var6];
                  EquipmentSlot var19 = var7;
                  if (!var2) {
                     if (var7 == EquipmentSlot.CHEST) {
                        var10000 = (r7.O() ? 1 : 0);
                        if (var2) {
                           break label104;
                        }

                        if (var10000 != 0) {
                           break label114;
                        }
                     }

                     var19 = var7;
                  }

                  var10000 = E(var19);
               }

               var8 = var10000;
               var9 = var3.player.getItemBySlot(var7);
               w var21 = var1;
               ItemStack var10001 = var9;

               label96:
               while (true) {
                  int var10 = var21.protection(var10001, var7);
                  var11 = -1;
                  int var12 = var10;
                  var13 = 0;

                  while (var13 < 36) {
                     label90: {
                        label117: {
                           ItemStack var14 = var3.player.getInventory().getItem(var13);
                           var21 = var1;
                           if (!var2) {
                              var10001 = var14;
                              if (var2) {
                                 continue label96;
                              }

                              if (!var1.canEquip(var14, var7)) {
                                 break label117;
                              }

                              var21 = var1;
                           }

                           int var15 = var21.protection(var14, var7);
                           if (var2) {
                              break label90;
                           }

                           if (var15 > var12) {
                              var12 = var15;
                              var11 = var13;
                           }
                        }

                        var13++;
                     }

                     if (var2) {
                        break;
                     }
                  }

                  var10000 = var11;
                  if (var2) {
                     break label106;
                  }

                  if (var11 != -1) {
                     var13 = var3.player.containerMenu.containerId;
                     var10000 = var11;
                     break label106;
                  }
                  break;
               }
            }

            var6++;
            if (!var2) {
               continue;
            }
            break;
         }

         if (!var2) {
            var10000 = var10000 < 9 ? var11 + 36 : var11;
         }

         int var16 = var10000;
         if (!var2) {
            var3.gameMode.handleContainerInput(var13, var16, 0, ContainerInput.PICKUP, var3.player);
            var3.gameMode.handleContainerInput(var13, var8, 0, ContainerInput.PICKUP, var3.player);
            if (!var9.isEmpty()) {
               var3.gameMode.handleContainerInput(var13, var16, 0, ContainerInput.PICKUP, var3.player);
            }

            this.E = 3;
         }

         return;
      }
   }

   private static int E(EquipmentSlot var0) {
      boolean var1 = e.d;
      int var10000 = -1;
      if (!var1) {
         switch (var0) {
            case HEAD:
               var10000 = 5;
               break;
            case CHEST:
               var10000 = 6;
               break;
            case LEGS:
               var10000 = 7;
               break;
            case FEET:
               var10000 = 8;
               break;
            default:
               var10000 = -1;
         }
      }

      return var10000;
   }
}
