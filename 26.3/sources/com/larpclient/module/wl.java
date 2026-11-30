package com.larpclient.module;

import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class wl extends Module {
   private final com.larpclient.module.q A = this.addSetting(new com.larpclient.module.q("Dirt", "Drop dirt blocks", true));
   private final com.larpclient.module.q x = this.addSetting(new com.larpclient.module.q("Cobble", "Drop cobblestone", true));
   private final com.larpclient.module.q D = this.addSetting(new com.larpclient.module.q("Gravel", "Drop gravel", true));
   private final com.larpclient.module.q S = this.addSetting(new com.larpclient.module.q("Seeds", "Drop seeds", true));
   private final com.larpclient.module.q c = this.addSetting(new com.larpclient.module.q("Rotten Flesh", "Drop rotten flesh", true));
   private int Q = 0;
   private static  String[] a;
   private static  String[] b;

   public wl() {
      super("InvCleaner", "Throws junk items out of your inventory", Category.PLAYER, -1);
   }

   @Override
   public void onTick() {
      boolean var1 = w8.S;
      if (this.isInGame()) {
         if (mc.gui.screen() == null) {
            int var10000 = this.Q;
            if (!var1) {
               if (this.Q > 0) {
                  this.Q--;
                  return;
               }

               var10000 = 0;
            }

            int var2 = var10000;

            while (var2 < 36) {
               label54: {
                  label62: {
                     ItemStack var3 = mc.player.getInventory().getItem(var2);
                     var10000 = (var3.isEmpty() ? 1 : 0);
                     if (!var1) {
                        if (var10000 != 0) {
                           break label62;
                        }

                        var10000 = (this.B(var3) ? 1 : 0);
                     }

                     if (var1) {
                        break label54;
                     }

                     if (var10000 != 0) {
                        var10000 = var2;
                        break label54;
                     }
                  }

                  var2++;
                  if (!var1) {
                     continue;
                  }
                  break;
               }

               if (!var1) {
                  var10000 = var10000 < 9 ? var2 + 36 : var2;
               }

               int var4 = var10000;
               mc.gameMode.handleContainerInput(mc.player.containerMenu.containerId, var4, 1, ContainerInput.THROW, mc.player);
               this.Q = 3;
               return;
            }
         }
      }
   }

   private boolean B(ItemStack var1) {

      boolean var2;
      Item var3;
      Object var4;
      boolean var10000 = w8.S;
      var3 = var1.getItem();
      var2 = var10000;
      var4 = this;
      label123:
      if (!var2) {
         if (this.A.getValue()) {
            var4 = var3;
            if (!var2) {
               if (var3 == Items.DIRT) {
                  return true;
               }

               var4 = var3;
            }

            if (var2) {
               break label123;
            }

            if (var4 == Items.COARSE_DIRT) {
               return true;
            }
         }

         var4 = this.x.getValue();
      }

      Boolean var5 = (Boolean)var4;
      if (!var2) {
         label108: {
            if (var5) {
               var5 = var3;
               if (var2) {
                  break label108;
               }

               if (var3 == Items.COBBLESTONE) {
                  return true;
               }
            }

            var5 = this.D.getValue();
         }

         var5 = var5;
      }

      if (!var2) {
         label99: {
            if (var5) {
               var5 = var3;
               if (!var2) {
                  if (var3 == Items.GRAVEL) {
                     return true;
                  }

                  var5 = var3;
               }

               if (var2) {
                  break label99;
               }

               if (var5 == Items.FLINT) {
                  return true;
               }
            }

            var5 = this.S.getValue();
         }

         var5 = var5;
      }

      if (!var2) {
         label80: {
            if (var5) {
               var5 = var3;
               if (!var2) {
                  if (var3 == Items.WHEAT_SEEDS) {
                     return true;
                  }

                  var5 = var3;
               }

               if (!var2) {
                  if (var5 == Items.BEETROOT_SEEDS) {
                     return true;
                  }

                  var5 = var3;
               }

               if (!var2) {
                  if (var5 == Items.MELON_SEEDS) {
                     return true;
                  }

                  var5 = var3;
               }

               if (var2) {
                  break label80;
               }

               if (var5 == Items.PUMPKIN_SEEDS) {
                  return true;
               }
            }

            var5 = this.c.getValue();
         }

         var5 = var5;
      }

      boolean var9 = var5;
      if (!var2) {
         if (var9 && var3 == Items.ROTTEN_FLESH) {
            return true;
         }

         var9 = false;
      }

      return var9;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
