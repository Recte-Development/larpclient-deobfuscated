package com.larpclient.loader.features.q3;

import java.util.Iterator;
import java.util.Optional;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;

@Environment(EnvType.CLIENT)
public final class ih {
   private static final int m = 3;
   private static  ih S;
   public boolean F;
   public boolean L;
   private boolean n;
   private boolean i;
   private long f;
   private int V = -1;
   private ItemStack U = ItemStack.EMPTY;
   private static  String[] a;
   private static  String[] b;

   private ih() {
   }

   public static ih s() {
      return S;
   }

   public void U() {
      boolean var1 = iq.Mk;
      boolean var10001 = this.F;
      if (!var1) {
         var10001 = !this.F;
      }

      this.F = var10001;
   }

   public void q(boolean var1) {
      boolean var10001;
      label22: {
         label24: {
            boolean var2 = iq.Mk;
            var10001 = var1;
            if (!var2) {
               if (!var1) {
                  break label24;
               }

               var10001 = i3.G().M();
            }

            if (var2) {
               break label22;
            }

            if (!var10001) {
               var10001 = true;
               break label22;
            }
         }

         var10001 = false;
      }

      this.L = var10001;
   }

   public void P() {
      boolean var1 = iq.Mk;
      boolean var10001 = this.L;
      if (!var1) {
         var10001 = !this.L;
      }

      this.q(var10001);
   }

   public boolean u() {
      return this.n;
   }

   public void T() {
      this.n = true;
   }

   public void C() {
      this.n = false;
   }

   public boolean V() {
      int var10000 = (((iq.Mk ? 1 : 0) != 0) ? 1 : 0);
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = (var10000 != 0);
      var10000 = (((this.L ? 1 : 0) != 0) ? 1 : 0);
      if (!var1) {
         label59:
         if (this.L) {
            Minecraft var5 = var2;
            if (!var1) {
               if (var2 == null) {
                  break label59;
               }

               var5 = var2;
            }

            if (!var1) {
               if (var5.player == null) {
                  break label59;
               }

               var5 = var2;
            }

            if (!var1) {
               if (var5.level == null) {
                  break label59;
               }

               var5 = var2;
            }

            if (!var1) {
               if (var5.gameMode == null) {
                  break label59;
               }

               var5 = var2;
            }

            if (var5.getConnection() != null) {
               int var3 = this.C$I();
               var10000 = var3;
               if (!var1) {
                  if (var3 < 0) {
                     return false;
                  }

                  var10000 = var3;
               }

               if (var1) {
                  return (var10000 != 0);
               }

               if (var10000 < 9) {
                  return true;
               }

               return false;
            }
         }

         var10000 = ((0 != 0) ? 1 : 0);
      }

      return var10000;
   }

   public boolean E() {
      boolean var1;
      ih var10000;
      var1 = iq.Mk;
      var10000 = this;
      label41:
      if (!var1) {
         if (!this.F) {
            var10000 = this;
            if (var1) {
               break label41;
            }

            if (!this.L) {
               var10000 = this;
               if (var1) {
                  break label41;
               }

               if (!this.i) {
                  return false;
               }
            }
         }

         var10000 = this;
      }

      int var2 = var10000.C$I();
      int var3 = var2;
      if (!var1) {
         if (var2 < 0) {
            return false;
         }

         var3 = var2;
      }

      return (boolean)(var1 ? (var3 != 0) : var3 < 9);
   }

   public void m(int var1) {
      this.V = var1;
   }

   public int w() {
      int var10000 = (((iq.Mk ? 1 : 0) != 0) ? 1 : 0);
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = (var10000 != 0);
      Minecraft var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return 0;
         }

