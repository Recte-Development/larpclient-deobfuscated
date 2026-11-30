package com.larpclient.mixin.rig;

import com.larpclient.k2;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = AbstractContainerScreen.class, remap = false)
public class HandledScreenMixin {
   @Shadow
   protected int leftPos;
   @Shadow
   protected int topPos;
   @Shadow
   protected Slot hoveredSlot;
   @Shadow
   protected Set<Slot> quickCraftSlots;
   @Shadow
   protected boolean isQuickCrafting;
   @Shadow
   private int quickCraftingType;
   private boolean Y;
   private boolean K;

   @Shadow
   protected List<Component> getTooltipFromContainerItem(ItemStack var1) {
      throw new AssertionError();
   }

   @Inject(method = "onClose", at = @At("HEAD"), cancellable = true)
   private void larpRig$higherLowerSafeClose(CallbackInfo var1) {
      if (k2.U((AbstractContainerScreen<?>)this)) {
         var1.cancel();
      }
   }

   @ModifyVariable(method = "extractSlot", at = @At("STORE"), ordinal = 0)
   private ItemStack larpRig$projectMappedCard(ItemStack var1, GuiGraphicsExtractor var2, Slot var3, int var4, int var5) {
      return k2.e(var3, var1);
   }

   @Inject(method = "extractSlot", at = @At("HEAD"), cancellable = true)
   private void larpRig$beginBlackjackPlayerMapRender(GuiGraphicsExtractor var1, Slot var2, int var3, int var4, CallbackInfo var5) {
      if (var2 != null) {
         ItemStack var6 = k2.r(var2);
         if (var6 != null) {
            if (!var6.isEmpty()) {
               var1.item(var6, var2.x, var2.y);
               var1.itemDecorations(Minecraft.getInstance().font, var6, var2.x, var2.y);
            }

            var5.cancel();
            return;
         }

         int var7 = k2.q();
         boolean var8 = var2.container instanceof Inventory && var7 >= 0 && var2.getContainerSlot() == var7;
         if (var8) {
            boolean var9 = var3 - this.leftPos >= var2.x
               && var3 - this.leftPos < var2.x + 16
               && var4 - this.topPos >= var2.y
               && var4 - this.topPos < var2.y + 16;
            if (this.isQuickCrafting) {
               if (var9) {
                  this.K = true;
               }
            } else {
               this.K = false;
            }

            if (var9 || this.K) {
               ItemStack var10 = ((AbstractContainerScreen)this).getMenu().getCarried();
               if (!var10.isEmpty()) {
                  ItemStack var11 = this.x(var10);
                  var1.item(var11, var2.x, var2.y);
                  var1.itemDecorations(Minecraft.getInstance().font, var11, var2.x, var2.y);
                  var5.cancel();
                  return;
               }
            }
         }

         ItemStack var12 = k2.S(((AbstractContainerScreen)this).getMenu(), var2);
         if (var12 != null) {
            if (var12.isEmpty()) {
               var5.cancel();
               return;
            }

            var1.item(var12, var2.x, var2.y);
            var1.itemDecorations(Minecraft.getInstance().font, var12, var2.x, var2.y);
            var5.cancel();
         }
      }
   }

   @Inject(method = "mouseDragged", at = @At("TAIL"))
   private void larpRig$keepRodOutOfDragSet(MouseButtonEvent var1, double var2, double var4, CallbackInfoReturnable<Boolean> var6) {
      int var7 = k2.q();
      if (var7 >= 0 && !this.quickCraftSlots.isEmpty()) {
         this.quickCraftSlots.removeIf(var1x -> var1x.container instanceof Inventory && var1x.getContainerSlot() == var7);
      }
   }

   @Inject(method = "mouseReleased", at = @At("HEAD"))
   private void larpRig$phantomRodSlotDrop(MouseButtonEvent var1, CallbackInfoReturnable<Boolean> var2) {
      int var3 = k2.q();
      if (var3 >= 0) {
         Slot var4 = null;

         for (Slot var6 : ((AbstractContainerScreen)this).getMenu().slots) {
            if (var6.container instanceof Inventory && var6.getContainerSlot() == var3) {
               var4 = var6;
               break;
            }
         }

         if (var4 != null) {
            if (var1.x() - this.leftPos >= var4.x
               && var1.x() - this.leftPos < var4.x + 16
               && var1.y() - this.topPos >= var4.y
               && var1.y() - this.topPos < var4.y + 16) {
               ItemStack var7 = ((AbstractContainerScreen)this).getMenu().getCarried();
               if (!var7.isEmpty()) {
                  k2.y(this.x(var7));
               }
            }
         }
      }
   }

