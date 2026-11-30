package com.larpclient.loader.features.q3;

import com.larpclient.ag;
import com.larpclient.at;
import com.larpclient.gk;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.ItemSlotMouseAction;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.level.ItemLike;

public final class i5 extends ContainerScreen {
   private final BlockPos D;
   private final ag a;
   private final int U;
   private final int G;
   private final long F;
   private ItemStack j;
   private int t;
   private long h;
   private boolean N;
   private static  String[] b;
   private static  String[] c;

   public i5(BlockPos var1, ag var2, int var3, int var4) {
      BlockPos var7;
      label14: {
         boolean var10000 = iq.Mk;
         super(P(var2, var3, var4), Minecraft.getInstance().player.getInventory(), Component.literal("Confirm Sell"));
         boolean var5 = var10000;
         this.j = ItemStack.EMPTY;
         this.t = -1;
         var7 = var1;
         if (!var5) {
            if (var1 == null) {
               var7 = null;
               break label14;
            }

            var7 = var1;
         }

         var7 = var7.immutable();
      }

      this.D = var7;
      this.a = var2;
      this.U = var3;
      this.G = var4;
      iq var6 = iq.N();
      this.F = var6.R(var2.r, var3) + var6.R(var2.V, var4);
   }

   private static ChestMenu P(ag var0, int var1, int var2) {
      SimpleContainer var4 = new SimpleContainer(27);
      var4.setItem(
         11,
         n(
            new ItemStack((ItemLike)Items.STAINED_GLASS_PANE.pick(DyeColor.RED)),
            Component.literal("Cancel").withStyle(ChatFormatting.WHITE),
            List.of(Component.literal("Click to cancel").withStyle(new ChatFormatting[]{ChatFormatting.GRAY, ChatFormatting.ITALIC}))
         )
      );
      int var10000 = (iq.Mk ? 1 : 0);
      ArrayList var5 = new ArrayList();
      boolean var3 = (var10000 != 0);
      var10000 = var2;
      if (!var3) {
         if (var2 > 0) {
            var5.add(d(var0.V, var2));
         }

         var10000 = var1;
      }

      if (!var3 && var10000 > 0) {
         var5.add(d(var0.r, var1));
      }

      var4.setItem(13, n(var0.f(), Component.literal("Loot").withStyle(ChatFormatting.WHITE), var5));
      long var6 = iq.N().R(var0.r, var1) + iq.N().R(var0.V, var2);
      var4.setItem(
         15,
         n(
            new ItemStack((ItemLike)Items.STAINED_GLASS_PANE.pick(DyeColor.LIME)),
            iq.N().R(var6),
            List.of(Component.literal("Click to sell items").withStyle(new ChatFormatting[]{ChatFormatting.GRAY, ChatFormatting.ITALIC}))
         )
      );
      return new ChestMenu(MenuType.GENERIC_9x3, 0, Minecraft.getInstance().player.getInventory(), var4, 3);
   }

   private static ItemStack n(ItemStack var0, Component var1, List<Component> var2) {
      boolean var3 = iq.Mk;
      ItemStack var10000 = var0;
      if (!var3) {
         var0.set(DataComponents.CUSTOM_NAME, var1.copy().withStyle(var0x -> var0x.withItalic(false)));
         if (!var2.isEmpty()) {
            var0.set(DataComponents.LORE, new ItemLore(var2));
         }

         var10000 = var0;
      }

      return var10000;
   }

   private static Component d(Item var0, int var1) {
      String var4;
      label14: {
         boolean var2 = iq.Mk;
         Item var10000 = var0;
         if (!var2) {
            if (var0 == Items.ROTTEN_FLESH) {
               var4 = "Rotten Flesh";
               break label14;
            }

            var10000 = var0;
         }

         var4 = var10000.getName(new ItemStack(var0)).getString() + "s";
      }

      String var3 = var4;
      return Component.literal(var1 + " ")
         .withStyle(var0x -> var0x.withColor(64648).withItalic(false))
         .append(Component.literal(var3).withStyle(ChatFormatting.WHITE));
   }

   protected void addItemSlotMouseAction(ItemSlotMouseAction var1) {
   }

