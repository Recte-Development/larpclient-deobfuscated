package com.larpclient.loader.features.q3;

import com.larpclient.k3;
import com.larpclient.kt;
import com.larpclient.qc;
import com.larpclient.loader.n8;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSetPlayerInventoryPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.AbstractCauldronBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

final class ry implements n8 {
   private static int L;
   private boolean q;
   private static  Method J;
   private static final double D = 256.0;
   private static  String[] a;
   private static  String[] b;

   ry() {
      synchronized (ry.class) {
         L++;
      }
   }

   private static i2 Q() {
      return i2.D();
   }

   public void init() {
      Q().J();
   }

   public void addListener(Consumer<qc> var1) {
      Q().k(var1);
   }

   public void select(qc var1) {
      Q().u(var1);
   }

   public void release() {
      Q().F();
   }

   public void panic() {
      Q().j();
   }

   public qc active() {
      return Q().T();
   }

   public boolean suspended() {
      return Q().N();
   }

   public void tick(Minecraft var1) {
      Q().c(var1);
   }

   public void drain() {
      i2.y();
   }

   public boolean inventoryOwned() {
      return i2.x();
   }

   public void endTick(Minecraft var1) {
      Q().H(var1);
   }

   public void save() {
      Q().P();
   }

   public void stopping() {
      boolean var1 = iq.Mk;
      i2 var10000 = Q();
      if (!var1) {
         if (!var10000.k()) {
            return;
         }

         var10000 = Q();
      }

      var10000.P();
   }

   public String targetLabel(qc var1) {
      return Q().x(var1);
   }

   public String fromHand(qc var1) {
      return Q().y(var1).m;
   }

   private static i3 h() {
      return i3.G();
   }

   public String assignTargeted(kt var1) {
      return h().h(Minecraft.getInstance(), var1).message();
   }

   public String assign(BlockPos var1, kt var2) {
      i3 var3 = h();
      return var3.u(var3.E(Minecraft.getInstance(), var1), var2).message();
   }

   public String unassign(BlockPos var1) {
      i3 var2 = h();
      return var2.U(var2.E(Minecraft.getInstance(), var1)).message();
   }

   public String unassignTargeted() {
      return h().L(Minecraft.getInstance()).message();
   }

   public int assignedCount(kt var1) {
      return h().e(var1).size();
   }

   public List<BlockPos> assignedPositions(kt var1) {
      ArrayList var7 = null;
      boolean var10000 = iq.Mk;
      i3 var3 = h();
      ArrayList var4 = new ArrayList();
      boolean var2 = var10000;
      Iterator var5 = var3.e(var1).iterator();

      while (true) {
         if (var5.hasNext()) {
            String var6 = (String)var5.next();
            var7 = var4;
            if (var2) {
               break;
            }

            var4.add(var3.z(var6));
            if (!var2) {
               continue;
            }
         }

         var7 = var4;
         break;
      }

      return var7;
   }

   public void resetTables() {
      h().V();
   }

   public ItemStack[] standArmor(ArmorStand var1) {
      return iv.f.V(var1);
   }

   public ItemStack[] playerArmor() {
      return iv.f.M(Minecraft.getInstance());
   }

   public ItemStack entityCardVisual(Entity var1, ItemStack var2) {
      return r_.k(var1, var2);
   }

   public ItemStack itemEntityVisual(ItemEntity var1, ItemStack var2) {
      var2 = r_.k(var1, var2);
      var2 = iv.m().i(var1, var2);
      boolean var10000 = iq.Mk;
      var2 = r.w().i(var1, var2);
      boolean var3 = var10000;
      ItemStack var4 = in.L().getVisualOverride(var2);
      if (!var3) {
         if (var4 != null) {
            var2 = var4;
         }

         var2 = r4.u().Y(var1, var2);
         var2 = i_.d().n(var1, var2);
         var2 = ih.s().q(var1.getId(), var2);
      }

      return var2;
   }

   public ItemStack livingVisual(LivingEntity var1, ItemStack var2) {
      ItemStack var8 = null;
      boolean var3 = iq.Mk;
      LivingEntity var10000 = var1;
      Minecraft var10001 = Minecraft.getInstance();
      if (!var3) {
         label60:
         if (var1 == var10001.player) {
            ItemStack var7 = var2;
            if (!var3) {
               if (var2.isEmpty()) {
                  break label60;
               }

               var7 = ik.K().U(var2);
            }

            if (var3) {
               return var7;
            }

            if (var7.isEmpty()) {
               return ItemStack.EMPTY;
            }
         }

         var10000 = var1;
         var10001 = Minecraft.getInstance();
      }

      label46: {
         if (var10000 == var10001.player) {
            var8 = var2;
            if (var3) {
               break label46;
            }

            if (!var2.isEmpty()) {
               var8 = n.y().D(var2);
               if (var3) {
                  break label46;
               }

               if (var8.isEmpty()) {
                  return ItemStack.EMPTY;
               }
            }
         }

         var8 = r.w().c(var1, var2);
      }

      ItemStack var4 = var8;
      if (!var3) {
         if (var1 == Minecraft.getInstance().player) {
            var4 = iv.m().t(var4);
         }

         var4 = r4.u().U(var1, var4);
         var4 = i_.d().s(var1, var4);
      }

      ItemStack var5 = in.L().getVisualOverride(var4);
      ItemStack var9 = var5;
      if (!var3) {
         if (var5 != null) {
            var4 = var5;
         }

         var9 = var4;
      }

      return var9;
   }

   public ItemStack nonLivingVisual(Entity var1, ItemStack var2) {
      boolean var3;
      label21: {
         var3 = iq.Mk;
         Entity var10000 = var1;
         if (!var3) {
            if (!(var1 instanceof ItemEntity)) {
               break label21;
            }

            var10000 = var1;
         }

         ItemEntity var4 = (ItemEntity)var10000;
         var2 = iv.m().i(var4, var2);
         var2 = r.w().i(var4, var2);
         var2 = r4.u().Y(var4, var2);
         var2 = i_.d().n(var4, var2);
      }

      ItemStack var8 = in.L().getVisualOverride(var2);
      ItemStack var9 = var8;
      if (!var3) {
         if (var8 != null) {
            var2 = var8;
         }

         var9 = var2;
      }

      return var9;
   }

   public ItemStack frameVisual(ItemFrame var1) {
      return rl.X(var1);
   }

   public void frameItemChanged(ItemFrame var1) {
      rl.W(var1);
   }

   public void beforeHandsDraw(k3 var1, ItemStack var2) {
      il.K(var1, var2);
   }

   public ItemStack heldVisual(ItemStack var1) {
      boolean var2 = iq.Mk;
      ItemStack var10000 = var1;
      if (!var2) {
         if (var1 != null) {
            if (var2) {
               return var1;
            }

            if (!var1.isEmpty()) {
               Minecraft var3 = Minecraft.getInstance();
               Minecraft var12 = var3;
               if (!var2) {
                  if (var3.player == null) {
                     return var1;
                  }

                  var12 = var3;
               }

               if (var12.level != null) {
                  in var4 = in.L();
                  ItemStack var5 = var3.player.getMainHandItem();
                  ItemStack var6 = var1;
                  int var13 = (var4.isDealtHandLocked() ? 1 : 0);
                  if (!var2) {
                     if (var13 != 0) {
                        var6 = var4.getDealtHandVisual(var5);
                     }

                     var13 = r_.k();
                  }

                  int var7;
                  label39: {
                     var7 = var13;
                     var6 = var4.projectSlot(var7, var6);
                     ItemStack var8 = var4.getInventorySlotProjection(var7);
                     var10000 = var8;
                     if (!var2) {
                        if (var8 == null) {
                           break label39;
                        }

                        var10000 = var8;
                     }

                     var6 = var10000;
                  }

                  i2 var9 = i2.D();
                  if (!var2) {
                     if (var9 != null) {
                        var6 = var9.K(var6);
                     }

                     var6 = r.w().T(var7, var6);
                     var6 = ih.s().k(var7, var6);
                  }

                  return var6;
               }

               return var1;
            }
         }

         var10000 = var1;
      }

      return var10000;
   }

