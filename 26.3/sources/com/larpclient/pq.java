package com.larpclient;

import com.larpclient.loader.n7;
import com.larpclient.module.w9;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.Vec3;

public final class pq {
   public static int t;

   private pq() {
   }

   private static n7 y() {
      return w9.j();
   }

   public static boolean p() {
      int var10000 = t;
      n7 var1 = y();
      int var0 = var10000;
      n7 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.active();
      return var0 != 0 ? var3 : var3;
   }

   public static BlockState z(BlockPos var0, BlockState var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return var1;
         }

         var4 = var3;
      }

      return var4.terrainState(var0, var1);
   }

   public static BlockState p(long var0, BlockState var2) {
      int var10000 = t;
      n7 var4 = y();
      int var3 = var10000;
      n7 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return var2;
         }

         var5 = var4;
      }

      return var5.terrainState(var0, var2);
   }

   public static BlockState Y(BlockPos var0, BlockState var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return var1;
         }

         var4 = var3;
      }

      return var4.worldState(var0, var1);
   }

   public static SpawnerBlockEntity G(Level var0, BlockPos var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return null;
         }

         var4 = var3;
      }

      return var4.fakeBlockEntity(var0, var1);
   }

   public static Collection<SpawnerBlockEntity> J(Level var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return List.of();
         }

         var3 = var2;
      }

      return var3.fakeBlockEntities(var0);
   }

   public static Collection<SpawnerBlockEntity> l(Level var0, Vec3 var1, int var2) {
      int var10000 = t;
      n7 var4 = y();
      int var3 = var10000;
      n7 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return List.of();
         }

         var5 = var4;
      }

      return var5.fakeBlockEntitiesNear(var0, var1, var2);
   }

   public static void I(int var0, int var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.recordRenderWork(var0, var1);
   }

   public static boolean J(BlockPos var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.rendersSpawner(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static void h(LevelChunk var0, Collection<BlockPos> var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.chunkLoaded(var0, var1);
   }

   public static void Z(BlockPos var0, BlockState var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.predictPlacement(var0, var1);
   }

   public static void O(BlockPos var0, BlockState var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.trackWorldState(var0, var1);
   }

   public static he v(BlockPos var0, SoundEvent var1, float var2, float var3) {
      int var10000 = t;
      n7 var5 = y();
      int var4 = var10000;
      n7 var6 = var5;
      if (var4 == 0) {
         if (var5 == null) {
            return null;
         }

         var6 = var5;
      }

      return var6.pileSound(var0, var1, var2, var3);
   }

   public static BlockState P(Level var0, BlockPos var1, BlockState var2) {
      int var10000 = t;
      n7 var4 = y();
      int var3 = var10000;
      n7 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return var2;
         }

         var5 = var4;
      }

      return var5.miningState(var0, var1, var2);
   }

   public static ItemStack A(ItemStack var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return var0;
         }

         var3 = var2;
      }

      return var3.displayStack(var0);
   }

   public static ItemStack T(ItemStack var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return var0;
         }

         var3 = var2;
      }

      return var3.modelStack(var0);
   }

   public static boolean v(ItemStack var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.spoofs(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static Component L(ItemStack var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return Component.empty();
         }

         var3 = var2;
      }

      return var3.spawnerName(var0);
   }

   public static boolean H() {
      int var10000 = t;
      n7 var1 = y();
      int var0 = var10000;
      n7 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.showsGlint();
      return var0 != 0 ? var3 : var3;
   }

   public static List<Component> Q(ItemStack var0, boolean var1, boolean var2) {
      int var10000 = t;
      n7 var4 = y();
      int var3 = var10000;
      n7 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return List.of();
         }

         var5 = var4;
      }

      return var5.spoofedLore(var0, var1, var2);
   }

   public static boolean L$Z(ItemStack var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.spoofsContainerWorth(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static List<Component> E(ItemStack var0, boolean var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return List.of();
         }

         var4 = var3;
      }

      return var4.containerWorthTooltip(var0, var1);
   }

   public static long Q(ItemStack var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return 0L;
         }

         var3 = var2;
      }

      return var3.itemWorth(var0);
   }

   public static Component K(long var0) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return Component.empty();
         }

         var4 = var3;
      }

      return var4.preciseWorthLore(var0);
   }

   public static boolean f(ItemStack var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return b_.s(var0);
         }

         var3 = var2;
      }

      return var3.auctionHouseItem(var0);
   }

   public static boolean j(ItemStack var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.sellButton(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static long a() {
      int var10000 = t;
      n7 var1 = y();
      int var0 = var10000;
      n7 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return 0L;
         }

         var2 = var1;
      }

      return var2.sellValue();
   }

   public static void y(long var0) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.showSellFeedback(var0);
   }

   public static ItemStack j(ItemStack var0, ItemStack var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return var1;
         }

         var4 = var3;
      }

      return var4.observeDisplayCopy(var0, var1);
   }

   public static boolean I(ItemEntity var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.suppressesGroundItem(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static boolean r(ItemEntity var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.hidesItemDrop(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static void U(ItemEntity var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.protectRealDrop(var0);
   }

   public static void d(ItemStack var0, int var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.expectRealPickup(var0, var1);
   }

   public static boolean E() {
      int var10000 = t;
      n7 var1 = y();
      int var0 = var10000;
      n7 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.visualInventory();
      return var0 != 0 ? var3 : var3;
   }

   public static void L(int var0) {
      int var1 = t;
      n7 var2 = y();
      if (var1 == 0) {
         if (var2 == null) {
            LocalPlayer var3 = Minecraft.getInstance().player;
            LocalPlayer var10000 = var3;
            if (var1 == 0) {
               if (var3 == null) {
                  return;
               }

               var10000 = var3;
            }

            var10000.getInventory().setSelectedSlot(var0);
            return;
         }

         var2.selectVisual(var0);
      }
   }

   public static int k(int var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return var0;
         }

         var3 = var2;
      }

      return var3.visualSelected(var0);
   }

   public static int c(int var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return var0;
         }

         var3 = var2;
      }

      return var3.actualSlot(var0);
   }

   public static ItemStack Q(int var0, ItemStack var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return var1;
         }

         var4 = var3;
      }

      return var4.previewStack(var0, var1);
   }

   public static Slot s(AbstractContainerMenu var0, Slot var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return var1;
         }

         var4 = var3;
      }

      return var4.displaySlot(var0, var1);
   }

   public static Slot x(AbstractContainerMenu var0, Slot var1, Set<Slot> var2) {
      int var10000 = t;
      n7 var4 = y();
      int var3 = var10000;
      n7 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return var1;
         }

         var5 = var4;
      }

      return var5.inputSlot(var0, var1, var2);
   }

   public static boolean x(Slot var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.blockedSlot(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static boolean n() {
      int var10000 = t;
      n7 var1 = y();
      int var0 = var10000;
      n7 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.cardSwapActive();
      return var0 != 0 ? var3 : var3;
   }

   public static Slot z(Slot var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var4 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            Slot var5 = var0;
            if (var1 == 0) {
               if (!(MinecraftPrivateAccess.isCreativeSlotWrapper(var0))) {
                  return var0;
               }

               var5 = var0;
            }

            Slot var3 = MinecraftPrivateAccess.unwrapCreativeSlot(var5);
            return var3;
         }

         var4 = var2;
      }

      return var4.unwrapCreativeSlot(var0);
   }

   public static boolean H(Slot var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.isDisplaySlot(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static void o(AbstractContainerMenu var0, Slot var1, int var2) {
      int var10000 = t;
      n7 var4 = y();
      int var3 = var10000;
      n7 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.swapWithVisualHotbar(var0, var1, var2);
   }

   public static void l(Slot var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.pin(var0);
   }

   public static boolean f(int var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.reservedSlot(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static boolean d() {
      int var10000 = t;
      n7 var1 = y();
      int var0 = var10000;
      n7 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.transactionBusy();
      return var0 != 0 ? var3 : var3;
   }

   public static boolean D(AbstractContainerMenu var0, Slot var1, int var2) {
      int var10000 = t;
      n7 var4 = y();
      int var3 = var10000;
      n7 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return false;
         }

         var5 = var4;
      }

      boolean var6 = var5.pickupSurplus(var0, var1, var2);
      return var3 != 0 ? var6 : var6;
   }

   public static boolean R(ItemStack var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.collectTouchesReservation(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static boolean z(int var0, int var1, int var2, ContainerInput var3) {
      int var10000 = t;
      n7 var5 = y();
      int var4 = var10000;
      n7 var6 = var5;
      if (var4 == 0) {
         if (var5 == null) {
            return true;
         }

         var6 = var5;
      }

      boolean var7 = var6.allowInput(var0, var1, var2, var3);
      return var4 != 0 ? var7 : var7;
   }

   public static boolean K(AbstractContainerMenu var0, int var1, int var2, ContainerInput var3) {
      int var10000 = t;
      n7 var5 = y();
      int var4 = var10000;
      n7 var6 = var5;
      if (var4 == 0) {
         if (var5 == null) {
            return true;
         }

         var6 = var5;
      }

      boolean var7 = var6.allowInput(var0, var1, var2, var3);
      return var4 != 0 ? var7 : var7;
   }

   public static void x(Runnable var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            var0.run();
            if (var1 == 0) {
               return;
            }
         }

         var3 = var2;
      }

      var3.withRevealedInventory(var0);
   }

   public static void T(Slot var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.noteBoneQuickMove(var0);
   }

   public static void G(int var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.keepBoneSlotVisible(var0);
   }

   public static void i(AbstractContainerMenu var0, Slot var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.noteBonePlacement(var0, var1);
   }

   public static void K() {
      int var10000 = t;
      n7 var1 = y();
      int var0 = var10000;
      n7 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.afterInventoryPacket();
   }

   public static boolean b(InteractionHand var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.keepsPlacementHand(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static boolean v(BlockPos var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.isMinedSpawner(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static boolean L(BlockPos var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.isPlacementPending(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static boolean H(BlockPos var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.attackBlock(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static boolean Z(BlockPos var0, Direction var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.miningProgress(var0, var1);
      return var2 != 0 ? var5 : var5;
   }

   public static boolean H(BlockPos var0, ItemStack var1, int var2, boolean var3) {
      int var10000 = t;
      n7 var5 = y();
      int var4 = var10000;
      n7 var6 = var5;
      if (var4 == 0) {
         if (var5 == null) {
            return false;
         }

         var6 = var5;
      }

      boolean var7 = var6.addToPile(var0, var1, var2, var3);
      return var4 != 0 ? var7 : var7;
   }

   public static void C(BlockPos var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.openSpawnerGui(var0);
   }

   public static void t(BlockPos var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.showStackingPreview(var0);
   }

   public static ag q(Item var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.backingKind(var0);
   }

   public static void F(BlockPos var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.protectRealPlacement(var0);
   }

   public static void n(BlockPos var0, ItemStack var1, int var2, boolean var3) {
      int var10000 = t;
      n7 var5 = y();
      int var4 = var10000;
      n7 var6 = var5;
      if (var4 == 0) {
         if (var5 == null) {
            return;
         }

         var6 = var5;
      }

      var6.preparePlacement(var0, var1, var2, var3);
   }

   public static void D() {
      int var10000 = t;
      n7 var1 = y();
      int var0 = var10000;
      n7 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.finishPredictedPlacements();
   }

   public static void J(InteractionHand var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.noteSinglePlacement(var0);
   }

   public static void y(BlockPos var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.notePredictedBreak(var0);
   }

   public static boolean P(Screen var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.ownsScreen(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static void K(Component var0, AbstractContainerMenu var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.sellScreenClosed(var0, var1);
   }

   public static void n(Component var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.observeChat(var0);
   }

   public static boolean S(Component var0, boolean var1) {
      int var10000 = t;
      n7 var3 = y();
      int var2 = var10000;
      n7 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.hidesServerFeedback(var0, var1);
      return var2 != 0 ? var5 : var5;
   }

   public static boolean u(ClientboundOpenScreenPacket var0) {
      int var10000 = t;
      n7 var2 = y();
      int var1 = var10000;
      n7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.opensSilentShop(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static boolean z() {
      int var10000 = t;
      n7 var1 = y();
      int var0 = var10000;
      n7 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.quietShop();
      return var0 != 0 ? var3 : var3;
   }
}
