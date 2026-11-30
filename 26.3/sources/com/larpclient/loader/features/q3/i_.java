package com.larpclient.loader.features.q3;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class i_ {
   private static final i_ f = new i_();
   public Item u = Items.TNT;
   public Item g = Items.PAPER;
   public boolean p;
   public boolean W;
   private final q m = new q(true, true);
   private boolean D;
   private boolean P;

   public static i_ d() {
      return f;
   }

   public void k() {
      this.W = true;
      this.m.Y = 2;
   }

   public boolean a(Minecraft var1, BlockPos var2, DispenserMenu var3) {
      boolean var4 = iq.Mk;
      int var10001 = (((this.W ? 1 : 0) != 0) ? 1 : 0);
      if (!var4) {
         var10001 = this.W ? 2 : 1;
      }

      this.m.Y = var10001;
      if (var2 != null && var1 != null) {
         try {
            this.m.B(var1, var2, var3);
         } catch (IllegalArgumentException var6) {
            return false;
         }

         this.g = this.m.J(1).getItem();
         this.u = this.m.J(2).getItem();
         return true;
      } else {
         return false;
      }
   }

   private boolean A(Minecraft var1, DispenserMenu var2) {
      i3 var4 = i3.G();
      int var10000 = (((iq.Mk ? 1 : 0) != 0) ? 1 : 0);
      BlockPos var5 = this.m.U(0);
      boolean var3 = (var10000 != 0);
      if (this.p && var5 != null) {
         Minecraft var6 = var1;
         if (!var3) {
            if (var1 == null) {
               return false;
            }

            var6 = var1;
         }

         if (var6.player != null) {
            DispenserMenu var7 = var2;
            if (!var3) {
               if (var2 != var1.player.containerMenu) {
                  return false;
               }

               var7 = var2;
            }

            var10000 = var7.containerId;
            if (!var3) {
               if (var7.containerId != var4.Z()) {
                  return false;
               }

               var10000 = (((var4.E(var1, var5).equals(var4.E()) ? 1 : 0) != 0) ? 1 : 0);
            }

            if (var3) {
               return (var10000 != 0);
            }

            if (var10000 != 0) {
               return true;
            }
         }
      }

      return false;
   }

   public void E(Minecraft var1) {
      i_ var4 = null;
      boolean var2 = iq.Mk;
      if (!this.D) {
         label84: {
            Minecraft var10000 = var1;
            if (!var2) {
               if (var1 == null) {
                  break label84;
               }

               var10000 = var1;
            }

            if (!var2) {
               if (var10000.player == null) {
                  break label84;
               }

               var10000 = var1;
            }

            if (var10000.level != null) {
               label86: {
                  i_ var3 = this;
                  if (!var2) {
                     if (!this.p) {
                        i_ var7 = this;
                        if (!var2) {
                           if (this.P) {
                              this.m.o(var1);
                           }

                           var7 = this;
                        }

                        var7.P = false;
                        return;
                     }

                     var4 = this;
                     if (var2) {
                        break label86;
                     }

                     this.P = true;
                     var3 = this;
                  }

                  if (var3.m.u()) {
                     this.W = false;
                  }

                  var4 = this;
               }

               int var10001 = (this.W ? 1 : 0);
               if (!var2) {
                  var10001 = this.W ? 2 : 1;
               }

               var4.m.Y = var10001;
               i_ var6 = this;
               if (!var2) {
                  this.m.G(var1);
                  if (!this.m.u()) {
                     return;
                  }

                  var6 = this;
               }

               var6.W = false;
               return;
            }
         }

         i_ var8 = this;
         if (!var2) {
            if (this.P && var1 != null) {
               this.m.o(var1);
            }

            var8 = this;
         }

         var8.P = false;
      }
   }

   public ItemStack W(ItemStack var1) {
      boolean var2 = iq.Mk;
      if (this.p) {
         ItemStack var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               return var1;
            }

            var10000 = var1;
         }

         if (var2) {
            return var10000;
         }

         if (!var10000.isEmpty()) {
            return this.m.M(var1);
         }
      }

      return var1;
   }

   public ItemStack T(ItemStack var1) {
      return this.W(var1);
   }

   public ItemStack s(LivingEntity var1, ItemStack var2) {
      Minecraft var3 = Minecraft.getInstance();
      return var3 != null && var1 == var3.player ? this.W(var2) : var2;
   }

   public ItemStack n(ItemEntity var1, ItemStack var2) {
      boolean var10000 = iq.Mk;
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = var10000;
      if (this.p && var1 != null) {
         Minecraft var6 = var4;
         if (!var3) {
            if (var4 == null) {
               return var2;
            }

            var6 = var4;
         }

         if (var6.level != null) {
            ItemStack var5 = this.m.N(var4, var1);
            ItemStack var7 = var5;
            if (!var3) {
               var7 = var5 == var1.getItem() ? var2 : var5;
            }

            return var7;
         }
      }

      return var2;
   }

   public ItemStack O(Minecraft var1, Slot var2) {
      boolean var3 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (var10000.player != null && var2.container != var1.player.getInventory()) {
         AbstractContainerMenu var5 = var1.player.containerMenu;
         AbstractContainerMenu var6 = var5;
         if (!var3) {
            if (!(var5 instanceof DispenserMenu)) {
               return null;
            }

            var6 = var5;
         }

         DispenserMenu var4 = (DispenserMenu)var6;
         Slot var7 = var2;
         if (!var3) {
            if (var2.getContainerSlot() < 0) {
               return null;
            }

            var7 = var2;
         }

         int var8 = var7.getContainerSlot();
         if (!var3) {
            if (var8 >= 9) {
               return null;
            }

            if (var3) {
               return this.m.E(var1, var4, 0, var2.getContainerSlot());
            }

            var8 = (this.A(var1, var4) ? 1 : 0);
         }

         return var8 == 0 ? null : this.m.E(var1, var4, 0, var2.getContainerSlot());
      } else {
         return null;
      }
   }

   public boolean U(Minecraft param1, int param2, int param3, int param4, ContainerInput param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q3/iq.Mk Z
      // 003: istore 6
      // 005: aload 0
      // 006: getfield com/larpclient/loader/features/q3/i_.D Z
      // 009: iload 6
      // 00b: ifne 087
      // 00e: ifne 086
      // 011: aload 1
      // 012: iload 6
      // 014: ifne 01b
      // 017: ifnull 086
      // 01a: aload 1
      // 01b: iload 6
      // 01d: ifne 027
      // 020: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 023: ifnull 086
      // 026: aload 1
      // 027: iload 6
      // 029: ifne 033
      // 02c: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 02f: ifnull 086
      // 032: aload 1
      // 033: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 036: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 039: astore 8
      // 03b: aload 8
      // 03d: instanceof net/minecraft/world/inventory/DispenserMenu
      // 040: iload 6
      // 042: ifne 087
      // 045: ifeq 086
      // 048: aload 8
      // 04a: checkcast net/minecraft/world/inventory/DispenserMenu
      // 04d: astore 7
      // 04f: aload 7
      // 051: getfield net/minecraft/world/inventory/DispenserMenu.containerId I
      // 054: iload 6
      // 056: ifne 087
      // 059: iload 2
      // 05a: if_icmpne 086
      // 05d: iload 3
      // 05e: iload 6
      // 060: ifne 087
      // 063: iflt 086
      // 066: iload 3
      // 067: iload 6
      // 069: ifne 087
      // 06c: aload 7
      // 06e: getfield net/minecraft/world/inventory/DispenserMenu.slots Lnet/minecraft/core/NonNullList;
      // 071: invokevirtual net/minecraft/core/NonNullList.size ()I
      // 074: if_icmpge 086
      // 077: aload 0
      // 078: aload 1
      // 079: aload 7
      // 07b: invokevirtual com/larpclient/loader/features/q3/i_.A (Lnet/minecraft/client/Minecraft;Lnet/minecraft/world/inventory/DispenserMenu;)Z
      // 07e: iload 6
      // 080: ifne 087
      // 083: ifne 088
      // 086: bipush 0
      // 087: ireturn
      // 088: aload 5
      // 08a: getstatic net/minecraft/world/inventory/ContainerInput.QUICK_MOVE Lnet/minecraft/world/inventory/ContainerInput;
      // 08d: if_acmpne 19a
      // 090: aload 7
      // 092: iload 6
      // 094: ifne 0aa
      // 097: iload 3
      // 098: invokevirtual net/minecraft/world/inventory/DispenserMenu.getSlot (I)Lnet/minecraft/world/inventory/Slot;
      // 09b: getfield net/minecraft/world/inventory/Slot.container Lnet/minecraft/world/Container;
      // 09e: aload 1
      // 09f: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0a2: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 0a5: if_acmpne 19a
      // 0a8: aload 7
      // 0aa: iload 3
      // 0ab: invokevirtual net/minecraft/world/inventory/DispenserMenu.getSlot (I)Lnet/minecraft/world/inventory/Slot;
      // 0ae: invokevirtual net/minecraft/world/inventory/Slot.getContainerSlot ()I
      // 0b1: istore 8
      // 0b3: aload 0
      // 0b4: getfield com/larpclient/loader/features/q3/i_.m Lcom/larpclient/loader/features/q3/q;
      // 0b7: aload 1
      // 0b8: iload 8
      // 0ba: invokevirtual com/larpclient/loader/features/q3/q.x (Lnet/minecraft/client/Minecraft;I)I
      // 0bd: istore 9
      // 0bf: iload 9
      // 0c1: iload 6
      // 0c3: ifne 0d6
      // 0c6: iflt 0d5
      // 0c9: iload 9
      // 0cb: iload 6
      // 0cd: ifne 0df
      // 0d0: bipush 9
      // 0d2: if_icmplt 0d7
      // 0d5: bipush 0
      // 0d6: ireturn
      // 0d7: aload 7
      // 0d9: invokevirtual net/minecraft/world/inventory/DispenserMenu.getCarried ()Lnet/minecraft/world/item/ItemStack;
      // 0dc: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 0df: iload 6
      // 0e1: ifne 112
      // 0e4: ifeq 111
      // 0e7: aload 7
      // 0e9: iload 9
      // 0eb: invokevirtual net/minecraft/world/inventory/DispenserMenu.getSlot (I)Lnet/minecraft/world/inventory/Slot;
      // 0ee: invokevirtual net/minecraft/world/inventory/Slot.getItem ()Lnet/minecraft/world/item/ItemStack;
      // 0f1: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 0f4: iload 6
      // 0f6: ifne 112
      // 0f9: ifeq 111
      // 0fc: aload 7
      // 0fe: iload 3
      // 0ff: invokevirtual net/minecraft/world/inventory/DispenserMenu.getSlot (I)Lnet/minecraft/world/inventory/Slot;
      // 102: invokevirtual net/minecraft/world/inventory/Slot.getItem ()Lnet/minecraft/world/item/ItemStack;
      // 105: invokevirtual net/minecraft/world/item/ItemStack.getCount ()I
      // 108: iload 6
      // 10a: ifne 12a
      // 10d: bipush 1
      // 10e: if_icmpeq 113
      // 111: bipush 1
      // 112: ireturn
      // 113: aload 0
      // 114: getfield com/larpclient/loader/features/q3/i_.m Lcom/larpclient/loader/features/q3/q;
      // 117: aload 7
      // 119: iload 8
      // 11b: invokevirtual com/larpclient/loader/features/q3/q.N (Lnet/minecraft/world/inventory/DispenserMenu;I)V
      // 11e: iload 6
      // 120: ifne 16c
      // 123: aload 0
      // 124: bipush 1
      // 125: putfield com/larpclient/loader/features/q3/i_.D Z
      // 128: iload 8
      // 12a: bipush 9
      // 12c: if_icmpge 147
      // 12f: aload 1
      // 130: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 133: iload 2
      // 134: iload 9
      // 136: iload 8
      // 138: getstatic net/minecraft/world/inventory/ContainerInput.SWAP Lnet/minecraft/world/inventory/ContainerInput;
      // 13b: aload 1
      // 13c: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 13f: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.handleContainerInput (IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V
      // 142: iload 6
      // 144: ifeq 17e
      // 147: aload 1
      // 148: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 14b: iload 2
      // 14c: iload 3
      // 14d: bipush 40
      // 14f: getstatic net/minecraft/world/inventory/ContainerInput.SWAP Lnet/minecraft/world/inventory/ContainerInput;
      // 152: aload 1
      // 153: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 156: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.handleContainerInput (IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V
      // 159: aload 1
      // 15a: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 15d: iload 2
      // 15e: iload 9
      // 160: bipush 40
      // 162: getstatic net/minecraft/world/inventory/ContainerInput.SWAP Lnet/minecraft/world/inventory/ContainerInput;
      // 165: aload 1
      // 166: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 169: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.handleContainerInput (IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V
      // 16c: aload 1
      // 16d: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 170: iload 2
      // 171: iload 3
      // 172: bipush 40
      // 174: getstatic net/minecraft/world/inventory/ContainerInput.SWAP Lnet/minecraft/world/inventory/ContainerInput;
      // 177: aload 1
      // 178: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 17b: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.handleContainerInput (IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V
      // 17e: aload 0
      // 17f: bipush 0
      // 180: putfield com/larpclient/loader/features/q3/i_.D Z
      // 183: goto 190
      // 186: astore 10
      // 188: aload 0
      // 189: bipush 0
      // 18a: putfield com/larpclient/loader/features/q3/i_.D Z
      // 18d: aload 10
      // 18f: athrow
      // 190: aload 0
      // 191: getfield com/larpclient/loader/features/q3/i_.m Lcom/larpclient/loader/features/q3/q;
      // 194: aload 1
      // 195: invokevirtual com/larpclient/loader/features/q3/q.G (Lnet/minecraft/client/Minecraft;)V
      // 198: bipush 1
      // 199: ireturn
      // 19a: iload 3
      // 19b: iload 6
      // 19d: ifne 1b3
      // 1a0: bipush 9
      // 1a2: if_icmplt 1a7
      // 1a5: bipush 0
      // 1a6: ireturn
      // 1a7: aload 0
      // 1a8: getfield com/larpclient/loader/features/q3/i_.m Lcom/larpclient/loader/features/q3/q;
      // 1ab: aload 1
      // 1ac: aload 7
      // 1ae: bipush 0
      // 1af: iload 3
      // 1b0: invokevirtual com/larpclient/loader/features/q3/q.v (Lnet/minecraft/client/Minecraft;Lnet/minecraft/world/inventory/DispenserMenu;II)I
      // 1b3: istore 8
      // 1b5: iload 6
      // 1b7: ifne 1de
      // 1ba: iload 8
      // 1bc: iload 3
      // 1bd: if_icmpne 1c2
      // 1c0: bipush 0
      // 1c1: ireturn
      // 1c2: aload 0
      // 1c3: bipush 1
      // 1c4: putfield com/larpclient/loader/features/q3/i_.D Z
      // 1c7: aload 1
      // 1c8: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 1cb: iload 2
      // 1cc: iload 8
      // 1ce: iload 4
      // 1d0: aload 5
      // 1d2: aload 1
      // 1d3: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 1d6: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.handleContainerInput (IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V
      // 1d9: aload 0
      // 1da: bipush 0
      // 1db: putfield com/larpclient/loader/features/q3/i_.D Z
      // 1de: goto 1eb
      // 1e1: astore 11
      // 1e3: aload 0
      // 1e4: bipush 0
      // 1e5: putfield com/larpclient/loader/features/q3/i_.D Z
      // 1e8: aload 11
      // 1ea: athrow
      // 1eb: bipush 1
      // 1ec: ireturn
      // try (129 -> 170): 174 null
      // try (174 -> 175): 174 null
      // try (211 -> 220): 224 null
      // try (224 -> 225): 224 null
   }
}