   public ItemStack guiVisual(ItemStack var1) {
      return i2.D().K(var1);
   }

   private static Method u() {
      try {
         return Class.forName("com.verz.fakeelytra.client.VisualInventory", false, Minecraft.class.getClassLoader()).getMethod("actual", int.class);
      } catch (ReflectiveOperationException | LinkageError var1) {
         return null;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static int f(int var0) {
      boolean var1 = iq.Mk;
      Object var10000 = J;
      if (var1) {
         try {
            return (Integer)var10000;
         } catch (ReflectiveOperationException | LinkageError var3) {
            return var0;
         }
      } else {
         if (J == null) {
            return var0;
         }

         label17:
         try {
            var10000 = J.invoke(null, var0);
            break label17;
         } catch (ReflectiveOperationException | LinkageError var4) {
            return var0;
         }
      }
   }

   public ItemStack hotbarVisual(ItemStack var1, Player var2, int var3) {
      int var10 = 0;
      boolean var4;
      ItemStack var10000;
      var4 = iq.Mk;
      var10000 = var1;
      label88:
      if (!var4) {
         if (!var1.isEmpty()) {
            var10000 = ik.K().U(var1);
            if (var4) {
               break label88;
            }

            if (var10000.isEmpty()) {
               return ItemStack.EMPTY;
            }
         }

         var10000 = var1;
      }

      label92: {
         if (!var4) {
            if (var10000.isEmpty()) {
               break label92;
            }

            var10000 = n.y().D(var1);
         }

         if (var4) {
            return var10000;
         }

         if (var10000.isEmpty()) {
            return ItemStack.EMPTY;
         }
      }

      i2 var5 = i2.D();
      if (var5 == null) {
         return var1;
      }

      label68: {
         label93: {
            var10 = var3;
            if (!var4) {
               if (var3 < 1) {
                  break label93;
               }

               var10 = var3;
            }

            if (var4) {
               break label68;
            }

            if (var10 <= 9) {
               var10 = var3 - 1;
               break label68;
            }
         }

         var10 = -1;
      }

      int var6 = var10;
      Player var11 = var2;
      Minecraft var10001 = Minecraft.getInstance();
      if (!var4) {
         label54:
         if (var2 == var10001.player) {
            int var12 = var6;
            if (!var4) {
               if (var6 < 0) {
                  break label54;
               }

               var12 = f(var6);
            }

            var6 = var12;
         }

         var11 = var2;
         var10001 = Minecraft.getInstance();
      }

      if (var11 == var10001.player) {
         ItemStack var7 = in.L().getInventorySlotProjection(var6);
         if (var4) {
            return var7;
         }

         if (var7 != null) {
            return var7;
         }
      }

      ItemStack var8 = var5.K(var1);
      var8 = r.w().T(var6, var8);
      return ih.s().k(var6, var8);
   }

   public ItemStack heldNameVisual(ItemStack var1) {
      boolean var10000 = iq.Mk;
      i2 var3 = i2.D();
      boolean var2 = var10000;
      if (var3 != null) {
         ItemStack var9 = var1;
         if (!var2) {
            if (var1 == null) {
               return null;
            }

            var9 = var3.K(var1);
         }

         ItemStack var4 = var9;
         Minecraft var5 = Minecraft.getInstance();
         if (var5.player != null) {
            int var6 = r_.k();
            ItemStack var7 = in.L().getInventorySlotProjection(var6);
            if (!var2) {
               if (var7 != null) {
                  return var7;
               }

               var4 = iv.m().t(var4);
               var4 = r.w().T(var6, var4);
            }

            var4 = ih.s().k(var6, var4);
         }

         return var4;
      } else {
         return null;
      }
   }

   public ItemStack selectedItemVisual(ItemStack var1) {
      return in.L().projectSlot(r_.k(), var1);
   }

   public int hotbarSelection() {
      boolean var1 = iq.Mk;
      ih var10000 = ih.s();
      if (!var1) {
         if (!var10000.E()) {
            return r_.k();
         }

         var10000 = ih.s();
      }

      return var10000.w();
   }

   public boolean swapFreezing() {
      return in.L().isSwapFreezing();
   }

   public boolean hotbarBobAllowed(ItemStack var1) {
      return in.L().isHotbarBobAllowed(var1);
   }

   public boolean dealBobAllowed(ItemStack var1) {
      return in.L().isDealBobAllowed(var1);
   }

   public String overlayText(ItemStack var1, String var2) {
      return r4.u().c(var1, var2);
   }

   private static boolean N(AbstractContainerMenu var0, Slot var1) {
      boolean var2;
      Slot var5;
      label80: {
         var2 = iq.Mk;
         var5 = var1;
         if (!var2) {
            if (var1 == null) {
               return false;
            }

            var5 = var1;
         }

         int var4 = var5.getContainerSlot();
         if (var2) {
            return (var4 != 0);
         }

         if (var4 >= 0) {
            var5 = var1;
            if (var2) {
               break label80;
            }

            if (var1.getContainerSlot() <= 8) {
               var5 = var1;
               break label80;
            }
         }

         return false;
      }

      boolean var6 = var5.container instanceof Inventory;
      if (!var2) {
         if (var6) {
            return false;
         }

         var6 = var0 instanceof DispenserMenu;
      }

      if (!var2) {
         if (var6) {
            i3 var3 = i3.G();
            i3 var7 = var3;
            if (!var2) {
               if (var3.b() != kt.e) {
                  return false;
               }

               var7 = var3;
            }

            int var8 = var7.Z();
            if (var2) {
               return (var8 != 0);
            }

            if (var8 == var0.containerId) {
               return true;
            }

            return false;
         }

         var6 = false;
      }

      return var6;
   }

   public ItemStack inventorySlotVisual(Slot var1, ItemStack var2) {
      boolean var10000 = iq.Mk;
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = var10000;
      if (var4.player != null && var1.container == var4.player.getInventory()) {
         ItemStack var5 = in.L().getInventorySlotProjection(var1.getContainerSlot());
         ItemStack var13 = var5;
         if (!var3) {
            if (var5 != null) {
               return var5;
            }

            var13 = n.y().D(var2);
         }

         ItemStack var6 = var13;
         var6 = ik.K().U(var6);
         var6 = iv.m().t(var6);
         var6 = r.w().T(var1.getContainerSlot(), var6);
         var6 = r4.u().a(var6);
         var6 = i_.d().W(var6);
         ItemStack var7 = i7.d().Q(var1.getContainerSlot(), var6);
         ItemStack var14 = var7;
         if (!var3) {
            if (var7 != null) {
               var6 = var7;
            }

            var14 = ih.s().k(var1.getContainerSlot(), var6);
         }

         return var14;
      } else {
         return var2;
      }
   }

   public ItemStack containerCardVisual(Slot var1) {
      boolean var2 = iq.Mk;
      Slot var10000 = var1;
      if (!var2) {
         if (var1.container instanceof Inventory) {
            return null;
         }

         var10000 = var1;
      }

      return r_.v(var10000);
   }

   public ItemStack slotOverride(AbstractContainerMenu var1, Slot var2) {
      boolean var10000 = iq.Mk;
      ItemStack var4 = n.y().t(Minecraft.getInstance(), var1, var2);
      boolean var3 = var10000;
      ItemStack var6 = var4;
      if (!var3) {
         if (var4 == null) {
            var4 = ik.K().q(Minecraft.getInstance(), var1, var2);
         }

         var6 = var4;
      }

      if (!var3) {
         if (var6 == null) {
            var4 = iv.m().i(Minecraft.getInstance(), var2);
         }

         var6 = var4;
      }

      if (!var3) {
         if (var6 == null) {
            var4 = r.w().v(Minecraft.getInstance(), var2);
         }

         var6 = var4;
      }

      if (!var3) {
         if (var6 == null) {
            var4 = r4.u().X(Minecraft.getInstance(), var2);
         }

         var6 = var4;
      }

      if (!var3) {
         if (var6 == null) {
            var4 = i_.d().O(Minecraft.getInstance(), var2);
         }

         var6 = var4;
      }

      if (!var3) {
         label58:
         if (var6 == null) {
            var10000 = var2.container instanceof Inventory;
            if (!var3) {
               if (var10000) {
                  break label58;
               }

               var10000 = N(var1, var2);
            }

            if (var10000) {
               ItemStack var8 = i7.d().T(Minecraft.getInstance(), var2.getContainerSlot(), var2.getItem());
               if (var3) {
                  return var8;
               }

               ItemStack var5 = var8;
               if (var5 != null) {
                  var4 = var5;
               }
            }
         }

         var6 = var4;
      }

      return var6;
   }

   public int protectedRodSlot() {
      boolean var10000 = iq.Mk;
      ih var2 = ih.s();
      boolean var1 = var10000;
      ih var3 = var2;
      if (!var1) {
         if (!var2.E()) {
            return -1;
         }

         var3 = var2;
      }

      return var3.C$I();
   }

   public void addRodPhantom(ItemStack var1) {
      ih.s().L(var1);
   }

   public boolean hidesCursor(AbstractContainerMenu var1) {
      return in.L().hidesCursor(var1);
   }

   public ItemStack carriedVisual(ItemStack var1) {
      ItemStack var2 = iv.m().t(r_.k(var1));
      var2 = r.w().y(var2);
      var2 = i7.d().B(var2);
      return i_.d().W(r4.u().h(var2));
   }

   public ItemStack tooltipProjection(AbstractContainerMenu var1, Slot var2) {
      boolean var10000 = iq.Mk;
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = var10000;
      ItemStack var5 = n.y().t(var4, var1, var2);
      ItemStack var6 = var5;
      if (!var3) {
         if (var5 == null) {
            var5 = ik.K().q(var4, var1, var2);
         }

         var6 = var5;
      }

      if (!var3) {
         if (var6 == null) {
            var5 = r_.v(var2);
         }

         var6 = var5;
      }

      if (!var3) {
         if (var6 == null) {
            var5 = iv.m().i(var4, var2);
         }

         var6 = var5;
      }

      if (!var3) {
         if (var6 == null) {
            var5 = r.w().v(var4, var2);
         }

         var6 = var5;
      }

      if (!var3) {
         if (var6 == null) {
            var5 = r4.u().X(var4, var2);
         }

         var6 = var5;
      }

      if (!var3) {
         if (var6 == null) {
            var5 = i_.d().O(var4, var2);
         }

         var6 = var5;
      }

      if (!var3) {
         if (var6 == null && var2.container == var4.player.getInventory()) {
            var5 = in.L().getInventorySlotProjection(var2.getContainerSlot());
         }

         var6 = var5;
      }

      return var6;
   }

   public ItemStack tooltipVisual(AbstractContainerMenu var1, Slot var2, ItemStack var3) {
      ItemStack var5 = null;
      boolean var4 = iq.Mk;
      if (var2 != null) {
         var5 = iv.m().i(Minecraft.getInstance(), var2);
         ItemStack var10000 = var5;
         if (!var4) {
            if (var5 == null) {
               var5 = r.w().v(Minecraft.getInstance(), var2);
            }

            var10000 = var5;
         }

         if (!var4) {
            if (var10000 == null) {
               var5 = r4.u().X(Minecraft.getInstance(), var2);
            }

            var10000 = var5;
         }

         if (!var4) {
            if (var10000 == null) {
               var5 = i_.d().O(Minecraft.getInstance(), var2);
            }

            var10000 = var5;
         }

         label63:
         if (!var4) {
            if (var10000 == null && var2.container instanceof Inventory) {
               label86: {
                  ItemStack var6 = r.w().T(var2.getContainerSlot(), var3);
                  var6 = iv.m().t(var6);
                  ItemStack var7 = in.L().getVisualOverride(var6);
                  if (!var4) {
                     if (var7 != null) {
                        var6 = var7;
                     }

                     var10000 = r4.u().a(var6);
                     if (var4) {
                        break label86;
                     }

                     var6 = var10000;
                     var6 = i_.d().W(var6);
                     var6 = ih.s().k(var2.getContainerSlot(), var6);
                  }

                  if (var6 != var3) {
                     var5 = var6;
                  }

                  var10000 = i7.d().Q(var2.getContainerSlot(), var3);
               }

               if (var4) {
                  break label63;
               }

               ItemStack var8 = var10000;
               if (var5 == null) {
                  var10000 = var8;
                  if (var4) {
                     break label63;
                  }

                  if (var8 != null) {
                     var5 = var8;
                  }
               }
            }

            var10000 = var5;
         }

         if (var4) {
            return var10000;
         }

         if (var10000 == null && N(var1, var2)) {
            var5 = i7.d().T(Minecraft.getInstance(), var2.getContainerSlot(), var3);
         }
      }

      return var5;
   }

   public boolean screenClose(AbstractContainerScreen<?> var1) {
      boolean var2;
      label52: {
         Minecraft var4;
         ik var7;
         label53: {
            boolean var10000 = iq.Mk;
            ik var3 = ik.K();
            var4 = Minecraft.getInstance();
            var2 = var10000;
            boolean var6 = n.y().N(var1.getMenu());
            if (!var2) {
               if (var6) {
                  var4.gui.setScreen(null);
                  return true;
               }

               var7 = var3;
               if (var2) {
                  break label53;
               }

               var6 = var3.F();
            }

            if (!var6) {
               break label52;
            }

            var7 = var3;
         }

         label38:
         if (var7.d()) {
            AbstractContainerScreen var8 = var1;
            if (!var2) {
               if (var1.getMenu() != var4.player.containerMenu) {
                  break label38;
               }

               var8 = var1;
            }

            boolean var9 = var8.getMenu().getCarried().isEmpty();
            if (var2) {
               return var9;
            }

            if (var9) {
               var4.gui.setScreen(null);
               return true;
            }
         }
      }

      in var5 = in.L();
      in var10 = var5;
      if (!var2) {
         if (var5.t(var1.getMenu())) {
            Minecraft.getInstance().gui.setScreen(null);
            return true;
         }

         var10 = var5;
      }

      return var10.blocksClose();
   }

   public void containerInit(AbstractContainerMenu var1) {
      boolean var2 = iq.Mk;
      AbstractContainerMenu var10000 = var1;
      if (!var2) {
         if (!(var1 instanceof DispenserMenu)) {
            return;
         }

         var10000 = var1;
      }

      DispenserMenu var3 = (DispenserMenu)var10000;
      iz.P().V();
      i3.G().o(Minecraft.getInstance(), var3);
   }

   public boolean openInventory() {
      boolean var10000 = iq.Mk;
      ik var2 = ik.K();
      boolean var1 = var10000;
      var10000 = var2.B();
      if (!var1) {
         if (!var10000) {
            Minecraft var3 = Minecraft.getInstance();
            var10000 = var2.d();
            if (!var1) {
               label28:
               if (var10000) {
                  Minecraft var6 = var3;
                  if (!var1) {
                     if (var3.gui.screen() != null) {
                        break label28;
                     }

                     var6 = var3;
                  }

                  if (!var1) {
                     if (var6.player == null) {
                        break label28;
                     }

                     var6 = var3;
                  }

                  var6.player.closeContainer();
               }

               var10000 = false;
            }

            return var10000;
         }

         var10000 = true;
      }

      return var10000;
   }

   public boolean slotClick(AbstractContainerMenu var1, Slot var2, ContainerInput var3) {
      int var10000 = (iq.Mk ? 1 : 0);
      in.L().k(var1);
      boolean var4 = (var10000 != 0);
      var10000 = (in.L().blocksUserInteraction() ? 1 : 0);
      if (!var4) {
         if ((var10000 == 0)) {
            var10000 = (in.L().t(var1) ? 1 : 0);
            if (var4) {
               return var10000;
            }

            if ((var10000 == 0)) {
               Slot var7 = var2;
               if (!var4) {
                  if (var2 == null) {
                     return false;
                  }

                  var7 = var2;
               }

               var10000 = (var7.container instanceof Inventory ? 1 : 0);
               if (var4) {
                  return var10000;
               }

               if (var10000 != 0) {
                  ih var5 = ih.s();
                  var10000 = (var5.E() ? 1 : 0);
                  if (!var4) {
                     if (var10000 != 0) {
                        var10000 = var2.getContainerSlot();
                        if (var4) {
                           return (var10000 != 0);
                        }

                        if (var10000 == var5.C()) {
                           if (var3 == ContainerInput.PICKUP) {
                              boolean var10 = var5.j().isEmpty();
                              if (var4) {
                                 return var10;
                              }

                              if (!var10) {
                                 var5.g();
                              }
                           }

                           return true;
                        }
                     }

                     var10000 = ((((0 != 0) ? 1 : 0) != 0) ? 1 : 0);
                  }

                  return var10000;
               }

               return false;
            }
         }

         var10000 = ((((1 != 0) ? 1 : 0) != 0) ? 1 : 0);
      }

      return var10000;
   }

   public void cloneSlot(AbstractContainerMenu var1, Slot var2, ContainerInput var3) {
      boolean var4 = iq.Mk;
      if (var3 == ContainerInput.CLONE && var2 != null) {
         i7 var5 = i7.d();
         Minecraft var6 = Minecraft.getInstance();
         boolean var10000 = var2.container instanceof Inventory;
         if (!var4) {
            if (var10000) {
               var5.f(var2.getItem(), var5.Q(var2.getContainerSlot(), var2.getItem()));
               if (!var4) {
                  return;
               }
            }

            var10000 = N(var1, var2);
         }

         if (var10000) {
            var5.f(var2.getItem(), var5.T(var6, var2.getContainerSlot(), var2.getItem()));
         }
      }
   }

   public boolean containerInput(int var1, int var2, int var3, ContainerInput var4, Player var5) {
      com.larpclient.loader.features.q3.in var9 = null;
      boolean var6;
      int var8;
      label130: {
         var6 = iq.Mk;
         boolean var10000 = n.y().x();
         if (!var6) {
            if (var10000) {
               return false;
            }

            var8 = var1;
            if (var6) {
               break label130;
            }

            var10000 = r_.u(var1, var2, var3, var4);
         }

         if (var10000) {
            return true;
         }

         r_.K$V();
         var8 = (rl.u(Minecraft.getInstance(), var2, var3, var4) ? 1 : 0);
      }

      if (!var6) {
         if (var8 != 0) {
            return true;
         }

         var8 = (ik.K().B() ? 1 : 0);
      }

      if (!var6) {
         if (var8 != 0) {
            return true;
         }

         var8 = n.y().l();
      }

      label132: {
         if (!var6) {
            if (var8 != 0) {
               return true;
            }

            var9 = in.L();
            if (var6) {
               break label132;
            }

            var8 = (var9 instanceof ix ? 1 : 0);
         }

         if (var8 == 0) {
            var9 = in.L();
            if (var6) {
               break label132;
            }

            if (var9.blocksUserInteraction()) {
               return true;
            }
         }

         var9 = in.L();
      }

      int var10 = (var9.isSwapActive() ? 1 : 0);
      if (!var6) {
         if ((var10 == 0)) {
            Minecraft var7 = Minecraft.getInstance();
            Minecraft var11 = var7;
            if (!var6) {
               if (var7 == null) {
                  return false;
               }

               var11 = var7;
            }

            if (!var6) {
               if (var11.player == null) {
                  return false;
               }

               var11 = var7;
            }

            LocalPlayer var12 = var11.player;
            if (!var6) {
               if (var11.player.containerMenu == null) {
                  return false;
               }

               var12 = var7.player;
            }

            var10 = var12.containerMenu.containerId;
            if (!var6) {
               if (var12.containerMenu.containerId != var1) {
                  return false;
               }

               var10 = (iv.m().v(var7, var1, var2, var3, var4) ? 1 : 0);
            }

            if (!var6) {
               if (var10 == 0) {
                  byte var14 = (byte)(r.w().S(var7, var1, var2, var3, var4) ? 1 : 0);
                  if (var6) {
                     return (var14 != 0);
                  }

                  if (!(var14 != 0)) {
                     var14 = (byte)(r4.u().y(var7, var1, var2, var3, var4) ? 1 : 0);
                     if (var6) {
                        return var14;
                     }

                     if (!(var14 != 0)) {
                        var14 = (byte)(i_.d().U(var7, var1, var2, var3, var4) ? 1 : 0);
                        if (var6) {
                           return (var14 != 0);
                        }

                        if (var14 == 0) {
                           return false;
                        }
                     }
                  }
               }

               var10 = 1;
            }

            return (var10 != 0);
         }

         var10 = 0;
      }

      return (var10 != 0);
   }

   public void afterContainerInput() {
      r_.K$V();
   }

   public int clickRevision(AbstractContainerMenu var1) {
      return n.y().k(var1, ik.K().A(var1, in.i().clickRevision(var1)));
   }

   public int selectSlot(int var1) {
      boolean var2 = iq.Mk;
      byte var10000 = (byte)(ih.s().E() ? 1 : 0);
      if (!var2) {
         var10000 = (byte)(var10000 == 0 ? r_.H(var1) : var1);
      }

      return var10000;
   }

   public int rodRedirect(int var1) {
      boolean var2 = iq.Mk;
      ih var3 = ih.s();
      if (!var2) {
         if (!var3.E()) {
            return -1;
         }

         var3.m(var1);
      }

      int var10000 = var1;
      if (!var2) {
         if (var1 != var3.C()) {
            return -1;
         }

         var10000 = (var1 + 8) % 9;
      }

      return var10000;
   }

   public void preferHeld() {
      r_.P();
   }

   public void manualCardDrop(int var1) {
      in.L().P(var1);
   }

   public boolean blocksDrop() {
      boolean var1 = iq.Mk;
      boolean var10000 = ik.K().B();
      if (!var1) {
         if (!var10000) {
            var10000 = n.y().l();
            if (var1) {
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

   public boolean blocksCardDrop(boolean var1) {
      boolean var2 = iq.Mk;
      boolean var10000 = var1;
      if (!var2) {
         if (!r_.o(var1)) {
            return true;
         }

         r_.P();
         var10000 = false;
      }

      return var10000;
   }

   public boolean dropArrow(boolean var1) {
      return rl.l(Minecraft.getInstance(), var1);
   }

   public boolean swapHands() {
      return rl.H(Minecraft.getInstance());
   }

   public void closeCursor() {
      rl.e(Minecraft.getInstance());
   }

   public InteractionResult useItem(Player param1, InteractionHand param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 00: getstatic com/larpclient/loader/features/q3/iq.Mk Z
      // 03: istore 3
      // 04: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 07: aload 2
      // 08: invokestatic com/larpclient/loader/features/q3/rl.s (Lnet/minecraft/client/Minecraft;Lnet/minecraft/world/InteractionHand;)Z
      // 0b: ifeq 12
      // 0e: getstatic net/minecraft/world/InteractionResult.FAIL Lnet/minecraft/world/InteractionResult$Fail;
      // 11: areturn
      // 12: aload 2
      // 13: getstatic net/minecraft/world/InteractionHand.MAIN_HAND Lnet/minecraft/world/InteractionHand;
      // 16: if_acmpne 27
      // 19: invokestatic com/larpclient/loader/features/q3/r_.l ()Z
      // 1c: iload 3
      // 1d: ifne 2d
      // 20: ifne 27
      // 23: getstatic net/minecraft/world/InteractionResult.FAIL Lnet/minecraft/world/InteractionResult$Fail;
      // 26: areturn
      // 27: invokestatic com/larpclient/loader/features/q3/in.L ()Lcom/larpclient/loader/features/q3/in;
      // 2a: invokevirtual com/larpclient/loader/features/q3/in.blocksUserInteraction ()Z
      // 2d: iload 3
      // 2e: ifne 3f
      // 31: ifne 42
      // 34: invokestatic com/larpclient/loader/features/q3/r4.u ()Lcom/larpclient/loader/features/q3/r4;
      // 37: aload 1
      // 38: aload 2
      // 39: invokevirtual net/minecraft/world/entity/player/Player.getItemInHand (Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/item/ItemStack;
      // 3c: invokevirtual com/larpclient/loader/features/q3/r4.S (Lnet/minecraft/world/item/ItemStack;)Z
      // 3f: ifeq 46
      // 42: getstatic net/minecraft/world/InteractionResult.FAIL Lnet/minecraft/world/InteractionResult$Fail;
      // 45: areturn
      // 46: aload 2
      // 47: getstatic net/minecraft/world/InteractionHand.MAIN_HAND Lnet/minecraft/world/InteractionHand;
      // 4a: if_acmpeq 4f
      // 4d: aconst_null
      // 4e: areturn
      // 4f: invokestatic com/larpclient/loader/features/q3/ih.s ()Lcom/larpclient/loader/features/q3/ih;
      // 52: astore 4
      // 54: aload 4
      // 56: iload 3
      // 57: ifne 62
      // 5a: invokevirtual com/larpclient/loader/features/q3/ih.u ()Z
      // 5d: ifne 68
      // 60: aload 4
      // 62: invokevirtual com/larpclient/loader/features/q3/ih.V ()Z
      // 65: ifne 6a
      // 68: aconst_null
      // 69: areturn
      // 6a: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 6d: astore 5
      // 6f: aload 4
      // 71: invokevirtual com/larpclient/loader/features/q3/ih.C ()I
      // 74: istore 6
      // 76: iload 6
      // 78: iload 3
      // 79: ifne 81
      // 7c: iflt 8a
      // 7f: iload 6
      // 81: iload 3
      // 82: ifne 93
      // 85: bipush 8
      // 87: if_icmple 8c
      // 8a: aconst_null
      // 8b: areturn
      // 8c: aload 1
      // 8d: invokevirtual net/minecraft/world/entity/player/Player.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 90: invokevirtual net/minecraft/world/entity/player/Inventory.getSelectedSlot ()I
      // 93: istore 7
      // 95: iload 3
      // 96: ifne b8
      // 99: iload 7
      // 9b: iload 6
      // 9d: if_icmpne a2
      // a0: aconst_null
      // a1: areturn
      // a2: aload 4
      // a4: invokevirtual com/larpclient/loader/features/q3/ih.T ()V
      // a7: aload 5
      // a9: invokevirtual net/minecraft/client/Minecraft.getConnection ()Lnet/minecraft/client/multiplayer/ClientPacketListener;
      // ac: new net/minecraft/network/protocol/game/ServerboundSetCarriedItemPacket
      // af: dup
      // b0: iload 6
      // b2: invokespecial net/minecraft/network/protocol/game/ServerboundSetCarriedItemPacket.<init> (I)V
      // b5: invokevirtual net/minecraft/client/multiplayer/ClientPacketListener.send (Lnet/minecraft/network/protocol/Packet;)V
      // b8: aload 5
      // ba: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // bd: aload 1
      // be: aload 2
      // bf: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.useItem (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;
      // c2: astore 8
      // c4: aload 5
      // c6: invokevirtual net/minecraft/client/Minecraft.getConnection ()Lnet/minecraft/client/multiplayer/ClientPacketListener;
      // c9: new net/minecraft/network/protocol/game/ServerboundSetCarriedItemPacket
      // cc: dup
      // cd: iload 7
      // cf: invokespecial net/minecraft/network/protocol/game/ServerboundSetCarriedItemPacket.<init> (I)V
      // d2: invokevirtual net/minecraft/client/multiplayer/ClientPacketListener.send (Lnet/minecraft/network/protocol/Packet;)V
      // d5: aload 8
      // d7: astore 9
      // d9: aload 4
      // db: invokevirtual com/larpclient/loader/features/q3/ih.C ()V
      // de: aload 9
      // e0: areturn
      // e1: astore 10
      // e3: aload 4
      // e5: invokevirtual com/larpclient/loader/features/q3/ih.C ()V
      // e8: aload 10
      // ea: athrow
      // try (76 -> 98): 102 null
      // try (102 -> 103): 102 null
   }

   public InteractionResult useItemOn(LocalPlayer var1, InteractionHand var2, BlockHitResult var3) {
      boolean var4 = iq.Mk;
      boolean var10000 = rl.s(Minecraft.getInstance(), var2);
      if (!var4) {
         if (var10000) {
            return InteractionResult.FAIL;
         }

         var10000 = in.L().o();
      }

      if (!var4) {
         if (var10000) {
            return null;
         }

         n.y().w(var3.getBlockPos());
         var10000 = var1.level().getBlockState(var3.getBlockPos()).is(Blocks.LEVER);
      }

      if (!var4) {
         if (var10000) {
            n.y().s(var3.getBlockPos());
         }

         var10000 = r4.u().S(var1.getItemInHand(var2));
      }

      label87:
      if (!var4) {
         if (var10000) {
            var10000 = var1.level().getBlockState(var3.getBlockPos()).getBlock() instanceof AbstractCauldronBlock;
            if (var4) {
               break label87;
            }

            if (var10000) {
               return InteractionResult.FAIL;
            }
         }

         var10000 = ik.K().w(Minecraft.getInstance(), var2, var3);
      }

      if (!var4) {
         if (var10000) {
            return InteractionResult.SUCCESS;
         }

         var10000 = in.L().blocksUserInteraction();
      }

      label78:
      if (!var4) {
         if (var10000) {
            var10000 = in.L().allowsRecoveryOpen(var3.getBlockPos());
            if (var4) {
               break label78;
            }

            if (!var10000) {
               return InteractionResult.FAIL;
            }
         }

         var10000 = ix.J().S(var3.getBlockPos());
      }

      if (!var4) {
         if (!var10000) {
            return InteractionResult.FAIL;
         }

         var10000 = i0.v().M(var3.getBlockPos());
      }

      if (!var10000) {
         return InteractionResult.FAIL;
      }

      if (var2 != InteractionHand.MAIN_HAND) {
         return null;
      }

      Minecraft var5 = Minecraft.getInstance();
      i7 var6 = i7.d();
      i7 var7 = var6;
      Minecraft var10001 = var5;
      BlockPos var10002 = var3.getBlockPos();
      if (!var4) {
         if (var6.a(var5, var10002)) {
            return InteractionResult.SUCCESS;
         }

         var7 = var6;
         var10001 = var5;
         var10002 = var3.getBlockPos();
      }

      return !var7.K(var10001, var10002) ? null : InteractionResult.SUCCESS;
   }

   public boolean gateUse() {
      boolean var1 = iq.Mk;
      boolean var10000 = ik.K().e();
      if (!var1) {
         if (!var10000) {
            Minecraft var2 = Minecraft.getInstance();
            n var3 = n.y();
            var10000 = var3.W(var2);
            if (!var1) {
               if (!var10000) {
                  var10000 = var3.F();
                  if (var1) {
                     return var10000;
                  }

                  if (!var10000) {
                     Minecraft var7 = var2;
                     if (!var1) {
                        if (var2.player == null) {
                           return false;
                        }

                        var7 = var2;
                     }

                     HitResult var5 = var7.hitResult;
                     HitResult var8 = var5;
                     if (!var1) {
                        if (!(var5 instanceof EntityHitResult)) {
                           return false;
                        }

                        var8 = var5;
                     }

                     EntityHitResult var4 = (EntityHitResult)var8;
                     var10000 = var4.getEntity() instanceof ItemFrame;
                     if (!var1) {
                        if (!var10000) {
                           return false;
                        }

                        var10000 = in.L().t(var2.player.getMainHandItem());
                     }

                     if (var1) {
                        return var10000;
                     }

                     if (var10000) {
                        return true;
                     }

                     return false;
                  }
               }

               var10000 = true;
            }

            return var10000;
         }

         var10000 = true;
      }

      return var10000;
   }

   public InteractionResult interact(Player var1, Entity var2, InteractionHand var3) {
      boolean var4;
      Object var8;
      label77: {
         label78: {
            label79: {
               label80: {
                  var8 = iq.Mk;
                  r_.P();
                  var4 = (boolean)var8;
                  if (var3 == InteractionHand.MAIN_HAND) {
                     var8 = r_.l();
                     if (var4) {
                        break label80;
                     }

                     if (!var8) {
                        return InteractionResult.FAIL;
                     }
                  }

                  var8 = (boolean)var2;
                  if (var4) {
                     break label79;
                  }

                  var8 = var2 instanceof ItemFrame;
               }

               if (var8) {
                  var8 = (boolean)((ItemFrame)var2);
                  if (var4) {
                     break label79;
                  }

                  Object var5 = var8;
                  if (var5.getItem().isEmpty() && var3 == InteractionHand.MAIN_HAND) {
                     var8 = rl.s(Minecraft.getInstance(), var3);
                     if (var4) {
                        break label78;
                     }

                     if (!var8) {
                        var8 = rl.s(Minecraft.getInstance(), InteractionHand.OFF_HAND);
                        if (var4) {
                           break label78;
                        }

                        if (var8) {
                           return InteractionResult.PASS;
                        }
                     }
                  }
               }

               var8 = (boolean)var2;
            }

            if (var4) {
               break label77;
            }

            var8 = var8 instanceof ItemFrame;
         }

         if (var8) {
            var8 = (boolean)var2;
            if (var4) {
               break label77;
            }

            ItemFrame var6 = (ItemFrame)var2;
            if (rl.H(Minecraft.getInstance(), var6, var3)) {
               return InteractionResult.SUCCESS;
            }
         }

         var8 = (boolean)var2;
      }

      var8 = var8 instanceof ItemFrame;
      if (!var4) {
         if (!var8) {
            return null;
         }

         var8 = in.L().t(var1.getMainHandItem());
      }

      return var8 ? InteractionResult.FAIL : null;
   }

   public void afterInteract(Entity var1, InteractionHand var2, InteractionResult var3) {
      boolean var4 = iq.Mk;
      Entity var10000 = var1;
      if (!var4) {
         if (!(var1 instanceof ItemFrame)) {
            return;
         }

         var10000 = var1;
      }

      ItemFrame var5 = (ItemFrame)var10000;
      if (var2 == InteractionHand.MAIN_HAND && var3.consumesAction()) {
         in.L().signalFramePlacement(var5);
      }
   }

   public boolean deniesEntityUse(InteractionHand var1) {
      boolean var10000 = iq.Mk;
      r_.P();
      boolean var2 = var10000;
      if (var1 == InteractionHand.MAIN_HAND) {
         var10000 = r_.l();
         if (var2) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      }

      return false;
   }

   public boolean attack(Player var1, Entity var2) {
      boolean var3;
      Entity var10000;
      var3 = iq.Mk;
      var10000 = var2;
      label36:
      if (!var3) {
         if (var2 instanceof ItemFrame) {
            var10000 = var2;
            if (var3) {
               break label36;
            }

            ItemFrame var4 = (ItemFrame)var2;
            if (rl.i(Minecraft.getInstance(), var4)) {
               return true;
            }
         }

         var10000 = var2;
      }

      boolean var5 = var10000 instanceof ItemFrame;
      if (!var3) {
         if (!var5) {
            return false;
         }

         var5 = in.L().t(var1.getMainHandItem());
      }

      return var3 ? var5 : var5;
   }

   public EntityHitResult armorHit(EntityHitResult var1) {
      boolean var10000 = iq.Mk;
      Entity var4 = var1.getEntity();
      boolean var2 = var10000;
      Entity var5 = var4;
      if (!var2) {
         if (!(var4 instanceof ArmorStand)) {
            return var1;
         }

         var5 = var4;
      }

      ArmorStand var3 = (ArmorStand)var5;
      return iv.f.T(var3, var1);
   }

   public float openingYaw(LocalPlayer var1) {
      return rq.S(var1);
   }

   public float openingPitch(LocalPlayer var1) {
      return rq.R(var1);
   }

   public void afterMovement(LocalPlayer var1) {
      rq.Q(var1);
   }

   public void levelEvent(ClientboundLevelEventPacket var1) {
      if (var1.getType() == 1000) {
         n.y().q(var1.getPos());
      }
   }

   public void blockUpdate(BlockPos var1, BlockState var2) {
      ik.K().H(var1, var2);
      n.y().N(var1, var2);
      i3.G().t(Minecraft.getInstance(), var1, var2);
   }

   public void sectionUpdate(ClientboundSectionBlocksUpdatePacket var1) {
      Minecraft var2 = Minecraft.getInstance();
      i3 var3 = i3.G();
      var1.runUpdates((var2x, var3x) -> {
         ik.K().H(var2x, var3x);
         n.y().N(var2x, var3x);
         var3.t(var2, var2x, var3x);
      });
   }

   public void serverClose(int var1) {
      in.i().Z(var1);
   }

   public void containerContent(ClientboundContainerSetContentPacket var1) {
      boolean var2 = iq.Mk;
      ClientboundContainerSetContentPacket var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return;
         }

         in.i().onInventorySynchronized(var1.containerId(), var1.items(), var1.carriedItem());
         i3.G().Y(var1.containerId());
         var10000 = var1;
      }

      r_.w(var10000.containerId());
      ik.K().u(var1.containerId(), var1.items(), var1.carriedItem());
      n.y().N(var1.containerId(), var1.items(), var1.carriedItem());
   }

   public void serverCursor(ItemStack var1) {
      in.i().onServerSlot(-1, -1, var1);
   }

   public void playerInventorySlot(ClientboundSetPlayerInventoryPacket var1) {
      in var12 = null;
      boolean var2;
      boolean var10;
      label77: {
         label80: {
            var10 = iq.Mk;
            ik.K().G(var1.slot(), var1.contents());
            n.y().i(var1.slot(), var1.contents());
            var2 = var10;
            in var9 = in.i();
            if (!var2) {
               if (var9 instanceof ix) {
                  break label80;
               }

               var9 = in.i();
            }

            var10 = var9.isSwapJuggling();
            if (var2) {
               break label77;
            }

            if (var10) {
               var10 = true;
               break label77;
            }
         }

         var10 = false;
      }

      in var4;
      Minecraft var5;
      label81: {
         boolean var3 = var10;
         in.i().onPlayerInventorySlot(var1.slot(), var1.contents());
         var4 = in.L();
         var5 = Minecraft.getInstance();
         var10 = var3;
         if (!var2) {
            if (var3) {
               return;
            }

            var12 = var4;
            if (var2) {
               break label81;
            }

            var10 = var4 instanceof ix;
         }

         if (var10) {
            return;
         }

         var12 = var4;
      }

      if (!var12.isSwapActive()) {
         Object var13 = var5;
         if (!var2) {
            if (var5.player == null) {
               return;
            }

            var13 = var1.contents().get(DataComponents.MAP_ID);
         }

         MapId var6 = (MapId)var13;
         if (var6 != null && var1.contents().is(Items.FILLED_MAP)) {
            for (Slot var8 : var5.player.inventoryMenu.slots) {
               label43: {
                  Slot var14 = var8;
                  if (!var2) {
                     if (var8.container != var5.player.getInventory()) {
                        break label43;
                     }

                     var14 = var8;
                  }

                  if (var14.getContainerSlot() == var1.slot()) {
                     var4.onDealtCardSlotUpdate(0, var8.index, var6.id());
                     if (!var2) {
                        break;
                     }
                  }
               }

               if (var2) {
                  break;
               }
            }
         }
      }
   }

   public void containerSlot(ClientboundContainerSetSlotPacket var1) {
      ClientboundContainerSetSlotPacket var18 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      ik.K().S(var1.getContainerId(), var1.getSlot(), var1.getItem());
      boolean var2 = (var10000 != 0);
      n.y().H(var1.getContainerId(), var1.getSlot(), var1.getItem());
      if (var1 != null) {
         label156: {
            label160: {
               in var13 = in.i();
               if (!var2) {
                  if (var13 instanceof ix) {
                     break label160;
                  }

                  var13 = in.i();
               }

               var10000 = (var13.isSwapJuggling() ? 1 : 0);
               if (var2) {
                  break label156;
               }

               if (var10000 != 0) {
                  var10000 = (byte)1;
                  break label156;
               }
            }

            var10000 = (byte)0;
         }

         int var3;
         label145: {
            label144: {
               i7 var5;
               label161: {
                  label162: {
                     var3 = var10000;
                     in.i().onServerSlot(var1.getContainerId(), var1.getSlot(), var1.getItem());
                     r_.H(var1.getContainerId(), var1.getSlot());
                     i3 var4 = i3.G();
                     var4.w(var1.getContainerId(), var1.getSlot());
                     var5 = i7.d();
                     i3 var15 = var4;
                     if (!var2) {
                        if (var4.b() != kt.e) {
                           break label162;
                        }

                        var15 = var4;
                     }

                     var10000 = var15.Z();
                     if (var2) {
                        break label161;
                     }

                     if (var10000 == var1.getContainerId()) {
                        label134: {
                           int var6 = var1.getSlot();
                           var10000 = var6;
                           if (!var2) {
                              if (var6 < 0) {
                                 break label134;
                              }

                              var10000 = var6;
                           }

                           if (var10000 <= 44) {
                              var5.H(var4.E(), var6, var1.getItem());
                           }
                        }

                        if (!var2) {
                           break label144;
                        }
                     }
                  }

                  var18 = var1;
                  if (var2) {
                     break label145;
                  }

                  var10000 = var1.getContainerId();
               }

               if (var10000 == 0) {
                  var5.l(var1.getSlot(), var1.getItem());
               }
            }

            var18 = var1;
         }

         int var12 = var18.getContainerId();
         int var7 = var1.getSlot();
         in var8 = in.L();
         var10000 = var3;
         if (!var2) {
            if (var3 != 0) {
               return;
            }

            var10000 = (var8 instanceof ix ? 1 : 0);
         }

         label118:
         if (!var2) {
            if (var10000 == 0) {
               var10000 = (var8.isSwapJuggling() ? 1 : 0);
               if (var2) {
                  break label118;
               }

               if (var10000 != 0) {
                  return;
               }
            }

            var10000 = var12;
         }

         label105:
         if (!var2) {
            label96:
            if (var10000 != 0) {
               label166: {
                  var10000 = var12;
                  if (!var2) {
                     if (var12 != var8.getSwapSyncId()) {
                        break label166;
                     }

                     var10000 = var7;
                  }

                  byte var10001 = (byte)(var8 instanceof ix ? 1 : 0);
                  if (!var2) {
                     var10001 = (byte)(var10001 != 0 ? 36 : 9);
                  }

                  if (var10000 >= var10001) {
                     break label96;
                  }
               }

               var10000 = 0;
               break label105;
            }

            var10000 = 1;
         }

         int var9 = var10000;
         if (var9 != 0) {
            ItemStack var10 = var1.getItem();
            Object var21 = var10;
            if (!var2) {
               if (var10 == null) {
                  return;
               }

               var21 = var10;
            }

            if (!var2) {
               if (var21.isEmpty()) {
                  return;
               }

               var21 = var10;
            }

            if (!var2) {
               if (!var21.is(Items.FILLED_MAP)) {
                  return;
               }

               var21 = var10.getComponents().get(DataComponents.MAP_ID);
            }

            MapId var11 = (MapId)var21;
            if (var11 != null) {
               var8.onDealtCardSlotUpdate(var12, var7, var11.id());
            }
         }
      }
   }

   public void takeItemEntity(ClientboundTakeItemEntityPacket var1) {
      boolean var10000 = iq.Mk;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      if (var1 != null) {
         Minecraft var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return;
            }

            var4 = var3;
         }

         if (var4.player != null) {
            r.w().S(var3, var1.getItemId(), var1.getPlayerId(), var1.getAmount());
            return;
         }
      }
   }

   public boolean muteSound(ClientboundSoundPacket var1) {
      boolean var2 = iq.Mk;
      ClientboundSoundPacket var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      Holder var3 = var10000.getSound();
      SoundEvent var14 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var14 = (SoundEvent)var3.value();
      }

      label66: {
         SoundEvent var4 = var14;
         var14 = var4;
         if (!var2) {
            if (var4 == SoundEvents.ITEM_FRAME_BREAK) {
               break label66;
            }

            var14 = var4;
         }

         if (var14 != SoundEvents.ITEM_FRAME_REMOVE_ITEM) {
            return false;
         }
      }

      Minecraft var5 = Minecraft.getInstance();
      Minecraft var16 = var5;
      if (!var2) {
         if (var5 == null) {
            return false;
         }

         var16 = var5;
      }

      if (var16.level != null) {
         i7 var6 = i7.d();
         boolean var17 = var6.n;
         if (!var2) {
            if (var6.n) {
               boolean var20 = "off".equals(var6.n());
               if (var2) {
                  return var20;
               }

               if (!var20) {
                  BlockPos var7 = i3.G().W(kt.e);
                  if (var7 == null) {
                     return false;
                  }

                  double var8 = var1.getX() - (var7.getX() + 0.5);
                  double var10 = var1.getY() - (var7.getY() + 0.5);
                  double var12 = var1.getZ() - (var7.getZ() + 0.5);
                  double var19;
                  int var18 = (var19 = var8 * var8 + var10 * var10 + var12 * var12 - 256.0) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
                  if (!var2) {
                     var18 = var18 <= 0 ? 1 : 0;
                  }

                  return (var18 != 0);
               }
            }

            var17 = false;
         }

         return var17;
      } else {
         return false;
      }
   }

   public void screenOpened() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.player != null) {
         n.y().q(var1.player.containerMenu);
      }
   }

   public void blockChangedAck(int var1) {
      in.i().onBlockInteractionAcknowledged(var1);
   }

   public boolean suppressOpenScreen(ClientboundOpenScreenPacket var1) {
      boolean var2 = iq.Mk;
      ClientboundOpenScreenPacket var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      MenuType var3 = var10000.getType();
      boolean var7 = ik.K().v(var3, var1.getContainerId());
      if (!var2) {
         if (var7) {
            return true;
         }

         var7 = n.y().X(var3, var1.getContainerId());
      }

      if (!var2) {
         if (!var7) {
            in var4 = in.L();
            boolean var8 = var4.shouldSuppressOpen(var3);
            if (!var2) {
               if (var8) {
                  Minecraft var5 = Minecraft.getInstance();
                  Minecraft var9 = var5;
                  if (!var2) {
                     if (var5 == null) {
                        return false;
                     }

                     var9 = var5;
                  }

                  if (var9.player != null) {
                     AbstractContainerMenu var6 = var3.create(var1.getContainerId(), var5.player.getInventory());
                     in var10 = var4;
                     if (!var2) {
                        if (var4.isSwapActive()) {
                           var6.setCarried(var5.player.containerMenu.getCarried().copy());
                        }

                        var5.player.containerMenu = var6;
                        var10 = var4;
                     }

                     var10.onSwapContainerOpened(var3, var1.getContainerId());
                     return true;
                  }

                  return false;
               }

               var8 = false;
            }

            return var8;
         }

         var7 = true;
      }

      return var7;
   }

   public void close() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 00: getstatic com/larpclient/loader/features/q3/iq.Mk Z
      // 03: istore 1
      // 04: iload 1
      // 05: ldc com/larpclient/loader/features/q3/ry
      // 07: dup
      // 08: astore 2
      // 09: monitorenter
      // 0a: ifne 20
      // 0d: aload 0
      // 0e: getfield com/larpclient/loader/features/q3/ry.q Z
      // 11: ifeq 17
      // 14: aload 2
      // 15: monitorexit
      // 16: return
      // 17: aload 0
      // 18: bipush 1
      // 19: putfield com/larpclient/loader/features/q3/ry.q Z
      // 1c: iload 1
      // 1d: ifne 31
      // 20: getstatic com/larpclient/loader/features/q3/ry.L I
      // 23: bipush 1
      // 24: isub
      // 25: dup
      // 26: putstatic com/larpclient/loader/features/q3/ry.L I
      // 29: ifle 2f
      // 2c: aload 2
      // 2d: monitorexit
      // 2e: return
      // 2f: aload 2
      // 30: monitorexit
      // 31: goto 39
      // 34: astore 3
      // 35: aload 2
      // 36: monitorexit
      // 37: aload 3
      // 38: athrow
      // 39: invokestatic com/larpclient/loader/features/q3/ry.Q ()Lcom/larpclient/loader/features/q3/i2;
      // 3c: astore 2
      // 3d: iload 1
      // 3e: ifne 74
      // 41: aload 2
      // 42: invokevirtual com/larpclient/loader/features/q3/i2.k ()Z
      // 45: ifne 49
      // 48: return
      // 49: aload 2
      // 4a: invokevirtual com/larpclient/loader/features/q3/i2.P ()V
      // 4d: sipush 13038
      // 50: aload 2
      // 51: invokevirtual com/larpclient/loader/features/q3/i2.F ()V
      // 54: sipush -2713
      // 57: aload 2
      // 58: invokevirtual com/larpclient/loader/features/q3/i2.b ()V
      // 5b: invokestatic com/larpclient/loader/features/q3/i7.d ()Lcom/larpclient/loader/features/q3/i7;
      // 5e: invokevirtual com/larpclient/loader/features/q3/i7.O ()V
      // 61: invokestatic com/larpclient/loader/features/q3/ry.a (II)Ljava/lang/String;
      // 64: sipush 13033
      // 67: sipush -12776
      // 6a: invokestatic com/larpclient/loader/features/q3/ry.a (II)Ljava/lang/String;
      // 6d: bipush 0
      // 6e: anewarray 4
      // 71: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 74: goto 8e
      // 77: astore 2
      // 78: sipush 13036
      // 7b: sipush -15453
      // 7e: invokestatic com/larpclient/loader/features/q3/ry.a (II)Ljava/lang/String;
      // 81: sipush 13035
      // 84: sipush 11904
      // 87: invokestatic com/larpclient/loader/features/q3/ry.a (II)Ljava/lang/String;
      // 8a: aload 2
      // 8b: invokestatic com/larpclient/gw.F (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 8e: return
      // try (8 -> 13): 31 null
      // try (14 -> 27): 31 null
      // try (28 -> 30): 31 null
      // try (31 -> 34): 31 null
      // try (36 -> 43): 62 java/lang/RuntimeException
      // try (44 -> 61): 62 java/lang/RuntimeException
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
