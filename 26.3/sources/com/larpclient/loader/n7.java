package com.larpclient.loader;

import com.larpclient.ag;
import com.larpclient.he;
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

public interface n7 extends AutoCloseable {
   void enable();

   void tick(Minecraft var1);

   void release();

   boolean active();

   BlockState terrainState(BlockPos var1, BlockState var2);

   BlockState terrainState(long var1, BlockState var3);

   BlockState worldState(BlockPos var1, BlockState var2);

   SpawnerBlockEntity fakeBlockEntity(Level var1, BlockPos var2);

   Collection<SpawnerBlockEntity> fakeBlockEntities(Level var1);

   Collection<SpawnerBlockEntity> fakeBlockEntitiesNear(Level var1, Vec3 var2, int var3);

   void recordRenderWork(int var1, int var2);

   boolean rendersSpawner(BlockPos var1);

   void chunkLoaded(LevelChunk var1, Collection<BlockPos> var2);

   void predictPlacement(BlockPos var1, BlockState var2);

   void trackWorldState(BlockPos var1, BlockState var2);

   he pileSound(BlockPos var1, SoundEvent var2, float var3, float var4);

   BlockState miningState(Level var1, BlockPos var2, BlockState var3);

   ItemStack displayStack(ItemStack var1);

   ItemStack modelStack(ItemStack var1);

   boolean spoofs(ItemStack var1);

   Component spawnerName(ItemStack var1);

   boolean showsGlint();

   List<Component> spoofedLore(ItemStack var1, boolean var2, boolean var3);

   boolean spoofsContainerWorth(ItemStack var1);

   List<Component> containerWorthTooltip(ItemStack var1, boolean var2);

   long itemWorth(ItemStack var1);

   Component preciseWorthLore(long var1);

   boolean auctionHouseItem(ItemStack var1);

   boolean sellButton(ItemStack var1);

   long sellValue();

   void showSellFeedback(long var1);

   ItemStack observeDisplayCopy(ItemStack var1, ItemStack var2);

   boolean suppressesGroundItem(ItemEntity var1);

   boolean hidesItemDrop(ItemEntity var1);

   void protectRealDrop(ItemEntity var1);

   void expectRealPickup(ItemStack var1, int var2);

   boolean visualInventory();

   void selectVisual(int var1);

   int visualSelected(int var1);

   int actualSlot(int var1);

   ItemStack previewStack(int var1, ItemStack var2);

   Slot displaySlot(AbstractContainerMenu var1, Slot var2);

   Slot inputSlot(AbstractContainerMenu var1, Slot var2, Set<Slot> var3);

   boolean blockedSlot(Slot var1);

   boolean cardSwapActive();

   Slot unwrapCreativeSlot(Slot var1);

   boolean isDisplaySlot(Slot var1);

   void swapWithVisualHotbar(AbstractContainerMenu var1, Slot var2, int var3);

   void pin(Slot var1);

   boolean reservedSlot(int var1);

   boolean transactionBusy();

   boolean pickupSurplus(AbstractContainerMenu var1, Slot var2, int var3);

   boolean collectTouchesReservation(ItemStack var1);

   boolean allowInput(int var1, int var2, int var3, ContainerInput var4);

   boolean allowInput(AbstractContainerMenu var1, int var2, int var3, ContainerInput var4);

   void withRevealedInventory(Runnable var1);

   void noteBoneQuickMove(Slot var1);

   void keepBoneSlotVisible(int var1);

   void noteBonePlacement(AbstractContainerMenu var1, Slot var2);

   void afterInventoryPacket();

   boolean keepsPlacementHand(InteractionHand var1);

   boolean isMinedSpawner(BlockPos var1);

   boolean isPlacementPending(BlockPos var1);

   boolean attackBlock(BlockPos var1);

   boolean miningProgress(BlockPos var1, Direction var2);

   boolean addToPile(BlockPos var1, ItemStack var2, int var3, boolean var4);

   void openSpawnerGui(BlockPos var1);

   void showStackingPreview(BlockPos var1);

   ag backingKind(Item var1);

   void protectRealPlacement(BlockPos var1);

   void preparePlacement(BlockPos var1, ItemStack var2, int var3, boolean var4);

   void finishPredictedPlacements();

   void noteSinglePlacement(InteractionHand var1);

   void notePredictedBreak(BlockPos var1);

   boolean ownsScreen(Screen var1);

   void sellScreenClosed(Component var1, AbstractContainerMenu var2);

   void observeChat(Component var1);

   boolean hidesServerFeedback(Component var1, boolean var2);

   boolean opensSilentShop(ClientboundOpenScreenPacket var1);

   boolean quietShop();

   @Override
   void close();
}
