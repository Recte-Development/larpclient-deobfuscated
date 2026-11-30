package com.larpclient.loader.features.q3;

import com.larpclient.ag;
import com.larpclient.gw;
import com.larpclient.he;
import com.larpclient.loader.n7;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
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

public final class rk implements n7 {
   private static  String[] a;
   private static  String[] b;

   private static iq T() {
      return iq.N();
   }

   public void enable() {
      T().N();
   }

   public void tick(Minecraft var1) {
      iu.I();
      T().N();
      rb.I(var1);
      i8.j();
      g.P();
      com.larpclient.loader.features.q3.a.x();
      re.B();
      h.R().c();
   }

   public void release() {
      rb.I();
      T().V();
      g.t();
      re.p();
      com.larpclient.loader.features.q3.a.O();
   }

   public boolean active() {
      return T().u();
   }

   public BlockState terrainState(BlockPos var1, BlockState var2) {
      return T().F(var1, T().T(var1, var2));
   }

   public BlockState terrainState(long var1, BlockState var3) {
      iq var4 = T();
      return var4.y(var1, var4.S(var1, var3));
   }

   public BlockState worldState(BlockPos var1, BlockState var2) {
      return T().T(var1, var2);
   }

   public SpawnerBlockEntity fakeBlockEntity(Level var1, BlockPos var2) {
      return T().F(var1, var2);
   }

   public Collection<SpawnerBlockEntity> fakeBlockEntities(Level var1) {
      return T().t(var1);
   }

   public Collection<SpawnerBlockEntity> fakeBlockEntitiesNear(Level var1, Vec3 var2, int var3) {
      return T().q(var1, var2, var3);
   }

   public void recordRenderWork(int var1, int var2) {
      T().q(var1, var2);
   }

   public boolean rendersSpawner(BlockPos var1) {
      return T().V(var1);
   }

   public void chunkLoaded(LevelChunk var1, Collection<BlockPos> var2) {
      T().D(var1, var2);
   }

   public void predictPlacement(BlockPos var1, BlockState var2) {
      T().c(var1, var2);
   }

   public void trackWorldState(BlockPos var1, BlockState var2) {
      T().P(var1, var2);
   }

   public he pileSound(BlockPos var1, SoundEvent var2, float var3, float var4) {
      com.larpclient.loader.features.q3.iq.p var5 = T().y(var1, var2, var3, var4);
      return var5 == null ? null : new he(var5.event(), var5.volume(), var5.pitch());
   }

   public BlockState miningState(Level var1, BlockPos var2, BlockState var3) {
      return T().J(var1, var2, var3);
   }

   public ItemStack displayStack(ItemStack var1) {
      return T().x(var1);
   }

   public ItemStack modelStack(ItemStack var1) {
      return i1.v(var1);
   }

   public boolean spoofs(ItemStack var1) {
      return T().I(var1);
   }

   public Component spawnerName(ItemStack var1) {
      return T().W(var1);
   }

   public boolean showsGlint() {
      return T().F();
   }

   public List<Component> spoofedLore(ItemStack var1, boolean var2, boolean var3) {
      return T().B(var1, var2, var3);
   }

   public boolean spoofsContainerWorth(ItemStack var1) {
      return T().T(var1);
   }

   public List<Component> containerWorthTooltip(ItemStack var1, boolean var2) {
      return T().p(var1, var2);
   }

   public long itemWorth(ItemStack var1) {
      return T().v(var1);
   }

   public Component preciseWorthLore(long var1) {
      return T().R(var1);
   }

   public boolean auctionHouseItem(ItemStack var1) {
      return i1.g(var1);
   }

   public boolean sellButton(ItemStack var1) {
      return i1.d(var1);
   }

   public long sellValue() {
      return i1.a();
   }

   public void showSellFeedback(long var1) {
      com.larpclient.loader.features.q3.a.o(var1);
   }

   public ItemStack observeDisplayCopy(ItemStack var1, ItemStack var2) {
      return T().f(var1, var2);
   }

   public boolean suppressesGroundItem(ItemEntity var1) {
      return T().r(var1);
   }

   public boolean hidesItemDrop(ItemEntity var1) {
      return T().T(var1);
   }

   public void protectRealDrop(ItemEntity var1) {
      i8.d(var1);
   }

   public void expectRealPickup(ItemStack var1, int var2) {
      iu.f(var1, var2);
   }

   public boolean visualInventory() {
      return g.d();
   }

   public void selectVisual(int var1) {
      g.U(var1);
   }

   public int visualSelected(int var1) {
      return g.j(var1);
   }

