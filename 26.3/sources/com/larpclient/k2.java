package com.larpclient;

import com.larpclient.loader.n8;
import com.larpclient.module.Module;
import com.larpclient.module.vd;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSetPlayerInventoryPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public final class k2 {
   private k2() {
   }

   private static n8 W() {
      return vd.d();
   }

   public static void T() {
      int var10000 = kt.z;
      n8 var1 = W();
      int var0 = var10000;
      n8 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.drain();
   }

   public static boolean M() {
      int var10000 = kt.z;
      n8 var1 = W();
      int var0 = var10000;
      n8 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.inventoryOwned();
      return var0 != 0 ? var3 : var3;
   }

   public static void f(Minecraft var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.endTick(var0);
   }

   public static ItemStack[] R(ArmorStand var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.standArmor(var0);
   }

   public static ItemStack[] H() {
      int var10000 = kt.z;
      n8 var1 = W();
      int var0 = var10000;
      n8 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return null;
         }

         var2 = var1;
      }

      return var2.playerArmor();
   }

   public static ItemStack s(Entity var0, ItemStack var1) {
      int var10000 = kt.z;
      n8 var3 = W();
      int var2 = var10000;
      n8 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return var1;
         }

         var4 = var3;
      }

      return var4.entityCardVisual(var0, var1);
   }

   public static ItemStack K(ItemEntity var0, ItemStack var1) {
      int var10000 = kt.z;
      n8 var3 = W();
      int var2 = var10000;
      n8 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return var1;
         }

         var4 = var3;
      }

      return var4.itemEntityVisual(var0, var1);
   }

   public static ItemStack K(LivingEntity var0, ItemStack var1) {
      int var10000 = kt.z;
      n8 var3 = W();
      int var2 = var10000;
      n8 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return var1;
         }

         var4 = var3;
      }

      return var4.livingVisual(var0, var1);
   }

   public static ItemStack N(Entity var0, ItemStack var1) {
      int var10000 = kt.z;
      n8 var3 = W();
      int var2 = var10000;
      n8 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return var1;
         }

         var4 = var3;
      }

      return var4.nonLivingVisual(var0, var1);
   }

   public static ItemStack d(ItemFrame var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.frameVisual(var0);
   }

   public static void g(ItemFrame var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.frameItemChanged(var0);
   }

   public static void f(k3 var0, ItemStack var1) {
      int var10000 = kt.z;
      n8 var3 = W();
      int var2 = var10000;
      n8 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.beforeHandsDraw(var0, var1);
   }

   public static ItemStack z(ItemStack var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return var0;
         }

         var3 = var2;
      }

      return var3.heldVisual(var0);
   }

   public static ItemStack J(ItemStack var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return var0;
         }

         var3 = var2;
      }

      return var3.guiVisual(var0);
   }

   public static ItemStack t(ItemStack var0, Player var1, int var2) {
      int var10000 = kt.z;
      n8 var4 = W();
      int var3 = var10000;
      n8 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return var0;
         }

         var5 = var4;
      }

      return var5.hotbarVisual(var0, var1, var2);
   }

   public static ItemStack T(ItemStack var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.heldNameVisual(var0);
   }

   public static ItemStack I(ItemStack var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return var0;
         }

         var3 = var2;
      }

      return var3.selectedItemVisual(var0);
   }

   public static Integer K() {
      int var10000 = kt.z;
      n8 var1 = W();
      int var0 = var10000;
      n8 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return null;
         }

         var2 = var1;
      }

      return var2.hotbarSelection();
   }

   public static boolean r() {
      int var10000 = kt.z;
      n8 var1 = W();
      int var0 = var10000;
      n8 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.swapFreezing();
      return var0 != 0 ? var3 : var3;
   }

   public static boolean b(ItemStack var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return true;
         }

         var3 = var2;
      }

      boolean var4 = var3.hotbarBobAllowed(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static boolean J$Z(ItemStack var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return true;
         }

         var3 = var2;
      }

      boolean var4 = var3.dealBobAllowed(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static String s(ItemStack var0, String var1) {
      int var2;
      label32: {
         int var10000 = kt.z;
         n8 var3 = W();
         var2 = var10000;
         n8 var5 = var3;
         if (var2 == 0) {
            if (var3 == null) {
               break label32;
            }

            var5 = var3;
         }

         var1 = var5.overlayText(var0, var1);
      }

      label26: {
         int var4 = var0.getCount();
         int var6 = var4;
         if (var2 == 0) {
            if (var4 <= 1) {
               break label26;
            }

            var6 = var4;
         }

         var1 = String.valueOf(var6);
      }

      if (var2 != 0) {
         Module.Z = !Module.Z;
      }

      return var1;
   }

   public static ItemStack e(Slot var0, ItemStack var1) {
      int var10000 = kt.z;
      n8 var3 = W();
      int var2 = var10000;
      n8 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return var1;
         }

         var4 = var3;
      }

      return var4.inventorySlotVisual(var0, var1);
   }

   public static ItemStack r(Slot var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.containerCardVisual(var0);
   }

   public static ItemStack S(AbstractContainerMenu var0, Slot var1) {
      int var10000 = kt.z;
      n8 var3 = W();
      int var2 = var10000;
      n8 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return null;
         }

         var4 = var3;
      }

      return var4.slotOverride(var0, var1);
   }

   public static int q() {
      int var10000 = kt.z;
      n8 var1 = W();
      int var0 = var10000;
      n8 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return -1;
         }

         var2 = var1;
      }

      return var2.protectedRodSlot();
   }

   public static void y(ItemStack var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.addRodPhantom(var0);
   }

   public static boolean M(AbstractContainerMenu var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.hidesCursor(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static ItemStack B(ItemStack var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return var0;
         }

         var3 = var2;
      }

      return var3.carriedVisual(var0);
   }

   public static ItemStack k(AbstractContainerMenu var0, Slot var1) {
      int var10000 = kt.z;
      n8 var3 = W();
      int var2 = var10000;
      n8 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return null;
         }

         var4 = var3;
      }

      return var4.tooltipProjection(var0, var1);
   }

   public static ItemStack T(AbstractContainerMenu var0, Slot var1, ItemStack var2) {
      int var10000 = kt.z;
      n8 var4 = W();
      int var3 = var10000;
      n8 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return null;
         }

         var5 = var4;
      }

      return var5.tooltipVisual(var0, var1, var2);
   }

   public static boolean U(AbstractContainerScreen<?> var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.screenClose(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static void d(AbstractContainerMenu var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.containerInit(var0);
   }

   public static boolean V() {
      int var10000 = kt.z;
      n8 var1 = W();
      int var0 = var10000;
      n8 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.openInventory();
      return var0 != 0 ? var3 : var3;
   }

   public static boolean x(AbstractContainerMenu var0, Slot var1, ContainerInput var2) {
      int var10000 = kt.z;
      n8 var4 = W();
      int var3 = var10000;
      n8 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return false;
         }

         var5 = var4;
      }

      boolean var6 = var5.slotClick(var0, var1, var2);
      return var3 != 0 ? var6 : var6;
   }

   public static void W(AbstractContainerMenu var0, Slot var1, ContainerInput var2) {
      int var10000 = kt.z;
      n8 var4 = W();
      int var3 = var10000;
      n8 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.cloneSlot(var0, var1, var2);
   }

   public static boolean u(int var0, int var1, int var2, ContainerInput var3, Player var4) {
      int var10000 = kt.z;
      n8 var6 = W();
      int var5 = var10000;
      n8 var7 = var6;
      if (var5 == 0) {
         if (var6 == null) {
            return false;
         }

         var7 = var6;
      }

      boolean var8 = var7.containerInput(var0, var1, var2, var3, var4);
      return var5 != 0 ? var8 : var8;
   }

   public static void s() {
      int var10000 = kt.z;
      n8 var1 = W();
      int var0 = var10000;
      n8 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.afterContainerInput();
   }

   public static Integer m(AbstractContainerMenu var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.clickRevision(var0);
   }

   public static int z(int var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return var0;
         }

         var3 = var2;
      }

      return var3.selectSlot(var0);
   }

   public static int X(int var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return -1;
         }

         var3 = var2;
      }

      return var3.rodRedirect(var0);
   }

   public static void a() {
      int var10000 = kt.z;
      n8 var1 = W();
      int var0 = var10000;
      n8 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.preferHeld();
   }

   public static void X$V(int var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.manualCardDrop(var0);
   }

   public static boolean h() {
      int var10000 = kt.z;
      n8 var1 = W();
      int var0 = var10000;
      n8 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.blocksDrop();
      return var0 != 0 ? var3 : var3;
   }

   public static boolean N(boolean var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.blocksCardDrop(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static boolean L(boolean var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.dropArrow(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static boolean K$Z() {
      int var10000 = kt.z;
      n8 var1 = W();
      int var0 = var10000;
      n8 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.swapHands();
      return var0 != 0 ? var3 : var3;
   }

   public static void z() {
      int var10000 = kt.z;
      n8 var1 = W();
      int var0 = var10000;
      n8 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.closeCursor();
   }

   public static InteractionResult W(Player var0, InteractionHand var1) {
      int var10000 = kt.z;
      n8 var3 = W();
      int var2 = var10000;
      n8 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return null;
         }

         var4 = var3;
      }

      return var4.useItem(var0, var1);
   }

   public static InteractionResult B(LocalPlayer var0, InteractionHand var1, BlockHitResult var2) {
      int var10000 = kt.z;
      n8 var4 = W();
      int var3 = var10000;
      n8 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return null;
         }

         var5 = var4;
      }

      return var5.useItemOn(var0, var1, var2);
   }

   public static boolean d() {
      int var10000 = kt.z;
      n8 var1 = W();
      int var0 = var10000;
      n8 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.gateUse();
      return var0 != 0 ? var3 : var3;
   }

   public static InteractionResult C(Player var0, Entity var1, InteractionHand var2) {
      int var10000 = kt.z;
      n8 var4 = W();
      int var3 = var10000;
      n8 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return null;
         }

         var5 = var4;
      }

      return var5.interact(var0, var1, var2);
   }

   public static void i(Entity var0, InteractionHand var1, InteractionResult var2) {
      int var10000 = kt.z;
      n8 var4 = W();
      int var3 = var10000;
      n8 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.afterInteract(var0, var1, var2);
   }

   public static boolean C(InteractionHand var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.deniesEntityUse(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static boolean B(Player var0, Entity var1) {
      int var10000 = kt.z;
      n8 var3 = W();
      int var2 = var10000;
      n8 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.attack(var0, var1);
      return var2 != 0 ? var5 : var5;
   }

   public static EntityHitResult k(EntityHitResult var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return var0;
         }

         var3 = var2;
      }

      return var3.armorHit(var0);
   }

   public static float f(LocalPlayer var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return var0.getYRot();
         }

         var3 = var2;
      }

      return var3.openingYaw(var0);
   }

   public static float R(LocalPlayer var0) {
      int var1;
      float var5;
      label18: {
         int var10000 = kt.z;
         n8 var2 = W();
         var1 = var10000;
         n8 var4 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               var5 = var0.getXRot();
               break label18;
            }

            var4 = var2;
         }

         var5 = var4.openingPitch(var0);
      }

      if (Module.Z) {
         kt.z = ++var1;
      }

      return var5;
   }

   public static void s(LocalPlayer var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.afterMovement(var0);
   }

   public static void h(ClientboundLevelEventPacket var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.levelEvent(var0);
   }

   public static void x(BlockPos var0, BlockState var1) {
      int var10000 = kt.z;
      n8 var3 = W();
      int var2 = var10000;
      n8 var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.blockUpdate(var0, var1);
   }

   public static void X(ClientboundSectionBlocksUpdatePacket var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.sectionUpdate(var0);
   }

   public static void Y(int var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.serverClose(var0);
   }

   public static void M(ClientboundContainerSetContentPacket var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.containerContent(var0);
   }

   public static void E(ItemStack var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.serverCursor(var0);
   }

   public static void e(ClientboundSetPlayerInventoryPacket var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.playerInventorySlot(var0);
   }

   public static void u(ClientboundContainerSetSlotPacket var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.containerSlot(var0);
   }

   public static void o(ClientboundTakeItemEntityPacket var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.takeItemEntity(var0);
   }

   public static boolean L(ClientboundSoundPacket var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.muteSound(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static void X() {
      int var10000 = kt.z;
      n8 var1 = W();
      int var0 = var10000;
      n8 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.screenOpened();
   }

   public static void O(int var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.blockChangedAck(var0);
   }

   public static boolean R(ClientboundOpenScreenPacket var0) {
      int var10000 = kt.z;
      n8 var2 = W();
      int var1 = var10000;
      n8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.suppressOpenScreen(var0);
      return var1 != 0 ? var4 : var4;
   }
}