   private void F() {
      ((ChestMenu)this.menu).setCarried(ItemStack.EMPTY);
      this.minecraft.gui.setScreen(null);
      iq.N().R(this.D);
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      ChestMenu var8 = null;
      boolean var5 = iq.Mk;
      i5 var10000 = this;
      if (!var5) {
         label31:
         if (!this.j.isEmpty()) {
            label45: {
               long var10;
               int var6 = (var10 = System.currentTimeMillis() - this.h) == 0L ? 0 : (var10 < 0L ? -1 : 1);
               if (!var5) {
                  if (var6 < 0) {
                     break label31;
                  }

                  var10000 = this;
                  if (var5) {
                     break label45;
                  }

                  var6 = (this.N ? 1 : 0);
               }

               if (var6 != 0) {
                  this.F();
                  return;
               }

               ((ChestMenu)this.menu).getSlot(this.t).set(this.j);
               var10000 = this;
            }

            var10000.j = ItemStack.EMPTY;
         }

         var10000 = this;
      }

      ItemStack var9;
      label27: {
         var8 = (ChestMenu)var10000.menu;
         i5 var10001 = this;
         if (!var5) {
            if (this.j.isEmpty()) {
               var9 = this.minecraft.player.inventoryMenu.getCarried();
               break label27;
            }

            var10001 = this;
         }

         var9 = var10001.j;
      }

      var8.setCarried(var9);
      super.extractRenderState(var1, var2, var3, var4);
      this.extractTooltip(var1, var2, var3);
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      MouseButtonEvent var15 = null;
      boolean var3 = iq.Mk;
      int var10000 = (this.j.isEmpty() ? 1 : 0);
      if (!var3) {
         label94:
         if (var10000 != 0) {
            var10000 = gk.z(var1);
            label100:
            if (!var3) {
               if (var10000 != 0) {
                  var10000 = gk.z(var1);
                  if (var3) {
                     break label100;
                  }

                  if (var10000 != 1) {
                     break label94;
                  }
               }

               var10000 = 3;
            }

            int[] var12 = new int[var10000];
            var12[0] = 11;
            var12[1] = 13;
            var12[2] = 15;
            int[] var4 = var12;
            int var5 = var4.length;
            int var6 = 0;

            int var7;
            Slot var8;
            while (true) {
               if (var6 < var5) {
                  var7 = var4[var6];
                  var8 = ((ChestMenu)this.menu).getSlot(var7);
                  var10000 = this.leftPos + var8.x;
                  if (var3) {
                     return (var10000 != 0);
                  }

                  int var9 = var10000;
                  int var10 = this.topPos + var8.y;
                  if (!var3) {
                     label78:
                     if (!(var1.x() < var9)) {
                        label114: {
                           double var14 = var1.x();
                           int var10001 = var9;
                           if (!var3) {
                              if (var14 >= var9 + 16) {
                                 break label78;
                              }

                              var15 = var1;
                              if (var3) {
                                 break label114;
                              }

                              var14 = var1.y();
                              var10001 = var10;
                           }

                           if (var14 < var10001) {
                              break label78;
                           }

                           var15 = var1;
                        }

                        double var18;
                        var10000 = (var18 = var15.y() - (var10 + 16)) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
                        if (var3) {
                           break;
                        }

                        if (var10000 < 0) {
                           var10000 = var7;
                           break;
                        }
                     }

                     var6++;
                  }

                  if (!var3) {
                     continue;
                  }
               }

               return true;
            }

            if (!var3) {
               if (var10000 == 11) {
                  this.F();
                  return true;
               }

               var10000 = var7;
            }

            if (!var3) {
               if (var10000 == 15) {
                  i5 var17 = this;
                  if (!var3) {
                     if (this.F <= 0L) {
                        at.b(Component.literal("Spawner loot price unavailable").withStyle(ChatFormatting.RED), true);
                        return true;
                     }

                     iq.N().j(this.D, this.a.r, this.U);
                     iq.N().j(this.D, this.a.V, this.G);
                     com.larpclient.loader.features.q3.a.o(this.F);
                     var17 = this;
                  }

                  var17.N = true;
               }

               this.t = var7;
               this.j = var8.getItem().copy();
               var8.set(ItemStack.EMPTY);
               ((ChestMenu)this.menu).setCarried(this.j);
               this.h = System.currentTimeMillis() + 200L;
               var10000 = 1;
            }

            return (var10000 != 0);
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   protected void slotClicked(Slot var1, int var2, int var3, ContainerInput var4) {
   }

   public void onClose() {
      this.F();
   }

   public void removed() {
      ((ChestMenu)this.menu).setCarried(ItemStack.EMPTY);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
