package com.larpclient;

import com.larpclient.mixin.bot.BotDialogAccessor;
import com.larpclient.module.Module;
import java.util.Iterator;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.dialog.DialogScreen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.dialog.CommonDialogData;
import net.minecraft.server.dialog.Dialog;
import net.minecraft.server.dialog.Input;
import net.minecraft.server.dialog.body.DialogBody;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.component.ItemLore;

public final class qz {
   private static  boolean c;
   private static int i;
   private static Object t;
   private static  String[] a;
   private static  String[] b;

   private qz() {
   }

   public static void o(Minecraft var0) {
      java.lang.String var13 = null;
      int var14 = 0;
      int var1 = q5.n;
      if (c) {
         Minecraft var10000 = var0;
         if (var1 == 0) {
            if (var0.player == null) {
               return;
            }

            var10000 = var0;
         }

         AbstractContainerMenu var2 = var10000.player.containerMenu;
         Screen var3 = var0.gui.screen();
         Screen var12 = var3;
         if (var1 == 0) {
            q(var3);
            if (var2 == var0.player.inventoryMenu) {
               i = 0;
               return;
            }

            var12 = var3;
         }

         label76: {
            if (var1 == 0) {
               if (var12 == null) {
                  var13 = "<no screen>";
                  break label76;
               }

               var12 = var3;
            }

            var13 = var12.getTitle().getString();
         }

         String var4 = var13;
         int var5 = Objects.hash(var2.containerId, var4);
         Iterator var6 = var2.slots.iterator();

         while (true) {
            if (var6.hasNext()) {
               Slot var7 = (Slot)var6.next();
               var14 = 31;
               if (var1 != 0) {
                  break;
               }

               var5 = 31 * var5 + ItemStack.hashItemAndComponents(var7.getItem()) * 7 + var7.getItem().getCount();
               if (var1 == 0) {
                  continue;
               }
            }

            var14 = var5;
            break;
         }

         if (var1 == 0) {
            if (var14 == i) {
               return;
            }

            var14 = var5;
         }

         i = var14;
         StringBuilder var10 = new StringBuilder();
         var10.append("Menu '")
            .append(var4)
            .append("' id=")
            .append(var2.containerId)
            .append(" state=")
            .append(var2.getStateId())
            .append(" type=")
            .append(var2.getClass().getSimpleName())
            .append(" slots=")
            .append(var2.slots.size());
         int var11 = 0;

         while (true) {
            if (var11 < var2.slots.size()) {
               Slot var8 = (Slot)var2.slots.get(var11);
               if (var1 != 0) {
                  break;
               }

               label55: {
                  Slot var15 = var8;
                  if (var1 == 0) {
                     if (var8.container == var0.player.getInventory()) {
                        break label55;
                     }

                     var15 = var8;
                  }

                  ItemStack var9 = var15.getItem();
                  if (!var9.isEmpty()) {
                     var10.append("\n  #").append(var11).append(' ').append(C(var9));
                  }
               }

               var11++;
               if (var1 == 0) {
                  continue;
               }
            }

            gw.C("MenuTrace", "{}", var10);
            break;
         }
      }
   }

   private static void q(Screen var0) {
      int var1 = q5.n;
      Screen var10000 = var0;
      if (var1 == 0) {
         if (var0 == t) {
            return;
         }

         t = var0;
         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 instanceof DialogScreen) {
            DialogScreen var2 = (DialogScreen)var0;
            Dialog var3 = ((BotDialogAccessor)var2).larp();
            Dialog var9 = var3;
            if (var1 == 0) {
               if (var3 == null) {
                  gw.C("MenuTrace", "Dialog '{}' with no dialog data", var0.getTitle().getString());
                  return;
               }

               var9 = var3;
            }

            CommonDialogData var4 = var9.common();
            StringBuilder var5 = new StringBuilder("Dialog '")
               .append(var4.title().getString())
               .append("' type=")
               .append(var3.getClass().getSimpleName())
               .append(" inputs=")
               .append(var4.inputs().size());
            Iterator var6 = var4.body().iterator();

            while (true) {
               if (var6.hasNext()) {
                  DialogBody var7 = (DialogBody)var6.next();
                  if (var1 != 0) {
                     break;
                  }

                  var5.append("\n  body ").append(var7);
                  if (var1 == 0) {
                     continue;
                  }
               }

               var6 = var4.inputs().iterator();
               break;
            }

            while (true) {
               if (var6.hasNext()) {
                  Input var8 = (Input)var6.next();
                  var5.append("\n  input ").append(var8);
                  if (var1 != 0) {
                     break;
                  }

                  if (var1 == 0) {
                     continue;
                  }
               }

               var5.append("\n  raw ").append(var3);
               gw.C("MenuTrace", "{}", var5);
               break;
            }

            if (var1 == 0) {
               return;
            }
         }

         var10000 = var0;
      }

      if (var10000 instanceof AbstractSignEditScreen) {
         gw.C("MenuTrace", "Sign editor '{}' opened ({})", var0.getTitle().getString(), var0.getClass().getSimpleName());
      }
   }

   public static String C(ItemStack var0) {
      int var1;
      StringBuilder var2;
      Object var8;
      var2 = new StringBuilder();
      int var10000 = q5.n;
      var2.append(BuiltInRegistries.ITEM.getKey(var0.getItem()))
         .append(" x")
         .append(var0.getCount())
         .append(" '")
         .append(var0.getHoverName().getString())
         .append('\'');
      var1 = var10000;
      ItemLore var3 = (ItemLore)var0.get(DataComponents.LORE);
      var8 = var3;
      label31:
      if (var1 == 0) {
         if (var3 != null) {
            Iterator var4 = var3.lines().iterator();

            while (var4.hasNext()) {
               var8 = var4;
               if (var1 != 0) {
                  break label31;
               }

               Component var5 = (Component)var4.next();
               var2.append("\n      | ").append(var5.getString());
               if (var1 != 0) {
                  break;
               }
            }
         }

         var8 = var0.get(DataComponents.CONTAINER);
      }

      ItemContainerContents var7 = (ItemContainerContents)var8;
      if (var7 != null) {
         var2.append("\n      container items=").append(var7.nonEmptyItems().iterator().hasNext());
      }

      String var9 = var2.toString();
      if (Module.Z) {
         q5.n = ++var1;
      }

      return var9;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
