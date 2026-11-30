package com.larpclient.loader.features.q3;

import com.larpclient.kt;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.saveddata.maps.MapId;

@Environment(EnvType.CLIENT)
public final class b {
   private static  b d;
   public boolean F;
   private static  String a;

   private b() {
   }

   public static b x() {
      return d;
   }

   public void i(Minecraft var1) {
      label68: {
         boolean var2 = iq.Mk;
         Minecraft var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               break label68;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.level == null) {
               break label68;
            }

            var10000 = var1;
         }

         for (Entity var4 : var10000.level.entitiesForRendering()) {
            if (var2) {
               return;
            }

            Entity var10 = var4;
            if (!var2) {
               if (!(var4 instanceof ItemEntity)) {
                  continue;
               }

               var10 = var4;
            }

            label70: {
               ItemEntity var5 = (ItemEntity)var10;
               ItemStack var6 = var5.getItem();
               MapId var7 = (MapId)var6.get(DataComponents.MAP_ID);
               int var8 = ix.J().I(var7);
               int var11 = (this.F ? 1 : 0);
               if (!var2) {
                  if (this.F) {
                     break label70;
                  }

                  var11 = var8;
               }

               if (!var2) {
                  if (var11 <= 0) {
                     break label70;
                  }

                  var11 = var8;
               }

               String var9 = Integer.toString(var11);
               s.a(var1, kt.K, a, var5, var9, var9, this.F);
            }

            if (var2) {
               break;
            }
         }
      }

      if (!this.F) {
         ix.J().clearQueue();
      }

      ix.J().tick(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
