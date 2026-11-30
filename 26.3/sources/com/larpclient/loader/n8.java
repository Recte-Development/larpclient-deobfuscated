package com.larpclient.loader;

import com.larpclient.k3;
import com.larpclient.kt;
import com.larpclient.qc;
import java.util.List;
import java.util.function.Consumer;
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

public interface n8 extends AutoCloseable {
   void init();

   void addListener(Consumer<qc> var1);

   void select(qc var1);

   void release();

   void panic();

   qc active();

   boolean suspended();

   void tick(Minecraft var1);

   void drain();

   boolean inventoryOwned();

   void endTick(Minecraft var1);

   void save();

   void stopping();

   String targetLabel(qc var1);

   String fromHand(qc var1);

   String assignTargeted(kt var1);

   String assign(BlockPos var1, kt var2);

   String unassign(BlockPos var1);

   String unassignTargeted();

   int assignedCount(kt var1);

   List<BlockPos> assignedPositions(kt var1);

   void resetTables();

   ItemStack[] standArmor(ArmorStand var1);

   ItemStack[] playerArmor();

   ItemStack entityCardVisual(Entity var1, ItemStack var2);

   ItemStack itemEntityVisual(ItemEntity var1, ItemStack var2);

   ItemStack livingVisual(LivingEntity var1, ItemStack var2);

   ItemStack nonLivingVisual(Entity var1, ItemStack var2);

   ItemStack frameVisual(ItemFrame var1);

   void frameItemChanged(ItemFrame var1);

   void beforeHandsDraw(k3 var1, ItemStack var2);

   ItemStack heldVisual(ItemStack var1);

   ItemStack guiVisual(ItemStack var1);

   ItemStack hotbarVisual(ItemStack var1, Player var2, int var3);

   ItemStack heldNameVisual(ItemStack var1);

   ItemStack selectedItemVisual(ItemStack var1);

   int hotbarSelection();

   boolean swapFreezing();

   boolean hotbarBobAllowed(ItemStack var1);

   boolean dealBobAllowed(ItemStack var1);

   String overlayText(ItemStack var1, String var2);

   ItemStack inventorySlotVisual(Slot var1, ItemStack var2);

   ItemStack containerCardVisual(Slot var1);

   ItemStack slotOverride(AbstractContainerMenu var1, Slot var2);

   int protectedRodSlot();

   void addRodPhantom(ItemStack var1);

   boolean hidesCursor(AbstractContainerMenu var1);

   ItemStack carriedVisual(ItemStack var1);

   ItemStack tooltipProjection(AbstractContainerMenu var1, Slot var2);

   ItemStack tooltipVisual(AbstractContainerMenu var1, Slot var2, ItemStack var3);

   boolean screenClose(AbstractContainerScreen<?> var1);

   void containerInit(AbstractContainerMenu var1);

   boolean openInventory();

   boolean slotClick(AbstractContainerMenu var1, Slot var2, ContainerInput var3);

   void cloneSlot(AbstractContainerMenu var1, Slot var2, ContainerInput var3);

   boolean containerInput(int var1, int var2, int var3, ContainerInput var4, Player var5);

   void afterContainerInput();

   int clickRevision(AbstractContainerMenu var1);

   int selectSlot(int var1);

   int rodRedirect(int var1);

   void preferHeld();

   void manualCardDrop(int var1);

   boolean blocksDrop();

   boolean blocksCardDrop(boolean var1);

   boolean dropArrow(boolean var1);

   boolean swapHands();

   void closeCursor();

   InteractionResult useItem(Player var1, InteractionHand var2);

   InteractionResult useItemOn(LocalPlayer var1, InteractionHand var2, BlockHitResult var3);

   boolean gateUse();

   InteractionResult interact(Player var1, Entity var2, InteractionHand var3);

   void afterInteract(Entity var1, InteractionHand var2, InteractionResult var3);

   boolean deniesEntityUse(InteractionHand var1);

   boolean attack(Player var1, Entity var2);

   EntityHitResult armorHit(EntityHitResult var1);

   float openingYaw(LocalPlayer var1);

   float openingPitch(LocalPlayer var1);

   void afterMovement(LocalPlayer var1);

   void levelEvent(ClientboundLevelEventPacket var1);

   void blockUpdate(BlockPos var1, BlockState var2);

   void sectionUpdate(ClientboundSectionBlocksUpdatePacket var1);

   void serverClose(int var1);

   void containerContent(ClientboundContainerSetContentPacket var1);

   void serverCursor(ItemStack var1);

   void playerInventorySlot(ClientboundSetPlayerInventoryPacket var1);

   void containerSlot(ClientboundContainerSetSlotPacket var1);

   void takeItemEntity(ClientboundTakeItemEntityPacket var1);

   boolean muteSound(ClientboundSoundPacket var1);

   void screenOpened();

   void blockChangedAck(int var1);

   boolean suppressOpenScreen(ClientboundOpenScreenPacket var1);

   @Override
   void close();
}
