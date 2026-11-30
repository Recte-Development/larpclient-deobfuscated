package com.larpclient.mixin;

import com.larpclient.module.xk;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PlayerTabOverlay.class, remap = false)
public class GuiTabTransformMixin {
   @Unique
   private boolean D;

   @Inject(method = "extractRenderState", at = @At("HEAD"))
   private void start(GuiGraphicsExtractor var1, int var2, Scoreboard var3, Objective var4, CallbackInfo var5) {
      xk var6 = xk.e();
      this.D = var6 != null && var6.j();
      if (this.D) {
         var1.pose().pushMatrix();
         var1.pose().translate(0.0F, -var1.guiHeight() * (1.0F - var6.Q()));
      }
   }

   @Inject(method = "extractRenderState", at = @At("RETURN"))
   private void end(GuiGraphicsExtractor var1, int var2, Scoreboard var3, Objective var4, CallbackInfo var5) {
      if (this.D) {
         var1.pose().popMatrix();
         this.D = false;
      }
   }
}