         var3 = var2;
      }

      if (var3.player != null) {
         var10000 = (((this.E() ? 1 : 0) != 0) ? 1 : 0);
         if (!var1) {
            if (var10000 != 0) {
               if (var1) {
                  return this.V;
               }

               if (this.V >= 0) {
                  if (var1) {
                     return this.V;
                  }

                  if (this.V < 9) {
                     return this.V;
                  }
               }
            }

            var10000 = var2.player.getInventory().getSelectedSlot();
         }

         return var10000;
      } else {
         return 0;
      }
   }

   public int C$I() {
      byte var10000 = (byte)((byte)(iq.Mk ? 1 : 0) ? 1 : 0);
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = (var10000 != 0);
      Minecraft var5 = var2;
      if (!var1) {
         if (var2 == null) {
            return -1;
         }

         var5 = var2;
      }

      if (!var1) {
         if (var5.player == null) {
            return -1;
         }

         var5 = var2;
      }

      Inventory var3 = var5.player.getInventory();
      int var4 = 0;

      while (true) {
         if (var4 < var3.getContainerSize()) {
            var10000 = (byte)((byte)(A(var3.getItem(var4)) ? 1 : 0) ? 1 : 0);
            if (var1) {
               break;
            }

            if (var1) {
               return var10000;
            }

            if (var10000 != 0) {
               return var4;
            }

            var4++;
            if (!var1) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   private static boolean A(ItemStack var0) {
      boolean var1 = iq.Mk;
      ItemStack var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      boolean var5 = var10000.isEmpty();
      if (var1) {
         return var5;
      }

      if (!var5) {
         boolean var8 = var0.is(Items.FISHING_ROD);
         if (var1) {
            return var8;
         }

         if (var8) {
            Minecraft var2 = Minecraft.getInstance();
            Minecraft var6 = var2;
            if (!var1) {
               if (var2 == null) {
                  return false;
               }

               var6 = var2;
            }

            if (!var1) {
               if (var6.level == null) {
                  return false;
               }

               var6 = var2;
            }

            Registry var3 = var6.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
            Optional var4 = var3.getOptional(Enchantments.LURE);
            int var7 = (((var4.isEmpty() ? 1 : 0) != 0) ? 1 : 0);
            if (!var1) {
               if (var7 != 0) {
                  return false;
               }

               var7 = EnchantmentHelper.getItemEnchantmentLevel(var3.wrapAsHolder((Enchantment)var4.get()), var0);
            }

            if (!var1) {
               var7 = var7 >= 3 ? 1 : 0;
            }

            return (var7 != 0);
         }
      }

      return false;
   }

   private static boolean U(ItemStack var0) {
      boolean var1 = iq.Mk;
      ItemStack var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.isEmpty()) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.is(Items.FISHING_ROD);
      return var1 ? var2 : var2;
   }

   private static ItemStack w(ItemStack var0) {
      boolean var1 = iq.Mk;
      ItemStack var10000 = var0;
      if (!var1) {
         if (!U(var0)) {
            return var0;
         }

         var10000 = var0.copy();
      }

      ItemStack var2 = var10000;
      var2.remove(DataComponents.ENCHANTMENTS);
      var2.remove(DataComponents.STORED_ENCHANTMENTS);
      var2.remove(DataComponents.ITEM_NAME);
      var2.remove(DataComponents.CUSTOM_NAME);
      var2.remove(DataComponents.LORE);
      return var2;
   }

   public ItemStack k(int var1, ItemStack var2) {
      boolean var3 = iq.Mk;
      int var10000 = var1;
      if (!var3) {
         if (var1 < 0) {
            return var2;
         }

         var10000 = (((this.F ? 1 : 0) != 0) ? 1 : 0);
      }

      label47:
      if (!var3) {
         if (var10000 == 0) {
            var10000 = (((this.L ? 1 : 0) != 0) ? 1 : 0);
            if (var3) {
               break label47;
            }

            if (!this.L) {
               var10000 = (((this.i ? 1 : 0) != 0) ? 1 : 0);
               if (var3) {
                  break label47;
               }

               if (!this.i) {
                  return var2;
               }
            }
         }

         var10000 = var1;
      }

      if (!var3) {
         if (var10000 != this.C()) {
            return var2;
         }

         if (var3) {
            return this.U;
         }

         var10000 = (((this.U.isEmpty() ? 1 : 0) != 0) ? 1 : 0);
      }

      return var10000 == 0 ? this.U : ItemStack.EMPTY;
   }

   public ItemStack j() {
      return this.U;
   }

   public void g() {
      this.U = ItemStack.EMPTY;
   }

   public void L(ItemStack var1) {
      ih var3 = null;
      boolean var2 = iq.Mk;
      ItemStack var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000.isEmpty()) {
            return;
         }

         var10000 = this.U;
      }

      label51: {
         if (!var2) {
            if (var10000.isEmpty()) {
               this.U = var1.copy();
               return;
            }

            var3 = this;
            if (var2) {
               break label51;
            }

            var10000 = this.U;
         }

         if (ItemStack.matches(var10000, var1)) {
            var10000 = this.U;
            if (!var2) {
               this.U.grow(var1.getCount());
               if (this.U.getCount() <= this.U.getMaxStackSize()) {
                  return;
               }

               var10000 = this.U;
            }

            var10000.setCount(this.U.getMaxStackSize());
            return;
         }

         var3 = this;
      }

      var3.U = var1.copy();
   }

   public ItemStack q(int var1, ItemStack var2) {
      boolean var3 = iq.Mk;
      ih var10000 = this;
      if (!var3) {
         if (this.F) {
            return w(var2);
         }

         var10000 = this;
      }

      return !var10000.L ? var2 : w(var2);
   }

   public boolean d() {
      boolean var10000 = iq.Mk;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      Minecraft var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.player == null) {
            return false;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.player.getInventory().getSelectedSlot() == this.C()) {
            return false;
         }

         var3 = var2;
      }

      return U(var3.player.getMainHandItem());
   }

   public void A(Minecraft var1) {
      boolean var2 = iq.Mk;
      if (this.L) {
         Minecraft var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               return;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.player == null) {
               return;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.gameMode == null) {
               return;
            }

            var10000 = var1;
         }

         if (var10000.gui.screen() == null) {
            int var3 = this.C$I();
            int var6 = var3;
            if (!var2) {
               if (var3 < 9) {
                  return;
               }

               var6 = var3;
            }

            if (var6 < 36) {
               long var4 = System.currentTimeMillis();
               if (!var2) {
                  if (var4 - this.f < 250L) {
                     return;
                  }

                  this.f = var4;
                  this.n(var1, var3);
               }
            }
         }
      }
   }

   private void n(Minecraft var1, int var2) {
      Inventory var10000 = null;
      Inventory var4 = var1.player.getInventory();
      int var5 = -1;
      int var6 = 0;
      boolean var3 = iq.Mk;

      int var14;
      label168: {
         label167: {
            int var10001;
            while (true) {
               label164:
               if (var6 < 9) {
                  var10000 = var4;
                  var10001 = var6;
                  if (var3) {
                     break;
                  }

                  label159: {
                     var14 = (var4.getItem(var6).isEmpty() ? 1 : 0);
                     if (!var3) {
                        if (var14 == 0) {
                           break label159;
                        }

                        var14 = var6;
                     }

                     var5 = var14;
                     if (!var3) {
                        break label164;
                     }
                  }

                  var6++;
                  if (!var3) {
                     continue;
                  }
               }

               var14 = var5;
               if (var3) {
                  break label168;
               }

               if (var5 >= 0) {
                  break label167;
               }

               var14 = var4.getSelectedSlot();
               if (var3) {
                  break label168;
               }

               var6 = var14;
               var10000 = var4;
               var10001 = var6;
               break;
            }

            if (var10000.getItem(var10001).isEmpty()) {
               var5 = var6;
            }
         }

         var14 = var5;
      }

      if (!var3) {
         if (var14 < 0) {
            return;
         }

         var14 = -1;
      }

      var6 = var14;
      Iterator var7 = var1.player.containerMenu.slots.iterator();

      while (true) {
         label139:
         if (var7.hasNext()) {
            Slot var8 = (Slot)var7.next();
            if (var3) {
               break;
            }

            label176: {
               Slot var15 = var8;
               if (!var3) {
                  if (var8.container != var4) {
                     break label176;
                  }

                  var15 = var8;
               }

               if (!var3) {
                  if (var15.getContainerSlot() != var2) {
                     break label176;
                  }

                  var15 = var8;
               }

               var6 = var15.index;
               if (!var3) {
                  break label139;
               }
            }

            if (!var3) {
               continue;
            }
         }

         if (var6 < 0) {
            return;
         }

         this.i = true;

         try {
            var1.gameMode.handleContainerInput(var1.player.containerMenu.containerId, var6, var5, ContainerInput.SWAP, var1.player);
            break;
         } finally {
            this.i = false;
         }
      }
   }

   public String d$String() {
      return this.L ? "On" : "Off";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
