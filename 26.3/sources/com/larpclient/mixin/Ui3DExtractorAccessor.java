package com.larpclient.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = GuiGraphicsExtractor.class, remap = false)
public interface Ui3DExtractorAccessor {
   @Accessor("guiRenderState")
   GuiRenderState larpGuiRenderState();
}