   public int actualSlot(int var1) {
      return g.Y(var1);
   }

   public ItemStack previewStack(int var1, ItemStack var2) {
      return g.H(var1, var2);
   }

   public Slot displaySlot(AbstractContainerMenu var1, Slot var2) {
      return g.s(var1, var2);
   }

   public Slot inputSlot(AbstractContainerMenu var1, Slot var2, Set<Slot> var3) {
      return g.e(var1, var2, var3);
   }

   public boolean blockedSlot(Slot var1) {
      return g.e(var1);
   }

   public boolean cardSwapActive() {
      return g.s();
   }

   public Slot unwrapCreativeSlot(Slot var1) {
      return g.n(var1);
   }

   public boolean isDisplaySlot(Slot var1) {
      return var1 instanceof g.w;
   }

   public void swapWithVisualHotbar(AbstractContainerMenu var1, Slot var2, int var3) {
      g.z(var1, var2, var3);
   }

   public void pin(Slot var1) {
      g.a(var1);
   }

   public boolean reservedSlot(int var1) {
      return T().s(var1);
   }

   public boolean transactionBusy() {
      return ra.L();
   }

   public boolean pickupSurplus(AbstractContainerMenu var1, Slot var2, int var3) {
      return T().k(var1, var2, var3);
   }

   public boolean collectTouchesReservation(ItemStack var1) {
      return T().D(var1);
   }

   public boolean allowInput(int var1, int var2, int var3, ContainerInput var4) {
      return T().S(var1, var2, var3, var4);
   }

   public boolean allowInput(AbstractContainerMenu var1, int var2, int var3, ContainerInput var4) {
      return T().i(var1, var2, var3, var4);
   }

   public void withRevealedInventory(Runnable var1) {
      T().a(var1);
   }

   public void noteBoneQuickMove(Slot var1) {
      T().Z(var1);
   }

   public void keepBoneSlotVisible(int var1) {
      T().s(var1);
   }

   public void noteBonePlacement(AbstractContainerMenu var1, Slot var2) {
      T().H(var1, var2);
   }

   public void afterInventoryPacket() {
      T().h();
      ra.U();
      T().E();
      rb.W();
      iu.I();
   }

   public boolean keepsPlacementHand(InteractionHand var1) {
      return T().W(var1);
   }

   public boolean isMinedSpawner(BlockPos var1) {
      return T().p(var1);
   }

   public boolean isPlacementPending(BlockPos var1) {
      return T().x(var1);
   }

   public boolean attackBlock(BlockPos var1) {
      return T().R(var1);
   }

   public boolean miningProgress(BlockPos var1, Direction var2) {
      return T().E(var1, var2);
   }

   public boolean addToPile(BlockPos var1, ItemStack var2, int var3, boolean var4) {
      return T().R(var1, var2, var3, var4);
   }

   public void openSpawnerGui(BlockPos var1) {
      T().R(var1);
   }

   public void showStackingPreview(BlockPos var1) {
      T().p(var1);
   }

   public ag backingKind(Item var1) {
      return T().k(var1);
   }

   public void protectRealPlacement(BlockPos var1) {
      T().s(var1);
   }

   public void preparePlacement(BlockPos var1, ItemStack var2, int var3, boolean var4) {
      T().Q(var1, var2, var3, var4);
   }

   public void finishPredictedPlacements() {
      T().j();
   }

   public void noteSinglePlacement(InteractionHand var1) {
      T().G(var1);
   }

   public void notePredictedBreak(BlockPos var1) {
      T().P(var1);
   }

   public boolean ownsScreen(Screen var1) {
      boolean var2 = iq.Mk;
      boolean var10000 = var1 instanceof ia;
      if (!var2) {
         if (!var10000) {
            var10000 = var1 instanceof i5;
            if (var2) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public void sellScreenClosed(Component var1, AbstractContainerMenu var2) {
      T().P(var1, var2);
   }

   public void observeChat(Component var1) {
      h.R().a(var1);
   }

   public boolean hidesServerFeedback(Component var1, boolean var2) {
      boolean var3 = iq.Mk;
      boolean var10000 = rb.D(var1, var2);
      if (!var3) {
         if (!var10000) {
            var10000 = com.larpclient.loader.features.q3.a.S(var1, var2);
            if (var3) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public boolean opensSilentShop(ClientboundOpenScreenPacket var1) {
      return rb.V(var1);
   }

   public boolean quietShop() {
      return rb.P();
   }

   public void close() {
      try {
         this.release();
      } catch (RuntimeException var2) {
         gw.F("FakeSpawner", "Disguise cleanup failed at release; saved piles retained", var2);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
