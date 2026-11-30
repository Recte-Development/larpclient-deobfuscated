package com.larpclient;

import com.larpclient.module.w_;
import com.larpclient.module.wk;
import com.larpclient.module.xu;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.core.ClientAsset.ResourceTexture;
import net.minecraft.core.ClientAsset.Texture;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;

public final class s9 {
   public static k.m r(UUID var0) {
      boolean var10000 = h2.B;
      xu var2 = xu.i();
      boolean var1 = var10000;
      xu var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.isOperational() ? k.W(var0, Minecraft.getInstance().getUser().getProfileId()) : null;
   }

   public static PlayerSkin i(UUID var0, PlayerSkin var1) {
      k.m var2 = r(var0);
      return var2 == null
         ? var1
         : new PlayerSkin(
            (Texture)(var2.skin() == null ? var1.body() : new ResourceTexture(var2.skin(), var2.skin())),
            (Texture)(var2.hideCape() ? null : (var2.cape() == null ? var1.cape() : new ResourceTexture(var2.cape(), var2.cape()))),
            (Texture)(var2.hideCape() ? null : (var2.cape() == null ? var1.elytra() : new ResourceTexture(var2.cape(), var2.cape()))),
            var2.skin() == null ? var1.model() : (var2.slim() ? PlayerModelType.SLIM : PlayerModelType.WIDE),
            var1.secure()
         );
   }

   public static String k(UUID var0, String var1) {
      boolean var10000 = h2.B;
      String var3 = s(var0);
      boolean var2 = var10000;
      String var4 = var3;
      if (!var2) {
         var4 = var3.isEmpty() ? var1 : var3;
      }

      return var4;
   }

   public static String s(UUID var0) {
      java.util.UUID var8 = null;
      boolean var1;
      String var7;
      label45: {
         boolean var10000 = h2.B;
         w_ var2 = w_.N();
         var1 = var10000;
         w_ var6 = var2;
         if (!var1) {
            if (var2 == null) {
               var7 = "";
               break label45;
            }

            var6 = var2;
         }

         var7 = var6.a();
      }

      label38: {
         String var3 = var7;
         if (!var3.isEmpty()) {
            Minecraft var4 = Minecraft.getInstance();
            if (var0.equals(var4.getUser().getProfileId())) {
               return var3;
            }

            if (var4.player != null) {
               var8 = var0;
               if (var1) {
                  break label38;
               }

               if (var0.equals(var4.player.getUUID())) {
                  return var3;
               }
            }
         }

         var8 = var0;
      }

      k.m var5 = r(var8);
      k.m var9 = var5;
      if (!var1) {
         if (var5 == null) {
            return "";
         }

         var9 = var5;
      }

      return var9.name();
   }

   public static mv V(UUID var0) {
      wk var1 = wk.J();
      if (var1 == null) {
         return null;
      }

      Minecraft var2 = Minecraft.getInstance();
      return var0.equals(var2.getUser().getProfileId()) || var2.player != null && var0.equals(var2.player.getUUID()) ? var1.R() : null;
   }

   public static boolean x() {
      boolean var0;
      w_ var2;
      wk var3;
      label55: {
         boolean var10000 = h2.B;
         xu var1 = xu.i();
         var0 = var10000;
         var2 = w_.N();
         var3 = wk.J();
         xu var4 = var1;
         if (!var0) {
            if (var1 == null) {
               break label55;
            }

            var4 = var1;
         }

         var10000 = var4.isOperational();
         if (var0) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      label56: {
         w_ var6 = var2;
         if (!var0) {
            if (var2 == null) {
               break label56;
            }

            var6 = var2;
         }

         boolean var8 = var6.isOperational();
         if (var0) {
            return var8;
         }

         if (var8) {
            return true;
         }
      }

      wk var7 = var3;
      if (!var0) {
         if (var3 == null) {
            return false;
         }

         var7 = var3;
      }

      boolean var9 = var7.isOperational();
      return var0 ? var9 : var9;
   }
}
