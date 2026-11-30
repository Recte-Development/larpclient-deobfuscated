package com.larpclient.mixin;

import com.larpclient.ky;
import com.larpclient.s;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.render.pip.GuiSkinRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.gui.pip.GuiSkinRenderState;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = GuiSkinRenderer.class, remap = false)
public abstract class MenuCosmeticsSkinMixin {
   private static final String X = "renderToTexture(Lnet/minecraft/client/renderer/state/gui/pip/GuiSkinRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;)V";
   @Unique
   private final Matrix4f f = new Matrix4f();

   @Inject(
      method = "renderToTexture(Lnet/minecraft/client/renderer/state/gui/pip/GuiSkinRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;)V",
      at = @At("HEAD")
   )
   private void larp$picture(GuiSkinRenderState var1, PoseStack var2, SubmitNodeCollector var3, CallbackInfo var4) {
      if (var1.playerModel() instanceof s var5) {
         var5.j(var2);
      }

      this.f.set(var2.last().pose());
   }

   @Inject(
      method = "renderToTexture(Lnet/minecraft/client/renderer/state/gui/pip/GuiSkinRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;)V",
      at = @At("TAIL")
   )
   private void larp$cosmetics(GuiSkinRenderState var1, PoseStack var2, SubmitNodeCollector var3, CallbackInfo var4) {
      ky.f(var1, this.f, var2, var3);
   }
}
