package com.larpclient;

import com.larpclient.module.Module;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.stream.Collectors;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;

public final class b_ {
   private static  String a;

   public static void a(ItemStack var0, boolean var1) {
      int var2 = pq.t;
      ItemStack var10000 = var0;
      if (var2 == 0) {
         if (var0.isEmpty()) {
            return;
         }

         var10000 = var0;
      }

      ItemStack var4 = var10000;
      var10000 = var4;
      if (var2 == 0) {
         if (!(var4 instanceof b_.e)) {
            return;
         }

         var10000 = var4;
      }

      b_.e var3 = (b_.e)var10000;
      var3.fakeElytra$setRealPurchase(var1);
   }

   private b_() {
   }

   public static ItemStack P(ItemStack var0) {
      int var1 = pq.t;
      ItemStack var10000 = var0;
      if (var1 == 0) {
         if (!var0.isEmpty()) {
            if (var1 != 0) {
               return var0;
            }

            if (var0 instanceof b_.e var2) {
               var2.fakeSpawner$setPreview(true);
            }
         }

         var10000 = var0;
      }

      return var10000;
   }

   public static boolean v(ItemStack var0) {
      int var1 = pq.t;
      ItemStack var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.isEmpty()) {
            return false;
         }

         var10000 = var0;
      }

      ItemStack var3 = var10000;
      var10000 = var3;
      if (var1 == 0) {
         if (!(var3 instanceof b_.e)) {
            return false;
         }

         var10000 = var3;
      }

      b_.e var2 = (b_.e)var10000;
      boolean var5 = var2.fakeSpawner$isPreview();
      return var1 != 0 ? var5 : var5;
   }

   public static String E(ItemStack var0) {
      int var10000 = pq.t;
      String var2 = var0.getComponents().stream().filter(var0x -> {
         int var1x = pq.t;
         DataComponentType var10000x = var0x.type();
         if (var1x == 0) {
            if (var10000x == DataComponents.LORE) {
               return false;
            }

            var10000x = var0x.type();
         }

         if (var1x == 0) {
            if (var10000x == DataComponents.CUSTOM_NAME) {
               return false;
            }

            if (var1x != 0) {
               return var0x.type() == DataComponents.DAMAGE ? false : var0x.type() != DataComponents.REPAIR_COST;
            }

            var10000x = var0x.type();
         }

         if (var10000x == DataComponents.ITEM_NAME) {
            return false;
         } else if (var1x != 0) {
            return var0x.type() != DataComponents.REPAIR_COST;
         } else {
            return var0x.type() == DataComponents.DAMAGE ? false : var0x.type() != DataComponents.REPAIR_COST;
         }
      }).map(Object::toString).sorted().collect(Collectors.joining("\n"));
      int var1 = var10000;
      String var3 = T(var0.getItem().builtInRegistryHolder().key().identifier() + "\n" + var2);
      if (var1 != 0) {
         Module.Z = !Module.Z;
      }

      return var3;
   }

   public static String T(String var0) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance(a).digest(var0.getBytes(StandardCharsets.UTF_8)));
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalStateException(var2);
      }
   }

   public static boolean s(ItemStack var0) {
      int var1 = pq.t;
      ItemStack var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.isEmpty()) {
            return false;
         }

         var10000 = var0;
      }

      ItemStack var3 = var10000;
      var10000 = var3;
      if (var1 == 0) {
         if (!(var3 instanceof b_.e)) {
            return false;
         }

         var10000 = var3;
      }

      b_.e var2 = (b_.e)var10000;
      boolean var5 = var2.fakeElytra$isRealPurchase();
      return var1 != 0 ? var5 : var5;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public interface e {
      boolean fakeElytra$isRealPurchase();

      void fakeElytra$setRealPurchase(boolean var1);

      boolean fakeSpawner$isPreview();

      void fakeSpawner$setPreview(boolean var1);
   }
}
