package com.larpclient.mixin;

import com.larpclient.h4;
import com.larpclient.hw;
import com.larpclient.p1;
import com.larpclient.ra;
import com.larpclient.sm;
import com.larpclient.module.oj;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Gui.class, remap = false)
public abstract class ClickGuiExitMixin {
   @Shadow
   @Final
   private Minecraft minecraft;
   @Shadow
   @Final
   private GuiRenderState guiRenderState;

   @Inject(method = "setScreen", at = @At("HEAD"))
   private void larpFinishPopup(Screen var1, CallbackInfo var2) {
      Screen var3 = this.minecraft.gui.screen();
      if (var3 != var1) {
         ra var4 = hw.x(var3);
         if (var4 != null) {
            var4.f();
         }
      }
   }

   @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
   private void larpWorldMenu(Screen var1, CallbackInfo var2) {
      if (var1 instanceof p1 var3 && oj.N(var3)) {
         var2.cancel();
         if (this.minecraft.gui.screen() != null) {
            this.minecraft.gui.setScreen(null);
         }
      }
   }

   @Inject(
      method = "extractRenderState",
      at = @At(value = "INVOKE", shift = Shift.AFTER, target = "Lnet/minecraft/client/renderer/state/gui/GuiRenderState;reset()V")
   )
   private void larpWorldPanel(DeltaTracker var1, boolean var2, boolean var3, CallbackInfo var4) {
      oj.x(new GuiGraphicsExtractor(this.minecraft, h4.D(com.larpclient.MinecraftPrivateAccess.guiRenderState(this)), -10000, -10000), var1.getGameTimeDeltaPartialTick(false));
      sm.o(new GuiGraphicsExtractor(this.minecraft, h4.D(com.larpclient.MinecraftPrivateAccess.guiRenderState(this)), -10000, -10000), var1.getGameTimeDeltaPartialTick(false));
   }

   @Inject(method = "extractRenderState", at = @At("RETURN"))
   private void larpExit(DeltaTracker var1, boolean var2, boolean var3, CallbackInfo var4) {
      if (p1.J()) {
         p1.M(new GuiGraphicsExtractor(this.minecraft, h4.D(com.larpclient.MinecraftPrivateAccess.guiRenderState(this)), -10000, -10000), var1.getGameTimeDeltaPartialTick(false));
      }
   }
}