   @Inject(method = "slotClicked(Lnet/minecraft/world/inventory/Slot;IILnet/minecraft/world/inventory/ContainerInput;)V", at = @At("HEAD"), cancellable = true)
   private void larpRig$protectRigRodSlotClick(Slot var1, int var2, int var3, ContainerInput var4, CallbackInfo var5) {
      if (k2.x(((AbstractContainerScreen)this).getMenu(), var1, var4)) {
         var5.cancel();
      }
   }

   @Inject(method = "slotClicked(Lnet/minecraft/world/inventory/Slot;IILnet/minecraft/world/inventory/ContainerInput;)V", at = @At("HEAD"))
   private void larpRig$preserveArrowCloneCount(Slot var1, int var2, int var3, ContainerInput var4, CallbackInfo var5) {
      k2.W(((AbstractContainerScreen)this).getMenu(), var1, var4);
   }

   private ItemStack x(ItemStack var1) {
      int var2;
      if (this.quickCraftingType == 1) {
         var2 = 1;
      } else if (this.quickCraftingType == 0) {
         int var3 = this.quickCraftSlots.size();
         var2 = var3 <= 0 ? var1.getCount() : Math.max(1, var1.getCount() / var3);
      } else {
         var2 = var1.getCount();
      }

      return var1.copyWithCount(Math.max(1, Math.min(var2, var1.getMaxStackSize())));
   }

   @WrapOperation(
      method = "extractCarriedItem",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/AbstractContainerMenu;getCarried()Lnet/minecraft/world/item/ItemStack;")
   )
   private ItemStack larpRig$spoofFiftyCursorStack(AbstractContainerMenu var1, Operation<ItemStack> var2) {
      return k2.M(var1) ? ItemStack.EMPTY : k2.B((ItemStack)var2.call(new Object[]{var1}));
   }

   @WrapOperation(
      method = "extractTooltip",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/AbstractContainerMenu;getCarried()Lnet/minecraft/world/item/ItemStack;")
   )
   private ItemStack larpRig$spoofFiftyTooltipCursorStack(AbstractContainerMenu var1, Operation<ItemStack> var2) {
      return k2.M(var1) ? ItemStack.EMPTY : k2.B((ItemStack)var2.call(new Object[]{var1}));
   }

   @Inject(method = "extractTooltip", at = @At("HEAD"), cancellable = true)
   private void larpRig$higherLowerSlotTooltip(GuiGraphicsExtractor var1, int var2, int var3, CallbackInfo var4) {
      Minecraft var5 = Minecraft.getInstance();
      if (var5.player != null && this.hoveredSlot != null) {
         AbstractContainerMenu var6 = ((AbstractContainerScreen)this).getMenu();
         ItemStack var7 = k2.k(var6, this.hoveredSlot);
         if (var7 != null) {
            if (!var7.isEmpty() && (var6.getCarried().isEmpty() || k2.M(var6))) {
               this.Y = true;

               try {
                  var1.setTooltipForNextFrame(
                     var5.font, this.getTooltipFromContainerItem(var7), var7.getTooltipImage(), var2, var3, (Identifier)var7.get(DataComponents.TOOLTIP_STYLE)
                  );
               } finally {
                  this.Y = false;
               }
            }

            var4.cancel();
         }
      }
   }

   @Inject(method = "getTooltipFromContainerItem", at = @At("HEAD"), cancellable = true)
   private void larpRig$spoofFiftySlotTooltip(ItemStack var1, CallbackInfoReturnable<List<Component>> var2) {
      if (!this.Y && var1 != null && !var1.isEmpty()) {
         ItemStack var3 = k2.T(((AbstractContainerScreen)this).getMenu(), this.hoveredSlot, var1);
         if (var3 != null) {
            if (var3.isEmpty()) {
               var2.setReturnValue(List.of());
            } else {
               this.Y = true;

               try {
                  var2.setReturnValue(this.getTooltipFromContainerItem(var3));
               } finally {
                  this.Y = false;
               }
            }
         }
      }
   }
}
