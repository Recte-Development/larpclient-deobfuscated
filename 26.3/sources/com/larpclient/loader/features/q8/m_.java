package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.q6;
import com.larpclient.loader.ur;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;

public final class m_ implements ur {
   public static  ur G;
   private static  String[] a;
   private static  String[] b;

   public void draw(com.larpclient.loader.ur.k var1) {

      Entity var18 = null;
      Minecraft var3 = Minecraft.getInstance();
      float var4 = var3.getDeltaTracker().getGameTimeDeltaPartialTick(false);
      int var10000 = __$h.e;
      q6 var5 = var1.style();
      com.larpclient.module.z var6 = var1.range();
      int var2 = var10000;

      try {
         int var7 = 0;

         for (Entity var9 : q6.g(
            var3.level.entitiesForRendering(), var3.player, (Double)var6.getValue(), ((Double)var1.limit().getValue()).intValue(), var1x -> {
               int var2x = __$h.e;
               boolean var10000x = var1x instanceof ItemEntity;
               if (var2x == 0) {
                  if (!var10000x) {
                     var10000x = (Boolean)var1.orbs().getValue();
                     if (var2x == 0) {
                        if (!var10000x) {
                           return false;
                        }

                        var10000x = var1x instanceof ExperienceOrb;
                     }

                     if (var2x != 0) {
                        return var10000x;
                     }

                     if (!var10000x) {
                        return false;
                     }
                  }

                  var10000x = true;
               }

               return var10000x;
            }
         )) {
            double var10 = var3.player.distanceTo(var9);
            if (var2 != 0) {
               break;
            }

            byte var10001 = (byte)(var9 instanceof ItemEntity ? 1 : 0);
            if (var2 == 0) {
               var10001 = (byte)(var10001 != 0 ? -3627265 : -7677757);
            }

            label65: {
               int var12 = var5.l(var10001, var10, (Double)var6.getValue(), 1.0, var9.getId());
               AABB var13 = q6.S(var9, var4);
               var5.m(var13, (String)var1.mode().getValue(), var12);
               byte var17 = (Boolean)var1.labels().getValue();
               if (var2 == 0) {
                  if (var17 == 0) {
                     break label65;
                  }

                  double var20;
                  var17 = (byte)((var20 = var10 - 24.0) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1));
               }

               label66: {
                  if (var2 == 0) {
                     if (var17 > 0) {
                        break label65;
                     }

                     var18 = var9;
                     if (var2 != 0) {
                        break label66;
                     }

                     var17 = (byte)(var9 instanceof ItemEntity ? 1 : 0);
                  }

                  if (var17 == 0) {
                     break label65;
                  }

                  var18 = var9;
               }

               ItemEntity var14 = (ItemEntity)var18;
               if (var7++ < 24) {
                  ItemStack var15 = var14.getItem();
                  var5.L(
                     var13.getCenter().add(0.0, var13.getYsize() * 0.5 + 0.18, 0.0),
                     var15.getHoverName().getString() + " ×" + var15.getCount() + " · " + (int)var10 + "m",
                     var12
                  );
               }
            }

            if (var2 != 0) {
               break;
            }
         }
      } catch (RuntimeException var16) {
         gw.f("ESP", "Item overlay failed", var16);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
