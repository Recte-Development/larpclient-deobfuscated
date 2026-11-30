package com.larpclient.loader.features.q3;

import com.larpclient.kt;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.saveddata.maps.MapId;

@Environment(EnvType.CLIENT)
public class ip {
   private static  ip B;
   public boolean i;
   private static  String[] a;
   private static  String[] b;

   private ip() {
   }

   public static ip q() {
      return B;
   }

   public void n() {
      i0.v().C();
   }

   public void J() {
      i0.v().U();
   }

   public void N() {
      i0.v().clearQueue();
   }

   public String P() {
      return i0.v().pendingLabel();
   }

   public void E(Minecraft var1) {
      int var12 = 0;
      String var13 = null;
      label86: {
         boolean var2 = iq.Mk;
         Minecraft var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               break label86;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.level == null) {
               break label86;
            }

            var10000 = var1;
         }

         for (Entity var4 : var10000.level.entitiesForRendering()) {
            if (var2) {
               return;
            }

            Entity var11 = var4;
            if (!var2) {
               if (!(var4 instanceof ItemEntity)) {
                  continue;
               }

               var11 = var4;
            }

            label88: {
               ItemEntity var5;
               int var8;
               label66: {
                  byte var9;
                  label89: {
                     var5 = (ItemEntity)var11;
                     ItemStack var6 = var5.getItem();
                     MapId var7 = (MapId)var6.get(DataComponents.MAP_ID);
                     var8 = i0.v().I(var7);
                     var9 = (byte)(var6.is(Items.WITHER_SKELETON_SKULL) ? 1 : 0);
                     var12 = (this.i ? 1 : 0);
                     if (!var2) {
                        if (!this.i) {
                           var12 = var8;
                           if (var2) {
                              break label66;
                           }

                           if (var8 > 0) {
                              break label89;
                           }
                        }

                        var12 = var9;
                     }

                     if (var2) {
                        break label66;
                     }

                     if (var12 == 0) {
                        break label88;
                     }
                  }

                  var12 = var9;
               }

               label51: {
                  if (!var2) {
                     if (var12 != 0) {
                        var13 = "Wither Skull (Lose)";
                        break label51;
                     }

                     var12 = var8;
                  }

                  var13 = Integer.toString(var12);
               }

               String var10 = var13;
               s.a(var1, kt.D, "Odd/Even", var5, var10, var10, this.i);
            }

            if (var2) {
               break;
            }
         }
      }

      if (!this.i) {
         i0.v().clearQueue();
      } else {
         i0.v().tick(var1);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
