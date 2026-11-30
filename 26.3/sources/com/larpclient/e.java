package com.larpclient;

import com.larpclient.module.v6;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public final class e {
   private static  String[] a;
   private static  String[] b;

   public static LivingEntity d(String var0) {
      int var1;
      Minecraft var2;
      LivingEntity var3;
      label120: {
         label116: {
            int var10000 = gw.v;
            var2 = Minecraft.getInstance();
            var3 = null;
            var1 = var10000;
            String var9 = var0;
            String var10001 = "Auto";
            if (var1 == 0) {
               if (var0.equals(var10001)) {
                  break label116;
               }

               var9 = var0;
               var10001 = "Aura";
            }

            if (!var9.equals(var10001)) {
               break label120;
            }
         }

         v6 var4 = v6.t();
         v6 var10 = var4;
         if (var1 == 0) {
            if (var4 == null) {
               break label120;
            }

            var10 = var4;
         }

         var3 = var10.J();
      }

      LivingEntity var11 = var3;
      if (var1 == 0) {
         label94:
         if (var3 == null) {
            label99: {
               String var12 = var0;
               if (var1 == 0) {
                  if (var0.equals("Auto")) {
                     break label99;
                  }

                  var12 = var0;
               }

               if (!var12.equals("Combat")) {
                  break label94;
               }
            }

            var3 = r2.Q();
         }

         var11 = var3;
      }

      if (var1 == 0) {
         label81:
         if (var11 == null) {
            label86: {
               String var13 = var0;
               if (var1 == 0) {
                  if (var0.equals("Auto")) {
                     break label86;
                  }

                  var13 = var0;
               }

               if (!var13.equals("Crosshair")) {
                  break label81;
               }
            }

            HitResult var6 = var2.hitResult;
            HitResult var14 = var6;
            if (var1 == 0) {
               if (!(var6 instanceof EntityHitResult)) {
                  break label81;
               }

               var14 = var6;
            }

            EntityHitResult var7 = (EntityHitResult)var14;
            Entity var8 = var7.getEntity();
            Entity var15 = var8;
            if (var1 == 0) {
               if (!(var8 instanceof LivingEntity)) {
                  break label81;
               }

               var15 = var8;
            }

            LivingEntity var5 = (LivingEntity)var15;
            var3 = var5;
         }

         var11 = var3;
      }

      label123: {
         if (var1 == 0) {
            if (var11 == null) {
               return null;
            }

            var11 = var3;
            if (var1 != 0) {
               break label123;
            }
         }

         if (!var11.isAlive()) {
            return null;
         }

         var11 = var3;
      }

      if (var11.level() == var2.level) {
         var11 = var2.player;
         if (var1 == 0) {
            if (var2.player == null) {
               return null;
            }

            var11 = var3;
         }

         if (var1 != 0) {
            return var11;
         }

         if (var11.distanceToSqr(var2.player) < 4096.0) {
            return var3;
         }
      }

      return null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
