package com.larpclient.loader.features.q3;

import com.larpclient.b_;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;

public final class i1 {
   private static  String[] a;
   private static  String[] b;

   private i1() {
   }

   public static ItemStack v(ItemStack var0) {
      boolean var10000 = iq.Mk;
      iq var2 = iq.N();
      boolean var1 = var10000;
      iq var3 = var2;
      if (!var1) {
         if (var2.F(var0)) {
            return ItemStack.EMPTY;
         }

         var3 = var2;
      }

      return var3.x(var0);
   }

   public static boolean k() {
      boolean var10000 = iq.Mk;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      Minecraft var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      Gui var3 = var2.gui;
      if (!var0) {
         if (var2.gui.screen() == null) {
            return false;
         }

         var3 = var1.gui;
      }

      var10000 = var3.screen().getTitle().getString().toLowerCase(Locale.ROOT).contains(a(25535, 29533));
      return var0 ? var10000 : var10000;
   }

   public static boolean g(ItemStack var0) {
      boolean var1 = iq.Mk;
      boolean var10000 = b_.s(var0);
      if (!var1) {
         if (var10000) {
            return true;
         }

         var10000 = k();
      }

      if (!var1) {
         if (var10000) {
            LocalPlayer var2 = Minecraft.getInstance().player;
            LocalPlayer var5 = var2;
            if (!var1) {
               if (var2 == null) {
                  return false;
               }

               var5 = var2;
            }

            for (Slot var4 : var5.containerMenu.slots) {
               Slot var6 = var4;
               if (!var1) {
                  if (var4.container == var2.getInventory()) {
                     break;
                  }

                  var6 = var4;
               }

               if (var6.getItem() == var0) {
                  return true;
               }

               if (var1) {
                  break;
               }
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   public static boolean d(ItemStack var0) {
      boolean var10000 = iq.Mk;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      var10000 = iq.N().u();
      if (!var1) {
         label46:
         if (var10000) {
            Minecraft var5 = var2;
            if (!var1) {
               if (var2.gui.screen() == null) {
                  break label46;
               }

               var5 = var2;
            }

            Object var6 = var5.gui.screen().getTitle().getString();
            if (!var1) {
               if (!var6.toLowerCase(Locale.ROOT).contains(a(25530, -29158))) {
                  break label46;
               }

               var6 = var0.get(DataComponents.LORE);
            }

            ItemLore var3 = (ItemLore)var6;
            ItemLore var7 = var3;
            if (!var1) {
               if (var3 == null) {
                  return false;
               }

               var7 = var3;
            }

            boolean var8 = var7.lines().stream().anyMatch(var0x -> var0x.getString().toUpperCase(Locale.ROOT).contains(a(25533, -17833)));
            if (var1) {
               return var8;
            }

            if (var8) {
               return true;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   public static long a() {
      boolean var10000 = iq.Mk;
      LocalPlayer var1 = Minecraft.getInstance().player;
      boolean var0 = var10000;
      LocalPlayer var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return 0L;
         }

         var2 = var1;
      }

      return var2.containerMenu.slots.stream().filter(var1x -> var1x.container != var1.getInventory()).mapToLong(var0x -> iq.N().v(var0x.getItem())).sum();
   }

   public static String S(long var0) {
      boolean var2;
      long var10000;
      label32: {
         var2 = iq.Mk;
         var10000 = var0;
         long var10001 = 1000000000L;
         if (!var2) {
            if (var0 >= 1000000000L) {
               return q(var0 / 1.0E9) + "B";
            }

            var10000 = var0;
            if (var2) {
               break label32;
            }

            var10001 = 1000000L;
         }

         if (var10000 >= var10001) {
            return q(var0 / 1000000.0) + "M";
         }

         var10000 = var0;
      }

      if (!var2) {
         if (var10000 >= 1000L) {
            return q(var0 / 1000.0) + "K";
         }

         var10000 = var0;
      }

      return Long.toString(var10000);
   }

   private static String q(double var0) {
      return String.format(Locale.ROOT, a(25532, -2217), var0).replaceAll(a(25534, -29030), "");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
