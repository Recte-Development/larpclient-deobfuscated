package com.larpclient.mixin;

import com.larpclient.module.xg;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Hud.class, remap = false)
public class RemovalsHudMixin {
   @Inject(method = "extractScoreboardSidebar", at = @At("HEAD"), cancellable = true)
   private void scoreboard(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (xg.q("scoreboard")) {
         var3.cancel();
      }
   }

   @Inject(method = "extractPortalOverlay", at = @At("HEAD"), cancellable = true)
   private void portal(GuiGraphicsExtractor var1, float var2, CallbackInfo var3) {
      if (xg.q("portal")) {
         var3.cancel();
      }
   }

   @Inject(method = "extractConfusionOverlay", at = @At("HEAD"), cancellable = true)
   private void nausea(GuiGraphicsExtractor var1, float var2, CallbackInfo var3) {
      if (xg.q("nausea")) {
         var3.cancel();
      }
   }

   @Inject(method = "extractTextureOverlay", at = @At("HEAD"), cancellable = true)
   private void pumpkin(GuiGraphicsExtractor var1, Identifier var2, float var3, CallbackInfo var4) {
      if (xg.q("pumpkin") && var2.equals(Identifier.withDefaultNamespace("textures/misc/pumpkinblur.png"))) {
         var4.cancel();
      }
   }
}
