package com.larpclient.mixin.spawner;

import com.larpclient.at;
import com.larpclient.gw;
import com.larpclient.pq;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value = CreativeModeInventoryScreen.class, remap = false)
public abstract class CreativeModeInventoryScreenMixin {
   @Shadow
   private Slot destroyItemSlot;

   @WrapMethod(method = "slotClicked")
   private void fakeSpawner$creativeInput(Slot var1, int var2, int var3, ContainerInput var4, Operation<Void> var5) {
      if (!pq.E()) {
         var5.call(new Object[]{var1, var2, var3, var4});
      } else if (!pq.n()) {
         Minecraft var6 = Minecraft.getInstance();
         Slot var7 = pq.z(var1);
         if (var7 != null && !pq.H(var7) && var7.container == var6.player.getInventory()) {
            for (Slot var9 : var6.player.inventoryMenu.slots) {
               if (var9.container == var7.container && var9.getContainerSlot() == var7.getContainerSlot()) {
                  var7 = var9;
                  break;
               }
            }
         }

         boolean var12 = false;
         int var13 = var4 == ContainerInput.SWAP && pq.H(var7) && var3 >= 0 && var3 < 9 ? pq.c(var3) : var3;
         if (var1 == this.destroyItemSlot && var4 == ContainerInput.QUICK_MOVE) {
            for (Slot var11 : var6.player.inventoryMenu.slots) {
               if (!pq.K(var6.player.inventoryMenu, var11.index, var3, var4)) {
                  var12 = true;
                  break;
               }
            }
         }

         if (var4 != ContainerInput.PICKUP || !pq.D(var6.player.inventoryMenu, var7, var3)) {
            if (var12
               || pq.x(var7)
               || var7 != null && var7.container == var6.player.getInventory() && !pq.K(var6.player.inventoryMenu, var7.index, var13, var4)
               || var4 == ContainerInput.PICKUP_ALL && pq.R(var6.player.inventoryMenu.getCarried())) {
               gw.a(
                  "FakeSpawner",
                  "Creative input blocked type={} nativeSlot={} physical={} clearReserved={}",
                  var4,
                  var7 == null ? -1 : var7.index,
                  var7 == null ? -1 : var7.getContainerSlot(),
                  var12
               );
               at.b(Component.literal("This slot is reserved or awaiting real items. Move an available stack instead."), true);
            } else if (var4 == ContainerInput.SWAP && var3 >= 0 && var3 < 9 && pq.H(var7)) {
               pq.o(var6.player.inventoryMenu, var7, var3);
            } else {
               pq.l(var7);
               pq.x(() -> var5.call(new Object[]{var1, var2, var3, var4}));
            }
         }
      }
   }
}
