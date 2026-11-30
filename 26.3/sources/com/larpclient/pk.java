package com.larpclient;

import com.larpclient.module.Module;
import com.mojang.blaze3d.platform.InputConstants.Key;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.world.phys.Vec3;

public final class pk {
   public static boolean A(String var0) {
      boolean var10000 = qe.L;
      Module var2 = rm.J(var0);
      boolean var1 = var10000;
      Module var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.isRuntimeActive();
      return var1 ? var10000 : var10000;
   }

   public static boolean G() {
      boolean var10000 = qe.L;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      Minecraft var2 = var1;
      if (!var0) {
         if (var1.level == null) {
            return false;
         }

         var2 = var1;
      }

      if (!var0) {
         if (var2.player == null) {
            return false;
         }

         var2 = var1;
      }

      var10000 = var2.player.isAlive();
      if (!var0) {
         if (!var10000) {
            return false;
         }

         var10000 = rm.L$Z();
      }

      return var0 ? var10000 : !var10000;
   }

   public static boolean h() {
      return G();
   }

   public static boolean M(KeyMapping var0) {
      int var10000 = (qe.L ? 1 : 0);
      Minecraft var2 = Minecraft.getInstance();
      Key var3 = KeyMappingHelper.getBoundKeyOf(var0);
      boolean var1 = (boolean)(var10000 != 0);
      if (!var1 && var3.getValue() < 0) {
         return false;
      }

      if (!var1) {
         switch (var3.getType()) {
            case KEYBOARD:
               var10000 = g3.g(var2.getWindow().handle(), gk.V(var3.getValue()));
               break;
            case MOUSE:
               var10000 = g3.d(var2.getWindow().handle(), gk.M(var3.getValue()));
               return var10000 == 1;
            default:
               return false;
         }
      } else {
         var10000 = 0;
      }

      return var10000 == 1;
   }

   public static Vec3 p() {
      Options var0 = Minecraft.getInstance().options;
      return a(var0.keyUp.isDown(), var0.keyDown.isDown(), var0.keyLeft.isDown(), var0.keyRight.isDown());
   }

   public static Vec3 d() {
      return rm.L$Z() ? rm.H() : p();
   }

   static Vec3 a(boolean var0, boolean var1, boolean var2, boolean var3) {
      byte var10000 = (byte)(qe.L ? 1 : 0);
      Minecraft var5 = Minecraft.getInstance();
      boolean var4 = (boolean)(var10000 != 0);
      var10000 = (byte)(var0 ? 1 : 0);
      if (!var4) {
         var10000 = (byte)((var0 ? 1 : 0) != 0 ? 1 : 0);
      }

      byte var10001 = (byte)(var1 ? 1 : 0);
      if (!var4) {
         var10001 = (byte)((var1 ? 1 : 0) != 0 ? 1 : 0);
      }

      double var6 = var10000 - var10001;
      var10000 = (byte)(var2 ? 1 : 0);
      if (!var4) {
         var10000 = (byte)((var2 ? 1 : 0) != 0 ? 1 : 0);
      }

      var10001 = (byte)(var3 ? 1 : 0);
      if (!var4) {
         var10001 = (byte)((var3 ? 1 : 0) != 0 ? 1 : 0);
      }

      double var8 = var10000 - var10001;
      double var10 = Math.toRadians(rm.f(var5.player.getYRot()));
      return new Vec3(-Math.sin(var10) * var6 + Math.cos(var10) * var8, 0.0, Math.cos(var10) * var6 + Math.sin(var10) * var8).normalize();
   }

   public static Vec3 t(Vec3 var0, Vec3 var1, double var2) {
      boolean var10000 = qe.L;
      Vec3 var5 = var1.subtract(var0);
      boolean var4 = var10000;
      Vec3 var10001 = var5;
      if (!var4) {
         var10001 = var5.length() > var2 ? var5.normalize().scale(var2) : var5;
      }

      return var0.add(var10001);
   }

   private pk() {
   }
}
