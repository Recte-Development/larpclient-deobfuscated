package com.larpclient;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.item.component.TooltipDisplay;

public enum ag {
      O("Skeleton", EntityTypes.SKELETON, Items.BONE, Items.ARROW, null),
      I("Iron Golem", EntityTypes.IRON_GOLEM, Items.IRON_INGOT, Items.AIR, "MHF_Golem"),
      y("Zombified Piglin", EntityTypes.ZOMBIFIED_PIGLIN, Items.ROTTEN_FLESH, Items.GOLD_NUGGET, "MHF_PigZombie");

   public final String n;
   public final EntityType<?> g;
   public final Item r;
   public final Item V;
   private final String v;
   private ResolvableProfile H;
   private static  String[] a;
   private static  String[] b;

   ag(String var3, EntityType<?> var4, Item var5, Item var6, String var7) {
      this.n = var3;
      this.g = var4;
      this.r = var5;
      this.V = var6;
      this.v = var7;
   }

   public ItemStack f() {
      int var1 = pq.t;
      ItemStack var2 = new ItemStack(this.v == null ? Items.SKELETON_SKULL : Items.PLAYER_HEAD);
      ag var10000 = this;
      if (var1 == 0) {
         if (this.v == null) {
            return var2;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.H == null) {
            JsonObject var3 = new JsonObject();
            var3.addProperty("name", this.v);
            this.H = (ResolvableProfile)ResolvableProfile.CODEC.parse(JsonOps.INSTANCE, var3).getOrThrow();
         }

         var2.set(DataComponents.PROFILE, this.H);
         var2.set(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT.withHidden(DataComponents.PROFILE, true));
      }

      return var2;
   }

   public static boolean y(Item var0) {
      ag[] var2 = values();
      int var3 = var2.length;
      int var1 = pq.t;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            ag var5 = var2[var4];
            Item var10000 = var0;
            if (var1 == 0) {
               if (var0 == var5.r) {
                  break;
               }

               var10000 = var0;
            }

            label27: {
               if (var1 == 0) {
                  if (var10000 == Items.AIR) {
                     break label27;
                  }

                  var10000 = var0;
               }

               if (var10000 == var5.V) {
                  break;
               }
            }

            var4++;
            if (var1 == 0) {
               continue;
            }
         }

         return false;
      }

      return true;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   

   private static String a(int var0, int var1) { return ""; }

      ag() { this("", null, null, null, ""); }
}
