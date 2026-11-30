package com.larpclient.mixin;

import com.larpclient.c;
import com.larpclient.gw;
import com.larpclient.hw;
import com.larpclient.kz;
import com.larpclient.mk;
import com.larpclient.mz;
import com.larpclient.p1;
import com.larpclient.qd;
import com.larpclient.qo;
import com.larpclient.rn;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Screen.class, remap = false)
public abstract class MenuBackgroundMixin {
   @Unique
   private boolean W;

   @Redirect(
      method = "extractRenderStateWithTooltipAndSubtitles",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;extractBackground(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V")
   )
   private void larpBackground(Screen var1, GuiGraphicsExtractor var2, int var3, int var4, float var5) {
      boolean var6 = var1 instanceof LevelLoadingScreen;
      if ((Minecraft.getInstance().level == null || var6) && !(var1 instanceof ChatScreen) && I(var1)) {
         if (var6 && !this.W) {
            this.W = true;
            gw.a("Menu", "Terrain loading uses the shared custom menu background");
         }

         boolean var7 = var1 instanceof hw var8 && var8.larpDrawingMenuPopup();
         if (var7) {
            var2.pose().pushMatrix();
            var2.pose().mul(hw.L(var1).matrix(var1.width / 2.0, var1.height / 2.0).invert());
         }

         try {
            kz var13 = mz.c();
            if (var1 instanceof qd var9) {
               rn.x(var2, var1.width, var1.height, var9.atmosphere(), var9.dimAtmosphere(), var13.a);
            } else {
               rn.x(var2, var1.width, var1.height, var13.C, var1.isInGameUi(), var13.a);
            }

            Minecraft.getInstance().gui.hud.extractDeferredSubtitles();
         } finally {
            if (var7) {
               var2.pose().popMatrix();
            }
         }
      } else {
         var1.extractBackground(var2, var3, var4, var5);
      }
   }

   @Unique
   private static boolean I(Screen var0) {
      return c.j() ? true : var0.getClass().getName().startsWith("com.larpclient.") && !(var0 instanceof p1);
   }

   @Inject(method = "extractMenuBackgroundTexture", at = @At("HEAD"), cancellable = true)
   private static void larpMenuRegion(
      GuiGraphicsExtractor var0, Identifier var1, int var2, int var3, float var4, float var5, int var6, int var7, CallbackInfo var8
   ) {
      if (Minecraft.getInstance().level == null && c.j()) {
         qo.M(var0, var2, var3, var6, var7, mk.xv);
         var8.cancel();
      }
   }
}
